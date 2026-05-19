package league.vds;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

public final class LeagueVdsServer {
    private static final int MAGIC = 0x4C564453; // LVDS
    private static final int VERSION = 1;

    public static final int TYPE_HELLO = 1;
    public static final int TYPE_CREATE_LOBBY = 2;
    public static final int TYPE_LIST_LOBBIES = 3;
    public static final int TYPE_JOIN_LOBBY = 4;
    public static final int TYPE_LEAVE_LOBBY = 5;
    public static final int TYPE_UPDATE_LOBBY = 6;
    public static final int TYPE_RELAY_TO_HOST = 10;
    public static final int TYPE_RELAY_TO_ALL = 11;
    public static final int TYPE_RELAY_TO_PLAYER = 12;
    public static final int TYPE_HOTJOIN_BEGIN = 20;
    public static final int TYPE_HOTJOIN_FILE_CHUNK = 21;
    public static final int TYPE_HOTJOIN_COMPLETE = 22;
    public static final int TYPE_START_GAME = 23;
    public static final int TYPE_KICK_PLAYER = 24;

    public static final int TYPE_SERVER_WELCOME = 100;
    public static final int TYPE_LOBBY_CREATED = 101;
    public static final int TYPE_LOBBY_LIST = 102;
    public static final int TYPE_JOINED_LOBBY = 103;
    public static final int TYPE_PLAYER_JOINED = 104;
    public static final int TYPE_PLAYER_LEFT = 105;
    public static final int TYPE_HOST_CHANGED = 106;
    public static final int TYPE_RELAY = 110;
    public static final int TYPE_HOTJOIN_REJECTED = 121;
    public static final int TYPE_HOTJOIN_FORWARD_BEGIN = 122;
    public static final int TYPE_HOTJOIN_FORWARD_CHUNK = 123;
    public static final int TYPE_HOTJOIN_FORWARD_COMPLETE = 124;
    public static final int TYPE_START_GAME_SIGNAL = 125;
    public static final int TYPE_KICKED = 126;
    public static final int TYPE_ERROR = 199;

    private static final String BAN_MESSAGE = "Banlandınız, içeri giremezsiniz!";
    private static final String BANLIST_PATH = System.getProperty("league.vds.banlist", "banlist.json");
    private static final String LOGIN_LOG_PATH = System.getProperty("league.vds.loginlog", "login_log.jsonl");
    private static final long BANLIST_RELOAD_MS = 10000L;
    private static final Object LOGIN_LOG_LOCK = new Object();
    private static final Pattern JSON_HWID_PATTERN = Pattern.compile("\"hwid\"\\s*:\\s*\"([^\"]+)\"");
    private static final Pattern JSON_HASH_PATTERN = Pattern.compile("\"([0-9a-fA-F]{32,128})\"");

    private static final int MAX_FRAME_BYTES = 262144 + 4096;
    private static final int MAX_RELAY_PAYLOAD_BYTES = 256072;
    private static final int HOTJOIN_CHUNK_BYTES = 180000;
    private static final int MAX_SNAPSHOT_FILES = 512;
    private static final int MAX_CHUNKS_PER_FILE = 1024;
    private static final int MAX_FILE_BYTES = 67108864;
    private static final long MAX_SNAPSHOT_BYTES = 268435456L;
    private static final int MAX_CLIENTS = 256;
    private static final int MAX_LOBBIES = 128;
    private static final int MAX_PLAYERS_PER_LOBBY = 32;

    private static final Set<String> FIXED_SAVE_FILES = new HashSet<String>(Arrays.asList(
            "Details.json", "Provinces_Data.json", "Provinces_Data2.json", "Provinces_Data3.json",
            "Provinces_Data4.json", "Provinces_Data5.json", "Provinces_Data6.json", "Provinces_Data7.json",
            "Provinces_Data8.json", "Provinces_Data9.json", "Provinces_Data10.json", "Provinces_Population.json",
            "Vassals.json", "Relations.json", "Relations2.json", "Alliances.json", "Rivals.json",
            "RelationsImprove.json", "RelationsDamage.json", "Defensive.json", "Trcues.json",
            "NonAggression.json", "MilitaryAccess.json", "Guarantee.json", "Wars.json",
            "Provinces_BuildingsConstruction.json", "Provinces_InvestEconomy.json", "Provinces_InvestTax.json",
            "Provinces_InvestManpower.json", "Provinces_InvestGrowth.json", "Provinces_InvestInfrastructure.json",
            "Provinces_CoreCreation.json", "Provinces_Conversion.json", "Provinces_WonderConstruction.json",
            "NukesProduction.json", "UnlockedTechnologies.json", "ResearchProgress.json", "Laws.json",
            "RecruitArmy.json", "RecruitArmyCreate.json", "Advantages.json", "Plagues.json",
            "Provinces_Plagues.json", "Rulers.json", "RulersBonuses.json", "AdvisorAdministration.json",
            "AdvisorAdministrationBonuses.json", "AdvisorEconomy.json", "AdvisorEconomyBonuses.json",
            "AdvisorInnovation.json", "AdvisorInnovationBonuses.json", "AdvisorMilitary.json",
            "AdvisorMilitaryBonuses.json", "GeneralsNotAssigned.json", "EventsData.json", "EventsData2.json",
            "EventsData3.json", "Civs.json", "Civs2.json", "Civs3.json", "Civs4.json", "BonusesTemp.json",
            "EventsVariables.json", "EventsVariables2.json", "GoldenAge.json", "Loans.json", "Legacies.json",
            "MoveUnits.json", "RebelsMoveUnits.json", "Rebels.json", "Battles.json", "PlayerData.json",
            "PlayerStats.json", "PlayerStats2.json", "PlayerStats3.json", "AllianceSpecial.json", "AI_Merge.json",
            "AI_CreateNewArmy.json", "AI_Diplomacy.json", "AI_Budget.json"
    ));

    private final SecureRandom random = new SecureRandom();
    private final Map<String, Client> clients = new ConcurrentHashMap<String, Client>();
    private final Map<String, Lobby> lobbies = new ConcurrentHashMap<String, Lobby>();
    private final Map<String, SnapshotUpload> uploads = new ConcurrentHashMap<String, SnapshotUpload>();
    private final String bindHost;
    private final int port;
    private final int authPort;
    private volatile BanListCache banListCache = new BanListCache(0L, -1L, new HashSet<String>());

    public LeagueVdsServer(String bindHost, int port, int authPort) {
        this.bindHost = bindHost;
        this.port = port;
        this.authPort = authPort;
    }

    public static void main(String[] args) throws Exception {
        String host = "0.0.0.0";
        int port = 27890;
        int authPort = 27891;
        for (int i = 0; i < args.length; i++) {
            if ("--host".equals(args[i]) && i + 1 < args.length) {
                host = args[++i];
            } else if ("--port".equals(args[i]) && i + 1 < args.length) {
                port = Integer.parseInt(args[++i]);
                authPort = port + 1;
            } else if ("--auth-port".equals(args[i]) && i + 1 < args.length) {
                authPort = Integer.parseInt(args[++i]);
            }
        }
        new LeagueVdsServer(host, port, authPort).run();
    }

    private void run() throws IOException {
        startAuthServer();
        ServerSocket serverSocket = new ServerSocket();
        serverSocket.bind(new InetSocketAddress(bindHost, port));
        log("League VDS listening on " + bindHost + ":" + port);
        while (true) {
            Socket socket = serverSocket.accept();
            socket.setTcpNoDelay(true);
            if (clients.size() >= MAX_CLIENTS) {
                socket.close();
                continue;
            }
            Client client = new Client(newId("c"), socket);
            clients.put(client.id, client);
            Thread thread = new Thread(new Runnable() {
                public void run() {
                    clientLoop(client);
                }
            }, "LeagueVDS-" + client.id);
            thread.setDaemon(true);
            thread.start();
        }
    }

    private void startAuthServer() throws IOException {
        HttpServer authServer = HttpServer.create(new InetSocketAddress(bindHost, authPort), 0);
        authServer.createContext("/auth/hwid", new HttpHandler() {
            public void handle(HttpExchange exchange) throws IOException {
                handleHwidAuth(exchange);
            }
        });
        authServer.setExecutor(null);
        authServer.start();
        log("League VDS auth API listening on " + bindHost + ":" + authPort + " banlist=" + BANLIST_PATH);
    }

    private void handleHwidAuth(HttpExchange exchange) throws IOException {
        String response;
        int status = 200;
        try {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                status = 405;
                response = "{\"allowed\":false,\"message\":\"Only POST is allowed\"}";
            } else {
                String body = new String(readHttpBody(exchange), StandardCharsets.UTF_8);
                String name = sanitizeDisplayName(jsonField(body, "name"));
                String hwidHash = sanitizeHwid(jsonField(body, "hwid"));
                if (hwidHash.length() == 0) {
                    status = 400;
                    response = "{\"allowed\":false,\"message\":\"HWID doğrulaması başarısız.\"}";
                } else if (isHwidBanned(hwidHash)) {
                    response = "{\"allowed\":false,\"message\":\"" + jsonEscape(BAN_MESSAGE) + "\"}";
                    log("blocked banned hwid name=" + name + " hwid=" + shortHash(hwidHash) + " remote=" + exchange.getRemoteAddress());
                } else {
                    appendLoginLog("auth", String.valueOf(exchange.getRemoteAddress()), name, hwidHash);
                    response = "{\"allowed\":true,\"message\":\"OK\"}";
                }
            }
        } catch (Exception exception) {
            status = 500;
            response = "{\"allowed\":false,\"message\":\"Auth server error\"}";
            log("auth error: " + exception.getMessage());
        }
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private void clientLoop(Client client) {
        log("client connected " + client.id + " from " + client.remote());
        try {
            client.sendFrame(TYPE_SERVER_WELCOME, new FrameWriter() {
                public void write(DataOutputStream out) throws IOException {
                    writeString(out, client.id);
                    out.writeInt(MAX_RELAY_PAYLOAD_BYTES);
                    out.writeInt(HOTJOIN_CHUNK_BYTES);
                }
            });
            while (!client.closed) {
                int length;
                try {
                    length = client.in.readInt();
                } catch (EOFException eofException) {
                    break;
                }
                if (length <= 0 || length > MAX_FRAME_BYTES) {
                    throw new IOException("bad frame length " + length);
                }
                byte[] payload = new byte[length];
                client.in.readFully(payload);
                handleFrame(client, payload);
            }
        } catch (Exception exception) {
            log("client " + client.id + " closed: " + exception.getMessage());
        } finally {
            closeClient(client);
        }
    }

    private void handleFrame(Client client, byte[] payload) throws IOException {
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(payload));
        int magic = in.readInt();
        int version = in.readInt();
        int type = in.readInt();
        if (magic != MAGIC || version != VERSION) {
            throw new IOException("bad protocol");
        }
        switch (type) {
            case TYPE_HELLO:
                readHello(client, in);
                return;
            case TYPE_CREATE_LOBBY:
                readCreateLobby(client, in);
                return;
            case TYPE_LIST_LOBBIES:
                sendLobbyList(client);
                return;
            case TYPE_JOIN_LOBBY:
                readJoinLobby(client, in);
                return;
            case TYPE_LEAVE_LOBBY:
                leaveLobby(client);
                return;
            case TYPE_UPDATE_LOBBY:
                readUpdateLobby(client, in);
                return;
            case TYPE_RELAY_TO_HOST:
                relayToHost(client, readBytes(in, MAX_RELAY_PAYLOAD_BYTES));
                return;
            case TYPE_RELAY_TO_ALL:
                relayToAll(client, readBytes(in, MAX_RELAY_PAYLOAD_BYTES));
                return;
            case TYPE_RELAY_TO_PLAYER:
                relayToPlayer(client, readString(in, 64), readBytes(in, MAX_RELAY_PAYLOAD_BYTES));
                return;
            case TYPE_HOTJOIN_BEGIN:
                readHotjoinBegin(client, in);
                return;
            case TYPE_HOTJOIN_FILE_CHUNK:
                readHotjoinFileChunk(client, in);
                return;
            case TYPE_HOTJOIN_COMPLETE:
                readHotjoinComplete(client, in);
                return;
            case TYPE_START_GAME:
                readStartGame(client);
                return;
            case TYPE_KICK_PLAYER:
                readKickPlayer(client, in);
                return;
            default:
                sendError(client, "Unknown frame type");
        }
    }

    private void readHello(Client client, DataInputStream in) throws IOException {
        String name = sanitizeDisplayName(readString(in, 64));
        String hwidHash = in.available() > 0 ? sanitizeHwid(readString(in, 128)) : "";
        if (hwidHash.length() == 0) {
            sendError(client, "HWID doğrulaması başarısız.");
            throw new IOException("missing hwid");
        }
        if (isHwidBanned(hwidHash)) {
            sendError(client, BAN_MESSAGE);
            throw new IOException("banned hwid " + shortHash(hwidHash));
        }
        client.name = name;
        client.hwidHash = hwidHash;
        client.sendFrame(TYPE_SERVER_WELCOME, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, client.id);
                out.writeInt(MAX_RELAY_PAYLOAD_BYTES);
                out.writeInt(HOTJOIN_CHUNK_BYTES);
            }
        });
    }

    private void readCreateLobby(Client client, DataInputStream in) throws IOException {
        String lobbyName = sanitizeDisplayName(readString(in, 64));
        String password = readString(in, 64);
        String saveKey = readString(in, 128);
        String mapId = readString(in, 96);
        String scenarioId = readString(in, 96);
        boolean gameStarted = in.readBoolean();
        boolean coopEnabled = in.readBoolean();
        boolean fogOfWar = in.readBoolean();
        int difficulty = in.readInt();
        int maxPlayers = in.readInt();
        if (lobbies.size() >= MAX_LOBBIES) {
            sendError(client, "Lobby limit reached");
            return;
        }
        if (saveKey.length() > 0 && !isSafeSaveKey(saveKey)) {
            sendError(client, "Bad save key");
            return;
        }
        if (maxPlayers < 2 || maxPlayers > MAX_PLAYERS_PER_LOBBY) {
            maxPlayers = MAX_PLAYERS_PER_LOBBY;
        }
        leaveLobby(client);
        Lobby lobby = new Lobby(newId("l"), lobbyName, password, saveKey, mapId, scenarioId, gameStarted, coopEnabled, fogOfWar, difficulty, maxPlayers, client);
        lobbies.put(lobby.id, lobby);
        synchronized (lobby) {
            lobby.members.put(client.id, client);
            client.lobbyId = lobby.id;
        }
        client.sendFrame(TYPE_LOBBY_CREATED, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeLobbyBasics(out, lobby);
            }
        });
        log("lobby created " + lobby.id + " host=" + client.id + " save=" + saveKey);
    }

    private void readUpdateLobby(Client client, DataInputStream in) throws IOException {
        Lobby lobby = requireHostLobby(client);
        String saveKey = readString(in, 128);
        String password = readString(in, 64);
        boolean gameStarted = in.readBoolean();
        boolean coopEnabled = in.readBoolean();
        boolean fogOfWar = in.readBoolean();
        int difficulty = in.readInt();
        if (!isSafeSaveKey(saveKey) && saveKey.length() > 0) {
            sendError(client, "Bad save key");
            return;
        }
        synchronized (lobby) {
            lobby.saveKey = saveKey;
            lobby.password = password == null ? "" : password;
            lobby.gameStarted = gameStarted;
            lobby.coopEnabled = coopEnabled;
            lobby.fogOfWar = fogOfWar;
            lobby.difficulty = difficulty;
        }
        broadcastHostChanged(lobby);
    }

    private void sendLobbyList(Client client) throws IOException {
        final List<Lobby> snapshot = new ArrayList<Lobby>(lobbies.values());
        client.sendFrame(TYPE_LOBBY_LIST, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                out.writeInt(snapshot.size());
                for (Lobby lobby : snapshot) {
                    writeLobbyBasics(out, lobby);
                }
            }
        });
    }

    private void readJoinLobby(Client client, DataInputStream in) throws IOException {
        String lobbyId = readString(in, 64);
        String password = readString(in, 64);
        Lobby lobby = lobbies.get(lobbyId);
        if (lobby == null) {
            sendError(client, "Lobby not found");
            return;
        }
        synchronized (lobby) {
            if (lobby.members.size() >= lobby.maxPlayers) {
                sendError(client, "Lobby full");
                return;
            }
            if (lobby.hasPassword() && !lobby.password.equals(password)) {
                sendError(client, "Wrong password");
                return;
            }
            leaveLobby(client);
            lobby.members.put(client.id, client);
            client.lobbyId = lobby.id;
        }
        client.sendFrame(TYPE_JOINED_LOBBY, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeLobbyBasics(out, lobby);
                writeString(out, lobby.host.id);
                out.writeInt(lobby.members.size());
                for (Client member : new ArrayList<Client>(lobby.members.values())) {
                    writePlayer(out, member);
                }
            }
        });
        broadcastLobby(lobby, client.id, TYPE_PLAYER_JOINED, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writePlayer(out, client);
            }
        });
        log("client " + client.id + " joined lobby " + lobby.id);
    }

    private void leaveLobby(Client client) {
        String lobbyId = client.lobbyId;
        if (lobbyId == null) {
            return;
        }
        Lobby lobby = lobbies.get(lobbyId);
        client.lobbyId = null;
        if (lobby == null) {
            return;
        }
        synchronized (lobby) {
            lobby.members.remove(client.id);
            removeUploadsForClient(lobby, client.id);
            if (lobby.host == client) {
                if (lobby.members.isEmpty()) {
                    lobbies.remove(lobby.id);
                    log("lobby removed " + lobby.id);
                } else {
                    lobby.host = new ArrayList<Client>(lobby.members.values()).get(0);
                    broadcastLobby(lobby, null, TYPE_PLAYER_LEFT, new FrameWriter() {
                        public void write(DataOutputStream out) throws IOException {
                            writeString(out, client.id);
                        }
                    });
                    broadcastHostChanged(lobby);
                    log("lobby host migrated " + lobby.id + " host=" + lobby.host.id);
                }
            } else {
                broadcastLobby(lobby, null, TYPE_PLAYER_LEFT, new FrameWriter() {
                    public void write(DataOutputStream out) throws IOException {
                        writeString(out, client.id);
                    }
                });
            }
        }
    }

    private void relayToHost(Client client, final byte[] payload) throws IOException {
        Lobby lobby = requireLobby(client);
        if (lobby.host == client) {
            return;
        }
        lobby.host.sendFrame(TYPE_RELAY, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, client.id);
                out.writeInt(TYPE_RELAY_TO_HOST);
                writeBytes(out, payload);
            }
        });
    }

    private void relayToAll(Client client, final byte[] payload) throws IOException {
        Lobby lobby = requireLobby(client);
        if (lobby.host != client) {
            sendError(client, "Only host can relay to all");
            return;
        }
        broadcastLobby(lobby, client.id, TYPE_RELAY, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, client.id);
                out.writeInt(TYPE_RELAY_TO_ALL);
                writeBytes(out, payload);
            }
        });
    }

    private void relayToPlayer(Client client, String targetClientId, final byte[] payload) throws IOException {
        Lobby lobby = requireLobby(client);
        if (lobby.host != client) {
            sendError(client, "Only host can relay to player");
            return;
        }
        Client target = lobby.members.get(targetClientId);
        if (target == null || target == client) {
            sendError(client, "Player not found");
            return;
        }
        target.sendFrame(TYPE_RELAY, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, client.id);
                out.writeInt(TYPE_RELAY_TO_PLAYER);
                writeBytes(out, payload);
            }
        });
    }

    private void readHotjoinBegin(Client client, DataInputStream in) throws IOException {
        Lobby lobby = requireHostLobby(client);
        String targetClientId = readString(in, 64);
        String saveKey = readString(in, 128);
        int fileCount = in.readInt();
        Client target = lobby.members.get(targetClientId);
        if (target == null || target == client) {
            sendError(client, "Hotjoin target not found");
            return;
        }
        if (!isSafeSaveKey(saveKey) || !saveKey.equals(lobby.saveKey) || fileCount <= 0 || fileCount > MAX_SNAPSHOT_FILES) {
            sendError(client, "Bad hotjoin begin");
            return;
        }
        String key = uploadKey(lobby.id, targetClientId, saveKey);
        uploads.put(key, new SnapshotUpload(lobby.id, client.id, targetClientId, saveKey, fileCount));
        log("hotjoin begin lobby=" + lobby.id + " host=" + client.id + " target=" + targetClientId + " files=" + fileCount);
    }

    private void readHotjoinFileChunk(Client client, DataInputStream in) throws IOException {
        Lobby lobby = requireHostLobby(client);
        String targetClientId = readString(in, 64);
        String saveKey = readString(in, 128);
        String fileName = readString(in, 96);
        int chunkIndex = in.readInt();
        int totalChunks = in.readInt();
        byte[] chunk = readBytes(in, HOTJOIN_CHUNK_BYTES);
        String key = uploadKey(lobby.id, targetClientId, saveKey);
        SnapshotUpload upload = uploads.get(key);
        if (upload == null || !upload.hostClientId.equals(client.id)) {
            sendError(client, "Hotjoin upload not started");
            return;
        }
        if (!isAllowedSaveFileName(fileName) || upload.finishedFiles.containsKey(fileName)) {
            rejectUpload(upload, "Bad or duplicate file name");
            return;
        }
        if (chunkIndex < 0 || totalChunks <= 0 || totalChunks > MAX_CHUNKS_PER_FILE || chunkIndex >= totalChunks) {
            rejectUpload(upload, "Bad chunk index");
            return;
        }
        IncomingFile file = upload.activeFiles.get(fileName);
        if (file == null) {
            file = new IncomingFile(totalChunks);
            upload.activeFiles.put(fileName, file);
        }
        if (file.expectedChunks != totalChunks || file.receivedChunks != chunkIndex) {
            rejectUpload(upload, "Chunk order mismatch");
            return;
        }
        if ((long) file.receivedBytes + chunk.length > MAX_FILE_BYTES || upload.receivedBytes + chunk.length > MAX_SNAPSHOT_BYTES) {
            rejectUpload(upload, "Hotjoin size limit exceeded");
            return;
        }
        file.output.write(chunk);
        file.receivedChunks++;
        file.receivedBytes += chunk.length;
        upload.receivedBytes += chunk.length;
        if (file.receivedChunks >= file.expectedChunks) {
            byte[] bytes = file.output.toByteArray();
            if (!looksLikeJson(bytes)) {
                rejectUpload(upload, "File is not clean JSON save data");
                return;
            }
            upload.activeFiles.remove(fileName);
            upload.finishedFiles.put(fileName, bytes);
            if (upload.finishedFiles.size() > upload.expectedFiles) {
                rejectUpload(upload, "Too many files");
            }
        }
    }

    private void readHotjoinComplete(Client client, DataInputStream in) throws IOException {
        Lobby lobby = requireHostLobby(client);
        String targetClientId = readString(in, 64);
        String saveKey = readString(in, 128);
        String key = uploadKey(lobby.id, targetClientId, saveKey);
        SnapshotUpload upload = uploads.get(key);
        if (upload == null || !upload.hostClientId.equals(client.id)) {
            sendError(client, "Hotjoin upload not started");
            return;
        }
        if (upload.finishedFiles.size() != upload.expectedFiles || !upload.activeFiles.isEmpty()
                || !upload.finishedFiles.containsKey("Details.json")) {
            rejectUpload(upload, "Hotjoin snapshot incomplete");
            return;
        }
        Client target = clients.get(upload.targetClientId);
        if (target == null || !lobby.id.equals(target.lobbyId)) {
            rejectUpload(upload, "Hotjoin target left");
            return;
        }
        forwardHotjoin(upload, target);
        uploads.remove(key);
        upload.clear();
        log("hotjoin forwarded lobby=" + lobby.id + " target=" + targetClientId);
    }

    private void readStartGame(Client client) throws IOException {
        Lobby lobby = requireHostLobby(client);
        synchronized (lobby) {
            lobby.gameStarted = true;
        }
        broadcastLobby(lobby, client.id, TYPE_START_GAME_SIGNAL, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, client.id);
            }
        });
        log("start game lobby=" + lobby.id + " host=" + client.id);
    }

    private void readKickPlayer(Client client, DataInputStream in) throws IOException {
        Lobby lobby = requireHostLobby(client);
        String targetClientId = readString(in, 64);
        final Client target;
        synchronized (lobby) {
            target = lobby.members.get(targetClientId);
            if (target == null || target == client) {
                sendError(client, "Player not found");
                return;
            }
            lobby.members.remove(target.id);
            target.lobbyId = null;
            removeUploadsForClient(lobby, target.id);
        }
        target.sendFrame(TYPE_KICKED, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, "Kicked from lobby");
            }
        });
        broadcastLobby(lobby, null, TYPE_PLAYER_LEFT, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, target.id);
            }
        });
        broadcastHostChanged(lobby);
        log("client " + target.id + " kicked from lobby " + lobby.id + " by " + client.id);
    }

    private void forwardHotjoin(final SnapshotUpload upload, Client target) throws IOException {
        target.sendFrame(TYPE_HOTJOIN_FORWARD_BEGIN, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, upload.saveKey);
                out.writeInt(upload.finishedFiles.size());
            }
        });
        for (Map.Entry<String, byte[]> entry : upload.finishedFiles.entrySet()) {
            final String fileName = entry.getKey();
            byte[] bytes = entry.getValue();
            int totalChunks = Math.max(1, (bytes.length + HOTJOIN_CHUNK_BYTES - 1) / HOTJOIN_CHUNK_BYTES);
            for (int i = 0; i < totalChunks; i++) {
                final int chunkIndex = i;
                final int chunkCount = totalChunks;
                int offset = i * HOTJOIN_CHUNK_BYTES;
                int length = Math.min(HOTJOIN_CHUNK_BYTES, bytes.length - offset);
                final byte[] chunk = new byte[length];
                System.arraycopy(bytes, offset, chunk, 0, length);
                target.sendFrame(TYPE_HOTJOIN_FORWARD_CHUNK, new FrameWriter() {
                    public void write(DataOutputStream out) throws IOException {
                        writeString(out, upload.saveKey);
                        writeString(out, fileName);
                        out.writeInt(chunkIndex);
                        out.writeInt(chunkCount);
                        writeBytes(out, chunk);
                    }
                });
            }
        }
        target.sendFrame(TYPE_HOTJOIN_FORWARD_COMPLETE, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, upload.saveKey);
            }
        });
    }

    private Lobby requireLobby(Client client) throws IOException {
        if (client.lobbyId == null) {
            throw new IOException("not in lobby");
        }
        Lobby lobby = lobbies.get(client.lobbyId);
        if (lobby == null) {
            throw new IOException("lobby missing");
        }
        return lobby;
    }

    private Lobby requireHostLobby(Client client) throws IOException {
        Lobby lobby = requireLobby(client);
        if (lobby.host != client) {
            throw new IOException("only lobby host can do this");
        }
        return lobby;
    }

    private void rejectUpload(SnapshotUpload upload, String reason) {
        uploads.remove(uploadKey(upload.lobbyId, upload.targetClientId, upload.saveKey));
        Client host = clients.get(upload.hostClientId);
        Client target = clients.get(upload.targetClientId);
        sendHotjoinRejected(host, reason);
        sendHotjoinRejected(target, reason);
        upload.clear();
        log("hotjoin rejected lobby=" + upload.lobbyId + " reason=" + reason);
    }

    private void sendHotjoinRejected(Client client, final String reason) {
        if (client == null) {
            return;
        }
        try {
            client.sendFrame(TYPE_HOTJOIN_REJECTED, new FrameWriter() {
                public void write(DataOutputStream out) throws IOException {
                    writeString(out, reason);
                }
            });
        } catch (IOException ignored) {
        }
    }

    private void removeUploadsForClient(Lobby lobby, String clientId) {
        for (SnapshotUpload upload : new ArrayList<SnapshotUpload>(uploads.values())) {
            if (lobby.id.equals(upload.lobbyId)
                    && (clientId.equals(upload.hostClientId) || clientId.equals(upload.targetClientId))) {
                uploads.remove(uploadKey(upload.lobbyId, upload.targetClientId, upload.saveKey));
                upload.clear();
            }
        }
    }

    private void closeClient(Client client) {
        if (client.closed) {
            return;
        }
        client.closed = true;
        clients.remove(client.id);
        leaveLobby(client);
        try {
            client.socket.close();
        } catch (IOException ignored) {
        }
    }

    private void broadcastLobby(Lobby lobby, String exceptClientId, int type, FrameWriter writer) {
        for (Client member : new ArrayList<Client>(lobby.members.values())) {
            if (exceptClientId != null && exceptClientId.equals(member.id)) {
                continue;
            }
            try {
                member.sendFrame(type, writer);
            } catch (IOException exception) {
                closeClient(member);
            }
        }
    }

    private void broadcastHostChanged(final Lobby lobby) {
        broadcastLobby(lobby, null, TYPE_HOST_CHANGED, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeLobbyBasics(out, lobby);
                writeString(out, lobby.host.id);
                out.writeInt(lobby.members.size());
                for (Client member : new ArrayList<Client>(lobby.members.values())) {
                    writePlayer(out, member);
                }
            }
        });
    }

    private void sendError(Client client, final String message) throws IOException {
        client.sendFrame(TYPE_ERROR, new FrameWriter() {
            public void write(DataOutputStream out) throws IOException {
                writeString(out, message);
            }
        });
    }

    private void sendErrorQuiet(Client client, String message) {
        try {
            sendError(client, message);
        } catch (IOException ignored) {
        }
    }

    private boolean isHwidBanned(String hwidHash) {
        return getBannedHwids().contains(sanitizeHwid(hwidHash));
    }

    private Set<String> getBannedHwids() {
        long now = System.currentTimeMillis();
        BanListCache cache = banListCache;
        if (now - cache.loadedAt < BANLIST_RELOAD_MS) {
            return cache.hwids;
        }
        synchronized (this) {
            cache = banListCache;
            if (now - cache.loadedAt < BANLIST_RELOAD_MS) {
                return cache.hwids;
            }
            try {
                Path path = Paths.get(BANLIST_PATH);
                long modified = Files.exists(path) ? Files.getLastModifiedTime(path).toMillis() : -1L;
                if (modified == cache.modifiedAt) {
                    banListCache = new BanListCache(now, modified, cache.hwids);
                    return cache.hwids;
                }
                Set<String> hwids = new HashSet<String>();
                if (Files.exists(path)) {
                    String json = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
                    Matcher matcher = JSON_HWID_PATTERN.matcher(json);
                    while (matcher.find()) {
                        String hwid = sanitizeHwid(matcher.group(1));
                        if (hwid.length() > 0) {
                            hwids.add(hwid);
                        }
                    }
                    matcher = JSON_HASH_PATTERN.matcher(json);
                    while (matcher.find()) {
                        String hwid = sanitizeHwid(matcher.group(1));
                        if (hwid.length() > 0) {
                            hwids.add(hwid);
                        }
                    }
                }
                banListCache = new BanListCache(now, modified, hwids);
                log("banlist loaded entries=" + hwids.size());
                return hwids;
            } catch (Exception exception) {
                log("banlist load failed: " + exception.getMessage());
                banListCache = new BanListCache(now, cache.modifiedAt, cache.hwids);
                return cache.hwids;
            }
        }
    }

    private static void appendLoginLog(String source, String remote, String name, String hwidHash) {
        synchronized (LOGIN_LOG_LOCK) {
            try {
                String line = "{\"time\":\"" + jsonEscape(timestamp()) + "\",\"source\":\"" + jsonEscape(source)
                        + "\",\"remote\":\"" + jsonEscape(remote) + "\",\"name\":\"" + jsonEscape(name)
                        + "\",\"hwid\":\"" + jsonEscape(sanitizeHwid(hwidHash)) + "\"}\n";
                Files.write(Paths.get(LOGIN_LOG_PATH), line.getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (Exception exception) {
                log("login log write failed: " + exception.getMessage());
            }
        }
    }

    private static byte[] readHttpBody(HttpExchange exchange) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] chunk = new byte[4096];
        int read;
        while ((read = exchange.getRequestBody().read(chunk)) >= 0) {
            if (buffer.size() + read > 8192) {
                throw new IOException("auth body too large");
            }
            buffer.write(chunk, 0, read);
        }
        return buffer.toByteArray();
    }

    private static String jsonField(String json, String key) {
        if (json == null || key == null) {
            return "";
        }
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key) + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : "";
    }

    private static String jsonEscape(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '"' || c == '\\') {
                builder.append('\\').append(c);
            } else if (c >= 32) {
                builder.append(c);
            }
        }
        return builder.toString();
    }

    private static String sanitizeHwid(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < value.length() && builder.length() < 128; i++) {
            char c = Character.toLowerCase(value.charAt(i));
            if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'f')) {
                builder.append(c);
            }
        }
        return builder.length() >= 32 ? builder.toString() : "";
    }

    private static String shortHash(String value) {
        value = sanitizeHwid(value);
        return value.length() <= 12 ? value : value.substring(0, 12);
    }

    private void writeLobbyBasics(DataOutputStream out, Lobby lobby) throws IOException {
        writeString(out, lobby.id);
        writeString(out, lobby.name);
        writeString(out, lobby.mapId);
        writeString(out, lobby.scenarioId);
        writeString(out, lobby.saveKey);
        out.writeBoolean(lobby.hasPassword());
        out.writeBoolean(lobby.gameStarted);
        out.writeBoolean(lobby.coopEnabled);
        out.writeBoolean(lobby.fogOfWar);
        out.writeInt(lobby.difficulty);
        out.writeInt(lobby.maxPlayers);
        out.writeInt(lobby.members.size());
        writePlayer(out, lobby.host);
    }

    private void writePlayer(DataOutputStream out, Client client) throws IOException {
        writeString(out, client.id);
        writeString(out, client.name);
    }

    private static void writeString(DataOutputStream out, String value) throws IOException {
        out.writeUTF(value == null ? "" : value);
    }

    private static String readString(DataInputStream in, int maxChars) throws IOException {
        String value = in.readUTF();
        if (value == null) {
            return "";
        }
        if (value.length() > maxChars) {
            throw new IOException("string too long");
        }
        return value;
    }

    private static void writeBytes(DataOutputStream out, byte[] payload) throws IOException {
        out.writeInt(payload.length);
        out.write(payload);
    }

    private static byte[] readBytes(DataInputStream in, int maxBytes) throws IOException {
        int length = in.readInt();
        if (length < 0 || length > maxBytes) {
            throw new IOException("payload too large");
        }
        byte[] data = new byte[length];
        in.readFully(data);
        return data;
    }

    private static boolean isSafeSaveKey(String value) {
        if (value == null || value.length() == 0 || value.length() > 128) {
            return false;
        }
        if (".".equals(value) || "..".equals(value) || value.indexOf("..") >= 0) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (Character.isISOControl(c) || c == '/' || c == '\\' || c == ':' || c == '*'
                    || c == '?' || c == '"' || c == '<' || c == '>' || c == '|') {
                return false;
            }
        }
        return true;
    }

    private static boolean isSafePlainFileName(String value) {
        if (value == null || value.length() == 0 || value.length() > 96) {
            return false;
        }
        if (".".equals(value) || "..".equals(value) || value.indexOf("..") >= 0) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')
                    || c == '_' || c == '.')) {
                return false;
            }
        }
        return value.endsWith(".json");
    }

    private static boolean isIndexedSaveFile(String fileName, String prefix) {
        if (!fileName.startsWith(prefix) || !fileName.endsWith(".json")) {
            return false;
        }
        int start = prefix.length();
        int end = fileName.length() - ".json".length();
        if (start >= end) {
            return false;
        }
        for (int i = start; i < end; i++) {
            char c = fileName.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private static boolean isAllowedSaveFileName(String fileName) {
        if (!isSafePlainFileName(fileName)) {
            return false;
        }
        return FIXED_SAVE_FILES.contains(fileName)
                || isIndexedSaveFile(fileName, "Provinces_Buildings_")
                || isIndexedSaveFile(fileName, "Provinces_Armies_");
    }

    private static boolean looksLikeJson(byte[] bytes) {
        if (bytes == null || bytes.length == 0 || bytes.length > MAX_FILE_BYTES) {
            return false;
        }
        if (bytes.length >= 2 && ((bytes[0] == 'P' && bytes[1] == 'K') || (bytes[0] == 'M' && bytes[1] == 'Z'))) {
            return false;
        }
        int first = -1;
        int last = -1;
        for (int i = 0; i < bytes.length; i++) {
            int c = bytes[i] & 0xFF;
            if (c == 0) {
                return false;
            }
            if (c < 32 && c != 10 && c != 13 && c != 9) {
                return false;
            }
            if (!Character.isWhitespace((char) c)) {
                if (first < 0) {
                    first = c;
                }
                last = c;
            }
        }
        if (!((first == '{' && last == '}') || (first == '[' && last == ']'))) {
            return false;
        }
        CharsetDecoder decoder = StandardCharsets.UTF_8.newDecoder();
        decoder.onMalformedInput(CodingErrorAction.REPORT);
        decoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        try {
            decoder.decode(ByteBuffer.wrap(bytes));
            return true;
        } catch (CharacterCodingException exception) {
            return false;
        }
    }

    private static String sanitizeDisplayName(String value) {
        if (value == null || value.trim().length() == 0) {
            return "Player";
        }
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < value.length() && builder.length() < 64; i++) {
            char c = value.charAt(i);
            if (!Character.isISOControl(c)) {
                builder.append(c);
            }
        }
        return builder.length() == 0 ? "Player" : builder.toString();
    }

    private String newId(String prefix) {
        long value = random.nextLong();
        if (value == Long.MIN_VALUE) {
            value = 0L;
        }
        if (value < 0L) {
            value = -value;
        }
        return prefix + Long.toHexString(value);
    }

    private static String uploadKey(String lobbyId, String targetClientId, String saveKey) {
        return lobbyId + "|" + targetClientId + "|" + saveKey;
    }

    private static void log(String message) {
        System.out.println("[" + timestamp() + "] " + message);
    }

    private static String timestamp() {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        format.setTimeZone(TimeZone.getDefault());
        return format.format(new Date());
    }

    private interface FrameWriter {
        void write(DataOutputStream out) throws IOException;
    }

    private final class Client {
        final String id;
        final Socket socket;
        final DataInputStream in;
        final DataOutputStream out;
        volatile String name = "Player";
        volatile String hwidHash = "";
        volatile String lobbyId;
        volatile boolean closed;

        Client(String id, Socket socket) throws IOException {
            this.id = id;
            this.socket = socket;
            this.in = new DataInputStream(socket.getInputStream());
            this.out = new DataOutputStream(socket.getOutputStream());
        }

        synchronized void sendFrame(int type, FrameWriter writer) throws IOException {
            ByteArrayOutputStream buffer = new ByteArrayOutputStream();
            DataOutputStream frame = new DataOutputStream(buffer);
            frame.writeInt(MAGIC);
            frame.writeInt(VERSION);
            frame.writeInt(type);
            writer.write(frame);
            frame.flush();
            byte[] payload = buffer.toByteArray();
            if (payload.length > MAX_FRAME_BYTES) {
                throw new IOException("outgoing frame too large");
            }
            out.writeInt(payload.length);
            out.write(payload);
            out.flush();
        }

        String remote() {
            return String.valueOf(socket.getRemoteSocketAddress());
        }
    }

    private static final class Lobby {
        final String id;
        final String name;
        String password;
        String saveKey;
        final String mapId;
        final String scenarioId;
        boolean gameStarted;
        boolean coopEnabled;
        boolean fogOfWar;
        int difficulty;
        final int maxPlayers;
        Client host;
        final Map<String, Client> members = new LinkedHashMap<String, Client>();

        Lobby(String id, String name, String password, String saveKey, String mapId, String scenarioId, boolean gameStarted, boolean coopEnabled, boolean fogOfWar, int difficulty, int maxPlayers, Client host) {
            this.id = id;
            this.name = name;
            this.password = password == null ? "" : password;
            this.saveKey = saveKey;
            this.mapId = mapId == null ? "" : mapId;
            this.scenarioId = scenarioId == null ? "" : scenarioId;
            this.gameStarted = gameStarted;
            this.coopEnabled = coopEnabled;
            this.fogOfWar = fogOfWar;
            this.difficulty = difficulty;
            this.maxPlayers = maxPlayers;
            this.host = host;
        }

        boolean hasPassword() {
            return password.length() > 0;
        }
    }

    private static final class IncomingFile {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final int expectedChunks;
        int receivedChunks;
        int receivedBytes;

        IncomingFile(int expectedChunks) {
            this.expectedChunks = expectedChunks;
        }
    }

    private static final class BanListCache {
        final long loadedAt;
        final long modifiedAt;
        final Set<String> hwids;

        BanListCache(long loadedAt, long modifiedAt, Set<String> hwids) {
            this.loadedAt = loadedAt;
            this.modifiedAt = modifiedAt;
            this.hwids = hwids;
        }
    }

    private static final class SnapshotUpload {
        final String lobbyId;
        final String hostClientId;
        final String targetClientId;
        final String saveKey;
        final int expectedFiles;
        long receivedBytes;
        final Map<String, IncomingFile> activeFiles = new HashMap<String, IncomingFile>();
        final Map<String, byte[]> finishedFiles = new LinkedHashMap<String, byte[]>();

        SnapshotUpload(String lobbyId, String hostClientId, String targetClientId, String saveKey, int expectedFiles) {
            this.lobbyId = lobbyId;
            this.hostClientId = hostClientId;
            this.targetClientId = targetClientId;
            this.saveKey = saveKey;
            this.expectedFiles = expectedFiles;
        }

        void clear() {
            activeFiles.clear();
            finishedFiles.clear();
            receivedBytes = 0L;
        }
    }
}
