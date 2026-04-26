/*      */ package org.lwjgl.openal;
/*      */ 
/*      */ import java.nio.FloatBuffer;
/*      */ import java.nio.IntBuffer;
/*      */ import org.lwjgl.system.Checks;
/*      */ import org.lwjgl.system.JNI;
/*      */ import org.lwjgl.system.MemoryStack;
/*      */ import org.lwjgl.system.MemoryUtil;
/*      */ import org.lwjgl.system.NativeType;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ public class EXTEfx
/*      */ {
/*      */   public static final int ALC_EFX_MAJOR_VERSION = 131073;
/*      */   public static final int ALC_EFX_MINOR_VERSION = 131074;
/*      */   public static final int ALC_MAX_AUXILIARY_SENDS = 131075;
/*      */   public static final int AL_METERS_PER_UNIT = 131076;
/*      */   public static final int AL_DIRECT_FILTER = 131077;
/*      */   public static final int AL_AUXILIARY_SEND_FILTER = 131078;
/*      */   public static final int AL_AIR_ABSORPTION_FACTOR = 131079;
/*      */   public static final int AL_ROOM_ROLLOFF_FACTOR = 131080;
/*      */   public static final int AL_CONE_OUTER_GAINHF = 131081;
/*      */   public static final int AL_DIRECT_FILTER_GAINHF_AUTO = 131082;
/*      */   public static final int AL_AUXILIARY_SEND_FILTER_GAIN_AUTO = 131083;
/*      */   public static final int AL_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 131084;
/*      */   public static final int AL_EFFECTSLOT_NULL = 0;
/*      */   public static final int AL_EFFECTSLOT_EFFECT = 1;
/*      */   public static final int AL_EFFECTSLOT_GAIN = 2;
/*      */   public static final int AL_EFFECTSLOT_AUXILIARY_SEND_AUTO = 3;
/*      */   public static final int AL_REVERB_DENSITY = 1;
/*      */   public static final int AL_REVERB_DIFFUSION = 2;
/*      */   public static final int AL_REVERB_GAIN = 3;
/*      */   public static final int AL_REVERB_GAINHF = 4;
/*      */   public static final int AL_REVERB_DECAY_TIME = 5;
/*      */   public static final int AL_REVERB_DECAY_HFRATIO = 6;
/*      */   public static final int AL_REVERB_REFLECTIONS_GAIN = 7;
/*      */   public static final int AL_REVERB_REFLECTIONS_DELAY = 8;
/*      */   public static final int AL_REVERB_LATE_REVERB_GAIN = 9;
/*      */   public static final int AL_REVERB_LATE_REVERB_DELAY = 10;
/*      */   public static final int AL_REVERB_AIR_ABSORPTION_GAINHF = 11;
/*      */   public static final int AL_REVERB_ROOM_ROLLOFF_FACTOR = 12;
/*      */   public static final int AL_REVERB_DECAY_HFLIMIT = 13;
/*      */   public static final int AL_EAXREVERB_DENSITY = 1;
/*      */   public static final int AL_EAXREVERB_DIFFUSION = 2;
/*      */   public static final int AL_EAXREVERB_GAIN = 3;
/*      */   public static final int AL_EAXREVERB_GAINHF = 4;
/*      */   public static final int AL_EAXREVERB_GAINLF = 5;
/*      */   public static final int AL_EAXREVERB_DECAY_TIME = 6;
/*      */   public static final int AL_EAXREVERB_DECAY_HFRATIO = 7;
/*      */   public static final int AL_EAXREVERB_DECAY_LFRATIO = 8;
/*      */   public static final int AL_EAXREVERB_REFLECTIONS_GAIN = 9;
/*      */   public static final int AL_EAXREVERB_REFLECTIONS_DELAY = 10;
/*      */   public static final int AL_EAXREVERB_REFLECTIONS_PAN = 11;
/*      */   public static final int AL_EAXREVERB_LATE_REVERB_GAIN = 12;
/*      */   public static final int AL_EAXREVERB_LATE_REVERB_DELAY = 13;
/*      */   public static final int AL_EAXREVERB_LATE_REVERB_PAN = 14;
/*      */   public static final int AL_EAXREVERB_ECHO_TIME = 15;
/*      */   public static final int AL_EAXREVERB_ECHO_DEPTH = 16;
/*      */   public static final int AL_EAXREVERB_MODULATION_TIME = 17;
/*      */   public static final int AL_EAXREVERB_MODULATION_DEPTH = 18;
/*      */   public static final int AL_EAXREVERB_AIR_ABSORPTION_GAINHF = 19;
/*      */   public static final int AL_EAXREVERB_HFREFERENCE = 20;
/*      */   public static final int AL_EAXREVERB_LFREFERENCE = 21;
/*      */   public static final int AL_EAXREVERB_ROOM_ROLLOFF_FACTOR = 22;
/*      */   public static final int AL_EAXREVERB_DECAY_HFLIMIT = 23;
/*      */   public static final int AL_CHORUS_WAVEFORM = 1;
/*      */   public static final int AL_CHORUS_PHASE = 2;
/*      */   public static final int AL_CHORUS_RATE = 3;
/*      */   public static final int AL_CHORUS_DEPTH = 4;
/*      */   public static final int AL_CHORUS_FEEDBACK = 5;
/*      */   public static final int AL_CHORUS_DELAY = 6;
/*      */   public static final int AL_DISTORTION_EDGE = 1;
/*      */   public static final int AL_DISTORTION_GAIN = 2;
/*      */   public static final int AL_DISTORTION_LOWPASS_CUTOFF = 3;
/*      */   public static final int AL_DISTORTION_EQCENTER = 4;
/*      */   public static final int AL_DISTORTION_EQBANDWIDTH = 5;
/*      */   public static final int AL_ECHO_DELAY = 1;
/*      */   public static final int AL_ECHO_LRDELAY = 2;
/*      */   public static final int AL_ECHO_DAMPING = 3;
/*      */   public static final int AL_ECHO_FEEDBACK = 4;
/*      */   public static final int AL_ECHO_SPREAD = 5;
/*      */   public static final int AL_FLANGER_WAVEFORM = 1;
/*      */   public static final int AL_FLANGER_PHASE = 2;
/*      */   public static final int AL_FLANGER_RATE = 3;
/*      */   public static final int AL_FLANGER_DEPTH = 4;
/*      */   public static final int AL_FLANGER_FEEDBACK = 5;
/*      */   public static final int AL_FLANGER_DELAY = 6;
/*      */   public static final int AL_FREQUENCY_SHIFTER_FREQUENCY = 1;
/*      */   public static final int AL_FREQUENCY_SHIFTER_LEFT_DIRECTION = 2;
/*      */   public static final int AL_FREQUENCY_SHIFTER_RIGHT_DIRECTION = 3;
/*      */   public static final int AL_VOCMORPHER_PHONEMEA = 1;
/*      */   public static final int AL_VOCMORPHER_PHONEMEA_COARSE_TUNING = 2;
/*      */   public static final int AL_VOCMORPHER_PHONEMEB = 3;
/*      */   public static final int AL_VOCMORPHER_PHONEMEB_COARSE_TUNING = 4;
/*      */   public static final int AL_VOCMORPHER_WAVEFORM = 5;
/*      */   public static final int AL_VOCMORPHER_RATE = 6;
/*      */   public static final int AL_PITCH_SHIFTER_COARSE_TUNE = 1;
/*      */   public static final int AL_PITCH_SHIFTER_FINE_TUNE = 2;
/*      */   public static final int AL_RING_MODULATOR_FREQUENCY = 1;
/*      */   public static final int AL_RING_MODULATOR_HIGHPASS_CUTOFF = 2;
/*      */   public static final int AL_RING_MODULATOR_WAVEFORM = 3;
/*      */   public static final int AL_AUTOWAH_ATTACK_TIME = 1;
/*      */   public static final int AL_AUTOWAH_RELEASE_TIME = 2;
/*      */   public static final int AL_AUTOWAH_RESONANCE = 3;
/*      */   public static final int AL_AUTOWAH_PEAK_GAIN = 4;
/*      */   public static final int AL_COMPRESSOR_ONOFF = 1;
/*      */   public static final int AL_EQUALIZER_LOW_GAIN = 1;
/*      */   public static final int AL_EQUALIZER_LOW_CUTOFF = 2;
/*      */   public static final int AL_EQUALIZER_MID1_GAIN = 3;
/*      */   public static final int AL_EQUALIZER_MID1_CENTER = 4;
/*      */   public static final int AL_EQUALIZER_MID1_WIDTH = 5;
/*      */   public static final int AL_EQUALIZER_MID2_GAIN = 6;
/*      */   public static final int AL_EQUALIZER_MID2_CENTER = 7;
/*      */   public static final int AL_EQUALIZER_MID2_WIDTH = 8;
/*      */   public static final int AL_EQUALIZER_HIGH_GAIN = 9;
/*      */   public static final int AL_EQUALIZER_HIGH_CUTOFF = 10;
/*      */   public static final int AL_EFFECT_FIRST_PARAMETER = 0;
/*      */   public static final int AL_EFFECT_LAST_PARAMETER = 32768;
/*      */   public static final int AL_EFFECT_TYPE = 32769;
/*      */   public static final int AL_EFFECT_NULL = 0;
/*      */   public static final int AL_EFFECT_REVERB = 1;
/*      */   public static final int AL_EFFECT_CHORUS = 2;
/*      */   public static final int AL_EFFECT_DISTORTION = 3;
/*      */   public static final int AL_EFFECT_ECHO = 4;
/*      */   public static final int AL_EFFECT_FLANGER = 5;
/*      */   public static final int AL_EFFECT_FREQUENCY_SHIFTER = 6;
/*      */   public static final int AL_EFFECT_VOCAL_MORPHER = 7;
/*      */   public static final int AL_EFFECT_PITCH_SHIFTER = 8;
/*      */   public static final int AL_EFFECT_RING_MODULATOR = 9;
/*      */   public static final int AL_EFFECT_AUTOWAH = 10;
/*      */   public static final int AL_EFFECT_COMPRESSOR = 11;
/*      */   public static final int AL_EFFECT_EQUALIZER = 12;
/*      */   public static final int AL_EFFECT_EAXREVERB = 32768;
/*      */   public static final int AL_LOWPASS_GAIN = 1;
/*      */   public static final int AL_LOWPASS_GAINHF = 2;
/*      */   public static final int AL_HIGHPASS_GAIN = 1;
/*      */   public static final int AL_HIGHPASS_GAINLF = 2;
/*      */   public static final int AL_BANDPASS_GAIN = 1;
/*      */   public static final int AL_BANDPASS_GAINLF = 2;
/*      */   public static final int AL_BANDPASS_GAINHF = 3;
/*      */   public static final int AL_FILTER_FIRST_PARAMETER = 0;
/*      */   public static final int AL_FILTER_LAST_PARAMETER = 32768;
/*      */   public static final int AL_FILTER_TYPE = 32769;
/*      */   public static final int AL_FILTER_NULL = 0;
/*      */   public static final int AL_FILTER_LOWPASS = 1;
/*      */   public static final int AL_FILTER_HIGHPASS = 2;
/*      */   public static final int AL_FILTER_BANDPASS = 3;
/*      */   public static final float AL_MIN_AIR_ABSORPTION_FACTOR = 0.0F;
/*      */   public static final float AL_MAX_AIR_ABSORPTION_FACTOR = 10.0F;
/*      */   public static final float AL_DEFAULT_AIR_ABSORPTION_FACTOR = 0.0F;
/*      */   public static final float AL_MIN_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final float AL_MAX_ROOM_ROLLOFF_FACTOR = 10.0F;
/*      */   public static final float AL_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final float AL_MIN_CONE_OUTER_GAINHF = 0.0F;
/*      */   public static final float AL_MAX_CONE_OUTER_GAINHF = 1.0F;
/*      */   public static final float AL_DEFAULT_CONE_OUTER_GAINHF = 1.0F;
/*      */   public static final int AL_MIN_DIRECT_FILTER_GAINHF_AUTO = 0;
/*      */   public static final int AL_MAX_DIRECT_FILTER_GAINHF_AUTO = 1;
/*      */   public static final int AL_DEFAULT_DIRECT_FILTER_GAINHF_AUTO = 1;
/*      */   public static final int AL_MIN_AUXILIARY_SEND_FILTER_GAIN_AUTO = 0;
/*      */   public static final int AL_MAX_AUXILIARY_SEND_FILTER_GAIN_AUTO = 1;
/*      */   public static final int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAIN_AUTO = 1;
/*      */   public static final int AL_MIN_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 0;
/*      */   public static final int AL_MAX_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 1;
/*      */   public static final int AL_DEFAULT_AUXILIARY_SEND_FILTER_GAINHF_AUTO = 1;
/*      */   public static final float AL_MIN_METERS_PER_UNIT = 1.4E-45F;
/*      */   public static final float AL_MAX_METERS_PER_UNIT = 3.4028235E38F;
/*      */   public static final float AL_DEFAULT_METERS_PER_UNIT = 1.0F;
/*      */   public static final float AL_REVERB_MIN_DENSITY = 0.0F;
/*      */   public static final float AL_REVERB_MAX_DENSITY = 1.0F;
/*      */   public static final float AL_REVERB_DEFAULT_DENSITY = 1.0F;
/*      */   public static final float AL_REVERB_MIN_DIFFUSION = 0.0F;
/*      */   public static final float AL_REVERB_MAX_DIFFUSION = 1.0F;
/*      */   public static final float AL_REVERB_DEFAULT_DIFFUSION = 1.0F;
/*      */   public static final float AL_REVERB_MIN_GAIN = 0.0F;
/*      */   public static final float AL_REVERB_MAX_GAIN = 1.0F;
/*      */   public static final float AL_REVERB_DEFAULT_GAIN = 0.32F;
/*      */   public static final float AL_REVERB_MIN_GAINHF = 0.0F;
/*      */   public static final float AL_REVERB_MAX_GAINHF = 1.0F;
/*      */   public static final float AL_REVERB_DEFAULT_GAINHF = 0.89F;
/*      */   public static final float AL_REVERB_MIN_DECAY_TIME = 0.1F;
/*      */   public static final float AL_REVERB_MAX_DECAY_TIME = 20.0F;
/*      */   public static final float AL_REVERB_DEFAULT_DECAY_TIME = 1.49F;
/*      */   public static final float AL_REVERB_MIN_DECAY_HFRATIO = 0.1F;
/*      */   public static final float AL_REVERB_MAX_DECAY_HFRATIO = 2.0F;
/*      */   public static final float AL_REVERB_DEFAULT_DECAY_HFRATIO = 0.83F;
/*      */   public static final float AL_REVERB_MIN_REFLECTIONS_GAIN = 0.0F;
/*      */   public static final float AL_REVERB_MAX_REFLECTIONS_GAIN = 3.16F;
/*      */   public static final float AL_REVERB_DEFAULT_REFLECTIONS_GAIN = 0.05F;
/*      */   public static final float AL_REVERB_MIN_REFLECTIONS_DELAY = 0.0F;
/*      */   public static final float AL_REVERB_MAX_REFLECTIONS_DELAY = 0.3F;
/*      */   public static final float AL_REVERB_DEFAULT_REFLECTIONS_DELAY = 0.007F;
/*      */   public static final float AL_REVERB_MIN_LATE_REVERB_GAIN = 0.0F;
/*      */   public static final float AL_REVERB_MAX_LATE_REVERB_GAIN = 10.0F;
/*      */   public static final float AL_REVERB_DEFAULT_LATE_REVERB_GAIN = 1.26F;
/*      */   public static final float AL_REVERB_MIN_LATE_REVERB_DELAY = 0.0F;
/*      */   public static final float AL_REVERB_MAX_LATE_REVERB_DELAY = 0.1F;
/*      */   public static final float AL_REVERB_DEFAULT_LATE_REVERB_DELAY = 0.011F;
/*      */   public static final float AL_REVERB_MIN_AIR_ABSORPTION_GAINHF = 0.892F;
/*      */   public static final float AL_REVERB_MAX_AIR_ABSORPTION_GAINHF = 1.0F;
/*      */   public static final float AL_REVERB_DEFAULT_AIR_ABSORPTION_GAINHF = 0.994F;
/*      */   public static final float AL_REVERB_MIN_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final float AL_REVERB_MAX_ROOM_ROLLOFF_FACTOR = 10.0F;
/*      */   public static final float AL_REVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final int AL_REVERB_MIN_DECAY_HFLIMIT = 0;
/*      */   public static final int AL_REVERB_MAX_DECAY_HFLIMIT = 1;
/*      */   public static final int AL_REVERB_DEFAULT_DECAY_HFLIMIT = 1;
/*      */   public static final float AL_EAXREVERB_MIN_DENSITY = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_DENSITY = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_DENSITY = 1.0F;
/*      */   public static final float AL_EAXREVERB_MIN_DIFFUSION = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_DIFFUSION = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_DIFFUSION = 1.0F;
/*      */   public static final float AL_EAXREVERB_MIN_GAIN = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_GAIN = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_GAIN = 0.32F;
/*      */   public static final float AL_EAXREVERB_MIN_GAINHF = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_GAINHF = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_GAINHF = 0.89F;
/*      */   public static final float AL_EAXREVERB_MIN_GAINLF = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_GAINLF = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_GAINLF = 1.0F;
/*      */   public static final float AL_EAXREVERB_MIN_DECAY_TIME = 0.1F;
/*      */   public static final float AL_EAXREVERB_MAX_DECAY_TIME = 20.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_DECAY_TIME = 1.49F;
/*      */   public static final float AL_EAXREVERB_MIN_DECAY_HFRATIO = 0.1F;
/*      */   public static final float AL_EAXREVERB_MAX_DECAY_HFRATIO = 2.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_DECAY_HFRATIO = 0.83F;
/*      */   public static final float AL_EAXREVERB_MIN_DECAY_LFRATIO = 0.1F;
/*      */   public static final float AL_EAXREVERB_MAX_DECAY_LFRATIO = 2.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_DECAY_LFRATIO = 1.0F;
/*      */   public static final float AL_EAXREVERB_MIN_REFLECTIONS_GAIN = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_REFLECTIONS_GAIN = 3.16F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_GAIN = 0.05F;
/*      */   public static final float AL_EAXREVERB_MIN_REFLECTIONS_DELAY = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_REFLECTIONS_DELAY = 0.3F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_DELAY = 0.007F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_REFLECTIONS_PAN_XYZ = 0.0F;
/*      */   public static final float AL_EAXREVERB_MIN_LATE_REVERB_GAIN = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_LATE_REVERB_GAIN = 10.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_GAIN = 1.26F;
/*      */   public static final float AL_EAXREVERB_MIN_LATE_REVERB_DELAY = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_LATE_REVERB_DELAY = 0.1F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_DELAY = 0.011F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_LATE_REVERB_PAN_XYZ = 0.0F;
/*      */   public static final float AL_EAXREVERB_MIN_ECHO_TIME = 0.075F;
/*      */   public static final float AL_EAXREVERB_MAX_ECHO_TIME = 0.25F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_ECHO_TIME = 0.25F;
/*      */   public static final float AL_EAXREVERB_MIN_ECHO_DEPTH = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_ECHO_DEPTH = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_ECHO_DEPTH = 0.0F;
/*      */   public static final float AL_EAXREVERB_MIN_MODULATION_TIME = 0.04F;
/*      */   public static final float AL_EAXREVERB_MAX_MODULATION_TIME = 4.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_MODULATION_TIME = 0.25F;
/*      */   public static final float AL_EAXREVERB_MIN_MODULATION_DEPTH = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_MODULATION_DEPTH = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_MODULATION_DEPTH = 0.0F;
/*      */   public static final float AL_EAXREVERB_MIN_AIR_ABSORPTION_GAINHF = 0.892F;
/*      */   public static final float AL_EAXREVERB_MAX_AIR_ABSORPTION_GAINHF = 1.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_AIR_ABSORPTION_GAINHF = 0.994F;
/*      */   public static final float AL_EAXREVERB_MIN_HFREFERENCE = 1000.0F;
/*      */   public static final float AL_EAXREVERB_MAX_HFREFERENCE = 20000.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_HFREFERENCE = 5000.0F;
/*      */   public static final float AL_EAXREVERB_MIN_LFREFERENCE = 20.0F;
/*      */   public static final float AL_EAXREVERB_MAX_LFREFERENCE = 1000.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_LFREFERENCE = 250.0F;
/*      */   public static final float AL_EAXREVERB_MIN_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final float AL_EAXREVERB_MAX_ROOM_ROLLOFF_FACTOR = 10.0F;
/*      */   public static final float AL_EAXREVERB_DEFAULT_ROOM_ROLLOFF_FACTOR = 0.0F;
/*      */   public static final int AL_EAXREVERB_MIN_DECAY_HFLIMIT = 0;
/*      */   public static final int AL_EAXREVERB_MAX_DECAY_HFLIMIT = 1;
/*      */   public static final int AL_EAXREVERB_DEFAULT_DECAY_HFLIMIT = 1;
/*      */   public static final int AL_CHORUS_WAVEFORM_SINUSOID = 0;
/*      */   public static final int AL_CHORUS_WAVEFORM_TRIANGLE = 1;
/*      */   public static final int AL_CHORUS_MIN_WAVEFORM = 0;
/*      */   public static final int AL_CHORUS_MAX_WAVEFORM = 1;
/*      */   public static final int AL_CHORUS_DEFAULT_WAVEFORM = 1;
/*      */   public static final int AL_CHORUS_MIN_PHASE = -180;
/*      */   public static final int AL_CHORUS_MAX_PHASE = 180;
/*      */   public static final int AL_CHORUS_DEFAULT_PHASE = 90;
/*      */   public static final float AL_CHORUS_MIN_RATE = 0.0F;
/*      */   public static final float AL_CHORUS_MAX_RATE = 10.0F;
/*      */   public static final float AL_CHORUS_DEFAULT_RATE = 1.1F;
/*      */   public static final float AL_CHORUS_MIN_DEPTH = 0.0F;
/*      */   public static final float AL_CHORUS_MAX_DEPTH = 1.0F;
/*      */   public static final float AL_CHORUS_DEFAULT_DEPTH = 0.1F;
/*      */   public static final float AL_CHORUS_MIN_FEEDBACK = -1.0F;
/*      */   public static final float AL_CHORUS_MAX_FEEDBACK = 1.0F;
/*      */   public static final float AL_CHORUS_DEFAULT_FEEDBACK = 0.25F;
/*      */   public static final float AL_CHORUS_MIN_DELAY = 0.0F;
/*      */   public static final float AL_CHORUS_MAX_DELAY = 0.016F;
/*      */   public static final float AL_CHORUS_DEFAULT_DELAY = 0.016F;
/*      */   public static final float AL_DISTORTION_MIN_EDGE = 0.0F;
/*      */   public static final float AL_DISTORTION_MAX_EDGE = 1.0F;
/*      */   public static final float AL_DISTORTION_DEFAULT_EDGE = 0.2F;
/*      */   public static final float AL_DISTORTION_MIN_GAIN = 0.01F;
/*      */   public static final float AL_DISTORTION_MAX_GAIN = 1.0F;
/*      */   public static final float AL_DISTORTION_DEFAULT_GAIN = 0.05F;
/*      */   public static final float AL_DISTORTION_MIN_LOWPASS_CUTOFF = 80.0F;
/*      */   public static final float AL_DISTORTION_MAX_LOWPASS_CUTOFF = 24000.0F;
/*      */   public static final float AL_DISTORTION_DEFAULT_LOWPASS_CUTOFF = 8000.0F;
/*      */   public static final float AL_DISTORTION_MIN_EQCENTER = 80.0F;
/*      */   public static final float AL_DISTORTION_MAX_EQCENTER = 24000.0F;
/*      */   public static final float AL_DISTORTION_DEFAULT_EQCENTER = 3600.0F;
/*      */   public static final float AL_DISTORTION_MIN_EQBANDWIDTH = 80.0F;
/*      */   public static final float AL_DISTORTION_MAX_EQBANDWIDTH = 24000.0F;
/*      */   public static final float AL_DISTORTION_DEFAULT_EQBANDWIDTH = 3600.0F;
/*      */   public static final float AL_ECHO_MIN_DELAY = 0.0F;
/*      */   public static final float AL_ECHO_MAX_DELAY = 0.207F;
/*      */   public static final float AL_ECHO_DEFAULT_DELAY = 0.1F;
/*      */   public static final float AL_ECHO_MIN_LRDELAY = 0.0F;
/*      */   public static final float AL_ECHO_MAX_LRDELAY = 0.404F;
/*      */   public static final float AL_ECHO_DEFAULT_LRDELAY = 0.1F;
/*      */   public static final float AL_ECHO_MIN_DAMPING = 0.0F;
/*      */   public static final float AL_ECHO_MAX_DAMPING = 0.99F;
/*      */   public static final float AL_ECHO_DEFAULT_DAMPING = 0.5F;
/*      */   public static final float AL_ECHO_MIN_FEEDBACK = 0.0F;
/*      */   public static final float AL_ECHO_MAX_FEEDBACK = 1.0F;
/*      */   public static final float AL_ECHO_DEFAULT_FEEDBACK = 0.5F;
/*      */   public static final float AL_ECHO_MIN_SPREAD = -1.0F;
/*      */   public static final float AL_ECHO_MAX_SPREAD = 1.0F;
/*      */   public static final float AL_ECHO_DEFAULT_SPREAD = -1.0F;
/*      */   public static final int AL_FLANGER_WAVEFORM_SINUSOID = 0;
/*      */   public static final int AL_FLANGER_WAVEFORM_TRIANGLE = 1;
/*      */   public static final int AL_FLANGER_MIN_WAVEFORM = 0;
/*      */   public static final int AL_FLANGER_MAX_WAVEFORM = 1;
/*      */   public static final int AL_FLANGER_DEFAULT_WAVEFORM = 1;
/*      */   public static final int AL_FLANGER_MIN_PHASE = -180;
/*      */   public static final int AL_FLANGER_MAX_PHASE = 180;
/*      */   public static final int AL_FLANGER_DEFAULT_PHASE = 0;
/*      */   public static final float AL_FLANGER_MIN_RATE = 0.0F;
/*      */   public static final float AL_FLANGER_MAX_RATE = 10.0F;
/*      */   public static final float AL_FLANGER_DEFAULT_RATE = 0.27F;
/*      */   public static final float AL_FLANGER_MIN_DEPTH = 0.0F;
/*      */   public static final float AL_FLANGER_MAX_DEPTH = 1.0F;
/*      */   public static final float AL_FLANGER_DEFAULT_DEPTH = 1.0F;
/*      */   public static final float AL_FLANGER_MIN_FEEDBACK = -1.0F;
/*      */   public static final float AL_FLANGER_MAX_FEEDBACK = 1.0F;
/*      */   public static final float AL_FLANGER_DEFAULT_FEEDBACK = -0.5F;
/*      */   public static final float AL_FLANGER_MIN_DELAY = 0.0F;
/*      */   public static final float AL_FLANGER_MAX_DELAY = 0.004F;
/*      */   public static final float AL_FLANGER_DEFAULT_DELAY = 0.002F;
/*      */   public static final float AL_FREQUENCY_SHIFTER_MIN_FREQUENCY = 0.0F;
/*      */   public static final float AL_FREQUENCY_SHIFTER_MAX_FREQUENCY = 24000.0F;
/*      */   public static final float AL_FREQUENCY_SHIFTER_DEFAULT_FREQUENCY = 0.0F;
/*      */   public static final int AL_FREQUENCY_SHIFTER_MIN_LEFT_DIRECTION = 0;
/*      */   public static final int AL_FREQUENCY_SHIFTER_MAX_LEFT_DIRECTION = 2;
/*      */   public static final int AL_FREQUENCY_SHIFTER_DEFAULT_LEFT_DIRECTION = 0;
/*      */   public static final int AL_FREQUENCY_SHIFTER_DIRECTION_DOWN = 0;
/*      */   public static final int AL_FREQUENCY_SHIFTER_DIRECTION_UP = 1;
/*      */   public static final int AL_FREQUENCY_SHIFTER_DIRECTION_OFF = 2;
/*      */   public static final int AL_FREQUENCY_SHIFTER_MIN_RIGHT_DIRECTION = 0;
/*      */   public static final int AL_FREQUENCY_SHIFTER_MAX_RIGHT_DIRECTION = 2;
/*      */   public static final int AL_FREQUENCY_SHIFTER_DEFAULT_RIGHT_DIRECTION = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MIN_PHONEMEA = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MAX_PHONEMEA = 29;
/*      */   public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MIN_PHONEMEA_COARSE_TUNING = -24;
/*      */   public static final int AL_VOCAL_MORPHER_MAX_PHONEMEA_COARSE_TUNING = 24;
/*      */   public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEA_COARSE_TUNING = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MIN_PHONEMEB = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MAX_PHONEMEB = 29;
/*      */   public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB = 10;
/*      */   public static final int AL_VOCAL_MORPHER_MIN_PHONEMEB_COARSE_TUNING = -24;
/*      */   public static final int AL_VOCAL_MORPHER_MAX_PHONEMEB_COARSE_TUNING = 24;
/*      */   public static final int AL_VOCAL_MORPHER_DEFAULT_PHONEMEB_COARSE_TUNING = 0;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_A = 0;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_E = 1;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_I = 2;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_O = 3;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_U = 4;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_AA = 5;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_AE = 6;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_AH = 7;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_AO = 8;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_EH = 9;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_ER = 10;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_IH = 11;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_IY = 12;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_UH = 13;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_UW = 14;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_B = 15;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_D = 16;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_F = 17;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_G = 18;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_J = 19;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_K = 20;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_L = 21;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_M = 22;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_N = 23;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_P = 24;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_R = 25;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_S = 26;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_T = 27;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_V = 28;
/*      */   public static final int AL_VOCAL_MORPHER_PHONEME_Z = 29;
/*      */   public static final int AL_VOCAL_MORPHER_WAVEFORM_SINUSOID = 0;
/*      */   public static final int AL_VOCAL_MORPHER_WAVEFORM_TRIANGLE = 1;
/*      */   public static final int AL_VOCAL_MORPHER_WAVEFORM_SAWTOOTH = 2;
/*      */   public static final int AL_VOCAL_MORPHER_MIN_WAVEFORM = 0;
/*      */   public static final int AL_VOCAL_MORPHER_MAX_WAVEFORM = 2;
/*      */   public static final int AL_VOCAL_MORPHER_DEFAULT_WAVEFORM = 0;
/*      */   public static final float AL_VOCAL_MORPHER_MIN_RATE = 0.0F;
/*      */   public static final float AL_VOCAL_MORPHER_MAX_RATE = 10.0F;
/*      */   public static final float AL_VOCAL_MORPHER_DEFAULT_RATE = 1.41F;
/*      */   public static final int AL_PITCH_SHIFTER_MIN_COARSE_TUNE = -12;
/*      */   public static final int AL_PITCH_SHIFTER_MAX_COARSE_TUNE = 12;
/*      */   public static final int AL_PITCH_SHIFTER_DEFAULT_COARSE_TUNE = 12;
/*      */   public static final int AL_PITCH_SHIFTER_MIN_FINE_TUNE = -50;
/*      */   public static final int AL_PITCH_SHIFTER_MAX_FINE_TUNE = 50;
/*      */   public static final int AL_PITCH_SHIFTER_DEFAULT_FINE_TUNE = 0;
/*      */   public static final float AL_RING_MODULATOR_MIN_FREQUENCY = 0.0F;
/*      */   public static final float AL_RING_MODULATOR_MAX_FREQUENCY = 8000.0F;
/*      */   public static final float AL_RING_MODULATOR_DEFAULT_FREQUENCY = 440.0F;
/*      */   public static final float AL_RING_MODULATOR_MIN_HIGHPASS_CUTOFF = 0.0F;
/*      */   public static final float AL_RING_MODULATOR_MAX_HIGHPASS_CUTOFF = 24000.0F;
/*      */   public static final float AL_RING_MODULATOR_DEFAULT_HIGHPASS_CUTOFF = 800.0F;
/*      */   public static final int AL_RING_MODULATOR_SINUSOID = 0;
/*      */   public static final int AL_RING_MODULATOR_SAWTOOTH = 1;
/*      */   public static final int AL_RING_MODULATOR_SQUARE = 2;
/*      */   public static final int AL_RING_MODULATOR_MIN_WAVEFORM = 0;
/*      */   public static final int AL_RING_MODULATOR_MAX_WAVEFORM = 2;
/*      */   public static final int AL_RING_MODULATOR_DEFAULT_WAVEFORM = 0;
/*      */   public static final float AL_AUTOWAH_MIN_ATTACK_TIME = 1.0E-4F;
/*      */   public static final float AL_AUTOWAH_MAX_ATTACK_TIME = 1.0F;
/*      */   public static final float AL_AUTOWAH_DEFAULT_ATTACK_TIME = 0.06F;
/*      */   public static final float AL_AUTOWAH_MIN_RELEASE_TIME = 1.0E-4F;
/*      */   public static final float AL_AUTOWAH_MAX_RELEASE_TIME = 1.0F;
/*      */   public static final float AL_AUTOWAH_DEFAULT_RELEASE_TIME = 0.06F;
/*      */   public static final float AL_AUTOWAH_MIN_RESONANCE = 2.0F;
/*      */   public static final float AL_AUTOWAH_MAX_RESONANCE = 1000.0F;
/*      */   public static final float AL_AUTOWAH_DEFAULT_RESONANCE = 1000.0F;
/*      */   public static final float AL_AUTOWAH_MIN_PEAK_GAIN = 3.0E-5F;
/*      */   public static final float AL_AUTOWAH_MAX_PEAK_GAIN = 31621.0F;
/*      */   public static final float AL_AUTOWAH_DEFAULT_PEAK_GAIN = 11.22F;
/*      */   public static final int AL_COMPRESSOR_MIN_ONOFF = 0;
/*      */   public static final int AL_COMPRESSOR_MAX_ONOFF = 1;
/*      */   public static final int AL_COMPRESSOR_DEFAULT_ONOFF = 1;
/*      */   public static final float AL_EQUALIZER_MIN_LOW_GAIN = 0.126F;
/*      */   public static final float AL_EQUALIZER_MAX_LOW_GAIN = 7.943F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_LOW_GAIN = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_LOW_CUTOFF = 50.0F;
/*      */   public static final float AL_EQUALIZER_MAX_LOW_CUTOFF = 800.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_LOW_CUTOFF = 200.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID1_GAIN = 0.126F;
/*      */   public static final float AL_EQUALIZER_MAX_MID1_GAIN = 7.943F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID1_GAIN = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID1_CENTER = 200.0F;
/*      */   public static final float AL_EQUALIZER_MAX_MID1_CENTER = 3000.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID1_CENTER = 500.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID1_WIDTH = 0.01F;
/*      */   public static final float AL_EQUALIZER_MAX_MID1_WIDTH = 1.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID1_WIDTH = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID2_GAIN = 0.126F;
/*      */   public static final float AL_EQUALIZER_MAX_MID2_GAIN = 7.943F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID2_GAIN = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID2_CENTER = 1000.0F;
/*      */   public static final float AL_EQUALIZER_MAX_MID2_CENTER = 8000.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID2_CENTER = 3000.0F;
/*      */   public static final float AL_EQUALIZER_MIN_MID2_WIDTH = 0.01F;
/*      */   public static final float AL_EQUALIZER_MAX_MID2_WIDTH = 1.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_MID2_WIDTH = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_HIGH_GAIN = 0.126F;
/*      */   public static final float AL_EQUALIZER_MAX_HIGH_GAIN = 7.943F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_HIGH_GAIN = 1.0F;
/*      */   public static final float AL_EQUALIZER_MIN_HIGH_CUTOFF = 4000.0F;
/*      */   public static final float AL_EQUALIZER_MAX_HIGH_CUTOFF = 16000.0F;
/*      */   public static final float AL_EQUALIZER_DEFAULT_HIGH_CUTOFF = 6000.0F;
/*      */   public static final float AL_LOWPASS_MIN_GAIN = 0.0F;
/*      */   public static final float AL_LOWPASS_MAX_GAIN = 1.0F;
/*      */   public static final float AL_LOWPASS_DEFAULT_GAIN = 1.0F;
/*      */   public static final float AL_LOWPASS_MIN_GAINHF = 0.0F;
/*      */   public static final float AL_LOWPASS_MAX_GAINHF = 1.0F;
/*      */   public static final float AL_LOWPASS_DEFAULT_GAINHF = 1.0F;
/*      */   public static final float AL_HIGHPASS_MIN_GAIN = 0.0F;
/*      */   public static final float AL_HIGHPASS_MAX_GAIN = 1.0F;
/*      */   public static final float AL_HIGHPASS_DEFAULT_GAIN = 1.0F;
/*      */   public static final float AL_HIGHPASS_MIN_GAINLF = 0.0F;
/*      */   public static final float AL_HIGHPASS_MAX_GAINLF = 1.0F;
/*      */   public static final float AL_HIGHPASS_DEFAULT_GAINLF = 1.0F;
/*      */   public static final float AL_BANDPASS_MIN_GAIN = 0.0F;
/*      */   public static final float AL_BANDPASS_MAX_GAIN = 1.0F;
/*      */   public static final float AL_BANDPASS_DEFAULT_GAIN = 1.0F;
/*      */   public static final float AL_BANDPASS_MIN_GAINHF = 0.0F;
/*      */   public static final float AL_BANDPASS_MAX_GAINHF = 1.0F;
/*      */   public static final float AL_BANDPASS_DEFAULT_GAINHF = 1.0F;
/*      */   public static final float AL_BANDPASS_MIN_GAINLF = 0.0F;
/*      */   public static final float AL_BANDPASS_MAX_GAINLF = 1.0F;
/*      */   public static final float AL_BANDPASS_DEFAULT_GAINLF = 1.0F;
/*      */   
/*      */   protected EXTEfx() {
/*  649 */     throw new UnsupportedOperationException();
/*      */   }
/*      */   
/*      */   static boolean isAvailable(ALCapabilities caps) {
/*  653 */     return Checks.checkFunctions(new long[] { caps.alGenEffects, caps.alDeleteEffects, caps.alIsEffect, caps.alEffecti, caps.alEffectiv, caps.alEffectf, caps.alEffectfv, caps.alGetEffecti, caps.alGetEffectiv, caps.alGetEffectf, caps.alGetEffectfv, caps.alGenFilters, caps.alDeleteFilters, caps.alIsFilter, caps.alFilteri, caps.alFilteriv, caps.alFilterf, caps.alFilterfv, caps.alGetFilteri, caps.alGetFilteriv, caps.alGetFilterf, caps.alGetFilterfv, caps.alGenAuxiliaryEffectSlots, caps.alDeleteAuxiliaryEffectSlots, caps.alIsAuxiliaryEffectSlot, caps.alAuxiliaryEffectSloti, caps.alAuxiliaryEffectSlotiv, caps.alAuxiliaryEffectSlotf, caps.alAuxiliaryEffectSlotfv, caps.alGetAuxiliaryEffectSloti, caps.alGetAuxiliaryEffectSlotiv, caps.alGetAuxiliaryEffectSlotf, caps.alGetAuxiliaryEffectSlotfv });
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGenEffects(int n, long effects) {
/*  671 */     long __functionAddress = (AL.getICD()).alGenEffects;
/*  672 */     if (Checks.CHECKS) {
/*  673 */       Checks.check(__functionAddress);
/*      */     }
/*  675 */     JNI.invokePV(n, effects, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenEffects(@NativeType("ALuint *") IntBuffer effects) {
/*  685 */     nalGenEffects(effects.remaining(), MemoryUtil.memAddress(effects));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGenEffects() {
/*  691 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  693 */       IntBuffer effects = stack.callocInt(1);
/*  694 */       nalGenEffects(1, MemoryUtil.memAddress(effects));
/*  695 */       return effects.get(0);
/*      */     } finally {
/*  697 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalDeleteEffects(int n, long effects) {
/*  709 */     long __functionAddress = (AL.getICD()).alDeleteEffects;
/*  710 */     if (Checks.CHECKS) {
/*  711 */       Checks.check(__functionAddress);
/*      */     }
/*  713 */     JNI.invokePV(n, effects, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteEffects(@NativeType("ALuint *") IntBuffer effects) {
/*  723 */     nalDeleteEffects(effects.remaining(), MemoryUtil.memAddress(effects));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteEffects(@NativeType("ALuint *") int effect) {
/*  729 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  731 */       IntBuffer effects = stack.ints(effect);
/*  732 */       nalDeleteEffects(1, MemoryUtil.memAddress(effects));
/*      */     } finally {
/*  734 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsEffect(@NativeType("ALuint") int effect) {
/*  747 */     long __functionAddress = (AL.getICD()).alIsEffect;
/*  748 */     if (Checks.CHECKS) {
/*  749 */       Checks.check(__functionAddress);
/*      */     }
/*  751 */     return JNI.invokeZ(effect, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffecti(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
/*  765 */     long __functionAddress = (AL.getICD()).alEffecti;
/*  766 */     if (Checks.CHECKS) {
/*  767 */       Checks.check(__functionAddress);
/*      */     }
/*  769 */     JNI.invokeV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalEffectiv(int effect, int param, long values) {
/*  776 */     long __functionAddress = (AL.getICD()).alEffectiv;
/*  777 */     if (Checks.CHECKS) {
/*  778 */       Checks.check(__functionAddress);
/*      */     }
/*  780 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffectiv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint const *") IntBuffer values) {
/*  792 */     if (Checks.CHECKS) {
/*  793 */       Checks.check(values, 1);
/*      */     }
/*  795 */     nalEffectiv(effect, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffectf(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
/*  809 */     long __functionAddress = (AL.getICD()).alEffectf;
/*  810 */     if (Checks.CHECKS) {
/*  811 */       Checks.check(__functionAddress);
/*      */     }
/*  813 */     JNI.invokeV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalEffectfv(int effect, int param, long values) {
/*  820 */     long __functionAddress = (AL.getICD()).alEffectfv;
/*  821 */     if (Checks.CHECKS) {
/*  822 */       Checks.check(__functionAddress);
/*      */     }
/*  824 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffectfv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
/*  836 */     if (Checks.CHECKS) {
/*  837 */       Checks.check(values, 1);
/*      */     }
/*  839 */     nalEffectfv(effect, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetEffecti(int effect, int param, long value) {
/*  846 */     long __functionAddress = (AL.getICD()).alGetEffecti;
/*  847 */     if (Checks.CHECKS) {
/*  848 */       Checks.check(__functionAddress);
/*      */     }
/*  850 */     JNI.invokePV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffecti(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
/*  862 */     if (Checks.CHECKS) {
/*  863 */       Checks.check(value, 1);
/*      */     }
/*  865 */     nalGetEffecti(effect, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetEffecti(@NativeType("ALuint") int effect, @NativeType("ALenum") int param) {
/*  876 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  878 */       IntBuffer value = stack.callocInt(1);
/*  879 */       nalGetEffecti(effect, param, MemoryUtil.memAddress(value));
/*  880 */       return value.get(0);
/*      */     } finally {
/*  882 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetEffectiv(int effect, int param, long values) {
/*  890 */     long __functionAddress = (AL.getICD()).alGetEffectiv;
/*  891 */     if (Checks.CHECKS) {
/*  892 */       Checks.check(__functionAddress);
/*      */     }
/*  894 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectiv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/*  906 */     if (Checks.CHECKS) {
/*  907 */       Checks.check(values, 1);
/*      */     }
/*  909 */     nalGetEffectiv(effect, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetEffectf(int effect, int param, long value) {
/*  916 */     long __functionAddress = (AL.getICD()).alGetEffectf;
/*  917 */     if (Checks.CHECKS) {
/*  918 */       Checks.check(__functionAddress);
/*      */     }
/*  920 */     JNI.invokePV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectf(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
/*  932 */     if (Checks.CHECKS) {
/*  933 */       Checks.check(value, 1);
/*      */     }
/*  935 */     nalGetEffectf(effect, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetEffectf(@NativeType("ALuint") int effect, @NativeType("ALenum") int param) {
/*  946 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/*  948 */       FloatBuffer value = stack.callocFloat(1);
/*  949 */       nalGetEffectf(effect, param, MemoryUtil.memAddress(value));
/*  950 */       return value.get(0);
/*      */     } finally {
/*  952 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetEffectfv(int effect, int param, long values) {
/*  960 */     long __functionAddress = (AL.getICD()).alGetEffectfv;
/*  961 */     if (Checks.CHECKS) {
/*  962 */       Checks.check(__functionAddress);
/*      */     }
/*  964 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectfv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
/*  976 */     if (Checks.CHECKS) {
/*  977 */       Checks.check(values, 1);
/*      */     }
/*  979 */     nalGetEffectfv(effect, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGenFilters(int n, long filters) {
/*  990 */     long __functionAddress = (AL.getICD()).alGenFilters;
/*  991 */     if (Checks.CHECKS) {
/*  992 */       Checks.check(__functionAddress);
/*      */     }
/*  994 */     JNI.invokePV(n, filters, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenFilters(@NativeType("ALuint *") IntBuffer filters) {
/* 1004 */     nalGenFilters(filters.remaining(), MemoryUtil.memAddress(filters));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGenFilters() {
/* 1010 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1012 */       IntBuffer filters = stack.callocInt(1);
/* 1013 */       nalGenFilters(1, MemoryUtil.memAddress(filters));
/* 1014 */       return filters.get(0);
/*      */     } finally {
/* 1016 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalDeleteFilters(int n, long filters) {
/* 1028 */     long __functionAddress = (AL.getICD()).alDeleteFilters;
/* 1029 */     if (Checks.CHECKS) {
/* 1030 */       Checks.check(__functionAddress);
/*      */     }
/* 1032 */     JNI.invokePV(n, filters, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteFilters(@NativeType("ALuint *") IntBuffer filters) {
/* 1042 */     nalDeleteFilters(filters.remaining(), MemoryUtil.memAddress(filters));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteFilters(@NativeType("ALuint *") int filter) {
/* 1048 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1050 */       IntBuffer filters = stack.ints(filter);
/* 1051 */       nalDeleteFilters(1, MemoryUtil.memAddress(filters));
/*      */     } finally {
/* 1053 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsFilter(@NativeType("ALuint") int filter) {
/* 1066 */     long __functionAddress = (AL.getICD()).alIsFilter;
/* 1067 */     if (Checks.CHECKS) {
/* 1068 */       Checks.check(__functionAddress);
/*      */     }
/* 1070 */     return JNI.invokeZ(filter, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilteri(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
/* 1084 */     long __functionAddress = (AL.getICD()).alFilteri;
/* 1085 */     if (Checks.CHECKS) {
/* 1086 */       Checks.check(__functionAddress);
/*      */     }
/* 1088 */     JNI.invokeV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalFilteriv(int filter, int param, long values) {
/* 1095 */     long __functionAddress = (AL.getICD()).alFilteriv;
/* 1096 */     if (Checks.CHECKS) {
/* 1097 */       Checks.check(__functionAddress);
/*      */     }
/* 1099 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilteriv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint const *") IntBuffer values) {
/* 1111 */     if (Checks.CHECKS) {
/* 1112 */       Checks.check(values, 1);
/*      */     }
/* 1114 */     nalFilteriv(filter, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilterf(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
/* 1128 */     long __functionAddress = (AL.getICD()).alFilterf;
/* 1129 */     if (Checks.CHECKS) {
/* 1130 */       Checks.check(__functionAddress);
/*      */     }
/* 1132 */     JNI.invokeV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalFilterfv(int filter, int param, long values) {
/* 1139 */     long __functionAddress = (AL.getICD()).alFilterfv;
/* 1140 */     if (Checks.CHECKS) {
/* 1141 */       Checks.check(__functionAddress);
/*      */     }
/* 1143 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilterfv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
/* 1155 */     if (Checks.CHECKS) {
/* 1156 */       Checks.check(values, 1);
/*      */     }
/* 1158 */     nalFilterfv(filter, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetFilteri(int filter, int param, long value) {
/* 1165 */     long __functionAddress = (AL.getICD()).alGetFilteri;
/* 1166 */     if (Checks.CHECKS) {
/* 1167 */       Checks.check(__functionAddress);
/*      */     }
/* 1169 */     JNI.invokePV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilteri(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
/* 1181 */     if (Checks.CHECKS) {
/* 1182 */       Checks.check(value, 1);
/*      */     }
/* 1184 */     nalGetFilteri(filter, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetFilteri(@NativeType("ALuint") int filter, @NativeType("ALenum") int param) {
/* 1195 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1197 */       IntBuffer value = stack.callocInt(1);
/* 1198 */       nalGetFilteri(filter, param, MemoryUtil.memAddress(value));
/* 1199 */       return value.get(0);
/*      */     } finally {
/* 1201 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetFilteriv(int filter, int param, long values) {
/* 1209 */     long __functionAddress = (AL.getICD()).alGetFilteriv;
/* 1210 */     if (Checks.CHECKS) {
/* 1211 */       Checks.check(__functionAddress);
/*      */     }
/* 1213 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilteriv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/* 1225 */     if (Checks.CHECKS) {
/* 1226 */       Checks.check(values, 1);
/*      */     }
/* 1228 */     nalGetFilteriv(filter, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetFilterf(int filter, int param, long value) {
/* 1235 */     long __functionAddress = (AL.getICD()).alGetFilterf;
/* 1236 */     if (Checks.CHECKS) {
/* 1237 */       Checks.check(__functionAddress);
/*      */     }
/* 1239 */     JNI.invokePV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilterf(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
/* 1251 */     if (Checks.CHECKS) {
/* 1252 */       Checks.check(value, 1);
/*      */     }
/* 1254 */     nalGetFilterf(filter, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetFilterf(@NativeType("ALuint") int filter, @NativeType("ALenum") int param) {
/* 1265 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1267 */       FloatBuffer value = stack.callocFloat(1);
/* 1268 */       nalGetFilterf(filter, param, MemoryUtil.memAddress(value));
/* 1269 */       return value.get(0);
/*      */     } finally {
/* 1271 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetFilterfv(int filter, int param, long values) {
/* 1279 */     long __functionAddress = (AL.getICD()).alGetFilterfv;
/* 1280 */     if (Checks.CHECKS) {
/* 1281 */       Checks.check(__functionAddress);
/*      */     }
/* 1283 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilterfv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
/* 1295 */     if (Checks.CHECKS) {
/* 1296 */       Checks.check(values, 1);
/*      */     }
/* 1298 */     nalGetFilterfv(filter, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGenAuxiliaryEffectSlots(int n, long effectSlots) {
/* 1309 */     long __functionAddress = (AL.getICD()).alGenAuxiliaryEffectSlots;
/* 1310 */     if (Checks.CHECKS) {
/* 1311 */       Checks.check(__functionAddress);
/*      */     }
/* 1313 */     JNI.invokePV(n, effectSlots, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenAuxiliaryEffectSlots(@NativeType("ALuint *") IntBuffer effectSlots) {
/* 1323 */     nalGenAuxiliaryEffectSlots(effectSlots.remaining(), MemoryUtil.memAddress(effectSlots));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGenAuxiliaryEffectSlots() {
/* 1329 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1331 */       IntBuffer effectSlots = stack.callocInt(1);
/* 1332 */       nalGenAuxiliaryEffectSlots(1, MemoryUtil.memAddress(effectSlots));
/* 1333 */       return effectSlots.get(0);
/*      */     } finally {
/* 1335 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalDeleteAuxiliaryEffectSlots(int n, long effectSlots) {
/* 1347 */     long __functionAddress = (AL.getICD()).alDeleteAuxiliaryEffectSlots;
/* 1348 */     if (Checks.CHECKS) {
/* 1349 */       Checks.check(__functionAddress);
/*      */     }
/* 1351 */     JNI.invokePV(n, effectSlots, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteAuxiliaryEffectSlots(@NativeType("ALuint *") IntBuffer effectSlots) {
/* 1361 */     nalDeleteAuxiliaryEffectSlots(effectSlots.remaining(), MemoryUtil.memAddress(effectSlots));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteAuxiliaryEffectSlots(@NativeType("ALuint *") int effectSlot) {
/* 1367 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1369 */       IntBuffer effectSlots = stack.ints(effectSlot);
/* 1370 */       nalDeleteAuxiliaryEffectSlots(1, MemoryUtil.memAddress(effectSlots));
/*      */     } finally {
/* 1372 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALboolean")
/*      */   public static boolean alIsAuxiliaryEffectSlot(@NativeType("ALuint") int effectSlot) {
/* 1385 */     long __functionAddress = (AL.getICD()).alIsAuxiliaryEffectSlot;
/* 1386 */     if (Checks.CHECKS) {
/* 1387 */       Checks.check(__functionAddress);
/*      */     }
/* 1389 */     return JNI.invokeZ(effectSlot, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSloti(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint") int value) {
/* 1403 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSloti;
/* 1404 */     if (Checks.CHECKS) {
/* 1405 */       Checks.check(__functionAddress);
/*      */     }
/* 1407 */     JNI.invokeV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalAuxiliaryEffectSlotiv(int effectSlot, int param, long values) {
/* 1414 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSlotiv;
/* 1415 */     if (Checks.CHECKS) {
/* 1416 */       Checks.check(__functionAddress);
/*      */     }
/* 1418 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSlotiv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint const *") IntBuffer values) {
/* 1430 */     if (Checks.CHECKS) {
/* 1431 */       Checks.check(values, 1);
/*      */     }
/* 1433 */     nalAuxiliaryEffectSlotiv(effectSlot, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSlotf(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat") float value) {
/* 1447 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSlotf;
/* 1448 */     if (Checks.CHECKS) {
/* 1449 */       Checks.check(__functionAddress);
/*      */     }
/* 1451 */     JNI.invokeV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalAuxiliaryEffectSlotfv(int effectSlot, int param, long values) {
/* 1458 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSlotfv;
/* 1459 */     if (Checks.CHECKS) {
/* 1460 */       Checks.check(__functionAddress);
/*      */     }
/* 1462 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSlotfv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat const *") FloatBuffer values) {
/* 1474 */     if (Checks.CHECKS) {
/* 1475 */       Checks.check(values, 1);
/*      */     }
/* 1477 */     nalAuxiliaryEffectSlotfv(effectSlot, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetAuxiliaryEffectSloti(int effectSlot, int param, long value) {
/* 1484 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSloti;
/* 1485 */     if (Checks.CHECKS) {
/* 1486 */       Checks.check(__functionAddress);
/*      */     }
/* 1488 */     JNI.invokePV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSloti(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer value) {
/* 1500 */     if (Checks.CHECKS) {
/* 1501 */       Checks.check(value, 1);
/*      */     }
/* 1503 */     nalGetAuxiliaryEffectSloti(effectSlot, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static int alGetAuxiliaryEffectSloti(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param) {
/* 1514 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1516 */       IntBuffer value = stack.callocInt(1);
/* 1517 */       nalGetAuxiliaryEffectSloti(effectSlot, param, MemoryUtil.memAddress(value));
/* 1518 */       return value.get(0);
/*      */     } finally {
/* 1520 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetAuxiliaryEffectSlotiv(int effectSlot, int param, long values) {
/* 1528 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotiv;
/* 1529 */     if (Checks.CHECKS) {
/* 1530 */       Checks.check(__functionAddress);
/*      */     }
/* 1532 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotiv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint *") IntBuffer values) {
/* 1544 */     if (Checks.CHECKS) {
/* 1545 */       Checks.check(values, 1);
/*      */     }
/* 1547 */     nalGetAuxiliaryEffectSlotiv(effectSlot, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetAuxiliaryEffectSlotf(int effectSlot, int param, long value) {
/* 1554 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotf;
/* 1555 */     if (Checks.CHECKS) {
/* 1556 */       Checks.check(__functionAddress);
/*      */     }
/* 1558 */     JNI.invokePV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotf(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer value) {
/* 1570 */     if (Checks.CHECKS) {
/* 1571 */       Checks.check(value, 1);
/*      */     }
/* 1573 */     nalGetAuxiliaryEffectSlotf(effectSlot, param, MemoryUtil.memAddress(value));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static float alGetAuxiliaryEffectSlotf(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param) {
/* 1584 */     MemoryStack stack = MemoryStack.stackGet(); int stackPointer = stack.getPointer();
/*      */     try {
/* 1586 */       FloatBuffer value = stack.callocFloat(1);
/* 1587 */       nalGetAuxiliaryEffectSlotf(effectSlot, param, MemoryUtil.memAddress(value));
/* 1588 */       return value.get(0);
/*      */     } finally {
/* 1590 */       stack.setPointer(stackPointer);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void nalGetAuxiliaryEffectSlotfv(int effectSlot, int param, long values) {
/* 1598 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotfv;
/* 1599 */     if (Checks.CHECKS) {
/* 1600 */       Checks.check(__functionAddress);
/*      */     }
/* 1602 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotfv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat *") FloatBuffer values) {
/* 1614 */     if (Checks.CHECKS) {
/* 1615 */       Checks.check(values, 1);
/*      */     }
/* 1617 */     nalGetAuxiliaryEffectSlotfv(effectSlot, param, MemoryUtil.memAddress(values));
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenEffects(@NativeType("ALuint *") int[] effects) {
/* 1623 */     long __functionAddress = (AL.getICD()).alGenEffects;
/* 1624 */     if (Checks.CHECKS) {
/* 1625 */       Checks.check(__functionAddress);
/*      */     }
/* 1627 */     JNI.invokePV(effects.length, effects, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteEffects(@NativeType("ALuint *") int[] effects) {
/* 1633 */     long __functionAddress = (AL.getICD()).alDeleteEffects;
/* 1634 */     if (Checks.CHECKS) {
/* 1635 */       Checks.check(__functionAddress);
/*      */     }
/* 1637 */     JNI.invokePV(effects.length, effects, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffectiv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint const *") int[] values) {
/* 1643 */     long __functionAddress = (AL.getICD()).alEffectiv;
/* 1644 */     if (Checks.CHECKS) {
/* 1645 */       Checks.check(__functionAddress);
/* 1646 */       Checks.check(values, 1);
/*      */     } 
/* 1648 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alEffectfv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat const *") float[] values) {
/* 1654 */     long __functionAddress = (AL.getICD()).alEffectfv;
/* 1655 */     if (Checks.CHECKS) {
/* 1656 */       Checks.check(__functionAddress);
/* 1657 */       Checks.check(values, 1);
/*      */     } 
/* 1659 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffecti(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint *") int[] value) {
/* 1665 */     long __functionAddress = (AL.getICD()).alGetEffecti;
/* 1666 */     if (Checks.CHECKS) {
/* 1667 */       Checks.check(__functionAddress);
/* 1668 */       Checks.check(value, 1);
/*      */     } 
/* 1670 */     JNI.invokePV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectiv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 1676 */     long __functionAddress = (AL.getICD()).alGetEffectiv;
/* 1677 */     if (Checks.CHECKS) {
/* 1678 */       Checks.check(__functionAddress);
/* 1679 */       Checks.check(values, 1);
/*      */     } 
/* 1681 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectf(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] value) {
/* 1687 */     long __functionAddress = (AL.getICD()).alGetEffectf;
/* 1688 */     if (Checks.CHECKS) {
/* 1689 */       Checks.check(__functionAddress);
/* 1690 */       Checks.check(value, 1);
/*      */     } 
/* 1692 */     JNI.invokePV(effect, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetEffectfv(@NativeType("ALuint") int effect, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] values) {
/* 1698 */     long __functionAddress = (AL.getICD()).alGetEffectfv;
/* 1699 */     if (Checks.CHECKS) {
/* 1700 */       Checks.check(__functionAddress);
/* 1701 */       Checks.check(values, 1);
/*      */     } 
/* 1703 */     JNI.invokePV(effect, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenFilters(@NativeType("ALuint *") int[] filters) {
/* 1709 */     long __functionAddress = (AL.getICD()).alGenFilters;
/* 1710 */     if (Checks.CHECKS) {
/* 1711 */       Checks.check(__functionAddress);
/*      */     }
/* 1713 */     JNI.invokePV(filters.length, filters, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteFilters(@NativeType("ALuint *") int[] filters) {
/* 1719 */     long __functionAddress = (AL.getICD()).alDeleteFilters;
/* 1720 */     if (Checks.CHECKS) {
/* 1721 */       Checks.check(__functionAddress);
/*      */     }
/* 1723 */     JNI.invokePV(filters.length, filters, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilteriv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint const *") int[] values) {
/* 1729 */     long __functionAddress = (AL.getICD()).alFilteriv;
/* 1730 */     if (Checks.CHECKS) {
/* 1731 */       Checks.check(__functionAddress);
/* 1732 */       Checks.check(values, 1);
/*      */     } 
/* 1734 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alFilterfv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat const *") float[] values) {
/* 1740 */     long __functionAddress = (AL.getICD()).alFilterfv;
/* 1741 */     if (Checks.CHECKS) {
/* 1742 */       Checks.check(__functionAddress);
/* 1743 */       Checks.check(values, 1);
/*      */     } 
/* 1745 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilteri(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint *") int[] value) {
/* 1751 */     long __functionAddress = (AL.getICD()).alGetFilteri;
/* 1752 */     if (Checks.CHECKS) {
/* 1753 */       Checks.check(__functionAddress);
/* 1754 */       Checks.check(value, 1);
/*      */     } 
/* 1756 */     JNI.invokePV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilteriv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 1762 */     long __functionAddress = (AL.getICD()).alGetFilteriv;
/* 1763 */     if (Checks.CHECKS) {
/* 1764 */       Checks.check(__functionAddress);
/* 1765 */       Checks.check(values, 1);
/*      */     } 
/* 1767 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilterf(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] value) {
/* 1773 */     long __functionAddress = (AL.getICD()).alGetFilterf;
/* 1774 */     if (Checks.CHECKS) {
/* 1775 */       Checks.check(__functionAddress);
/* 1776 */       Checks.check(value, 1);
/*      */     } 
/* 1778 */     JNI.invokePV(filter, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetFilterfv(@NativeType("ALuint") int filter, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] values) {
/* 1784 */     long __functionAddress = (AL.getICD()).alGetFilterfv;
/* 1785 */     if (Checks.CHECKS) {
/* 1786 */       Checks.check(__functionAddress);
/* 1787 */       Checks.check(values, 1);
/*      */     } 
/* 1789 */     JNI.invokePV(filter, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGenAuxiliaryEffectSlots(@NativeType("ALuint *") int[] effectSlots) {
/* 1795 */     long __functionAddress = (AL.getICD()).alGenAuxiliaryEffectSlots;
/* 1796 */     if (Checks.CHECKS) {
/* 1797 */       Checks.check(__functionAddress);
/*      */     }
/* 1799 */     JNI.invokePV(effectSlots.length, effectSlots, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alDeleteAuxiliaryEffectSlots(@NativeType("ALuint *") int[] effectSlots) {
/* 1805 */     long __functionAddress = (AL.getICD()).alDeleteAuxiliaryEffectSlots;
/* 1806 */     if (Checks.CHECKS) {
/* 1807 */       Checks.check(__functionAddress);
/*      */     }
/* 1809 */     JNI.invokePV(effectSlots.length, effectSlots, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSlotiv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint const *") int[] values) {
/* 1815 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSlotiv;
/* 1816 */     if (Checks.CHECKS) {
/* 1817 */       Checks.check(__functionAddress);
/* 1818 */       Checks.check(values, 1);
/*      */     } 
/* 1820 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alAuxiliaryEffectSlotfv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat const *") float[] values) {
/* 1826 */     long __functionAddress = (AL.getICD()).alAuxiliaryEffectSlotfv;
/* 1827 */     if (Checks.CHECKS) {
/* 1828 */       Checks.check(__functionAddress);
/* 1829 */       Checks.check(values, 1);
/*      */     } 
/* 1831 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSloti(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint *") int[] value) {
/* 1837 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSloti;
/* 1838 */     if (Checks.CHECKS) {
/* 1839 */       Checks.check(__functionAddress);
/* 1840 */       Checks.check(value, 1);
/*      */     } 
/* 1842 */     JNI.invokePV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotiv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALint *") int[] values) {
/* 1848 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotiv;
/* 1849 */     if (Checks.CHECKS) {
/* 1850 */       Checks.check(__functionAddress);
/* 1851 */       Checks.check(values, 1);
/*      */     } 
/* 1853 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotf(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] value) {
/* 1859 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotf;
/* 1860 */     if (Checks.CHECKS) {
/* 1861 */       Checks.check(__functionAddress);
/* 1862 */       Checks.check(value, 1);
/*      */     } 
/* 1864 */     JNI.invokePV(effectSlot, param, value, __functionAddress);
/*      */   }
/*      */ 
/*      */   
/*      */   @NativeType("ALvoid")
/*      */   public static void alGetAuxiliaryEffectSlotfv(@NativeType("ALuint") int effectSlot, @NativeType("ALenum") int param, @NativeType("ALfloat *") float[] values) {
/* 1870 */     long __functionAddress = (AL.getICD()).alGetAuxiliaryEffectSlotfv;
/* 1871 */     if (Checks.CHECKS) {
/* 1872 */       Checks.check(__functionAddress);
/* 1873 */       Checks.check(values, 1);
/*      */     } 
/* 1875 */     JNI.invokePV(effectSlot, param, values, __functionAddress);
/*      */   }
/*      */ }


/* Location:              C:\Program Files (x86)\Steam\steamapps\common\Age of History 3\multi_sync_meeting_resources_clientfix.jar!\org\lwjgl\openal\EXTEfx.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */