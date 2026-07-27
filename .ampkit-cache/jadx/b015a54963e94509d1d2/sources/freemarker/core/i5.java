package freemarker.core;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.webkit.ProxyConfig;
import anetwork.channel.util.RequestConstant;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.baidu.idl.face.platform.utils.FileUtils;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.fastjson.asm.Opcodes;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import com.taobao.accs.flowcontrol.FlowControl;
import com.vivo.push.BuildConfig;
import defpackage.iq3;
import defpackage.pl3;
import defpackage.yi4;
import java.io.IOException;
import java.io.PrintStream;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
class i5 implements h5 {
    static final long[] G = {-2, -1, -1, -1};
    static final long[] H = {0, 0, -1, -1};
    static final long[] I = {-4503595332403202L, -8193, -17386027614209L, 1585267068842803199L};
    static final long[] J = {0, 0, 297241973452963840L, -36028797027352577L};
    static final long[] K = {0, -9222809086901354496L, 536805376, 0};
    static final long[] L = {-864764451093480316L, 17376, 24, 0};
    static final long[] M = {-140737488355329L, -2147483649L, -1, 3509778554814463L};
    static final long[] N = {-245465970900993L, 141836999983103L, 9187201948305063935L, 2139062143};
    static final long[] O = {140737488355328L, 0, 0, 0};
    static final long[] P = {1746833705466331232L, -1, -1, -1};
    static final long[] Q = {-1, -1, 576460748008521727L, -281474976710656L};
    static final long[] R = {-1, -1, 0, 0};
    static final long[] S = {-1, -1, 18014398509481983L, 0};
    static final long[] T = {-1, -1, 8191, 4611686018427322368L};
    static final long[] U = {17592185987071L, -9223231299366420481L, -4278190081L, 274877906943L};
    static final long[] V = {-12893290496L, -1, 8791799069183L, -72057594037927936L};
    static final long[] W = {34359736251L, 4503599627370495L, 4503599627370492L, 647392446501552128L};
    static final long[] X = {-281200098803713L, 2305843004918726783L, 2251799813685232L, 67076096};
    static final long[] Y = {2199023255551L, 324259168942755831L, 4495436853045886975L, 7890092085477381L};
    static final long[] Z = {140183445864062L, 0, 0, 287948935534739455L};
    static final long[] k0 = {-1, -1, -281406257233921L, 1152921504606845055L};
    static final long[] n0 = {6881498030004502655L, -37, 1125899906842623L, -524288};
    static final long[] o0 = {4611686018427387903L, -65536, -196609, 1152640029630136575L};
    static final long[] p0 = {0, -9288674231451648L, -1, 2305843009213693951L};
    static final long[] q0 = {576460743780532224L, -274743689218L, LocationRequestCompat.PASSIVE_INTERVAL, 486341884};
    static final int[] r0 = {10, 12, 4, 5, 3, 4, 5, 697, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_EXIT, MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400, 384, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND, 404, 405, TTAdConstant.VIDEO_INFO_CODE, 414, 423, 424, 431, 432, Constants.PORT, 444, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_REQ_FINISH_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME, 467, 468, 477, 478, 488, 489, 499, 500, 512, 513, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, 523, 539, 540, 551, MediaPlayer.MEDIA_PLAYER_OPTION_NO_BUFFERING_UPDATE, 570, 571, 583, 584, 597, 598, MediaPlayer.MEDIA_PLAYER_OPTION_MDAT_POS, 609, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVREAGE_BITRATE_DIFF, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_FAST_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_BARRAGE_MASKURL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BARRAGE_MASK, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_PLAY_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_DOWNLOAD_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_VIDEO_BUFFER_LENGTH, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_PATH_INFO, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUB, MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DNS_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DNS_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEC_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DOWNLOAD_BYTES, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DOWNLOAD_BYTES, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TOTAL_CACHED_LEN, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT, 662, 663, 665, 12, 21, 24, 31, 36, 45, 50, 58, 65, 70, 77, 84, 90, 98, 105, 114, 120, 130, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 148, 153, 161, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE, 183, 199, 209, 218, 227, 234, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL, 305, MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF, MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL, 350, 357, MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME, 5, 6, 14, 15, 38, 41, 47, 48, 178, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 187, 188, 201, 202, 211, 212, 222, MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, 229, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR, 236, 237, 238, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 255, 256, 257, 264, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME, 272, 273, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER, MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET, MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_REFRESH_BY_TIME, 307, 308, MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR, MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 400, 401, 407, TTAdConstant.INTERACTION_TYPE_CODE, 416, TTAdConstant.LIVE_FEED_URL_CODE, 426, 427, 434, 435, 446, 447, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE, MediaPlayer.MEDIA_PLAYER_OPTION_AVNOSYNC_REPORT_THRES, 470, 471, FaceEnvironment.VALUE_CROP_WIDTH, 481, 491, 492, 502, 503, 515, 516, 527, 528, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 545, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 573, 574, 586, 587, 600, 601, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_MPD_REFRESH, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE, 700, 701, 703, 708, 709, MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_REF_LEVEL, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO, 703, MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_PRESENTATION_ID, MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_MIX_LEVEL, 708, 709, MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE, MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400, 384, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE, MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, 667, 668, 669, 670, 671, 672, 673, 674, 675, 676, 677, 678, 679, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_OPTIMIZE_RETRY, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_SKIP_INIT_SECTION, 682, 683, 684, 609, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVREAGE_BITRATE_DIFF, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_FAST_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_BARRAGE_MASKURL, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BARRAGE_MASK, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_PLAY_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_DOWNLOAD_BITRATE, MediaPlayer.MEDIA_PLAYER_OPTION_AVG_VIDEO_BUFFER_LENGTH, MediaPlayer.MEDIA_PLAYER_OPTION_SUB_PATH_INFO, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUB, MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID, MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DNS_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DNS_START_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME, 685, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DOWNLOAD_BYTES, 686, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM, 689, 692, 663, 693, 193, 198, 562, MediaPlayer.MEDIA_PLAYER_OPTION_LATENCYTIME, MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS, 659, 699, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD, 708, 709, 58, 59, 60, 81, 84, 87, 91, 92, 101, 54, 56, 47, 51, 44, 45, 13, 14, 17, 6, 7, 10, 67, 69, 71, 74, 77, 20, 23, 8, 11, 15, 18, 21, 22, 24, 25, 55, 56, 57, 78, 81, 84, 88, 89, 98, 51, 53, 44, 48, 64, 66, 68, 71, 74, 3, 5, 54, 55, 56, 77, 80, 83, 87, 88, 97, 50, 52, 43, 47, 40, 41, 8, 9, 12, 1, 2, 5, 63, 65, 67, 70, 73, 3, 6, 10, 13, 16, 17, 19, 20, 60, 61, 62, 83, 86, 89, 93, 94, 103, 56, 58, 49, 53, 46, 47, 69, 71, 73, 76, 79};
    public static final String[] s0 = {"", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "${", "#{", "[=", null, null, null, null, null, null, null, null, null, null, RequestConstant.FALSE, RequestConstant.TRUE, null, null, ".", "..", null, "..*", "?", "??", ContainerUtils.KEY_VALUE_DELIMITER, "==", "!=", "+=", "-=", "*=", "/=", "%=", "++", HttpClient.ENDFLAG, null, null, null, null, null, "+", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER, ProxyConfig.MATCH_ALL_SCHEMES, "**", "...", HXBridgeUtil.SPLIT_MARK, "%", null, null, "!", com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, ";", com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR, "[", "]", "(", ")", "{", "}", "in", "as", "using", null, null, null, null, null, null, ">", null, ">", ">=", null, null, null, null, null, null};
    public static final String[] t0 = {"DEFAULT", "NO_DIRECTIVE", "FM_EXPRESSION", "IN_PAREN", "NAMED_PARAMETER_EXPRESSION", "EXPRESSION_COMMENT", "NO_SPACE_EXPRESSION", "NO_PARSE"};
    public static final int[] u0 = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 5, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 2, 2, -1, -1, -1, -1};
    static final long[] v0 = {-63, -534773761, 1072758783};
    static final long[] w0 = {0, 266338304, 0};
    private final StringBuilder B;
    private StringBuilder C;
    private int D;
    private int E;
    protected int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f21085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FMParser f21086b;
    private int d;
    private int e;
    private int f;
    private boolean g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    int m;
    int n;
    int o;
    Token p;
    int q;
    int u;
    int v;
    int w;
    int x;
    protected pl3 y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21087c = -1;
    public PrintStream r = System.out;
    int s = 0;
    int t = 0;
    private final int[] z = new int[MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT];
    private final int[] A = new int[1426];

    public i5(pl3 pl3Var) {
        StringBuilder sb = new StringBuilder();
        this.B = sb;
        this.C = sb;
        this.y = pl3Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:725:0x04a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int A(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        this.u = 106;
        this.A[0] = i;
        int i10 = 1;
        int i11 = i2;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 1;
        while (true) {
            int i15 = this.v + i10;
            this.v = i15;
            if (i15 == Integer.MAX_VALUE) {
                a();
            }
            int i16 = this.F;
            int i17 = 97;
            if (i16 < 64) {
                long j = 1 << i16;
                do {
                    int[] iArr = this.A;
                    i14--;
                    switch (iArr[i14]) {
                        case 0:
                            if ((j & 4294977024L) != 0) {
                                if (i13 > 85) {
                                    i13 = 85;
                                }
                                s(0);
                            }
                            break;
                        case 1:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                t(433, 435);
                            } else if ((j & 4294977024L) != 0) {
                                if (i13 > 85) {
                                    i13 = 85;
                                }
                                s(0);
                            } else {
                                int i18 = this.F;
                                if (i18 == 38) {
                                    p(436, 441);
                                } else if (i18 == 46) {
                                    p(442, Constants.PORT);
                                } else if (i18 == 45) {
                                    p(444, 445);
                                } else if (i18 == 47) {
                                    p(446, 447);
                                } else if (i18 == 33) {
                                    s(44);
                                } else if (i18 == 35 || i18 == 36) {
                                    s(38);
                                } else if (i18 == 60) {
                                    s(27);
                                } else if (i18 != 39) {
                                    i8 = 34;
                                    if (i18 == 34) {
                                        t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                    }
                                    i9 = this.F;
                                    if (i9 != 36) {
                                        if (i13 > 142) {
                                            i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                        }
                                        u(i8, 35);
                                    } else if (i9 == 38) {
                                        if (i13 > 127) {
                                            i13 = 127;
                                        }
                                    } else if (i9 == 60 && i13 > 115) {
                                        i13 = 115;
                                    }
                                    if (this.F != 60) {
                                        int[] iArr2 = this.A;
                                        int i19 = this.u;
                                        this.u = i19 + 1;
                                        iArr2[i19] = 2;
                                    }
                                } else {
                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                }
                            }
                            i8 = 34;
                            i9 = this.F;
                            if (i9 != 36) {
                            }
                            if (this.F != 60) {
                            }
                            break;
                        case 2:
                            if ((j & 42949672960L) != 0) {
                                int i20 = this.u;
                                this.u = i20 + 1;
                                iArr[i20] = 4;
                            } else if (this.F == 61 && i13 > 143) {
                                i13 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 3:
                            if (this.F == 45 && i13 > 86) {
                                i13 = 86;
                            }
                            break;
                        case 4:
                            if (this.F == 45) {
                                int i21 = this.u;
                                this.u = i21 + 1;
                                iArr[i21] = 3;
                            }
                            break;
                        case 5:
                            if (this.F == 34) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 6:
                            if ((j & (-17179869185L)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 9:
                            if ((j & 287948901175001088L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 10:
                            if (this.F == 34 && i13 > 93) {
                                i13 = 93;
                            }
                            break;
                        case 11:
                            if ((j & 2305843576149377024L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 12:
                            if (this.F == 39) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 13:
                            if ((j & (-549755813889L)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 16:
                            if ((j & 287948901175001088L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 17:
                            if (this.F != 39 || i13 <= 93) {
                                break;
                            }
                            break;
                        case 18:
                            if ((j & 2305843576149377024L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 20:
                            if (this.F == 34) {
                                u(21, 22);
                            }
                            break;
                        case 21:
                            if ((j & (-17179869185L)) != 0) {
                                u(21, 22);
                            }
                            break;
                        case 22:
                            if (this.F == 34 && i13 > 94) {
                                i13 = 94;
                            }
                            break;
                        case 23:
                            if (this.F == 39) {
                                u(24, 25);
                            }
                            break;
                        case 24:
                            if ((j & (-549755813889L)) != 0) {
                                u(24, 25);
                            }
                            break;
                        case 25:
                            if (this.F != 39 || i13 <= 94) {
                                break;
                            }
                            break;
                        case 26:
                            if (this.F == 60 && i13 > 115) {
                                i13 = 115;
                            }
                            break;
                        case 27:
                            if (this.F == 61 && i13 > 116) {
                                i13 = 116;
                            }
                            break;
                        case 28:
                            if (this.F == 60) {
                                s(27);
                            }
                            break;
                        case 29:
                        case 94:
                            if (this.F == 38 && i13 > 127) {
                                i13 = 127;
                            }
                            break;
                        case 33:
                            if (this.F == 36) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 34:
                        case 106:
                            if ((j & 287948969894477824L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 36:
                            if ((j & 288335929267978240L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 39:
                            if (this.F == 36) {
                                s(38);
                            }
                            break;
                        case 40:
                            if (this.F == 35) {
                                s(38);
                            }
                            break;
                        case 41:
                            if (this.F != 61 || i13 <= 143) {
                                break;
                            }
                            break;
                        case 43:
                            if (this.F == 33) {
                                s(44);
                            }
                            break;
                        case 44:
                            if ((j & 4294977024L) != 0) {
                                if (i13 > 153) {
                                    i13 = 153;
                                }
                                s(44);
                            }
                            break;
                        case 45:
                            if (this.F == 47) {
                                p(446, 447);
                            }
                            break;
                        case 46:
                            if (this.F == 62 && i13 > 149) {
                                i13 = Opcodes.FCMPL;
                            }
                            break;
                        case 48:
                            if (this.F == 45) {
                                p(444, 445);
                            }
                            break;
                        case 49:
                            int i22 = this.F;
                            if (i22 == 38) {
                                int i23 = this.u;
                                this.u = i23 + 1;
                                iArr[i23] = 52;
                            } else if (i22 == 62 && i13 > 119) {
                                i13 = 119;
                            }
                            break;
                        case 50:
                            if (this.F != 59 || i13 <= 119) {
                                break;
                            }
                            break;
                        case 53:
                            if (this.F == 38) {
                                int i24 = this.u;
                                this.u = i24 + 1;
                                iArr[i24] = 52;
                            }
                            break;
                        case 54:
                            if (this.F == 46) {
                                p(442, Constants.PORT);
                            }
                            break;
                        case 55:
                            int i25 = this.F;
                            if (i25 == 33) {
                                if (i13 > 101) {
                                    i13 = 101;
                                }
                                break;
                            } else if (i25 != 60 || i13 <= 101) {
                                break;
                            }
                            break;
                        case 56:
                            int i26 = this.F;
                            if (i26 == 46) {
                                int i27 = this.u;
                                this.u = i27 + 1;
                                iArr[i27] = 57;
                            }
                            if (i26 == 46) {
                                int i28 = this.u;
                                this.u = i28 + 1;
                                iArr[i28] = 55;
                            }
                            break;
                        case 57:
                            if (this.F != 33 || i13 <= 101) {
                                break;
                            }
                            break;
                        case 58:
                            if (this.F == 46) {
                                int i29 = this.u;
                                this.u = i29 + 1;
                                iArr[i29] = 57;
                            }
                            break;
                        case 59:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                t(433, 435);
                            }
                            break;
                        case 60:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                s(60);
                            }
                            break;
                        case 61:
                            if ((j & 287948901175001088L) != 0) {
                                u(61, 62);
                            }
                            break;
                        case 62:
                            if (this.F == 46) {
                                s(63);
                            }
                            break;
                        case 63:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 98) {
                                    i13 = 98;
                                }
                                s(63);
                            }
                            break;
                        case 80:
                            if (this.F == 38) {
                                p(436, 441);
                            }
                            break;
                        case 81:
                            if (this.F != 59 || i13 <= 115) {
                                break;
                            }
                            break;
                        case 84:
                            if (this.F == 59) {
                                s(27);
                            }
                            break;
                        case 87:
                            if (this.F == 59 && i13 > 117) {
                                i13 = 117;
                            }
                            break;
                        case 90:
                            if (this.F == 61 && i13 > 118) {
                                i13 = 118;
                            }
                            break;
                        case 91:
                            if (this.F == 59) {
                                int i30 = this.u;
                                this.u = i30 + 1;
                                iArr[i30] = 90;
                            }
                            break;
                        case 95:
                            if (this.F != 59 || i13 <= 127) {
                                break;
                            }
                            break;
                        case 99:
                            if (this.F == 38) {
                                int i31 = this.u;
                                this.u = i31 + 1;
                                iArr[i31] = 98;
                            }
                            break;
                        case 100:
                            if (this.F == 59) {
                                int i32 = this.u;
                                this.u = i32 + 1;
                                iArr[i32] = 99;
                            }
                            break;
                    }
                } while (i14 != i12);
            } else if (i16 < 128) {
                long j2 = 1 << (i16 & 63);
                while (true) {
                    int[] iArr3 = this.A;
                    i14--;
                    switch (iArr3[i14]) {
                        case 1:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i13 > 142) {
                                    i5 = 34;
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i5 = 34;
                                }
                                u(i5, 35);
                            } else {
                                int i33 = this.F;
                                if (i33 == 92) {
                                    p(FileUtils.S_IRWXU, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME);
                                } else if (i33 == 91) {
                                    int i34 = this.u;
                                    this.u = i34 + 1;
                                    iArr3[i34] = 41;
                                } else if (i33 == 124) {
                                    int i35 = this.u;
                                    this.u = i35 + 1;
                                    iArr3[i35] = 31;
                                }
                            }
                            int i36 = this.F;
                            if (i36 == 103) {
                                u(72, 105);
                            } else if (i36 == 108) {
                                u(65, 67);
                            } else if (i36 == 92) {
                                s(36);
                            } else if (i36 != 124) {
                                if (i36 == 114) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                                } else if (i36 == 91) {
                                    int[] iArr4 = this.A;
                                    int i37 = this.u;
                                    this.u = i37 + 1;
                                    iArr4[i37] = 2;
                                }
                            } else if (i13 > 128) {
                                i13 = 128;
                            }
                            break;
                        case 6:
                            if (((-268435457) & j2) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 7:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI);
                            }
                            break;
                        case 8:
                            if (this.F == 120) {
                                int i38 = this.u;
                                this.u = i38 + 1;
                                iArr3[i38] = 9;
                            }
                            break;
                        case 9:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 11:
                            if ((582179063439818752L & j2) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 13:
                            if (((-268435457) & j2) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 14:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS);
                            }
                            break;
                        case 15:
                            if (this.F == 120) {
                                int i39 = this.u;
                                this.u = i39 + 1;
                                iArr3[i39] = 16;
                            }
                            break;
                        case 16:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 18:
                            if ((582179063439818752L & j2) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 19:
                            if (this.F == 114) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                            }
                            break;
                        case 21:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                            break;
                        case 24:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                            break;
                        case 30:
                        case 31:
                            if (this.F == 124 && i13 > 128) {
                                i13 = 128;
                            }
                            break;
                        case 32:
                            if (this.F == 124) {
                                int i40 = this.u;
                                this.u = i40 + 1;
                                iArr3[i40] = 31;
                            }
                            break;
                        case 33:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 34:
                            if ((576460745995190271L & j2) != 0) {
                                if (i13 > 142) {
                                    i7 = 34;
                                    i6 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i6 = i13;
                                    i7 = 34;
                                }
                                u(i7, 35);
                                i13 = i6;
                            }
                            break;
                        case 35:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 37:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 38:
                            if (this.F == 123 && i13 > 143) {
                                i13 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 42:
                            if (this.F == 91) {
                                int i41 = this.u;
                                this.u = i41 + 1;
                                iArr3[i41] = 41;
                            }
                            break;
                        case 46:
                            if (this.F == 93 && i13 > 149) {
                                i13 = Opcodes.FCMPL;
                            }
                            break;
                        case 51:
                            if (this.F == 116) {
                                int i42 = this.u;
                                this.u = i42 + 1;
                                iArr3[i42] = 50;
                            }
                            break;
                        case 52:
                            if (this.F == 103) {
                                int i43 = this.u;
                                this.u = i43 + 1;
                                iArr3[i43] = 51;
                            }
                            break;
                        case 64:
                            if (this.F == 108) {
                                u(65, 67);
                            }
                            break;
                        case 65:
                            if (this.F == 116 && i13 > 115) {
                                i13 = 115;
                            }
                            break;
                        case 66:
                            if (this.F == 101 && i13 > 116) {
                                i13 = 116;
                            }
                            break;
                        case 67:
                        case 70:
                            if (this.F == 116) {
                                s(66);
                            }
                            break;
                        case 68:
                            if (this.F == 92) {
                                p(FileUtils.S_IRWXU, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME);
                            }
                            break;
                        case 69:
                            if (this.F == 108) {
                                s(65);
                            }
                            break;
                        case 71:
                            if (this.F == 108) {
                                int i44 = this.u;
                                this.u = i44 + 1;
                                iArr3[i44] = 70;
                            }
                            break;
                        case 72:
                            if (this.F == 116 && i13 > 117) {
                                i13 = 117;
                            }
                            break;
                        case 73:
                            if (this.F == 103) {
                                s(72);
                            }
                            break;
                        case 74:
                            if (this.F == 101 && i13 > 118) {
                                i13 = 118;
                            }
                            break;
                        case 75:
                        case 105:
                            if (this.F == 116) {
                                s(74);
                            }
                            break;
                        case 76:
                            if (this.F == 103) {
                                int i45 = this.u;
                                this.u = i45 + 1;
                                iArr3[i45] = 75;
                            }
                            break;
                        case 77:
                            if (this.F == 100 && i13 > 127) {
                                i13 = 127;
                            }
                            break;
                        case 78:
                            if (this.F == 110) {
                                int i46 = this.u;
                                this.u = i46 + 1;
                                iArr3[i46] = 77;
                            }
                            break;
                        case 79:
                            if (this.F == i17) {
                                int i47 = this.u;
                                this.u = i47 + 1;
                                iArr3[i47] = 78;
                            }
                            break;
                        case 82:
                            if (this.F == 116) {
                                int i48 = this.u;
                                this.u = i48 + 1;
                                iArr3[i48] = 81;
                            }
                            break;
                        case 83:
                            if (this.F == 108) {
                                int i49 = this.u;
                                this.u = i49 + 1;
                                iArr3[i49] = 82;
                            }
                            break;
                        case 85:
                            if (this.F == 116) {
                                int i50 = this.u;
                                this.u = i50 + 1;
                                iArr3[i50] = 84;
                            }
                            break;
                        case 86:
                            if (this.F == 108) {
                                int i51 = this.u;
                                this.u = i51 + 1;
                                iArr3[i51] = 85;
                            }
                            break;
                        case 88:
                            if (this.F == 116) {
                                int i52 = this.u;
                                this.u = i52 + 1;
                                iArr3[i52] = 87;
                            }
                            break;
                        case 89:
                            if (this.F == 103) {
                                int i53 = this.u;
                                this.u = i53 + 1;
                                iArr3[i53] = 88;
                            }
                            break;
                        case 92:
                            if (this.F == 116) {
                                int i54 = this.u;
                                this.u = i54 + 1;
                                iArr3[i54] = 91;
                            }
                            break;
                        case 93:
                            if (this.F == 103) {
                                int i55 = this.u;
                                this.u = i55 + 1;
                                iArr3[i55] = 92;
                            }
                            break;
                        case 96:
                            if (this.F == 112) {
                                int i56 = this.u;
                                this.u = i56 + 1;
                                iArr3[i56] = 95;
                            }
                            break;
                        case 97:
                            if (this.F == 109) {
                                int i57 = this.u;
                                this.u = i57 + 1;
                                iArr3[i57] = 96;
                            }
                            break;
                        case 98:
                            if (this.F == i17) {
                                int i58 = this.u;
                                this.u = i58 + 1;
                                iArr3[i58] = i17;
                            }
                            break;
                        case 101:
                            if (this.F == 112) {
                                int i59 = this.u;
                                this.u = i59 + 1;
                                iArr3[i59] = 100;
                            }
                            break;
                        case 102:
                            if (this.F == 109) {
                                int i60 = this.u;
                                this.u = i60 + 1;
                                iArr3[i60] = 101;
                            }
                            break;
                        case 103:
                            if (this.F == i17) {
                                int i61 = this.u;
                                this.u = i61 + 1;
                                iArr3[i61] = 102;
                            }
                            break;
                        case 104:
                            if (this.F == 103) {
                                u(72, 105);
                            }
                            break;
                        case 106:
                            if ((576460745995190271L & j2) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            } else if (this.F == 92) {
                                s(36);
                            }
                            break;
                    }
                    if (i14 != i12) {
                        i17 = 97;
                    }
                }
            } else {
                int i62 = i16 >> 8;
                int i63 = i62 >> 6;
                long j3 = 1 << (i62 & 63);
                int i64 = (i16 & 255) >> 6;
                long j4 = 1 << (i16 & 63);
                do {
                    i14--;
                    int i65 = this.A[i14];
                    if (i65 != 1) {
                        if (i65 != 6) {
                            if (i65 != 13) {
                                if (i65 != 21) {
                                    if (i65 != 24) {
                                        if (i65 == 34 || i65 == 106) {
                                            if (r(i62, i63, i64, j3, j4)) {
                                                if (i13 > 142) {
                                                    i4 = 34;
                                                    i3 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                } else {
                                                    i3 = i13;
                                                    i4 = 34;
                                                }
                                                u(i4, 35);
                                                i13 = i3;
                                            }
                                        } else if (i63 != 0) {
                                            int i66 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                        }
                                    } else if (q(i62, i63, i64, j3, j4)) {
                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                                    }
                                } else if (q(i62, i63, i64, j3, j4)) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                                }
                            } else if (q(i62, i63, i64, j3, j4)) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                        } else if (q(i62, i63, i64, j3, j4)) {
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                        }
                    } else if (r(i62, i63, i64, j3, j4)) {
                        if (i13 > 142) {
                            i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                        }
                        u(34, 35);
                    }
                } while (i14 != i12);
            }
            if (i13 != Integer.MAX_VALUE) {
                this.x = i13;
                this.w = i11;
                i13 = Integer.MAX_VALUE;
            }
            i11++;
            i14 = this.u;
            this.u = i12;
            i12 = 106 - i12;
            if (i14 == i12) {
                return i11;
            }
            try {
                this.F = this.y.l();
                i10 = 1;
            } catch (IOException unused) {
                return i11;
            }
        }
    }

    private void A0(Token token) {
        char cCharAt = token.image.charAt(0);
        if (this.j && !this.k) {
            this.i = cCharAt == '[';
        }
        boolean z = this.i;
        if (z && cCharAt == '<') {
            token.kind = 80;
        } else if (!z && cCharAt == '[') {
            token.kind = 80;
        } else {
            this.k = true;
            c(6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int B(int i, int i2) {
        int i3;
        this.u = 6;
        this.A[0] = i;
        int i4 = 1;
        int i5 = Integer.MAX_VALUE;
        int i6 = i2;
        int i7 = 1;
        int i8 = Integer.MAX_VALUE;
        int i9 = 0;
        while (true) {
            int i10 = this.v + i4;
            this.v = i10;
            if (i10 == i5) {
                a();
            }
            int i11 = this.F;
            if (i11 < 64) {
                long j = 1 << i11;
                while (true) {
                    int[] iArr = this.A;
                    i7--;
                    int i12 = iArr[i7];
                    if (i12 != 0) {
                        if (i12 != i4) {
                            if (i12 != 2) {
                                if (i12 == 3) {
                                    int i13 = this.F;
                                    if (i13 == 45) {
                                        int i14 = this.u;
                                        this.u = i14 + 1;
                                        iArr[i14] = 4;
                                    }
                                    if (i13 == 45) {
                                        int i15 = this.u;
                                        this.u = i15 + 1;
                                        iArr[i15] = 2;
                                    }
                                } else if (i12 == 5 && this.F == 45) {
                                    int i16 = this.u;
                                    this.u = i16 + 1;
                                    iArr[i16] = 4;
                                }
                            } else if (this.F == 62) {
                                i8 = 91;
                            }
                        } else if ((j & (-4611721202799476737L)) != 0) {
                            if (i8 > 87) {
                                i8 = 87;
                            }
                            s(0);
                        } else if (this.F == 45) {
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND, MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND);
                        }
                    } else if ((j & (-4611721202799476737L)) != 0) {
                        s(0);
                        i8 = 87;
                    }
                    if (i7 == i9) {
                        break;
                    }
                    i4 = 1;
                }
            } else if (i11 < 128) {
                long j2 = 1 << (i11 & 63);
                do {
                    i7--;
                    int i17 = this.A[i7];
                    if (i17 == 0 || i17 == 1) {
                        if (((-536870913) & j2) != 0) {
                            s(0);
                            i8 = 87;
                        }
                    } else if (i17 == 4 && this.F == 93) {
                        i8 = 91;
                    }
                } while (i7 != i9);
            } else {
                int i18 = i11 >> 8;
                int i19 = i18 >> 6;
                long j3 = 1 << (i18 & 63);
                int i20 = (i11 & 255) >> 6;
                long j4 = 1 << (i11 & 63);
                do {
                    i7--;
                    int i21 = this.A[i7];
                    if (i21 == 0 || i21 == 1) {
                        if (q(i18, i19, i20, j3, j4)) {
                            if (i8 > 87) {
                                i8 = 87;
                            }
                            s(0);
                        }
                    } else if (i19 != 0) {
                        int i22 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    }
                } while (i7 != i9);
                i3 = Integer.MAX_VALUE;
                if (i8 != i3) {
                    this.x = i8;
                    this.w = i6;
                    i8 = Integer.MAX_VALUE;
                }
                i6++;
                i7 = this.u;
                this.u = i9;
                i9 = 6 - i9;
                if (i7 != i9) {
                    return i6;
                }
                try {
                    this.F = this.y.l();
                    i4 = 1;
                    i5 = Integer.MAX_VALUE;
                } catch (IOException unused) {
                    return i6;
                }
            }
            i3 = Integer.MAX_VALUE;
            if (i8 != i3) {
            }
            i6++;
            i7 = this.u;
            this.u = i9;
            i9 = 6 - i9;
            if (i7 != i9) {
            }
        }
    }

    private void B0(Token token) {
        char cCharAt = token.image.charAt(0);
        boolean z = this.i;
        if (z && cCharAt == '<') {
            token.kind = 80;
        } else {
            if (z || cCharAt != '[') {
                return;
            }
            token.kind = 80;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x045d A[LOOP:1: B:9:0x003c->B:299:0x045d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x09d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int C(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        this.u = 100;
        this.A[0] = i;
        int i7 = 1;
        int i8 = i2;
        int i9 = 0;
        int i10 = Integer.MAX_VALUE;
        int i11 = 1;
        while (true) {
            int i12 = this.v + i7;
            this.v = i12;
            if (i12 == Integer.MAX_VALUE) {
                a();
            }
            int i13 = this.F;
            if (i13 < 64) {
                long j = 1 << i13;
                while (true) {
                    int[] iArr = this.A;
                    i11--;
                    int i14 = iArr[i11];
                    if (i14 != 0) {
                        if (i14 != i7) {
                            if (i14 != 28) {
                                if (i14 == 29) {
                                    if ((j & 287948969894477824L) != 0) {
                                        if (i10 > 142) {
                                            i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                        }
                                        u(29, 30);
                                    }
                                } else if (i14 != 74) {
                                    if (i14 != 75) {
                                        switch (i14) {
                                            case 4:
                                                if ((j & 287948901175001088L) != 0) {
                                                    t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                                                }
                                                break;
                                            case 5:
                                                if (this.F == 34 && i10 > 93) {
                                                    i10 = 93;
                                                }
                                                break;
                                            case 6:
                                                if ((j & 2305843576149377024L) != 0) {
                                                    t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                                                }
                                                break;
                                            case 7:
                                                if (this.F == 39) {
                                                    t(414, 416);
                                                }
                                                break;
                                            case 8:
                                                if ((j & (-549755813889L)) != 0) {
                                                    t(414, 416);
                                                }
                                                break;
                                            default:
                                                switch (i14) {
                                                    case 11:
                                                        if ((j & 287948901175001088L) != 0) {
                                                            t(414, 416);
                                                        }
                                                        break;
                                                    case 12:
                                                        if (this.F == 39 && i10 > 93) {
                                                        }
                                                        break;
                                                    case 13:
                                                        if ((j & 2305843576149377024L) != 0) {
                                                            t(414, 416);
                                                        }
                                                        break;
                                                    default:
                                                        switch (i14) {
                                                            case 15:
                                                                if (this.F == 34) {
                                                                    u(16, 17);
                                                                }
                                                                break;
                                                            case 16:
                                                                if ((j & (-17179869185L)) != 0) {
                                                                    u(16, 17);
                                                                }
                                                                break;
                                                            case 17:
                                                                if (this.F == 34 && i10 > 94) {
                                                                    i10 = 94;
                                                                }
                                                                break;
                                                            case 18:
                                                                if (this.F == 39) {
                                                                    u(19, 20);
                                                                }
                                                                break;
                                                            case 19:
                                                                if ((j & (-549755813889L)) != 0) {
                                                                    u(19, 20);
                                                                }
                                                                break;
                                                            case 20:
                                                                if (this.F == 39 && i10 > 94) {
                                                                }
                                                                break;
                                                            case 21:
                                                                if (this.F == 60 && i10 > 115) {
                                                                    i10 = 115;
                                                                }
                                                                break;
                                                            case 22:
                                                                if (this.F == 61 && i10 > 116) {
                                                                    i10 = 116;
                                                                }
                                                                break;
                                                            case 23:
                                                                if (this.F == 60) {
                                                                    s(22);
                                                                }
                                                                break;
                                                            default:
                                                                switch (i14) {
                                                                    case 31:
                                                                        if ((j & 288335929267978240L) != 0) {
                                                                            if (i10 > 142) {
                                                                                i6 = 30;
                                                                                i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                                            } else {
                                                                                i6 = 30;
                                                                            }
                                                                            u(29, i6);
                                                                        }
                                                                        break;
                                                                    case 47:
                                                                        if (this.F == 38) {
                                                                            int i15 = this.u;
                                                                            this.u = i15 + 1;
                                                                            iArr[i15] = 46;
                                                                        }
                                                                        break;
                                                                    case 48:
                                                                        if (this.F == 46) {
                                                                            p(TTAdConstant.INTERACTION_TYPE_CODE, TTAdConstant.IMAGE_LIST_CODE);
                                                                        }
                                                                        break;
                                                                    case 49:
                                                                        int i16 = this.F;
                                                                        if (i16 != 33 ? !(i16 != 60 || i10 <= 101) : i10 > 101) {
                                                                            i10 = 101;
                                                                        }
                                                                        break;
                                                                    case 50:
                                                                        int i17 = this.F;
                                                                        if (i17 == 46) {
                                                                            int i18 = this.u;
                                                                            this.u = i18 + 1;
                                                                            iArr[i18] = 51;
                                                                        }
                                                                        if (i17 == 46) {
                                                                            int i19 = this.u;
                                                                            this.u = i19 + 1;
                                                                            iArr[i19] = 49;
                                                                        }
                                                                        break;
                                                                    case 51:
                                                                        if (this.F == 33 && i10 > 101) {
                                                                        }
                                                                        break;
                                                                    case 52:
                                                                        if (this.F == 46) {
                                                                            int i20 = this.u;
                                                                            this.u = i20 + 1;
                                                                            iArr[i20] = 51;
                                                                        }
                                                                        break;
                                                                    case 53:
                                                                        if ((j & 287948901175001088L) != 0) {
                                                                            if (i10 > 97) {
                                                                                i10 = 97;
                                                                            }
                                                                            t(399, 401);
                                                                        }
                                                                        break;
                                                                    case 54:
                                                                        if ((j & 287948901175001088L) != 0) {
                                                                            if (i10 > 97) {
                                                                                i10 = 97;
                                                                            }
                                                                            s(54);
                                                                        }
                                                                        break;
                                                                    case 55:
                                                                        if ((j & 287948901175001088L) != 0) {
                                                                            u(55, 56);
                                                                        }
                                                                        break;
                                                                    case 56:
                                                                        if (this.F == 46) {
                                                                            s(57);
                                                                        }
                                                                        break;
                                                                    case 57:
                                                                        if ((j & 287948901175001088L) != 0) {
                                                                            if (i10 > 98) {
                                                                                i10 = 98;
                                                                            }
                                                                            s(57);
                                                                        }
                                                                        break;
                                                                    case 78:
                                                                        if (this.F == 59) {
                                                                            s(22);
                                                                        }
                                                                        break;
                                                                    case 81:
                                                                        if (this.F == 59 && i10 > 117) {
                                                                            i10 = 117;
                                                                        }
                                                                        break;
                                                                    case 84:
                                                                        if (this.F == 61 && i10 > 118) {
                                                                            i10 = 118;
                                                                        }
                                                                        break;
                                                                    case 85:
                                                                        if (this.F == 59) {
                                                                            int i21 = this.u;
                                                                            this.u = i21 + 1;
                                                                            iArr[i21] = 84;
                                                                        }
                                                                        break;
                                                                    case 88:
                                                                        break;
                                                                    case 89:
                                                                        if (this.F == 59 && i10 > 127) {
                                                                            i10 = 127;
                                                                        }
                                                                        break;
                                                                    case 93:
                                                                        if (this.F == 38) {
                                                                            int i22 = this.u;
                                                                            this.u = i22 + 1;
                                                                            iArr[i22] = 92;
                                                                        }
                                                                        break;
                                                                    case 94:
                                                                        if (this.F == 59) {
                                                                            int i23 = this.u;
                                                                            this.u = i23 + 1;
                                                                            iArr[i23] = 93;
                                                                        }
                                                                        break;
                                                                    case 100:
                                                                        break;
                                                                    default:
                                                                        switch (i14) {
                                                                            case 34:
                                                                                if (this.F == 36) {
                                                                                    s(33);
                                                                                }
                                                                                break;
                                                                            case 35:
                                                                                if (this.F == 35) {
                                                                                    s(33);
                                                                                }
                                                                                break;
                                                                            case 36:
                                                                                if (this.F == 61 && i10 > 143) {
                                                                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                                                                                }
                                                                                break;
                                                                            default:
                                                                                switch (i14) {
                                                                                    case 38:
                                                                                        if ((j & 4294977024L) != 0) {
                                                                                            if (i10 > 152) {
                                                                                                i10 = MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF;
                                                                                            }
                                                                                            s(38);
                                                                                        }
                                                                                        break;
                                                                                    case 39:
                                                                                        if (this.F == 47) {
                                                                                            p(TTAdConstant.IMAGE_URL_CODE, TTAdConstant.VIDEO_INFO_CODE);
                                                                                        }
                                                                                        break;
                                                                                    case 40:
                                                                                        if (this.F == 62 && i10 > 149) {
                                                                                            i10 = Opcodes.FCMPL;
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        switch (i14) {
                                                                                            case 42:
                                                                                                if (this.F == 45) {
                                                                                                    p(TTAdConstant.IMAGE_LIST_SIZE_CODE, TTAdConstant.IMAGE_CODE);
                                                                                                }
                                                                                                break;
                                                                                            case 43:
                                                                                                int i24 = this.F;
                                                                                                if (i24 == 38) {
                                                                                                    int i25 = this.u;
                                                                                                    this.u = i25 + 1;
                                                                                                    iArr[i25] = 46;
                                                                                                } else if (i24 == 62 && i10 > 119) {
                                                                                                    i10 = 119;
                                                                                                }
                                                                                                break;
                                                                                            case 44:
                                                                                                if (this.F == 59 && i10 > 119) {
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                            case 24:
                                                                if (this.F == 38 && i10 > 127) {
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (this.F == 59 && i10 > 115) {
                                    }
                                } else if (this.F == 38) {
                                    p(402, 407);
                                }
                            } else if (this.F == 36) {
                                if (i10 > 142) {
                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(29, 30);
                            }
                        } else if ((j & (-17179869185L)) != 0) {
                            t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                        }
                        if (i11 == i9) {
                            i7 = 1;
                        }
                    } else {
                        if ((j & 287948901175001088L) != 0) {
                            if (i10 > 97) {
                                i10 = 97;
                            }
                            t(399, 401);
                        } else if ((j & 4294977024L) != 0) {
                            if (i10 > 152) {
                                i10 = MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF;
                            }
                            s(38);
                        } else {
                            int i26 = this.F;
                            if (i26 == 38) {
                                p(402, 407);
                            } else if (i26 == 46) {
                                p(TTAdConstant.INTERACTION_TYPE_CODE, TTAdConstant.IMAGE_LIST_CODE);
                            } else if (i26 == 45) {
                                p(TTAdConstant.IMAGE_LIST_SIZE_CODE, TTAdConstant.IMAGE_CODE);
                            } else if (i26 == 47) {
                                p(TTAdConstant.IMAGE_URL_CODE, TTAdConstant.VIDEO_INFO_CODE);
                            } else if (i26 == 35 || i26 == 36) {
                                s(33);
                            } else if (i26 == 60) {
                                s(22);
                            } else if (i26 == 39) {
                                t(414, 416);
                            } else if (i26 == 34) {
                                t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                            }
                        }
                        int i27 = this.F;
                        if (i27 == 36) {
                            if (i10 > 142) {
                                i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                            }
                            u(29, 30);
                        } else if (i27 == 38) {
                            if (i10 > 127) {
                            }
                        } else if (i27 == 60 && i10 > 115) {
                        }
                        if (i11 == i9) {
                        }
                    }
                }
            } else if (i13 < 128) {
                long j2 = 1 << (i13 & 63);
                do {
                    int[] iArr2 = this.A;
                    i11--;
                    switch (iArr2[i11]) {
                        case 0:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i10 > 142) {
                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(29, 30);
                            } else {
                                int i28 = this.F;
                                if (i28 == 92) {
                                    p(FlowControl.STATUS_FLOW_CTRL_ALL, 424);
                                } else if (i28 == 91) {
                                    int i29 = this.u;
                                    this.u = i29 + 1;
                                    iArr2[i29] = 36;
                                } else if (i28 == 124) {
                                    int i30 = this.u;
                                    this.u = i30 + 1;
                                    iArr2[i30] = 26;
                                }
                            }
                            int i31 = this.F;
                            if (i31 == 103) {
                                u(66, 99);
                            } else if (i31 == 108) {
                                u(59, 61);
                            } else if (i31 == 92) {
                                s(31);
                            } else if (i31 != 124) {
                                if (i31 == 114) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS);
                                }
                            } else if (i10 > 128) {
                                i10 = 128;
                            }
                            break;
                        case 1:
                            if ((j2 & (-268435457)) != 0) {
                                t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                            }
                            break;
                        case 2:
                            if (this.F == 92) {
                                p(425, 426);
                            }
                            break;
                        case 3:
                            if (this.F == 120) {
                                int i32 = this.u;
                                this.u = i32 + 1;
                                iArr2[i32] = 4;
                            }
                            break;
                        case 4:
                            if ((j2 & 541165879422L) != 0) {
                                t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                            }
                            break;
                        case 6:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                            }
                            break;
                        case 8:
                            if ((j2 & (-268435457)) != 0) {
                                t(414, 416);
                            }
                            break;
                        case 9:
                            if (this.F == 92) {
                                p(427, 428);
                            }
                            break;
                        case 10:
                            if (this.F == 120) {
                                int i33 = this.u;
                                this.u = i33 + 1;
                                iArr2[i33] = 11;
                            }
                            break;
                        case 11:
                            if ((j2 & 541165879422L) != 0) {
                                t(414, 416);
                            }
                            break;
                        case 13:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(414, 416);
                            }
                            break;
                        case 14:
                            if (this.F == 114) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS);
                            }
                            break;
                        case 16:
                            p(429, 430);
                            break;
                        case 19:
                            p(431, 432);
                            break;
                        case 25:
                        case 26:
                            if (this.F == 124 && i10 > 128) {
                                i10 = 128;
                            }
                            break;
                        case 27:
                            if (this.F == 124) {
                                int i34 = this.u;
                                this.u = i34 + 1;
                                iArr2[i34] = 26;
                            }
                            break;
                        case 28:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i10 > 142) {
                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(29, 30);
                            }
                            break;
                        case 29:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i10 > 142) {
                                    i4 = 30;
                                    i3 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i3 = i10;
                                    i4 = 30;
                                }
                                u(29, i4);
                                i10 = i3;
                            }
                            break;
                        case 30:
                            if (this.F == 92) {
                                s(31);
                            }
                            break;
                        case 32:
                            if (this.F == 92) {
                                s(31);
                            }
                            break;
                        case 33:
                            if (this.F == 123 && i10 > 143) {
                                i10 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 37:
                            if (this.F == 91) {
                                int i35 = this.u;
                                this.u = i35 + 1;
                                iArr2[i35] = 36;
                            }
                            break;
                        case 40:
                            if (this.F == 93 && i10 > 149) {
                                i10 = Opcodes.FCMPL;
                            }
                            break;
                        case 45:
                            if (this.F == 116) {
                                int i36 = this.u;
                                this.u = i36 + 1;
                                iArr2[i36] = 44;
                            }
                            break;
                        case 46:
                            if (this.F == 103) {
                                int i37 = this.u;
                                this.u = i37 + 1;
                                iArr2[i37] = 45;
                            }
                            break;
                        case 58:
                            if (this.F == 108) {
                                u(59, 61);
                            }
                            break;
                        case 59:
                            if (this.F == 116 && i10 > 115) {
                                i10 = 115;
                            }
                            break;
                        case 60:
                            if (this.F == 101 && i10 > 116) {
                                i10 = 116;
                            }
                            break;
                        case 61:
                        case 64:
                            if (this.F == 116) {
                                s(60);
                            }
                            break;
                        case 62:
                            if (this.F == 92) {
                                p(FlowControl.STATUS_FLOW_CTRL_ALL, 424);
                            }
                            break;
                        case 63:
                            if (this.F == 108) {
                                s(59);
                            }
                            break;
                        case 65:
                            if (this.F == 108) {
                                int i38 = this.u;
                                this.u = i38 + 1;
                                iArr2[i38] = 64;
                            }
                            break;
                        case 66:
                            if (this.F == 116 && i10 > 117) {
                                i10 = 117;
                            }
                            break;
                        case 67:
                            if (this.F == 103) {
                                s(66);
                            }
                            break;
                        case 68:
                            if (this.F == 101 && i10 > 118) {
                                i10 = 118;
                            }
                            break;
                        case 69:
                        case 99:
                            if (this.F == 116) {
                                s(68);
                            }
                            break;
                        case 70:
                            if (this.F == 103) {
                                int i39 = this.u;
                                this.u = i39 + 1;
                                iArr2[i39] = 69;
                            }
                            break;
                        case 71:
                            if (this.F == 100 && i10 > 127) {
                                i10 = 127;
                            }
                            break;
                        case 72:
                            if (this.F == 110) {
                                int i40 = this.u;
                                this.u = i40 + 1;
                                iArr2[i40] = 71;
                            }
                            break;
                        case 73:
                            if (this.F == 97) {
                                int i41 = this.u;
                                this.u = i41 + 1;
                                iArr2[i41] = 72;
                            }
                            break;
                        case 76:
                            if (this.F == 116) {
                                int i42 = this.u;
                                this.u = i42 + 1;
                                iArr2[i42] = 75;
                            }
                            break;
                        case 77:
                            if (this.F == 108) {
                                int i43 = this.u;
                                this.u = i43 + 1;
                                iArr2[i43] = 76;
                            }
                            break;
                        case 79:
                            if (this.F == 116) {
                                int i44 = this.u;
                                this.u = i44 + 1;
                                iArr2[i44] = 78;
                            }
                            break;
                        case 80:
                            if (this.F == 108) {
                                int i45 = this.u;
                                this.u = i45 + 1;
                                iArr2[i45] = 79;
                            }
                            break;
                        case 82:
                            if (this.F == 116) {
                                int i46 = this.u;
                                this.u = i46 + 1;
                                iArr2[i46] = 81;
                            }
                            break;
                        case 83:
                            if (this.F == 103) {
                                int i47 = this.u;
                                this.u = i47 + 1;
                                iArr2[i47] = 82;
                            }
                            break;
                        case 86:
                            if (this.F == 116) {
                                int i48 = this.u;
                                this.u = i48 + 1;
                                iArr2[i48] = 85;
                            }
                            break;
                        case 87:
                            if (this.F == 103) {
                                int i49 = this.u;
                                this.u = i49 + 1;
                                iArr2[i49] = 86;
                            }
                            break;
                        case 90:
                            if (this.F == 112) {
                                int i50 = this.u;
                                this.u = i50 + 1;
                                iArr2[i50] = 89;
                            }
                            break;
                        case 91:
                            if (this.F == 109) {
                                int i51 = this.u;
                                this.u = i51 + 1;
                                iArr2[i51] = 90;
                            }
                            break;
                        case 92:
                            if (this.F == 97) {
                                int i52 = this.u;
                                this.u = i52 + 1;
                                iArr2[i52] = 91;
                            }
                            break;
                        case 95:
                            if (this.F == 112) {
                                int i53 = this.u;
                                this.u = i53 + 1;
                                iArr2[i53] = 94;
                            }
                            break;
                        case 96:
                            if (this.F == 109) {
                                int i54 = this.u;
                                this.u = i54 + 1;
                                iArr2[i54] = 95;
                            }
                            break;
                        case 97:
                            if (this.F == 97) {
                                int i55 = this.u;
                                this.u = i55 + 1;
                                iArr2[i55] = 96;
                            }
                            break;
                        case 98:
                            if (this.F == 103) {
                                u(66, 99);
                            }
                            break;
                        case 100:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i10 > 142) {
                                    i5 = 30;
                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i5 = 30;
                                }
                                u(29, i5);
                            } else if (this.F == 92) {
                                s(31);
                            }
                            break;
                    }
                } while (i11 != i9);
            } else {
                int i56 = i13 >> 8;
                int i57 = i56 >> 6;
                long j3 = 1 << (i56 & 63);
                int i58 = (i13 & 255) >> 6;
                long j4 = 1 << (i13 & 63);
                do {
                    i11--;
                    int i59 = this.A[i11];
                    if (i59 != 0) {
                        if (i59 != 1) {
                            if (i59 != 8) {
                                if (i59 != 16) {
                                    if (i59 != 19) {
                                        if (i59 == 29 || i59 == 100) {
                                            if (r(i56, i57, i58, j3, j4)) {
                                                if (i10 > 142) {
                                                    i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                }
                                                u(29, 30);
                                            }
                                        } else if (i57 != 0) {
                                            int i60 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                        }
                                    } else if (q(i56, i57, i58, j3, j4)) {
                                        p(431, 432);
                                    }
                                } else if (q(i56, i57, i58, j3, j4)) {
                                    p(429, 430);
                                }
                            } else if (q(i56, i57, i58, j3, j4)) {
                                p(414, 416);
                            }
                        } else if (q(i56, i57, i58, j3, j4)) {
                            p(TTAdConstant.LIVE_FEED_URL_CODE, 419);
                        }
                    } else if (r(i56, i57, i58, j3, j4)) {
                        if (i10 > 142) {
                            i10 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                        }
                        u(29, 30);
                    }
                } while (i11 != i9);
            }
            if (i10 != Integer.MAX_VALUE) {
                this.x = i10;
                this.w = i8;
                i10 = Integer.MAX_VALUE;
            }
            i8++;
            i11 = this.u;
            this.u = i9;
            i9 = 100 - i9;
            if (i11 == i9) {
                return i8;
            }
            try {
                this.F = this.y.l();
                i7 = 1;
            } catch (IOException unused) {
                return i8;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int D(int i, int i2) {
        int i3;
        this.u = 13;
        int i4 = 0;
        this.A[0] = i;
        int i5 = Integer.MAX_VALUE;
        int i6 = i2;
        int i7 = 1;
        int i8 = Integer.MAX_VALUE;
        int i9 = 0;
        while (true) {
            int i10 = this.v + 1;
            this.v = i10;
            if (i10 == i5) {
                a();
            }
            int i11 = this.F;
            int i12 = 11;
            if (i11 < 64) {
                long j = 1 << i11;
                do {
                    int[] iArr = this.A;
                    i7--;
                    switch (iArr[i7]) {
                        case 0:
                            if ((j & (-1152956688978935809L)) != 0) {
                                if (i8 > 156) {
                                    i8 = 156;
                                }
                                s(6);
                            } else if ((j & 1152956688978935808L) != 0 && i8 > 157) {
                                i8 = 157;
                            }
                            int i13 = this.F;
                            if (i13 == 45) {
                                p(i4, 1);
                            } else if (i13 == 60) {
                                int[] iArr2 = this.A;
                                int i14 = this.u;
                                this.u = i14 + 1;
                                iArr2[i14] = 1;
                            }
                            break;
                        case 1:
                            if (this.F == 47) {
                                u(2, 3);
                            }
                            break;
                        case 2:
                            if (this.F == 35) {
                                s(3);
                            }
                            break;
                        case 4:
                            if ((j & 4294977024L) != 0) {
                                p(2, 3);
                            }
                            break;
                        case 5:
                            if (this.F == 62 && i8 > 155) {
                                i8 = 155;
                            }
                            break;
                        case 6:
                            if ((j & (-1152956688978935809L)) != 0) {
                                if (i8 > 156) {
                                    i8 = 156;
                                }
                                s(6);
                            }
                            break;
                        case 7:
                            if ((j & 1152956688978935808L) != 0 && i8 > 157) {
                                i8 = 157;
                            }
                            break;
                        case 8:
                            if (this.F == 45) {
                                p(i4, 1);
                            }
                            break;
                        case 9:
                            if (this.F == 62 && i8 > 154) {
                                i8 = 154;
                            }
                            break;
                        case 10:
                            if (this.F == 45) {
                                int i15 = this.u;
                                this.u = i15 + 1;
                                iArr[i15] = 9;
                            }
                            break;
                        case 12:
                            if (this.F == 45) {
                                int i16 = this.u;
                                this.u = i16 + 1;
                                iArr[i16] = 11;
                            }
                            break;
                    }
                } while (i7 != i9);
            } else if (i11 < 128) {
                long j2 = 1 << (i11 & 63);
                while (true) {
                    i7--;
                    int i17 = this.A[i7];
                    if (i17 == 0) {
                        if (((-134217729) & j2) != 0) {
                            if (i8 > 156) {
                                i8 = 156;
                            }
                            s(6);
                        } else if (this.F == 91 && i8 > 157) {
                            i8 = 157;
                        }
                        if (this.F == 91) {
                            int[] iArr3 = this.A;
                            int i18 = this.u;
                            this.u = i18 + 1;
                            iArr3[i18] = 1;
                        }
                    } else if (i17 != 3) {
                        if (i17 != i12) {
                            if (i17 != 5) {
                                if (i17 != 6) {
                                    if (i17 == 7 && this.F == 91 && i8 > 157) {
                                        i8 = 157;
                                    }
                                } else if ((j2 & (-134217729)) != 0) {
                                    if (i8 > 156) {
                                        i3 = 6;
                                        i8 = 156;
                                    } else {
                                        i3 = 6;
                                    }
                                    s(i3);
                                }
                            } else if (this.F == 93 && i8 > 155) {
                                i8 = 155;
                            }
                        } else if (this.F == 93 && i8 > 154) {
                            i8 = 154;
                        }
                    } else if ((576460743847706622L & j2) != 0) {
                        p(4, 6);
                    }
                    if (i7 != i9) {
                        i12 = 11;
                    }
                }
            } else {
                int i19 = i11 >> 8;
                int i20 = i19 >> 6;
                long j3 = 1 << (i19 & 63);
                int i21 = 6;
                int i22 = (i11 & 255) >> 6;
                long j4 = 1 << (i11 & 63);
                do {
                    i7--;
                    int i23 = this.A[i7];
                    if (i23 == 0 || i23 == i21) {
                        if (q(i19, i20, i22, j3, j4)) {
                            if (i8 > 156) {
                                i8 = 156;
                            }
                            i21 = 6;
                            s(6);
                        }
                    } else if (i20 != 0) {
                        int i24 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    }
                    i21 = 6;
                } while (i7 != i9);
            }
            if (i8 != Integer.MAX_VALUE) {
                this.x = i8;
                this.w = i6;
                i8 = Integer.MAX_VALUE;
            }
            i6++;
            i7 = this.u;
            this.u = i9;
            i9 = 13 - i9;
            if (i7 == i9) {
                return i6;
            }
            try {
                this.F = this.y.l();
                i4 = 0;
                i5 = Integer.MAX_VALUE;
            } catch (IOException unused) {
                return i6;
            }
        }
    }

    private int E() {
        int i = this.F;
        return i != 35 ? i != 36 ? i != 91 ? w(2, 0) : M(1048576L) : M(PlaybackStateCompat.ACTION_SET_REPEAT_MODE) : M(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
    }

    private int F() {
        int i = this.F;
        return i != 35 ? i != 36 ? i != 91 ? x(2, 0) : N(1048576L) : N(PlaybackStateCompat.ACTION_SET_REPEAT_MODE) : N(PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED);
    }

    private int G() {
        int i = this.F;
        if (i == 33) {
            this.x = 129;
            return O(8796093022208L, 0L);
        }
        if (i == 37) {
            this.x = 126;
            return O(281474976710656L, 0L);
        }
        if (i == 91) {
            return e0(0, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 2);
        }
        if (i == 93) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        }
        if (i == 97) {
            return O(0L, 4096L);
        }
        if (i == 102) {
            return O(2147483648L, 0L);
        }
        if (i == 105) {
            return O(0L, 2048L);
        }
        if (i == 123) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        }
        if (i == 125) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        }
        if (i == 58) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
        }
        if (i == 59) {
            return p0(0, 131);
        }
        if (i == 116) {
            return O(4294967296L, 0L);
        }
        if (i == 117) {
            return O(0L, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
        }
        switch (i) {
            case 40:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            case 41:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            case 42:
                this.x = 122;
                return O(576531121047601152L, 0L);
            case 43:
                this.x = 120;
                return O(580542139465728L, 0L);
            case 44:
                return p0(0, 130);
            case 45:
                this.x = 121;
                return O(1161084278931456L, 0L);
            case 46:
                this.x = 99;
                return O(1152921848204230656L, 0L);
            case 47:
                this.x = 125;
                return O(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.x = 105;
                        return O(4398046511104L, 0L);
                    case 62:
                        return p0(0, 148);
                    case 63:
                        this.x = 103;
                        return O(1099511627776L, 0L);
                    default:
                        return y(1, 0);
                }
        }
    }

    private int H() {
        int i = this.F;
        if (i == 33) {
            this.x = 129;
            return P(8796093022208L, 0L);
        }
        if (i == 37) {
            this.x = 126;
            return P(281474976710656L, 0L);
        }
        if (i == 91) {
            return f0(0, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 2);
        }
        if (i == 93) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        }
        if (i == 97) {
            return P(0L, 4096L);
        }
        if (i == 102) {
            return P(2147483648L, 0L);
        }
        if (i == 105) {
            return P(0L, 2048L);
        }
        if (i == 123) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        }
        if (i == 125) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        }
        if (i == 58) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
        }
        if (i == 59) {
            return p0(0, 131);
        }
        if (i == 116) {
            return P(4294967296L, 0L);
        }
        if (i == 117) {
            return P(0L, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
        }
        switch (i) {
            case 40:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            case 41:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            case 42:
                this.x = 122;
                return P(576531121047601152L, 0L);
            case 43:
                this.x = 120;
                return P(580542139465728L, 0L);
            case 44:
                return p0(0, 130);
            case 45:
                this.x = 121;
                return P(1161084278931456L, 0L);
            case 46:
                this.x = 99;
                return P(1152921848204230656L, 0L);
            case 47:
                this.x = 125;
                return P(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.x = 105;
                        return P(4398046511104L, 0L);
                    case 62:
                        this.x = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
                        return P(0L, 8388608L);
                    case 63:
                        this.x = 103;
                        return P(1099511627776L, 0L);
                    default:
                        return z(1, 0);
                }
        }
    }

    private int I() {
        int i = this.F;
        if (i == 33) {
            this.x = 129;
            return Q(8796093022208L, 0L);
        }
        if (i == 37) {
            this.x = 126;
            return Q(281474976710656L, 0L);
        }
        if (i == 91) {
            return g0(0, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 2);
        }
        if (i == 93) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        }
        if (i == 97) {
            return Q(0L, 4096L);
        }
        if (i == 102) {
            return Q(2147483648L, 0L);
        }
        if (i == 105) {
            return Q(0L, 2048L);
        }
        if (i == 123) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        }
        if (i == 125) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        }
        if (i == 58) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
        }
        if (i == 59) {
            return p0(0, 131);
        }
        if (i == 116) {
            return Q(4294967296L, 0L);
        }
        if (i == 117) {
            return Q(0L, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
        }
        switch (i) {
            case 40:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            case 41:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            case 42:
                this.x = 122;
                return Q(576531121047601152L, 0L);
            case 43:
                this.x = 120;
                return Q(580542139465728L, 0L);
            case 44:
                return p0(0, 130);
            case 45:
                this.x = 121;
                return Q(1161084278931456L, 0L);
            case 46:
                this.x = 99;
                return Q(1152921848204230656L, 0L);
            case 47:
                this.x = 125;
                return Q(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.x = 105;
                        return Q(4398046511104L, 0L);
                    case 62:
                        return p0(0, 148);
                    case 63:
                        this.x = 103;
                        return Q(1099511627776L, 0L);
                    default:
                        return A(1, 0);
                }
        }
    }

    private int J() {
        return this.F != 45 ? B(1, 0) : h0(0, 90, 3);
    }

    private int K() {
        int i = this.F;
        if (i == 33) {
            this.x = 129;
            return R(8796093022208L, 0L);
        }
        if (i == 37) {
            this.x = 126;
            return R(281474976710656L, 0L);
        }
        if (i == 91) {
            return i0(0, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 36);
        }
        if (i == 93) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        }
        if (i == 97) {
            return R(0L, 4096L);
        }
        if (i == 102) {
            return R(2147483648L, 0L);
        }
        if (i == 105) {
            return R(0L, 2048L);
        }
        if (i == 123) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        }
        if (i == 125) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        }
        if (i == 58) {
            return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
        }
        if (i == 59) {
            return p0(0, 131);
        }
        if (i == 116) {
            return R(4294967296L, 0L);
        }
        if (i == 117) {
            return R(0L, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
        }
        switch (i) {
            case 40:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            case 41:
                return p0(0, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            case 42:
                this.x = 122;
                return R(576531121047601152L, 0L);
            case 43:
                this.x = 120;
                return R(580542139465728L, 0L);
            case 44:
                return p0(0, 130);
            case 45:
                this.x = 121;
                return R(1161084278931456L, 0L);
            case 46:
                this.x = 99;
                return R(1152921848204230656L, 0L);
            case 47:
                this.x = 125;
                return R(140737488355328L, 0L);
            default:
                switch (i) {
                    case 61:
                        this.x = 105;
                        return R(4398046511104L, 0L);
                    case 62:
                        return p0(0, 148);
                    case 63:
                        this.x = 103;
                        return R(1099511627776L, 0L);
                    default:
                        return C(0, 0);
                }
        }
    }

    private int L() {
        return D(0, 0);
    }

    private int M(long j) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '=') {
                if (cL == '{') {
                    if ((PlaybackStateCompat.ACTION_SET_REPEAT_MODE & j) != 0) {
                        return p0(1, 82);
                    }
                    if ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED & j) != 0) {
                        return p0(1, 83);
                    }
                }
            } else if ((1048576 & j) != 0) {
                return p0(1, 84);
            }
            return j0(0, 0L, j);
        } catch (IOException unused) {
            q0(0, 0L, j);
            return 1;
        }
    }

    private int N(long j) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '=') {
                if (cL == '{') {
                    if ((PlaybackStateCompat.ACTION_SET_REPEAT_MODE & j) != 0) {
                        return p0(1, 82);
                    }
                    if ((PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED & j) != 0) {
                        return p0(1, 83);
                    }
                }
            } else if ((1048576 & j) != 0) {
                return p0(1, 84);
            }
            return k0(0, 0L, j);
        } catch (IOException unused) {
            r0(0, 0L, j);
            return 1;
        }
    }

    private int O(long j, long j2) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '+') {
                    if (cL != '-') {
                        if (cL == '.') {
                            if ((68719476736L & j) != 0) {
                                this.x = 100;
                                this.w = 1;
                            }
                            return S(j, 1152921779484753920L, j2, 0L);
                        }
                        if (cL != '=') {
                            if (cL != '?') {
                                if (cL == 'a') {
                                    return S(j, 2147483648L, j2, 0L);
                                }
                                if (cL != 'n') {
                                    if (cL == 'r') {
                                        return S(j, 4294967296L, j2, 0L);
                                    }
                                    if (cL == 's') {
                                        return (4096 & j2) != 0 ? e0(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, 104) : S(j, 0L, j2, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                    }
                                } else if ((2048 & j2) != 0) {
                                    return e0(1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 104);
                                }
                            } else if ((1099511627776L & j) != 0) {
                                return p0(1, 104);
                            }
                        } else {
                            if ((4398046511104L & j) != 0) {
                                return p0(1, 106);
                            }
                            if ((8796093022208L & j) != 0) {
                                return p0(1, 107);
                            }
                            if ((17592186044416L & j) != 0) {
                                return p0(1, 108);
                            }
                            if ((35184372088832L & j) != 0) {
                                return p0(1, 109);
                            }
                            if ((70368744177664L & j) != 0) {
                                return p0(1, 110);
                            }
                            if ((140737488355328L & j) != 0) {
                                return p0(1, 111);
                            }
                            if ((281474976710656L & j) != 0) {
                                return p0(1, 112);
                            }
                        }
                    } else if ((1125899906842624L & j) != 0) {
                        return p0(1, 114);
                    }
                } else if ((562949953421312L & j) != 0) {
                    return p0(1, 113);
                }
            } else if ((576460752303423488L & j) != 0) {
                return p0(1, 123);
            }
            return l0(0, 0L, j, j2);
        } catch (IOException unused) {
            s0(0, 0L, j, j2);
            return 1;
        }
    }

    private int P(long j, long j2) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '+') {
                    if (cL != '-') {
                        if (cL == '.') {
                            if ((68719476736L & j) != 0) {
                                this.x = 100;
                                this.w = 1;
                            }
                            return T(j, 1152921779484753920L, j2, 0L);
                        }
                        if (cL != '=') {
                            if (cL != '?') {
                                if (cL == 'a') {
                                    return T(j, 2147483648L, j2, 0L);
                                }
                                if (cL != 'n') {
                                    if (cL == 'r') {
                                        return T(j, 4294967296L, j2, 0L);
                                    }
                                    if (cL == 's') {
                                        return (4096 & j2) != 0 ? f0(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, 101) : T(j, 0L, j2, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                    }
                                } else if ((2048 & j2) != 0) {
                                    return f0(1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 101);
                                }
                            } else if ((1099511627776L & j) != 0) {
                                return p0(1, 104);
                            }
                        } else {
                            if ((4398046511104L & j) != 0) {
                                return p0(1, 106);
                            }
                            if ((8796093022208L & j) != 0) {
                                return p0(1, 107);
                            }
                            if ((17592186044416L & j) != 0) {
                                return p0(1, 108);
                            }
                            if ((35184372088832L & j) != 0) {
                                return p0(1, 109);
                            }
                            if ((70368744177664L & j) != 0) {
                                return p0(1, 110);
                            }
                            if ((140737488355328L & j) != 0) {
                                return p0(1, 111);
                            }
                            if ((281474976710656L & j) != 0) {
                                return p0(1, 112);
                            }
                            if ((8388608 & j2) != 0) {
                                return p0(1, 151);
                            }
                        }
                    } else if ((1125899906842624L & j) != 0) {
                        return p0(1, 114);
                    }
                } else if ((562949953421312L & j) != 0) {
                    return p0(1, 113);
                }
            } else if ((576460752303423488L & j) != 0) {
                return p0(1, 123);
            }
            return m0(0, 0L, j, j2);
        } catch (IOException unused) {
            t0(0, 0L, j, j2);
            return 1;
        }
    }

    private int Q(long j, long j2) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '+') {
                    if (cL != '-') {
                        if (cL == '.') {
                            if ((68719476736L & j) != 0) {
                                this.x = 100;
                                this.w = 1;
                            }
                            return U(j, 1152921779484753920L, j2, 0L);
                        }
                        if (cL != '=') {
                            if (cL != '?') {
                                if (cL == 'a') {
                                    return U(j, 2147483648L, j2, 0L);
                                }
                                if (cL != 'n') {
                                    if (cL == 'r') {
                                        return U(j, 4294967296L, j2, 0L);
                                    }
                                    if (cL == 's') {
                                        return (4096 & j2) != 0 ? g0(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, 106) : U(j, 0L, j2, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                    }
                                } else if ((2048 & j2) != 0) {
                                    return g0(1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 106);
                                }
                            } else if ((1099511627776L & j) != 0) {
                                return p0(1, 104);
                            }
                        } else {
                            if ((4398046511104L & j) != 0) {
                                return p0(1, 106);
                            }
                            if ((8796093022208L & j) != 0) {
                                return p0(1, 107);
                            }
                            if ((17592186044416L & j) != 0) {
                                return p0(1, 108);
                            }
                            if ((35184372088832L & j) != 0) {
                                return p0(1, 109);
                            }
                            if ((70368744177664L & j) != 0) {
                                return p0(1, 110);
                            }
                            if ((140737488355328L & j) != 0) {
                                return p0(1, 111);
                            }
                            if ((281474976710656L & j) != 0) {
                                return p0(1, 112);
                            }
                        }
                    } else if ((1125899906842624L & j) != 0) {
                        return p0(1, 114);
                    }
                } else if ((562949953421312L & j) != 0) {
                    return p0(1, 113);
                }
            } else if ((576460752303423488L & j) != 0) {
                return p0(1, 123);
            }
            return n0(0, 0L, j, j2);
        } catch (IOException unused) {
            u0(0, 0L, j, j2);
            return 1;
        }
    }

    private int R(long j, long j2) {
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '+') {
                    if (cL != '-') {
                        if (cL == '.') {
                            if ((68719476736L & j) != 0) {
                                this.x = 100;
                                this.w = 1;
                            }
                            return V(j, 1152921779484753920L, j2, 0L);
                        }
                        if (cL != '=') {
                            if (cL != '?') {
                                if (cL == 'a') {
                                    return V(j, 2147483648L, j2, 0L);
                                }
                                if (cL != 'n') {
                                    if (cL == 'r') {
                                        return V(j, 4294967296L, j2, 0L);
                                    }
                                    if (cL == 's') {
                                        return (4096 & j2) != 0 ? i0(1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, 100) : V(j, 0L, j2, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                                    }
                                } else if ((2048 & j2) != 0) {
                                    return i0(1, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, 100);
                                }
                            } else if ((1099511627776L & j) != 0) {
                                return p0(1, 104);
                            }
                        } else {
                            if ((4398046511104L & j) != 0) {
                                return p0(1, 106);
                            }
                            if ((8796093022208L & j) != 0) {
                                return p0(1, 107);
                            }
                            if ((17592186044416L & j) != 0) {
                                return p0(1, 108);
                            }
                            if ((35184372088832L & j) != 0) {
                                return p0(1, 109);
                            }
                            if ((70368744177664L & j) != 0) {
                                return p0(1, 110);
                            }
                            if ((140737488355328L & j) != 0) {
                                return p0(1, 111);
                            }
                            if ((281474976710656L & j) != 0) {
                                return p0(1, 112);
                            }
                        }
                    } else if ((1125899906842624L & j) != 0) {
                        return p0(1, 114);
                    }
                } else if ((562949953421312L & j) != 0) {
                    return p0(1, 113);
                }
            } else if ((576460752303423488L & j) != 0) {
                return p0(1, 123);
            }
            return o0(0, 0L, j, j2);
        } catch (IOException unused) {
            v0(0, 0L, j, j2);
            return 1;
        }
    }

    private int S(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return l0(0, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '.') {
                    if (cL == 'i') {
                        return W(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    }
                    if (cL == 'l') {
                        return W(j5, 2147483648L, j6, 0L);
                    }
                    if (cL == 'u') {
                        return W(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return p0(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return p0(2, 102);
            }
            return l0(1, 0L, j5, j6);
        } catch (IOException unused) {
            s0(1, 0L, j5, j6);
            return 2;
        }
    }

    private int T(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m0(0, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '.') {
                    if (cL == 'i') {
                        return X(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    }
                    if (cL == 'l') {
                        return X(j5, 2147483648L, j6, 0L);
                    }
                    if (cL == 'u') {
                        return X(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return p0(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return p0(2, 102);
            }
            return m0(1, 0L, j5, j6);
        } catch (IOException unused) {
            t0(1, 0L, j5, j6);
            return 2;
        }
    }

    private int U(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return n0(0, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '.') {
                    if (cL == 'i') {
                        return Y(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    }
                    if (cL == 'l') {
                        return Y(j5, 2147483648L, j6, 0L);
                    }
                    if (cL == 'u') {
                        return Y(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return p0(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return p0(2, 102);
            }
            return n0(1, 0L, j5, j6);
        } catch (IOException unused) {
            u0(1, 0L, j5, j6);
            return 2;
        }
    }

    private int V(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return o0(0, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != '*') {
                if (cL != '.') {
                    if (cL == 'i') {
                        return Z(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                    }
                    if (cL == 'l') {
                        return Z(j5, 2147483648L, j6, 0L);
                    }
                    if (cL == 'u') {
                        return Z(j5, 4294967296L, j6, 0L);
                    }
                } else if ((1152921504606846976L & j5) != 0) {
                    return p0(2, 124);
                }
            } else if ((274877906944L & j5) != 0) {
                return p0(2, 102);
            }
            return o0(1, 0L, j5, j6);
        } catch (IOException unused) {
            v0(1, 0L, j5, j6);
            return 2;
        }
    }

    private int W(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return l0(1, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'n') {
                    return a0(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                }
                if (cL == 's') {
                    return a0(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return e0(3, 96, 104);
            }
            return l0(2, 0L, j5, j6);
        } catch (IOException unused) {
            s0(2, 0L, j5, j6);
            return 3;
        }
    }

    private int X(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m0(1, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'n') {
                    return b0(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                }
                if (cL == 's') {
                    return b0(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return f0(3, 96, 101);
            }
            return m0(2, 0L, j5, j6);
        } catch (IOException unused) {
            t0(2, 0L, j5, j6);
            return 3;
        }
    }

    private int Y(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return n0(1, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'n') {
                    return c0(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                }
                if (cL == 's') {
                    return c0(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return g0(3, 96, 106);
            }
            return n0(2, 0L, j5, j6);
        } catch (IOException unused) {
            u0(2, 0L, j5, j6);
            return 3;
        }
    }

    private int Z(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return o0(1, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'n') {
                    return d0(j5, 0L, j6, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                }
                if (cL == 's') {
                    return d0(j5, 2147483648L, j6, 0L);
                }
            } else if ((4294967296L & j5) != 0) {
                return i0(3, 96, 100);
            }
            return o0(2, 0L, j5, j6);
        } catch (IOException unused) {
            v0(2, 0L, j5, j6);
            return 3;
        }
    }

    private void a() {
        this.v = -2147483647;
        int i = MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return;
            }
            this.z[i2] = Integer.MIN_VALUE;
            i = i2;
        }
    }

    private int a0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return l0(2, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'g' && (PlaybackStateCompat.ACTION_PLAY_FROM_URI & j6) != 0) {
                    return e0(4, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 104);
                }
            } else if ((2147483648L & j5) != 0) {
                return e0(4, 95, 104);
            }
            return l0(3, 0L, j5, j6);
        } catch (IOException unused) {
            s0(3, 0L, j5, j6);
            return 4;
        }
    }

    private int b0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return m0(2, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'g' && (PlaybackStateCompat.ACTION_PLAY_FROM_URI & j6) != 0) {
                    return f0(4, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 101);
                }
            } else if ((2147483648L & j5) != 0) {
                return f0(4, 95, 101);
            }
            return m0(3, 0L, j5, j6);
        } catch (IOException unused) {
            t0(3, 0L, j5, j6);
            return 4;
        }
    }

    private int c0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return n0(2, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'g' && (PlaybackStateCompat.ACTION_PLAY_FROM_URI & j6) != 0) {
                    return g0(4, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 106);
                }
            } else if ((2147483648L & j5) != 0) {
                return g0(4, 95, 106);
            }
            return n0(3, 0L, j5, j6);
        } catch (IOException unused) {
            u0(3, 0L, j5, j6);
            return 4;
        }
    }

    private int d0(long j, long j2, long j3, long j4) {
        long j5 = j2 & j;
        long j6 = j4 & j3;
        if ((j5 | j6) == 0) {
            return o0(2, 0L, j, j3);
        }
        try {
            char cL = this.y.l();
            this.F = cL;
            if (cL != 'e') {
                if (cL == 'g' && (PlaybackStateCompat.ACTION_PLAY_FROM_URI & j6) != 0) {
                    return i0(4, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, 100);
                }
            } else if ((2147483648L & j5) != 0) {
                return i0(4, 95, 100);
            }
            return o0(3, 0L, j5, j6);
        } catch (IOException unused) {
            v0(3, 0L, j5, j6);
            return 4;
        }
    }

    private int e0(int i, int i2, int i3) {
        this.x = i2;
        this.w = i;
        try {
            this.F = this.y.l();
            return y(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private int f0(int i, int i2, int i3) {
        this.x = i2;
        this.w = i;
        try {
            this.F = this.y.l();
            return z(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private void g() {
        char cL;
        int i = 0;
        do {
            try {
                cL = this.y.l();
                i++;
                if (!Character.isWhitespace(cL)) {
                    this.y.g(i);
                    return;
                } else if (cL == '\r') {
                    int i2 = i + 1;
                    if (this.y.l() != '\n') {
                        this.y.g(1);
                        return;
                    }
                    return;
                }
            } catch (IOException unused) {
                this.y.g(i);
                return;
            }
        } while (cL != '\n');
    }

    private int g0(int i, int i2, int i3) {
        this.x = i2;
        this.w = i;
        try {
            this.F = this.y.l();
            return A(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private void h(Token token) {
        c(this.f21087c);
        this.f21087c = -1;
    }

    private int h0(int i, int i2, int i3) {
        this.x = i2;
        this.w = i;
        try {
            this.F = this.y.l();
            return B(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private void i(Token token) {
        if (!this.k) {
            this.i = token.image.charAt(0) == '[';
            this.k = true;
            this.j = false;
        }
        String str = token.image;
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(str.length() - 1);
        if ((cCharAt == '[' && !this.i) || (cCharAt == '<' && this.i)) {
            token.kind = 80;
        }
        if (token.kind != 80) {
            if (cCharAt2 == '>' || cCharAt2 == ']') {
                g();
            } else {
                c(2);
                this.g = true;
            }
        }
    }

    private int i0(int i, int i2, int i3) {
        this.x = i2;
        this.w = i;
        try {
            this.F = this.y.l();
            return C(i3, i + 1);
        } catch (IOException unused) {
            return i + 1;
        }
    }

    private final int j0(int i, long j, long j2) {
        return w(q0(i, j, j2), i + 1);
    }

    static char k(Token token, int i) {
        String str = token.image;
        int i2 = 0;
        while (true) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '<' && cCharAt != '[' && cCharAt != '/' && cCharAt != '#') {
                return str.charAt(i2 + i);
            }
            i2++;
        }
    }

    private final int k0(int i, long j, long j2) {
        return x(r0(i, j, j2), i + 1);
    }

    private static int l(Token token, int i) {
        return yi4.c(k(token, i)) ? 12 : 11;
    }

    private final int l0(int i, long j, long j2, long j3) {
        return y(s0(i, j, j2, j3), i + 1);
    }

    private void m(Token token, int i) {
        n(token, 10, i);
    }

    private final int m0(int i, long j, long j2, long j3) {
        return z(t0(i, j, j2, j3), i + 1);
    }

    private void n(Token token, int i, int i2) {
        char cCharAt;
        boolean z;
        String str = token.image;
        if (!this.h && i == 12 && !o(str)) {
            token.kind = 80;
            return;
        }
        char cCharAt2 = str.charAt(0);
        if (this.j && !this.k) {
            this.i = cCharAt2 == '[';
        }
        if ((cCharAt2 == '[' && !this.i) || (cCharAt2 == '<' && this.i)) {
            token.kind = 80;
            return;
        }
        if (!this.h) {
            f(token, i);
            c(i2);
            return;
        }
        if (!this.i && !o(str)) {
            token.kind = 80;
            return;
        }
        this.k = true;
        if ((this.q < freemarker.template.n.k && this.m != 22) || (((cCharAt = str.charAt(str.length() - 1)) != ']' && cCharAt != '>') || (((z = this.i) || cCharAt == '>') && (!z || cCharAt == ']')))) {
            f(token, i);
            c(i2);
        } else {
            throw new TokenMgrError("The tag shouldn't end with \"" + cCharAt + "\".", 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
        }
    }

    private final int n0(int i, long j, long j2, long j3) {
        return A(u0(i, j, j2, j3), i + 1);
    }

    private boolean o(String str) {
        return str.length() > 2 && (str.charAt(1) == '#' || str.charAt(2) == '#');
    }

    private final int o0(int i, long j, long j2, long j3) {
        return C(v0(i, j, j2, j3), i + 1);
    }

    private void p(int i, int i2) {
        while (true) {
            int[] iArr = this.A;
            int i3 = this.u;
            this.u = i3 + 1;
            iArr[i3] = r0[i];
            int i4 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i4;
            }
        }
    }

    private int p0(int i, int i2) {
        this.x = i2;
        this.w = i;
        return i + 1;
    }

    private static final boolean q(int i, int i2, int i3, long j, long j2) {
        return i != 0 ? (G[i2] & j) != 0 : (H[i3] & j2) != 0;
    }

    private final int q0(int i, long j, long j2) {
        if (i != 0) {
            return -1;
        }
        if ((1048576 & j2) != 0) {
            this.x = 81;
            return 697;
        }
        if ((j2 & 786432) != 0) {
            this.x = 81;
        }
        return -1;
    }

    private static final boolean r(int i, int i2, int i3, long j, long j2) {
        if (i == 0) {
            return (J[i3] & j2) != 0;
        }
        if (i == 51) {
            return (R[i3] & j2) != 0;
        }
        if (i == 77) {
            return (S[i3] & j2) != 0;
        }
        if (i == 164) {
            return (T[i3] & j2) != 0;
        }
        if (i == 215) {
            return (k0[i3] & j2) != 0;
        }
        if (i == 251) {
            return (n0[i3] & j2) != 0;
        }
        if (i == 32) {
            return (K[i3] & j2) != 0;
        }
        if (i == 33) {
            return (L[i3] & j2) != 0;
        }
        if (i == 48) {
            return (P[i3] & j2) != 0;
        }
        if (i == 49) {
            return (Q[i3] & j2) != 0;
        }
        switch (i) {
            case 44:
                return (M[i3] & j2) != 0;
            case 45:
                return (N[i3] & j2) != 0;
            case 46:
                return (O[i3] & j2) != 0;
            default:
                switch (i) {
                    case 166:
                        return (U[i3] & j2) != 0;
                    case 167:
                        return (V[i3] & j2) != 0;
                    case 168:
                        return (W[i3] & j2) != 0;
                    case Opcodes.RET /* 169 */:
                        return (X[i3] & j2) != 0;
                    case 170:
                        return (Y[i3] & j2) != 0;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE /* 171 */:
                        return (Z[i3] & j2) != 0;
                    default:
                        switch (i) {
                            case MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT /* 253 */:
                                return (o0[i3] & j2) != 0;
                            case MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE /* 254 */:
                                return (p0[i3] & j2) != 0;
                            case 255:
                                return (q0[i3] & j2) != 0;
                            default:
                                return (I[i2] & j) != 0;
                        }
                }
        }
    }

    private final int r0(int i, long j, long j2) {
        if (i == 0 && (j2 & 1835008) != 0) {
            this.x = 81;
        }
        return -1;
    }

    private void s(int i) {
        int[] iArr = this.z;
        int i2 = iArr[i];
        int i3 = this.v;
        if (i2 != i3) {
            int[] iArr2 = this.A;
            int i4 = this.u;
            this.u = i4 + 1;
            iArr2[i4] = i;
            iArr[i] = i3;
        }
    }

    private final int s0(int i, long j, long j2, long j3) {
        if (i == 0) {
            if ((j3 & 32) != 0) {
                return 2;
            }
            if ((j2 & 6442450944L) != 0 || (j3 & 14336) != 0) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                return 104;
            }
            if ((j2 & 2305983746702049280L) != 0) {
                return 44;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 54;
            }
            return (j2 & 145276272354787328L) != 0 ? 47 : -1;
        }
        if (i == 1) {
            if ((j3 & 6144) != 0) {
                return 104;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 53;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            if (this.w != 1) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                this.w = 1;
            }
            return 104;
        }
        if (i == 2) {
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
            this.w = 2;
            return 104;
        }
        if (i != 3) {
            return -1;
        }
        if ((j2 & 4294967296L) != 0) {
            return 104;
        }
        if ((j2 & 2147483648L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
            return -1;
        }
        this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
        this.w = 3;
        return 104;
    }

    private void t(int i, int i2) {
        while (true) {
            s(r0[i]);
            int i3 = i + 1;
            if (i == i2) {
                return;
            } else {
                i = i3;
            }
        }
    }

    private final int t0(int i, long j, long j2, long j3) {
        if (i == 0) {
            if ((j3 & 32) != 0) {
                return 2;
            }
            if ((j2 & 6442450944L) != 0 || (j3 & 14336) != 0) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                return 101;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 51;
            }
            return (j2 & 145276272354787328L) != 0 ? 44 : -1;
        }
        if (i == 1) {
            if ((j3 & 6144) != 0) {
                return 101;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 50;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            if (this.w != 1) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                this.w = 1;
            }
            return 101;
        }
        if (i == 2) {
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
            this.w = 2;
            return 101;
        }
        if (i != 3) {
            return -1;
        }
        if ((j2 & 4294967296L) != 0) {
            return 101;
        }
        if ((j2 & 2147483648L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
            return -1;
        }
        this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
        this.w = 3;
        return 101;
    }

    private void u(int i, int i2) {
        s(i);
        s(i2);
    }

    private final int u0(int i, long j, long j2, long j3) {
        if (i == 0) {
            if ((j3 & 32) != 0) {
                return 2;
            }
            if ((j2 & 6442450944L) != 0 || (j3 & 14336) != 0) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                return 106;
            }
            if ((j2 & 2305983746702049280L) != 0) {
                return 46;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 56;
            }
            if ((j2 & 145276272354787328L) != 0) {
                return 49;
            }
            return ((j2 & 8796093022208L) == 0 && (j3 & 2) == 0) ? -1 : 44;
        }
        if (i == 1) {
            if ((j3 & 6144) != 0) {
                return 106;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 55;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            if (this.w != 1) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                this.w = 1;
            }
            return 106;
        }
        if (i == 2) {
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
            this.w = 2;
            return 106;
        }
        if (i != 3) {
            return -1;
        }
        if ((j2 & 4294967296L) != 0) {
            return 106;
        }
        if ((j2 & 2147483648L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
            return -1;
        }
        this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
        this.w = 3;
        return 106;
    }

    private final int v0(int i, long j, long j2, long j3) {
        if (i == 0) {
            if ((j3 & 32) != 0) {
                return 36;
            }
            if ((j2 & 2305983746702049280L) != 0) {
                return 40;
            }
            if ((j2 & 145276272354787328L) != 0) {
                return 43;
            }
            if ((j2 & 1152921882563969024L) != 0) {
                return 50;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & 14336) == 0) {
                return -1;
            }
            this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
            return 100;
        }
        if (i == 1) {
            if ((j3 & 6144) != 0) {
                return 100;
            }
            if ((j2 & 1152921848204230656L) != 0) {
                return 49;
            }
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            if (this.w != 1) {
                this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                this.w = 1;
            }
            return 100;
        }
        if (i == 2) {
            if ((j2 & 6442450944L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
                return -1;
            }
            this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
            this.w = 2;
            return 100;
        }
        if (i != 3) {
            return -1;
        }
        if ((j2 & 4294967296L) != 0) {
            return 100;
        }
        if ((j2 & 2147483648L) == 0 && (j3 & PlaybackStateCompat.ACTION_PLAY_FROM_URI) == 0) {
            return -1;
        }
        this.x = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
        this.w = 3;
        return 100;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:1208:0x1152  */
    /* JADX WARN: Removed duplicated region for block: B:1568:0x181a A[PHI: r4
      0x181a: PHI (r4v7 int) = 
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v53 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v54 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v55 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v56 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v57 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v62 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v63 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v64 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v65 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v66 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v67 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v6 int)
      (r4v69 int)
     binds: [B:1258:0x120e, B:1592:0x1898, B:1589:0x1887, B:1585:0x1874, B:1586:0x1876, B:1582:0x1865, B:1583:0x1867, B:1579:0x1854, B:1580:0x1856, B:1576:0x1843, B:1577:0x1845, B:1573:0x1834, B:1574:0x1836, B:1570:0x1820, B:1571:0x1822, B:1564:0x1810, B:1566:0x1814, B:1567:0x1816, B:1561:0x1801, B:1562:0x1803, B:1558:0x17f0, B:1559:0x17f2, B:1556:0x17e1, B:1552:0x17ce, B:1553:0x17d0, B:1549:0x17bd, B:1550:0x17bf, B:1546:0x17ac, B:1547:0x17ae, B:1543:0x179a, B:1544:0x179c, B:1540:0x178a, B:1541:0x178c, B:1537:0x1778, B:1538:0x177a, B:1534:0x1766, B:1535:0x1768, B:1531:0x1754, B:1532:0x1756, B:1528:0x173f, B:1529:0x1741, B:1523:0x1731, B:1525:0x1735, B:1526:0x1737, B:1520:0x1721, B:1521:0x1723, B:1517:0x1711, B:1518:0x1713, B:1514:0x1701, B:1515:0x1703, B:1511:0x16ef, B:1512:0x16f1, B:1508:0x16e0, B:1509:0x16e2, B:1505:0x16d3, B:1506:0x16d5, B:1502:0x16c4, B:1503:0x16c6, B:1497:0x16b6, B:1499:0x16ba, B:1500:0x16bc, B:1494:0x16a6, B:1495:0x16a8, B:1491:0x1696, B:1492:0x1698, B:1488:0x1684, B:1489:0x1686, B:1485:0x1674, B:1486:0x1676, B:1482:0x1662, B:1483:0x1664, B:1479:0x1655, B:1480:0x1657, B:1476:0x1643, B:1477:0x1645, B:1473:0x1631, B:1474:0x1633, B:1470:0x1621, B:1471:0x1623, B:1467:0x160f, B:1468:0x1611, B:1464:0x15fd, B:1465:0x15ff, B:1461:0x15f0, B:1462:0x15f2, B:1456:0x15e2, B:1458:0x15e6, B:1459:0x15e8, B:1453:0x15d2, B:1454:0x15d4, B:1450:0x15c2, B:1451:0x15c4, B:1448:0x15b2, B:1444:0x159e, B:1445:0x15a0, B:1441:0x158c, B:1442:0x158e, B:1438:0x157a, B:1439:0x157c, B:1435:0x1568, B:1436:0x156a, B:1432:0x155b, B:1433:0x155d, B:1427:0x154b, B:1429:0x154f, B:1430:0x1551, B:1425:0x153d, B:1421:0x1529, B:1422:0x152b, B:1418:0x1517, B:1419:0x1519, B:1415:0x1507, B:1416:0x1509, B:1412:0x14f7, B:1413:0x14f9, B:1409:0x14e7, B:1410:0x14e9, B:1407:0x14d7, B:1403:0x14c3, B:1404:0x14c5, B:1400:0x14b6, B:1401:0x14b8, B:1395:0x14a6, B:1397:0x14aa, B:1398:0x14ac, B:1392:0x1496, B:1393:0x1498, B:1389:0x1486, B:1390:0x1488, B:1386:0x1476, B:1387:0x1478, B:1383:0x1464, B:1384:0x1466, B:1380:0x1452, B:1381:0x1454, B:1377:0x1445, B:1378:0x1447, B:1372:0x1435, B:1374:0x1439, B:1375:0x143b, B:1369:0x1425, B:1370:0x1427, B:1366:0x1413, B:1367:0x1415, B:1363:0x1401, B:1364:0x1403, B:1360:0x13f1, B:1361:0x13f3, B:1357:0x13e1, B:1358:0x13e3, B:1354:0x13cf, B:1355:0x13d1, B:1351:0x13bd, B:1352:0x13bf, B:1348:0x13a8, B:1349:0x13aa, B:1343:0x1398, B:1345:0x139c, B:1346:0x139e, B:1340:0x1388, B:1341:0x138a, B:1337:0x1376, B:1338:0x1378, B:1334:0x1364, B:1335:0x1366, B:1331:0x1354, B:1332:0x1356, B:1328:0x1344, B:1329:0x1346, B:1323:0x1336, B:1325:0x133a, B:1326:0x133c, B:1320:0x1324, B:1321:0x1326, B:1317:0x1319, B:1318:0x131b, B:1314:0x1309, B:1315:0x130b, B:1311:0x12fc, B:1312:0x12fe, B:1306:0x12ee, B:1308:0x12f2, B:1309:0x12f4, B:1303:0x12e3, B:1304:0x12e5, B:1300:0x12d3, B:1301:0x12d5, B:1293:0x12bb, B:1298:0x12c5, B:1290:0x12a6, B:1291:0x12a8, B:1287:0x1294, B:1288:0x1296, B:1284:0x1284, B:1285:0x1286, B:1281:0x1278, B:1282:0x127a, B:1278:0x1269, B:1279:0x126b, B:1275:0x125a, B:1276:0x125c, B:1272:0x1247, B:1273:0x1249, B:1269:0x1238, B:1270:0x123a, B:1266:0x1225, B:1267:0x1227, B:1261:0x1215, B:1263:0x1219, B:1264:0x121b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2860:0x3625  */
    /* JADX WARN: Removed duplicated region for block: B:2867:0x363a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2869:0x3639 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int w(int i, int i2) {
        this.u = MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_READ_RETRY_COUNT;
        this.A[0] = i;
        int i3 = 1;
        int i4 = i2;
        int i5 = 0;
        int i6 = Integer.MAX_VALUE;
        int i7 = 1;
        while (true) {
            int i8 = this.v + i3;
            this.v = i8;
            if (i8 == Integer.MAX_VALUE) {
                a();
            }
            int i9 = this.F;
            long j = 0;
            if (i9 < 64) {
                long j2 = 1 << i9;
                while (true) {
                    int[] iArr = this.A;
                    i7--;
                    int i10 = iArr[i7];
                    if (i10 != 0) {
                        if (i10 != i3) {
                            if (i10 != 2) {
                                if (i10 == 3) {
                                    if (this.F == 60) {
                                        t(101, 147);
                                    }
                                } else if (i10 != 5) {
                                    if (i10 != 6) {
                                        if (i10 != 14) {
                                            if (i10 != 15) {
                                                if (i10 != 47) {
                                                    if (i10 != 48) {
                                                        if (i10 != 178) {
                                                            if (i10 != 179) {
                                                                if (i10 != 187) {
                                                                    if (i10 != 188) {
                                                                        if (i10 != 201) {
                                                                            if (i10 != 202) {
                                                                                if (i10 != 211) {
                                                                                    if (i10 != 212) {
                                                                                        if (i10 != 222) {
                                                                                            if (i10 != 223) {
                                                                                                switch (i10) {
                                                                                                    case 3:
                                                                                                        break;
                                                                                                    case 23:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 8) {
                                                                                                            i6 = 8;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 28:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 9) {
                                                                                                            i6 = 9;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 33:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 10) {
                                                                                                            i6 = 10;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 38:
                                                                                                        if ((j2 & 4294977024L) != j) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF, 153);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 40:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 11) {
                                                                                                            i6 = 11;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 54:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 13) {
                                                                                                            i6 = 13;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 60:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 14) {
                                                                                                            i6 = 14;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 67:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 15) {
                                                                                                            i6 = 15;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 72:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 16) {
                                                                                                            i6 = 16;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 79:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 17) {
                                                                                                            i6 = 17;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 86:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 18) {
                                                                                                            i6 = 18;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 92:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 19) {
                                                                                                            i6 = 19;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 100:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 20) {
                                                                                                            i6 = 20;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 107:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 21) {
                                                                                                            i6 = 21;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 116:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 22) {
                                                                                                            i6 = 22;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 122:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 23) {
                                                                                                            i6 = 23;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 24) {
                                                                                                            i6 = 24;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 25) {
                                                                                                            i6 = 25;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 26) {
                                                                                                            i6 = 26;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS /* 150 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 27) {
                                                                                                            i6 = 27;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 155:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 28) {
                                                                                                            i6 = 28;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 165:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 29) {
                                                                                                            i6 = 29;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 236:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(Opcodes.RET, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 237:
                                                                                                        if (this.F == 47) {
                                                                                                            s(238);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 238:
                                                                                                        if (this.F == 62 && i6 > 55) {
                                                                                                            i6 = 55;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE /* 244 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR /* 245 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT /* 246 */:
                                                                                                        if (this.F == 62 && i6 > 56) {
                                                                                                            i6 = 56;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 255:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED, 177);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 256:
                                                                                                        if (this.F == 47) {
                                                                                                            s(257);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 257:
                                                                                                        if (this.F == 62 && i6 > 57) {
                                                                                                            i6 = 57;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 264:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(178, 180);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME /* 265 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME /* 266 */:
                                                                                                        if (this.F == 62 && i6 > 58) {
                                                                                                            i6 = 58;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SWITCH_CACHE_TIME /* 271 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(181, 183);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 272:
                                                                                                        if (this.F == 47) {
                                                                                                            s(273);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 273:
                                                                                                        if (this.F == 62 && i6 > 59) {
                                                                                                            i6 = 59;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_HWDEC_SEAMLESS /* 279 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(184, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL /* 281 */:
                                                                                                        if (this.F == 62 && i6 > 60) {
                                                                                                            i6 = 60;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS /* 283 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(187, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VSYNC_HELPER /* 284 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL /* 285 */:
                                                                                                        if (this.F == 62 && i6 > 61) {
                                                                                                            i6 = 61;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE /* 288 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 192);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_READ_CACHE_MODE /* 289 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET /* 290 */:
                                                                                                        if (this.F == 62 && i6 > 62) {
                                                                                                            i6 = 62;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_KEEP_FORMAT_THREAD_ALIVE /* 293 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(193, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD /* 294 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD /* 295 */:
                                                                                                        if (this.F == 62 && i6 > 63) {
                                                                                                            i6 = 63;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX /* 298 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_REFRESH_BY_TIME /* 299 */:
                                                                                                        if (this.F == 62 && i6 > 64) {
                                                                                                            i6 = 64;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 307:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(198, 200);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 308:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES /* 309 */:
                                                                                                        if (this.F == 62 && i6 > 65) {
                                                                                                            i6 = 65;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_TCP_FAST_OPEN /* 316 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 66) {
                                                                                                            i6 = 66;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_RENDER_STALL /* 323 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(201, 203);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FLV_ABR /* 324 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE /* 325 */:
                                                                                                        if (this.F == 62 && i6 > 67) {
                                                                                                            i6 = 67;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK /* 333 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 68) {
                                                                                                            i6 = 68;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_POS /* 341 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            t(204, 206);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS /* 342 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS /* 343 */:
                                                                                                        if (this.F == 62 && i6 > 69) {
                                                                                                            i6 = 69;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT /* 352 */:
                                                                                                        if ((j2 & 4294977024L) != j && i6 > 70) {
                                                                                                            i6 = 70;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL /* 361 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(207, 208);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD /* 362 */:
                                                                                                        if (this.F == 62 && i6 > 72) {
                                                                                                            i6 = 72;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION /* 368 */:
                                                                                                        if (this.F == 60) {
                                                                                                            t(9, 100);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD /* 369 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(12);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT /* 370 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(21);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND /* 371 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(24);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI /* 372 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(31);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH /* 373 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(36);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS /* 374 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(45);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS /* 375 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(50);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY /* 376 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(58);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY /* 377 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(65);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE /* 378 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(70);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL /* 379 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(77);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_STALL_COUNTER /* 380 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(84);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200 /* 381 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(90);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300 /* 382 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(98);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_400 /* 383 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(105);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 384:
                                                                                                        if (this.F == 35) {
                                                                                                            s(114);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DEMUXER_STALL_500 /* 385 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(120);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_PRE_STALL_500 /* 386 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(130);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500 /* 387 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT /* 388 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS /* 389 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(148);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS /* 390 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(153);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS /* 391 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(161);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS /* 392 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_ACK_DELAY /* 393 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(183);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MIN_RECEIVED_BEFORE_ACK_DECIMATION /* 394 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(199);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO /* 395 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(209);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE /* 396 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(218);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_HURRY_MILLISECOND /* 397 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(227);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_MILLISECOND /* 398 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(402);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 400:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(209, 210);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 401:
                                                                                                        if (this.F == 62 && i6 > 36) {
                                                                                                            i6 = 36;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 403:
                                                                                                        if (this.F == 35) {
                                                                                                            s(402);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 404:
                                                                                                        if (this.F == 47) {
                                                                                                            s(403);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 405:
                                                                                                        if (this.F == 47) {
                                                                                                            s(TTAdConstant.IMAGE_CODE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 407:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(211, 212);
                                                                                                        }
                                                                                                        break;
                                                                                                    case TTAdConstant.INTERACTION_TYPE_CODE /* 408 */:
                                                                                                        if (this.F == 62 && i6 > 37) {
                                                                                                            i6 = 37;
                                                                                                        }
                                                                                                        break;
                                                                                                    case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(TTAdConstant.IMAGE_CODE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(TTAdConstant.IMAGE_URL_CODE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 414:
                                                                                                        if (this.F == 47) {
                                                                                                            s(FlowControl.STATUS_FLOW_CTRL_CUR);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 416:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(213, 214);
                                                                                                        }
                                                                                                        break;
                                                                                                    case TTAdConstant.LIVE_FEED_URL_CODE /* 417 */:
                                                                                                        if (this.F == 62 && i6 > 38) {
                                                                                                            i6 = 38;
                                                                                                        }
                                                                                                        break;
                                                                                                    case FlowControl.STATUS_FLOW_CTRL_BRUSH /* 422 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(FlowControl.STATUS_FLOW_CTRL_CUR);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 423:
                                                                                                        if (this.F == 47) {
                                                                                                            s(FlowControl.STATUS_FLOW_CTRL_BRUSH);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 424:
                                                                                                        if (this.F == 47) {
                                                                                                            s(429);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 426:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 427:
                                                                                                        if (this.F == 62 && i6 > 39) {
                                                                                                            i6 = 39;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 430:
                                                                                                        if (this.F == 35) {
                                                                                                            s(429);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 431:
                                                                                                        if (this.F == 47) {
                                                                                                            s(430);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 432:
                                                                                                        if (this.F == 47) {
                                                                                                            s(441);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 434:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(217, 218);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 435:
                                                                                                        if (this.F == 62 && i6 > 40) {
                                                                                                            i6 = 40;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 442:
                                                                                                        if (this.F == 35) {
                                                                                                            s(441);
                                                                                                        }
                                                                                                        break;
                                                                                                    case Constants.PORT /* 443 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(442);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 444:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 446:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(219, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 447:
                                                                                                        if (this.F == 62 && i6 > 41) {
                                                                                                            i6 = 41;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME /* 454 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_REQ_FINISH_TIME /* 455 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_HTTP_RES_FINISH_TIME /* 456 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(465);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TIMESCALE_ENABLE /* 460 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_ERROR, 222);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVNOSYNC_REPORT_THRES /* 461 */:
                                                                                                        if (this.F == 62 && i6 > 42) {
                                                                                                            i6 = 42;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 466:
                                                                                                        if (this.F == 35) {
                                                                                                            s(465);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 467:
                                                                                                        if (this.F == 47) {
                                                                                                            s(466);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 468:
                                                                                                        if (this.F == 47) {
                                                                                                            s(475);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 470:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, 224);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 471:
                                                                                                        if (this.F == 62 && i6 > 43) {
                                                                                                            i6 = 43;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 476:
                                                                                                        if (this.F == 35) {
                                                                                                            s(475);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 477:
                                                                                                        if (this.F == 47) {
                                                                                                            s(476);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 478:
                                                                                                        if (this.F == 47) {
                                                                                                            s(486);
                                                                                                        }
                                                                                                        break;
                                                                                                    case FaceEnvironment.VALUE_CROP_WIDTH /* 480 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(225, 226);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 481:
                                                                                                        if (this.F == 62 && i6 > 44) {
                                                                                                            i6 = 44;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 487:
                                                                                                        if (this.F == 35) {
                                                                                                            s(486);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 488:
                                                                                                        if (this.F == 47) {
                                                                                                            s(487);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 489:
                                                                                                        if (this.F == 47) {
                                                                                                            s(497);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 491:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(227, 228);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 492:
                                                                                                        if (this.F == 62 && i6 > 45) {
                                                                                                            i6 = 45;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 498:
                                                                                                        if (this.F == 35) {
                                                                                                            s(497);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 499:
                                                                                                        if (this.F == 47) {
                                                                                                            s(498);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 500:
                                                                                                        if (this.F == 47) {
                                                                                                            s(510);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 502:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(229, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 503:
                                                                                                        if (this.F == 62 && i6 > 46) {
                                                                                                            i6 = 46;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 511:
                                                                                                        if (this.F == 35) {
                                                                                                            s(510);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 512:
                                                                                                        if (this.F == 47) {
                                                                                                            s(511);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 513:
                                                                                                        if (this.F == 47) {
                                                                                                            s(520);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 515:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR, 232);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 516:
                                                                                                        if (this.F == 62 && i6 > 47) {
                                                                                                            i6 = 47;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 521:
                                                                                                        if (this.F == 35) {
                                                                                                            s(520);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE /* 522 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(521);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 523:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_DURATION);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 527:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(233, 234);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 528:
                                                                                                        if (this.F == 62 && i6 > 48) {
                                                                                                            i6 = 48;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_RECONNECT_COUNT /* 538 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_DURATION);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 539:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_RECONNECT_COUNT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 540:
                                                                                                        if (this.F == 47) {
                                                                                                            s(549);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING /* 544 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(235, 236);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 545:
                                                                                                        if (this.F == 62 && i6 > 49) {
                                                                                                            i6 = 49;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC /* 550 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(549);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 551:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_NO_BUFFERING_UPDATE /* 552 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(568);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEBUG_UI_NOTIFY /* 556 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(237, 238);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET /* 557 */:
                                                                                                        if (this.F == 62 && i6 > 50) {
                                                                                                            i6 = 50;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 569:
                                                                                                        if (this.F == 35) {
                                                                                                            s(568);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 570:
                                                                                                        if (this.F == 47) {
                                                                                                            s(569);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 571:
                                                                                                        if (this.F == 47) {
                                                                                                            s(581);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 573:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(239, MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 574:
                                                                                                        if (this.F == 62 && i6 > 51) {
                                                                                                            i6 = 51;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 582:
                                                                                                        if (this.F == 35) {
                                                                                                            s(581);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 583:
                                                                                                        if (this.F == 47) {
                                                                                                            s(582);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 584:
                                                                                                        if (this.F == 47) {
                                                                                                            s(595);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 586:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 587:
                                                                                                        if (this.F == 62 && i6 > 52) {
                                                                                                            i6 = 52;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 596:
                                                                                                        if (this.F == 35) {
                                                                                                            s(595);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 597:
                                                                                                        if (this.F == 47) {
                                                                                                            s(596);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 598:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_AV_POS_GAP);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 600:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 601:
                                                                                                        if (this.F == 62 && i6 > 53) {
                                                                                                            i6 = 53;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_MOOV_POS /* 607 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_MAX_AV_POS_GAP);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_MDAT_POS /* 608 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_MOOV_POS);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 609:
                                                                                                        if (this.F == 35) {
                                                                                                            s(234);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVREAGE_BITRATE_DIFF /* 610 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_FAST_MODE /* 611 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_BARRAGE_MASKURL /* 612 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BARRAGE_MASK /* 613 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVG_PLAY_BITRATE /* 614 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVG_DOWNLOAD_BITRATE /* 615 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVG_VIDEO_BUFFER_LENGTH /* 616 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SUB_PATH_INFO /* 617 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SUB /* 618 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SWITCH_SUBID /* 619 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(305);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_CREATE_TIME /* 620 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_BEGIN_TIME /* 621 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DNS_START_TIME /* 622 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DNS_START_TIME /* 623 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVFORMAT_OPEN_TIME /* 624 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(350);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_CREATE_TIME /* 625 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(357);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DEC_CREATE_TIME /* 626 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(634);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_REND_FIRST_FRAME_TIME /* 628 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME /* 629 */:
                                                                                                        if (this.F == 62 && i6 > 71) {
                                                                                                            i6 = 71;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF /* 635 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(634);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DOWNLOAD_BYTES /* 636 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DOWNLOAD_BYTES /* 637 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TOTAL_CACHED_LEN /* 638 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_MPD_REFRESH /* 642 */:
                                                                                                        if ((j2 & 4294977024L) != 0) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE /* 643 */:
                                                                                                        if (this.F == 62 && i6 > 73) {
                                                                                                            i6 = 73;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_SEI_IMMEDIATELY_BEFORE_FIRSTFRAME /* 649 */:
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_EXPECT_BITRATE /* 650 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_SEI_IMMEDIATELY_BEFORE_FIRSTFRAME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_FIND_UNNECESSARY_STREAM /* 653 */:
                                                                                                        if ((j2 & 4294977024L) != 0 && i6 > 76) {
                                                                                                            i6 = 76;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_AVPH_DNS_PARSE_TIMEOUT /* 656 */:
                                                                                                        if (this.F == 35) {
                                                                                                            int i11 = this.u;
                                                                                                            this.u = i11 + 1;
                                                                                                            iArr[i11] = 655;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_BACKGROUND_STATUS /* 658 */:
                                                                                                        if (this.F == 47) {
                                                                                                            int i12 = this.u;
                                                                                                            this.u = i12 + 1;
                                                                                                            iArr[i12] = 659;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 659:
                                                                                                        if (this.F == 62 && i6 > 77) {
                                                                                                            i6 = 77;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 662:
                                                                                                        if (this.F == 35) {
                                                                                                            int i13 = this.u;
                                                                                                            this.u = i13 + 1;
                                                                                                            iArr[i13] = 661;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 663:
                                                                                                        if (this.F == 35) {
                                                                                                            int i14 = this.u;
                                                                                                            this.u = i14 + 1;
                                                                                                            iArr[i14] = 664;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 665:
                                                                                                        if (this.F == 47) {
                                                                                                            s(663);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 667:
                                                                                                        if (this.F == 47) {
                                                                                                            s(403);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 668:
                                                                                                        if (this.F == 47) {
                                                                                                            s(TTAdConstant.IMAGE_URL_CODE);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 669:
                                                                                                        if (this.F == 47) {
                                                                                                            s(FlowControl.STATUS_FLOW_CTRL_BRUSH);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 670:
                                                                                                        if (this.F == 47) {
                                                                                                            s(430);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 671:
                                                                                                        if (this.F == 47) {
                                                                                                            s(442);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 672:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 673:
                                                                                                        if (this.F == 47) {
                                                                                                            s(466);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 674:
                                                                                                        if (this.F == 47) {
                                                                                                            s(476);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 675:
                                                                                                        if (this.F == 47) {
                                                                                                            s(487);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 676:
                                                                                                        if (this.F == 47) {
                                                                                                            s(498);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 677:
                                                                                                        if (this.F == 47) {
                                                                                                            s(511);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 678:
                                                                                                        if (this.F == 47) {
                                                                                                            s(521);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 679:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_RECONNECT_COUNT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_OPTIMIZE_RETRY /* 680 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CMAF_SKIP_INIT_SECTION /* 681 */:
                                                                                                        if (this.F == 47) {
                                                                                                            s(569);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 682:
                                                                                                        if (this.F == 47) {
                                                                                                            s(582);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 683:
                                                                                                        if (this.F == 47) {
                                                                                                            s(596);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 684:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_MOOV_POS);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 685:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 686:
                                                                                                        if (this.F == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_SEI_IMMEDIATELY_BEFORE_FIRSTFRAME);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 689:
                                                                                                        if (this.F == 35) {
                                                                                                            int i15 = this.u;
                                                                                                            this.u = i15 + 1;
                                                                                                            iArr[i15] = 688;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 692:
                                                                                                        if (this.F == 35) {
                                                                                                            int i16 = this.u;
                                                                                                            this.u = i16 + 1;
                                                                                                            iArr[i16] = 691;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 693:
                                                                                                        if (this.F == 47) {
                                                                                                            s(663);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 694:
                                                                                                        if (this.F == 60) {
                                                                                                            p(7, 8);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 695:
                                                                                                        if (this.F == 45 && i6 > 34) {
                                                                                                            i6 = 34;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 696:
                                                                                                        if (this.F == 45) {
                                                                                                            int i17 = this.u;
                                                                                                            this.u = i17 + 1;
                                                                                                            iArr[i17] = 695;
                                                                                                        }
                                                                                                        break;
                                                                                                    case 697:
                                                                                                        int i18 = this.F;
                                                                                                        if (i18 == 47) {
                                                                                                            s(663);
                                                                                                        } else if (i18 == 35) {
                                                                                                            int i19 = this.u;
                                                                                                            this.u = i19 + 1;
                                                                                                            iArr[i19] = 664;
                                                                                                        }
                                                                                                        int i20 = this.F;
                                                                                                        if (i20 == 35) {
                                                                                                            int[] iArr2 = this.A;
                                                                                                            int i21 = this.u;
                                                                                                            this.u = i21 + 1;
                                                                                                            iArr2[i21] = 691;
                                                                                                        } else if (i20 == 47) {
                                                                                                            int[] iArr3 = this.A;
                                                                                                            int i22 = this.u;
                                                                                                            this.u = i22 + 1;
                                                                                                            iArr3[i22] = 698;
                                                                                                        }
                                                                                                        if (i20 == 35) {
                                                                                                            int[] iArr4 = this.A;
                                                                                                            int i23 = this.u;
                                                                                                            this.u = i23 + 1;
                                                                                                            iArr4[i23] = 688;
                                                                                                        } else if (i20 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NOTIFY_SEI_IMMEDIATELY_BEFORE_FIRSTFRAME);
                                                                                                        }
                                                                                                        int i24 = this.F;
                                                                                                        if (i24 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME);
                                                                                                        } else if (i24 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_DTS_MAX_DIFF);
                                                                                                        }
                                                                                                        int i25 = this.F;
                                                                                                        if (i25 == 35) {
                                                                                                            s(357);
                                                                                                        } else if (i25 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_MOOV_POS);
                                                                                                        }
                                                                                                        int i26 = this.F;
                                                                                                        if (i26 == 35) {
                                                                                                            s(350);
                                                                                                        } else if (i26 == 47) {
                                                                                                            s(596);
                                                                                                        }
                                                                                                        int i27 = this.F;
                                                                                                        if (i27 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL);
                                                                                                        } else if (i27 == 47) {
                                                                                                            s(582);
                                                                                                        }
                                                                                                        int i28 = this.F;
                                                                                                        if (i28 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF);
                                                                                                        } else if (i28 == 47) {
                                                                                                            s(569);
                                                                                                        }
                                                                                                        int i29 = this.F;
                                                                                                        if (i29 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD);
                                                                                                        } else if (i29 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_FORCE_CLOSE_CODEC);
                                                                                                        }
                                                                                                        int i30 = this.F;
                                                                                                        if (i30 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME);
                                                                                                        } else if (i30 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_RECONNECT_COUNT);
                                                                                                        }
                                                                                                        int i31 = this.F;
                                                                                                        if (i31 == 35) {
                                                                                                            s(305);
                                                                                                        } else if (i31 == 47) {
                                                                                                            s(521);
                                                                                                        }
                                                                                                        int i32 = this.F;
                                                                                                        if (i32 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL);
                                                                                                        } else if (i32 == 47) {
                                                                                                            s(511);
                                                                                                        }
                                                                                                        int i33 = this.F;
                                                                                                        if (i33 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT);
                                                                                                        } else if (i33 == 47) {
                                                                                                            s(498);
                                                                                                        }
                                                                                                        int i34 = this.F;
                                                                                                        if (i34 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS);
                                                                                                        } else if (i34 == 47) {
                                                                                                            s(487);
                                                                                                        }
                                                                                                        int i35 = this.F;
                                                                                                        if (i35 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC);
                                                                                                        } else if (i35 == 47) {
                                                                                                            s(476);
                                                                                                        }
                                                                                                        int i36 = this.F;
                                                                                                        if (i36 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE);
                                                                                                        } else if (i36 == 47) {
                                                                                                            s(466);
                                                                                                        }
                                                                                                        int i37 = this.F;
                                                                                                        if (i37 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME);
                                                                                                        } else if (i37 == 47) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_VIDEO_FIRSTSEG_CONNECT_TIME);
                                                                                                        }
                                                                                                        int i38 = this.F;
                                                                                                        if (i38 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC);
                                                                                                        } else if (i38 == 47) {
                                                                                                            s(442);
                                                                                                        }
                                                                                                        int i39 = this.F;
                                                                                                        if (i39 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                                                                                                        } else if (i39 == 47) {
                                                                                                            s(430);
                                                                                                        }
                                                                                                        int i40 = this.F;
                                                                                                        if (i40 == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE);
                                                                                                        } else if (i40 == 47) {
                                                                                                            s(FlowControl.STATUS_FLOW_CTRL_BRUSH);
                                                                                                        }
                                                                                                        int i41 = this.F;
                                                                                                        if (i41 == 35) {
                                                                                                            s(234);
                                                                                                        } else if (i41 == 47) {
                                                                                                            s(TTAdConstant.IMAGE_URL_CODE);
                                                                                                        }
                                                                                                        int i42 = this.F;
                                                                                                        if (i42 == 47) {
                                                                                                            s(403);
                                                                                                        } else if (i42 == 35) {
                                                                                                            s(227);
                                                                                                        }
                                                                                                        int i43 = this.F;
                                                                                                        if (i43 == 35) {
                                                                                                            int[] iArr5 = this.A;
                                                                                                            int i44 = this.u;
                                                                                                            this.u = i44 + 1;
                                                                                                            iArr5[i44] = 696;
                                                                                                        }
                                                                                                        if (i43 == 35) {
                                                                                                            s(218);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(209);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(199);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(183);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(161);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(153);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(148);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(130);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(120);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(114);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(105);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(98);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(90);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(84);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(77);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(70);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(65);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(58);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(50);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(45);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(36);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(31);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(24);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(21);
                                                                                                        }
                                                                                                        if (this.F == 35) {
                                                                                                            s(12);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 699:
                                                                                                        if (this.F == 36) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 700:
                                                                                                        if ((j2 & 287948969894477824L) != j) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 702:
                                                                                                        if ((j2 & 288335929267978240L) != j) {
                                                                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 703:
                                                                                                        if (this.F == 46) {
                                                                                                            p(MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE, 255);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_REF_LEVEL /* 704 */:
                                                                                                        if (this.F == 36) {
                                                                                                            t(256, 260);
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_PRESENTATION_ID /* 705 */:
                                                                                                        if ((j2 & 287948969894477824L) != j) {
                                                                                                            t(256, 260);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 707:
                                                                                                        if ((j2 & 288335929267978240L) != j) {
                                                                                                            t(256, 260);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 708:
                                                                                                        if ((j2 & 4294977024L) != j) {
                                                                                                            u(708, 709);
                                                                                                        }
                                                                                                        break;
                                                                                                    case 709:
                                                                                                        if (this.F == 62 && i6 > 75) {
                                                                                                            i6 = 75;
                                                                                                        }
                                                                                                        break;
                                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_EXIT /* 712 */:
                                                                                                        if (this.F == 47) {
                                                                                                            int i45 = this.u;
                                                                                                            this.u = i45 + 1;
                                                                                                            iArr[i45] = 698;
                                                                                                        }
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (i10) {
                                                                                                            case 229:
                                                                                                                if ((j2 & 4294977024L) != j) {
                                                                                                                    t(166, 168);
                                                                                                                }
                                                                                                                break;
                                                                                                            case MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT /* 230 */:
                                                                                                                if (this.F == 47) {
                                                                                                                    s(MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR);
                                                                                                                }
                                                                                                                break;
                                                                                                            case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
                                                                                                                if (this.F == 62 && i6 > 54) {
                                                                                                                    i6 = 54;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                            } else if (this.F == 62 && i6 > 35) {
                                                                                                i6 = 35;
                                                                                            }
                                                                                        } else if ((j2 & 4294977024L) != 0) {
                                                                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 165);
                                                                                        }
                                                                                    } else if (this.F == 62 && i6 > 33) {
                                                                                        i6 = 33;
                                                                                    }
                                                                                } else if ((j2 & 4294977024L) != 0) {
                                                                                    p(162, 163);
                                                                                }
                                                                            } else if (this.F == 62 && i6 > 32) {
                                                                                i6 = 32;
                                                                            }
                                                                        } else if ((j2 & 4294977024L) != 0) {
                                                                            p(160, 161);
                                                                        }
                                                                    } else if (this.F == 62 && i6 > 31) {
                                                                        i6 = 31;
                                                                    }
                                                                } else if ((j2 & 4294977024L) != 0) {
                                                                    p(158, 159);
                                                                }
                                                            } else if (this.F == 62 && i6 > 30) {
                                                                i6 = 30;
                                                            }
                                                        } else if ((j2 & 4294977024L) != 0) {
                                                            p(156, 157);
                                                        }
                                                    } else if (this.F == 62 && i6 > 12) {
                                                        i6 = 12;
                                                    }
                                                } else if ((j2 & 4294977024L) != 0) {
                                                    p(154, 155);
                                                }
                                            } else if (this.F == 62 && i6 > 7) {
                                                i6 = 7;
                                            }
                                        } else if ((j2 & 4294977024L) != 0) {
                                            p(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, 151);
                                        }
                                    } else if (this.F == 62 && i6 > 6) {
                                        i6 = 6;
                                    }
                                } else if ((j2 & 4294977024L) != 0) {
                                    p(148, Opcodes.FCMPL);
                                }
                                if (i6 != Integer.MAX_VALUE) {
                                    this.x = i6;
                                    this.w = i4;
                                    i6 = Integer.MAX_VALUE;
                                }
                                i4++;
                                i7 = this.u;
                                this.u = i5;
                                i5 = 713 - i5;
                                if (i7 == i5) {
                                    return i4;
                                }
                                try {
                                    this.F = this.y.l();
                                    i3 = 1;
                                } catch (IOException unused) {
                                    return i4;
                                }
                            } else {
                                if ((j2 & (-1152921611981039105L)) != 0) {
                                    if (i6 > 80) {
                                        i6 = 80;
                                    }
                                    s(1);
                                } else if ((j2 & 4294977024L) != 0) {
                                    if (i6 > 79) {
                                        i6 = 79;
                                    }
                                    s(0);
                                } else if ((j2 & 1152921607686062080L) != 0 && i6 > 81) {
                                    i6 = 81;
                                }
                                if (this.F == 60) {
                                    p(7, 8);
                                }
                                if (this.F == 60) {
                                    t(9, 100);
                                }
                                if (this.F == 60) {
                                    t(101, 147);
                                }
                            }
                        } else if ((j2 & (-1152921611981039105L)) != 0) {
                            if (i6 > 80) {
                                i6 = 80;
                            }
                            s(1);
                        }
                    } else if ((j2 & 4294977024L) != j) {
                        if (i6 > 79) {
                            i6 = 79;
                        }
                        s(0);
                    }
                    if (i7 != i5) {
                        i3 = 1;
                        j = 0;
                    }
                }
            } else if (i9 < 128) {
                long j3 = 1 << (i9 & 63);
                do {
                    int[] iArr6 = this.A;
                    i7--;
                    switch (iArr6[i7]) {
                        case 1:
                            if (((-576460752437641217L) & j3) != 0) {
                                if (i6 > 80) {
                                    i6 = 80;
                                }
                                s(1);
                            }
                            break;
                        case 2:
                            if (((-576460752437641217L) & j3) != 0) {
                                if (i6 > 80) {
                                    i6 = 80;
                                }
                                s(1);
                            } else if ((576460752437641216L & j3) != 0 && i6 > 81) {
                                i6 = 81;
                            }
                            if (this.F == 91) {
                                p(7, 8);
                            }
                            if (this.F == 91) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN);
                            }
                            break;
                        case 4:
                            if (this.F == 116) {
                                p(148, Opcodes.FCMPL);
                            }
                            break;
                        case 6:
                            if (this.F == 93 && i6 > 6) {
                                i6 = 6;
                            }
                            break;
                        case 7:
                            if (this.F == 112) {
                                int i46 = this.u;
                                this.u = i46 + 1;
                                iArr6[i46] = 4;
                            }
                            break;
                        case 8:
                            if (this.F == 109) {
                                int i47 = this.u;
                                this.u = i47 + 1;
                                iArr6[i47] = 7;
                            }
                            break;
                        case 9:
                            if (this.F == 101) {
                                int i48 = this.u;
                                this.u = i48 + 1;
                                iArr6[i48] = 8;
                            }
                            break;
                        case 10:
                            if (this.F == 116) {
                                int i49 = this.u;
                                this.u = i49 + 1;
                                iArr6[i49] = 9;
                            }
                            break;
                        case 11:
                            if (this.F == 116) {
                                int i50 = this.u;
                                this.u = i50 + 1;
                                iArr6[i50] = 10;
                            }
                            break;
                        case 12:
                            if (this.F == 97) {
                                int i51 = this.u;
                                this.u = i51 + 1;
                                iArr6[i51] = 11;
                            }
                            break;
                        case 13:
                            if (this.F == 114) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS, 151);
                            }
                            break;
                        case 15:
                            if (this.F == 93 && i6 > 7) {
                                i6 = 7;
                            }
                            break;
                        case 16:
                            if (this.F == 101) {
                                int i52 = this.u;
                                this.u = i52 + 1;
                                iArr6[i52] = 13;
                            }
                            break;
                        case 17:
                            if (this.F == 118) {
                                int i53 = this.u;
                                this.u = i53 + 1;
                                iArr6[i53] = 16;
                            }
                            break;
                        case 18:
                            if (this.F == 111) {
                                int i54 = this.u;
                                this.u = i54 + 1;
                                iArr6[i54] = 17;
                            }
                            break;
                        case 19:
                            if (this.F == 99) {
                                int i55 = this.u;
                                this.u = i55 + 1;
                                iArr6[i55] = 18;
                            }
                            break;
                        case 20:
                            if (this.F == 101) {
                                int i56 = this.u;
                                this.u = i56 + 1;
                                iArr6[i56] = 19;
                            }
                            break;
                        case 21:
                            if (this.F == 114) {
                                int i57 = this.u;
                                this.u = i57 + 1;
                                iArr6[i57] = 20;
                            }
                            break;
                        case 22:
                            if (this.F == 102) {
                                int i58 = this.u;
                                this.u = i58 + 1;
                                iArr6[i58] = 23;
                            }
                            break;
                        case 24:
                            if (this.F == 105) {
                                int i59 = this.u;
                                this.u = i59 + 1;
                                iArr6[i59] = 22;
                            }
                            break;
                        case 25:
                            if (this.F == 101) {
                                int i60 = this.u;
                                this.u = i60 + 1;
                                iArr6[i60] = 26;
                            }
                            break;
                        case 26:
                            if ((2199023256064L & j3) != 0) {
                                int i61 = this.u;
                                this.u = i61 + 1;
                                iArr6[i61] = 27;
                            }
                            break;
                        case 27:
                            if (this.F == 102) {
                                int i62 = this.u;
                                this.u = i62 + 1;
                                iArr6[i62] = 28;
                            }
                            break;
                        case 29:
                            if (this.F == 115) {
                                int i63 = this.u;
                                this.u = i63 + 1;
                                iArr6[i63] = 25;
                            }
                            break;
                        case 30:
                            if (this.F == 108) {
                                int i64 = this.u;
                                this.u = i64 + 1;
                                iArr6[i64] = 29;
                            }
                            break;
                        case 31:
                            if (this.F == 101) {
                                int i65 = this.u;
                                this.u = i65 + 1;
                                iArr6[i65] = 30;
                            }
                            break;
                        case 32:
                            if (this.F == 116) {
                                int i66 = this.u;
                                this.u = i66 + 1;
                                iArr6[i66] = 33;
                            }
                            break;
                        case 34:
                            if (this.F == 115) {
                                int i67 = this.u;
                                this.u = i67 + 1;
                                iArr6[i67] = 32;
                            }
                            break;
                        case 35:
                            if (this.F == 105) {
                                int i68 = this.u;
                                this.u = i68 + 1;
                                iArr6[i68] = 34;
                            }
                            break;
                        case 36:
                            if (this.F == 108) {
                                int i69 = this.u;
                                this.u = i69 + 1;
                                iArr6[i69] = 35;
                            }
                            break;
                        case 37:
                            if (this.F == 115) {
                                int i70 = this.u;
                                this.u = i70 + 1;
                                iArr6[i70] = 38;
                            }
                            break;
                        case 39:
                            if (this.F == 115) {
                                int i71 = this.u;
                                this.u = i71 + 1;
                                iArr6[i71] = 40;
                            }
                            break;
                        case 41:
                            if (this.F == 97) {
                                int i72 = this.u;
                                this.u = i72 + 1;
                                iArr6[i72] = 39;
                            }
                            break;
                        case 42:
                            if (this.F == 109) {
                                int i73 = this.u;
                                this.u = i73 + 1;
                                iArr6[i73] = 37;
                            }
                            break;
                        case 43:
                            if (this.F == 101) {
                                int i74 = this.u;
                                this.u = i74 + 1;
                                iArr6[i74] = 42;
                            }
                            break;
                        case 44:
                            if (this.F == 116) {
                                int i75 = this.u;
                                this.u = i75 + 1;
                                iArr6[i75] = 43;
                            }
                            break;
                        case 45:
                            if (this.F == 105) {
                                int i76 = this.u;
                                this.u = i76 + 1;
                                iArr6[i76] = 44;
                            }
                            break;
                        case 46:
                            if (this.F == 112) {
                                p(154, 155);
                            }
                            break;
                        case 48:
                            if (this.F == 93 && i6 > 12) {
                                i6 = 12;
                            }
                            break;
                        case 49:
                            if (this.F == 101) {
                                int i77 = this.u;
                                this.u = i77 + 1;
                                iArr6[i77] = 46;
                            }
                            break;
                        case 50:
                            if (this.F == 115) {
                                int i78 = this.u;
                                this.u = i78 + 1;
                                iArr6[i78] = 49;
                            }
                            break;
                        case 51:
                            if (this.F == 114) {
                                int i79 = this.u;
                                this.u = i79 + 1;
                                iArr6[i79] = 52;
                            }
                            break;
                        case 52:
                            if ((137438953504L & j3) != 0) {
                                int i80 = this.u;
                                this.u = i80 + 1;
                                iArr6[i80] = 56;
                            }
                            break;
                        case 53:
                            if (this.F == 104) {
                                int i81 = this.u;
                                this.u = i81 + 1;
                                iArr6[i81] = 54;
                            }
                            break;
                        case 55:
                            if (this.F == 99) {
                                int i82 = this.u;
                                this.u = i82 + 1;
                                iArr6[i82] = 53;
                            }
                            break;
                        case 56:
                            if (this.F == 97) {
                                int i83 = this.u;
                                this.u = i83 + 1;
                                iArr6[i83] = 55;
                            }
                            break;
                        case 57:
                            if (this.F == 111) {
                                int i84 = this.u;
                                this.u = i84 + 1;
                                iArr6[i84] = 51;
                            }
                            break;
                        case 58:
                            if (this.F == 102) {
                                int i85 = this.u;
                                this.u = i85 + 1;
                                iArr6[i85] = 57;
                            }
                            break;
                        case 59:
                            if (this.F == 104) {
                                int i86 = this.u;
                                this.u = i86 + 1;
                                iArr6[i86] = 60;
                            }
                            break;
                        case 61:
                            if (this.F == 99) {
                                int i87 = this.u;
                                this.u = i87 + 1;
                                iArr6[i87] = 59;
                            }
                            break;
                        case 62:
                            if (this.F == 116) {
                                int i88 = this.u;
                                this.u = i88 + 1;
                                iArr6[i88] = 61;
                            }
                            break;
                        case 63:
                            if (this.F == 105) {
                                int i89 = this.u;
                                this.u = i89 + 1;
                                iArr6[i89] = 62;
                            }
                            break;
                        case 64:
                            if (this.F == 119) {
                                int i90 = this.u;
                                this.u = i90 + 1;
                                iArr6[i90] = 63;
                            }
                            break;
                        case 65:
                            if (this.F == 115) {
                                int i91 = this.u;
                                this.u = i91 + 1;
                                iArr6[i91] = 64;
                            }
                            break;
                        case 66:
                            if (this.F == 101) {
                                int i92 = this.u;
                                this.u = i92 + 1;
                                iArr6[i92] = 67;
                            }
                            break;
                        case 68:
                            if (this.F == 115) {
                                int i93 = this.u;
                                this.u = i93 + 1;
                                iArr6[i93] = 66;
                            }
                            break;
                        case 69:
                            if (this.F == 97) {
                                int i94 = this.u;
                                this.u = i94 + 1;
                                iArr6[i94] = 68;
                            }
                            break;
                        case 70:
                            if (this.F == 99) {
                                int i95 = this.u;
                                this.u = i95 + 1;
                                iArr6[i95] = 69;
                            }
                            break;
                        case 71:
                            if (this.F == 110) {
                                int i96 = this.u;
                                this.u = i96 + 1;
                                iArr6[i96] = 72;
                            }
                            break;
                        case 73:
                            if (this.F == 103) {
                                int i97 = this.u;
                                this.u = i97 + 1;
                                iArr6[i97] = 71;
                            }
                            break;
                        case 74:
                            if (this.F == 105) {
                                int i98 = this.u;
                                this.u = i98 + 1;
                                iArr6[i98] = 73;
                            }
                            break;
                        case 75:
                            if (this.F == 115) {
                                int i99 = this.u;
                                this.u = i99 + 1;
                                iArr6[i99] = 74;
                            }
                            break;
                        case 76:
                            if (this.F == 115) {
                                int i100 = this.u;
                                this.u = i100 + 1;
                                iArr6[i100] = 75;
                            }
                            break;
                        case 77:
                            if (this.F == 97) {
                                int i101 = this.u;
                                this.u = i101 + 1;
                                iArr6[i101] = 76;
                            }
                            break;
                        case 78:
                            if (this.F == 108) {
                                int i102 = this.u;
                                this.u = i102 + 1;
                                iArr6[i102] = 79;
                            }
                            break;
                        case 80:
                            if (this.F == 97) {
                                int i103 = this.u;
                                this.u = i103 + 1;
                                iArr6[i103] = 78;
                            }
                            break;
                        case 81:
                            if (this.F == 98) {
                                int i104 = this.u;
                                this.u = i104 + 1;
                                iArr6[i104] = 80;
                            }
                            break;
                        case 82:
                            if (this.F == 111) {
                                int i105 = this.u;
                                this.u = i105 + 1;
                                iArr6[i105] = 81;
                            }
                            break;
                        case 83:
                            if (this.F == 108) {
                                int i106 = this.u;
                                this.u = i106 + 1;
                                iArr6[i106] = 82;
                            }
                            break;
                        case 84:
                            if (this.F == 103) {
                                int i107 = this.u;
                                this.u = i107 + 1;
                                iArr6[i107] = 83;
                            }
                            break;
                        case 85:
                            if (this.F == 108) {
                                int i108 = this.u;
                                this.u = i108 + 1;
                                iArr6[i108] = 86;
                            }
                            break;
                        case 87:
                            if (this.F == 97) {
                                int i109 = this.u;
                                this.u = i109 + 1;
                                iArr6[i109] = 85;
                            }
                            break;
                        case 88:
                            if (this.F == 99) {
                                int i110 = this.u;
                                this.u = i110 + 1;
                                iArr6[i110] = 87;
                            }
                            break;
                        case 89:
                            if (this.F == 111) {
                                int i111 = this.u;
                                this.u = i111 + 1;
                                iArr6[i111] = 88;
                            }
                            break;
                        case 90:
                            if (this.F == 108) {
                                int i112 = this.u;
                                this.u = i112 + 1;
                                iArr6[i112] = 89;
                            }
                            break;
                        case 91:
                            if (this.F == 101) {
                                int i113 = this.u;
                                this.u = i113 + 1;
                                iArr6[i113] = 92;
                            }
                            break;
                        case 93:
                            if (this.F == 100) {
                                int i114 = this.u;
                                this.u = i114 + 1;
                                iArr6[i114] = 91;
                            }
                            break;
                        case 94:
                            if (this.F == 117) {
                                int i115 = this.u;
                                this.u = i115 + 1;
                                iArr6[i115] = 93;
                            }
                            break;
                        case 95:
                            if (this.F == 108) {
                                int i116 = this.u;
                                this.u = i116 + 1;
                                iArr6[i116] = 94;
                            }
                            break;
                        case 96:
                            if (this.F == 99) {
                                int i117 = this.u;
                                this.u = i117 + 1;
                                iArr6[i117] = 95;
                            }
                            break;
                        case 97:
                            if (this.F == 110) {
                                int i118 = this.u;
                                this.u = i118 + 1;
                                iArr6[i118] = 96;
                            }
                            break;
                        case 98:
                            if (this.F == 105) {
                                int i119 = this.u;
                                this.u = i119 + 1;
                                iArr6[i119] = 97;
                            }
                            break;
                        case 99:
                            if (this.F == 116) {
                                int i120 = this.u;
                                this.u = i120 + 1;
                                iArr6[i120] = 100;
                            }
                            break;
                        case 101:
                            if (this.F == 114) {
                                int i121 = this.u;
                                this.u = i121 + 1;
                                iArr6[i121] = 99;
                            }
                            break;
                        case 102:
                            if (this.F == 111) {
                                int i122 = this.u;
                                this.u = i122 + 1;
                                iArr6[i122] = 101;
                            }
                            break;
                        case 103:
                            if (this.F == 112) {
                                int i123 = this.u;
                                this.u = i123 + 1;
                                iArr6[i123] = 102;
                            }
                            break;
                        case 104:
                            if (this.F == 109) {
                                int i124 = this.u;
                                this.u = i124 + 1;
                                iArr6[i124] = 103;
                            }
                            break;
                        case 105:
                            if (this.F == 105) {
                                int i125 = this.u;
                                this.u = i125 + 1;
                                iArr6[i125] = 104;
                            }
                            break;
                        case 106:
                            if (this.F == 110) {
                                int i126 = this.u;
                                this.u = i126 + 1;
                                iArr6[i126] = 107;
                            }
                            break;
                        case 108:
                            if (this.F == 111) {
                                int i127 = this.u;
                                this.u = i127 + 1;
                                iArr6[i127] = 106;
                            }
                            break;
                        case 109:
                            if (this.F == 105) {
                                int i128 = this.u;
                                this.u = i128 + 1;
                                iArr6[i128] = 108;
                            }
                            break;
                        case 110:
                            if (this.F == 116) {
                                int i129 = this.u;
                                this.u = i129 + 1;
                                iArr6[i129] = 109;
                            }
                            break;
                        case 111:
                            if (this.F == 99) {
                                int i130 = this.u;
                                this.u = i130 + 1;
                                iArr6[i130] = 110;
                            }
                            break;
                        case 112:
                            if (this.F == 110) {
                                int i131 = this.u;
                                this.u = i131 + 1;
                                iArr6[i131] = 111;
                            }
                            break;
                        case 113:
                            if (this.F == 117) {
                                int i132 = this.u;
                                this.u = i132 + 1;
                                iArr6[i132] = 112;
                            }
                            break;
                        case 114:
                            if (this.F == 102) {
                                int i133 = this.u;
                                this.u = i133 + 1;
                                iArr6[i133] = 113;
                            }
                            break;
                        case 115:
                            if (this.F == 111) {
                                int i134 = this.u;
                                this.u = i134 + 1;
                                iArr6[i134] = 116;
                            }
                            break;
                        case 117:
                            if (this.F == 114) {
                                int i135 = this.u;
                                this.u = i135 + 1;
                                iArr6[i135] = 115;
                            }
                            break;
                        case 118:
                            if (this.F == 99) {
                                int i136 = this.u;
                                this.u = i136 + 1;
                                iArr6[i136] = 117;
                            }
                            break;
                        case 119:
                            if (this.F == 97) {
                                int i137 = this.u;
                                this.u = i137 + 1;
                                iArr6[i137] = 118;
                            }
                            break;
                        case 120:
                            if (this.F == 109) {
                                int i138 = this.u;
                                this.u = i138 + 1;
                                iArr6[i138] = 119;
                            }
                            break;
                        case 121:
                            if (this.F == 109) {
                                int i139 = this.u;
                                this.u = i139 + 1;
                                iArr6[i139] = 122;
                            }
                            break;
                        case 123:
                            if (this.F == 114) {
                                int i140 = this.u;
                                this.u = i140 + 1;
                                iArr6[i140] = 121;
                            }
                            break;
                        case 124:
                            if (this.F == 111) {
                                int i141 = this.u;
                                this.u = i141 + 1;
                                iArr6[i141] = 123;
                            }
                            break;
                        case 125:
                            if (this.F == 102) {
                                int i142 = this.u;
                                this.u = i142 + 1;
                                iArr6[i142] = 124;
                            }
                            break;
                        case 126:
                            if (this.F == 115) {
                                int i143 = this.u;
                                this.u = i143 + 1;
                                iArr6[i143] = 125;
                            }
                            break;
                        case 127:
                            if (this.F == 110) {
                                int i144 = this.u;
                                this.u = i144 + 1;
                                iArr6[i144] = 126;
                            }
                            break;
                        case 128:
                            if (this.F == 97) {
                                int i145 = this.u;
                                this.u = i145 + 1;
                                iArr6[i145] = 127;
                            }
                            break;
                        case 129:
                            if (this.F == 114) {
                                int i146 = this.u;
                                this.u = i146 + 1;
                                iArr6[i146] = 128;
                            }
                            break;
                        case 130:
                            if (this.F == 116) {
                                int i147 = this.u;
                                this.u = i147 + 1;
                                iArr6[i147] = 129;
                            }
                            break;
                        case 131:
                            if (this.F == 116) {
                                int i148 = this.u;
                                this.u = i148 + 1;
                                iArr6[i148] = 132;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                            if (this.F == 105) {
                                int i149 = this.u;
                                this.u = i149 + 1;
                                iArr6[i149] = 131;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                            if (this.F == 115) {
                                int i150 = this.u;
                                this.u = i150 + 1;
                                iArr6[i150] = 133;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                            if (this.F == 105) {
                                int i151 = this.u;
                                this.u = i151 + 1;
                                iArr6[i151] = 134;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                            if (this.F == 118) {
                                int i152 = this.u;
                                this.u = i152 + 1;
                                iArr6[i152] = 135;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                            if (this.F == 112) {
                                int i153 = this.u;
                                this.u = i153 + 1;
                                iArr6[i153] = 138;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                            if (this.F == 111) {
                                int i154 = this.u;
                                this.u = i154 + 1;
                                iArr6[i154] = 137;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                            if (this.F == 116) {
                                int i155 = this.u;
                                this.u = i155 + 1;
                                iArr6[i155] = 139;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                            if (this.F == 115) {
                                int i156 = this.u;
                                this.u = i156 + 1;
                                iArr6[i156] = 140;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                            if (this.F == 110) {
                                int i157 = this.u;
                                this.u = i157 + 1;
                                iArr6[i157] = 143;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                            if (this.F == 114) {
                                int i158 = this.u;
                                this.u = i158 + 1;
                                iArr6[i158] = 142;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
                            if (this.F == 117) {
                                int i159 = this.u;
                                this.u = i159 + 1;
                                iArr6[i159] = 144;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                            if (this.F == 116) {
                                int i160 = this.u;
                                this.u = i160 + 1;
                                iArr6[i160] = 145;
                            }
                            break;
                        case 147:
                            if (this.F == 101) {
                                int i161 = this.u;
                                this.u = i161 + 1;
                                iArr6[i161] = 146;
                            }
                            break;
                        case 148:
                            if (this.F == 114) {
                                int i162 = this.u;
                                this.u = i162 + 1;
                                iArr6[i162] = 147;
                            }
                            break;
                        case Opcodes.FCMPL /* 149 */:
                            if (this.F == 108) {
                                int i163 = this.u;
                                this.u = i163 + 1;
                                iArr6[i163] = 150;
                            }
                            break;
                        case 151:
                            if (this.F == 108) {
                                int i164 = this.u;
                                this.u = i164 + 1;
                                iArr6[i164] = 149;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
                            if (this.F == 97) {
                                int i165 = this.u;
                                this.u = i165 + 1;
                                iArr6[i165] = 151;
                            }
                            break;
                        case 153:
                            if (this.F == 99) {
                                int i166 = this.u;
                                this.u = i166 + 1;
                                iArr6[i166] = 152;
                            }
                            break;
                        case 154:
                            if (this.F == 103) {
                                int i167 = this.u;
                                this.u = i167 + 1;
                                iArr6[i167] = 155;
                            }
                            break;
                        case 156:
                            if (this.F == 110) {
                                int i168 = this.u;
                                this.u = i168 + 1;
                                iArr6[i168] = 154;
                            }
                            break;
                        case 157:
                            if (this.F == 105) {
                                int i169 = this.u;
                                this.u = i169 + 1;
                                iArr6[i169] = 156;
                            }
                            break;
                        case 158:
                            if (this.F == 116) {
                                int i170 = this.u;
                                this.u = i170 + 1;
                                iArr6[i170] = 157;
                            }
                            break;
                        case 159:
                            if (this.F == 116) {
                                int i171 = this.u;
                                this.u = i171 + 1;
                                iArr6[i171] = 158;
                            }
                            break;
                        case 160:
                            if (this.F == 101) {
                                int i172 = this.u;
                                this.u = i172 + 1;
                                iArr6[i172] = 159;
                            }
                            break;
                        case 161:
                            if (this.F == 115) {
                                int i173 = this.u;
                                this.u = i173 + 1;
                                iArr6[i173] = 160;
                            }
                            break;
                        case 162:
                            if (this.F == 116) {
                                int i174 = this.u;
                                this.u = i174 + 1;
                                iArr6[i174] = 163;
                            }
                            break;
                        case 163:
                            if ((274877907008L & j3) != 0) {
                                int i175 = this.u;
                                this.u = i175 + 1;
                                iArr6[i175] = 169;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME /* 164 */:
                            if (this.F == 116) {
                                int i176 = this.u;
                                this.u = i176 + 1;
                                iArr6[i176] = 165;
                            }
                            break;
                        case 166:
                            if (this.F == 97) {
                                int i177 = this.u;
                                this.u = i177 + 1;
                                iArr6[i177] = 164;
                            }
                            break;
                        case 167:
                            if (this.F == 109) {
                                int i178 = this.u;
                                this.u = i178 + 1;
                                iArr6[i178] = 166;
                            }
                            break;
                        case 168:
                            if (this.F == 114) {
                                int i179 = this.u;
                                this.u = i179 + 1;
                                iArr6[i179] = 167;
                            }
                            break;
                        case Opcodes.RET /* 169 */:
                            if (this.F == 111) {
                                int i180 = this.u;
                                this.u = i180 + 1;
                                iArr6[i180] = 168;
                            }
                            break;
                        case 170:
                            if (this.F == 117) {
                                int i181 = this.u;
                                this.u = i181 + 1;
                                iArr6[i181] = 162;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE /* 171 */:
                            if (this.F == 112) {
                                int i182 = this.u;
                                this.u = i182 + 1;
                                iArr6[i182] = 170;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR /* 172 */:
                            if (this.F == 116) {
                                int i183 = this.u;
                                this.u = i183 + 1;
                                iArr6[i183] = 171;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_SWITCH_COUNT /* 173 */:
                            if (this.F == 117) {
                                int i184 = this.u;
                                this.u = i184 + 1;
                                iArr6[i184] = 172;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE /* 174 */:
                            if (this.F == 111) {
                                int i185 = this.u;
                                this.u = i185 + 1;
                                iArr6[i185] = 173;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED /* 175 */:
                            if (this.F == 111) {
                                int i186 = this.u;
                                this.u = i186 + 1;
                                iArr6[i186] = 176;
                            }
                            break;
                        case 176:
                            if ((137438953504L & j3) != 0) {
                                int i187 = this.u;
                                this.u = i187 + 1;
                                iArr6[i187] = 180;
                            }
                            break;
                        case 177:
                            if (this.F == 99) {
                                p(156, 157);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT /* 179 */:
                            if (this.F == 93 && i6 > 30) {
                                i6 = 30;
                            }
                            break;
                        case 180:
                            if (this.F == 115) {
                                int i188 = this.u;
                                this.u = i188 + 1;
                                iArr6[i188] = 177;
                            }
                            break;
                        case 181:
                            if (this.F == 116) {
                                int i189 = this.u;
                                this.u = i189 + 1;
                                iArr6[i189] = 175;
                            }
                            break;
                        case 182:
                            if (this.F == 117) {
                                int i190 = this.u;
                                this.u = i190 + 1;
                                iArr6[i190] = 181;
                            }
                            break;
                        case 183:
                            if (this.F == 97) {
                                int i191 = this.u;
                                this.u = i191 + 1;
                                iArr6[i191] = 182;
                            }
                            break;
                        case 184:
                            if (this.F == 111) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_FRAME_META_CALLBACK, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_SEI);
                            }
                            break;
                        case 185:
                            if (this.F == 101) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                            if (this.F == 99) {
                                p(158, 159);
                            }
                            break;
                        case 188:
                            if (this.F == 93 && i6 > 31) {
                                i6 = 31;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP /* 189 */:
                            if (this.F == 115) {
                                int i192 = this.u;
                                this.u = i192 + 1;
                                iArr6[i192] = 186;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME /* 190 */:
                            if (this.F == 111) {
                                int i193 = this.u;
                                this.u = i193 + 1;
                                iArr6[i193] = 185;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_SPEED /* 191 */:
                            if (this.F == 116) {
                                int i194 = this.u;
                                this.u = i194 + 1;
                                iArr6[i194] = 190;
                            }
                            break;
                        case 192:
                            if (this.F == 117) {
                                int i195 = this.u;
                                this.u = i195 + 1;
                                iArr6[i195] = 191;
                            }
                            break;
                        case 193:
                            if (this.F == 97) {
                                int i196 = this.u;
                                this.u = i196 + 1;
                                iArr6[i196] = 192;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_JX_CODEC_LOW_LATENCY /* 194 */:
                            if (this.F == 69) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO /* 195 */:
                            if (this.F == 111) {
                                int i197 = this.u;
                                this.u = i197 + 1;
                                iArr6[i197] = 194;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE /* 196 */:
                            if (this.F == 116) {
                                int i198 = this.u;
                                this.u = i198 + 1;
                                iArr6[i198] = 195;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY /* 197 */:
                            if (this.F == 117) {
                                int i199 = this.u;
                                this.u = i199 + 1;
                                iArr6[i199] = 196;
                            }
                            break;
                        case 198:
                            if (this.F == 65) {
                                int i200 = this.u;
                                this.u = i200 + 1;
                                iArr6[i200] = 197;
                            }
                            break;
                        case 199:
                            if (this.F == 110) {
                                int i201 = this.u;
                                this.u = i201 + 1;
                                iArr6[i201] = 184;
                            }
                            break;
                        case 200:
                            if (this.F == 115) {
                                p(160, 161);
                            }
                            break;
                        case 202:
                            if (this.F == 93 && i6 > 32) {
                                i6 = 32;
                            }
                            break;
                        case 203:
                            if (this.F == 115) {
                                int i202 = this.u;
                                this.u = i202 + 1;
                                iArr6[i202] = 200;
                            }
                            break;
                        case 204:
                            if (this.F == 101) {
                                int i203 = this.u;
                                this.u = i203 + 1;
                                iArr6[i203] = 203;
                            }
                            break;
                        case 205:
                            if (this.F == 114) {
                                int i204 = this.u;
                                this.u = i204 + 1;
                                iArr6[i204] = 204;
                            }
                            break;
                        case 206:
                            if (this.F == 112) {
                                int i205 = this.u;
                                this.u = i205 + 1;
                                iArr6[i205] = 205;
                            }
                            break;
                        case 207:
                            if (this.F == 109) {
                                int i206 = this.u;
                                this.u = i206 + 1;
                                iArr6[i206] = 206;
                            }
                            break;
                        case 208:
                            if (this.F == 111) {
                                int i207 = this.u;
                                this.u = i207 + 1;
                                iArr6[i207] = 207;
                            }
                            break;
                        case 209:
                            if (this.F == 99) {
                                int i208 = this.u;
                                this.u = i208 + 1;
                                iArr6[i208] = 208;
                            }
                            break;
                        case 210:
                            if (this.F == 116) {
                                p(162, 163);
                            }
                            break;
                        case 212:
                            if (this.F == 93 && i6 > 33) {
                                i6 = 33;
                            }
                            break;
                        case 213:
                            if (this.F == 110) {
                                int i209 = this.u;
                                this.u = i209 + 1;
                                iArr6[i209] = 210;
                            }
                            break;
                        case 214:
                            if (this.F == 101) {
                                int i210 = this.u;
                                this.u = i210 + 1;
                                iArr6[i210] = 213;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY /* 215 */:
                            if (this.F == 109) {
                                int i211 = this.u;
                                this.u = i211 + 1;
                                iArr6[i211] = 214;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF /* 216 */:
                            if (this.F == 109) {
                                int i212 = this.u;
                                this.u = i212 + 1;
                                iArr6[i212] = 215;
                            }
                            break;
                        case 217:
                            if (this.F == 111) {
                                int i213 = this.u;
                                this.u = i213 + 1;
                                iArr6[i213] = 216;
                            }
                            break;
                        case 218:
                            if (this.F == 99) {
                                int i214 = this.u;
                                this.u = i214 + 1;
                                iArr6[i214] = 217;
                            }
                            break;
                        case 219:
                            if (this.F == 111) {
                                int i215 = this.u;
                                this.u = i215 + 1;
                                iArr6[i215] = 220;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM /* 220 */:
                            if ((281474976776192L & j3) != 0) {
                                int i216 = this.u;
                                this.u = i216 + 1;
                                iArr6[i216] = 226;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_ERROR /* 221 */:
                            if (this.F == 101) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 165);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG /* 223 */:
                            if (this.F == 93 && i6 > 35) {
                                i6 = 35;
                            }
                            break;
                        case 224:
                            if (this.F == 115) {
                                int i217 = this.u;
                                this.u = i217 + 1;
                                iArr6[i217] = 221;
                            }
                            break;
                        case 225:
                            if (this.F == 114) {
                                int i218 = this.u;
                                this.u = i218 + 1;
                                iArr6[i218] = 224;
                            }
                            break;
                        case 226:
                            if (this.F == 97) {
                                int i219 = this.u;
                                this.u = i219 + 1;
                                iArr6[i219] = 225;
                            }
                            break;
                        case 227:
                            if (this.F == 110) {
                                int i220 = this.u;
                                this.u = i220 + 1;
                                iArr6[i220] = 219;
                            }
                            break;
                        case 228:
                            if (this.F == 101) {
                                p(166, 168);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR /* 231 */:
                            if (this.F == 93 && i6 > 54) {
                                i6 = 54;
                            }
                            break;
                        case 232:
                            if (this.F == 115) {
                                int i221 = this.u;
                                this.u = i221 + 1;
                                iArr6[i221] = 228;
                            }
                            break;
                        case 233:
                            if (this.F == 108) {
                                int i222 = this.u;
                                this.u = i222 + 1;
                                iArr6[i222] = 232;
                            }
                            break;
                        case 234:
                            if (this.F == 101) {
                                int i223 = this.u;
                                this.u = i223 + 1;
                                iArr6[i223] = 233;
                            }
                            break;
                        case 235:
                            if (this.F == 107) {
                                p(Opcodes.RET, MediaPlayer.MEDIA_PLAYER_OPTION_BIT_RATE);
                            }
                            break;
                        case 238:
                            if (this.F == 93 && i6 > 55) {
                                i6 = 55;
                            }
                            break;
                        case 239:
                            if (this.F == 97) {
                                int i224 = this.u;
                                this.u = i224 + 1;
                                iArr6[i224] = 235;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA /* 240 */:
                            if (this.F == 101) {
                                int i225 = this.u;
                                this.u = i225 + 1;
                                iArr6[i225] = 239;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE /* 241 */:
                            if (this.F == 114) {
                                int i226 = this.u;
                                this.u = i226 + 1;
                                iArr6[i226] = 240;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE /* 242 */:
                            if (this.F == 98) {
                                int i227 = this.u;
                                this.u = i227 + 1;
                                iArr6[i227] = 241;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE /* 243 */:
                            if (this.F == 101) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DASH_ABR, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT /* 246 */:
                            if (this.F == 93 && i6 > 56) {
                                i6 = 56;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT /* 247 */:
                            if (this.F == 117) {
                                int i228 = this.u;
                                this.u = i228 + 1;
                                iArr6[i228] = 243;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT /* 248 */:
                            if (this.F == 110) {
                                int i229 = this.u;
                                this.u = i229 + 1;
                                iArr6[i229] = 247;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN /* 249 */:
                            if (this.F == 105) {
                                int i230 = this.u;
                                this.u = i230 + 1;
                                iArr6[i230] = 248;
                            }
                            break;
                        case 250:
                            if (this.F == 116) {
                                int i231 = this.u;
                                this.u = i231 + 1;
                                iArr6[i231] = 249;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR /* 251 */:
                            if (this.F == 110) {
                                int i232 = this.u;
                                this.u = i232 + 1;
                                iArr6[i232] = 250;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF /* 252 */:
                            if (this.F == 111) {
                                int i233 = this.u;
                                this.u = i233 + 1;
                                iArr6[i233] = 251;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT /* 253 */:
                            if (this.F == 99) {
                                int i234 = this.u;
                                this.u = i234 + 1;
                                iArr6[i234] = 252;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE /* 254 */:
                            if (this.F == 110) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_PLAY_SPEED, 177);
                            }
                            break;
                        case 257:
                            if (this.F == 93 && i6 > 57) {
                                i6 = 57;
                            }
                            break;
                        case 258:
                            if (this.F == 114) {
                                int i235 = this.u;
                                this.u = i235 + 1;
                                iArr6[i235] = 254;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME /* 259 */:
                            if (this.F == 117) {
                                int i236 = this.u;
                                this.u = i236 + 1;
                                iArr6[i236] = 258;
                            }
                            break;
                        case 260:
                            if (this.F == 116) {
                                int i237 = this.u;
                                this.u = i237 + 1;
                                iArr6[i237] = 259;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE /* 261 */:
                            if (this.F == 101) {
                                int i238 = this.u;
                                this.u = i238 + 1;
                                iArr6[i238] = 260;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC /* 262 */:
                            if (this.F == 114) {
                                int i239 = this.u;
                                this.u = i239 + 1;
                                iArr6[i239] = 261;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE /* 263 */:
                            if (this.F == 112) {
                                p(178, 180);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME /* 266 */:
                            if (this.F == 93 && i6 > 58) {
                                i6 = 58;
                            }
                            break;
                        case 267:
                            if (this.F == 111) {
                                int i240 = this.u;
                                this.u = i240 + 1;
                                iArr6[i240] = 263;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TRAN_CONNECT_TIME /* 268 */:
                            if (this.F == 116) {
                                int i241 = this.u;
                                this.u = i241 + 1;
                                iArr6[i241] = 267;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_FIRST_PACKET_TIME /* 269 */:
                            if (this.F == 115) {
                                int i242 = this.u;
                                this.u = i242 + 1;
                                iArr6[i242] = 268;
                            }
                            break;
                        case 270:
                            if (this.F == 104) {
                                p(181, 183);
                            }
                            break;
                        case 273:
                            if (this.F == 93 && i6 > 59) {
                                i6 = 59;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_RES_FINSIH_TIME /* 274 */:
                            if (this.F == 115) {
                                int i243 = this.u;
                                this.u = i243 + 1;
                                iArr6[i243] = 270;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME /* 275 */:
                            if (this.F == 117) {
                                int i244 = this.u;
                                this.u = i244 + 1;
                                iArr6[i244] = 274;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_POST_PREPARE /* 276 */:
                            if (this.F == 108) {
                                int i245 = this.u;
                                this.u = i245 + 1;
                                iArr6[i245] = 275;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE /* 277 */:
                            if (this.F == 102) {
                                int i246 = this.u;
                                this.u = i246 + 1;
                                iArr6[i246] = 276;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC /* 278 */:
                            if (this.F == 116) {
                                p(184, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL /* 281 */:
                            if (this.F == 93 && i6 > 60) {
                                i6 = 60;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS /* 282 */:
                            if (this.F == 116) {
                                p(187, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SHARP);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL /* 285 */:
                            if (this.F == 93 && i6 > 61) {
                                i6 = 61;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS /* 286 */:
                            if (this.F == 108) {
                                int i247 = this.u;
                                this.u = i247 + 1;
                                iArr6[i247] = 282;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_HANDLE_AUDIO_EXTRADATA /* 287 */:
                            if (this.F == 116) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME, 192);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_HTTP_AUTO_RANGE_OFFSET /* 290 */:
                            if (this.F == 93 && i6 > 62) {
                                i6 = 62;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT /* 291 */:
                            if (this.F == 114) {
                                int i248 = this.u;
                                this.u = i248 + 1;
                                iArr6[i248] = 287;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_GET_CACHE_TIMESTAMP /* 292 */:
                            if (this.F == 116) {
                                p(193, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD /* 295 */:
                            if (this.F == 93 && i6 > 63) {
                                i6 = 63;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_BUFFER_THRESHOLD_CONTROL /* 296 */:
                            if (this.F == 110) {
                                int i249 = this.u;
                                this.u = i249 + 1;
                                iArr6[i249] = 292;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SKIP_BUFFER_LIMIT /* 297 */:
                            if (this.F == 116) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_PRE_DECODE_AUTO_PAUSE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_REFRESH_BY_TIME /* 299 */:
                            if (this.F == 93 && i6 > 64) {
                                i6 = 64;
                            }
                            break;
                        case 300:
                            if (this.F == 108) {
                                int i250 = this.u;
                                this.u = i250 + 1;
                                iArr6[i250] = 297;
                            }
                            break;
                        case 301:
                            if (this.F == 117) {
                                int i251 = this.u;
                                this.u = i251 + 1;
                                iArr6[i251] = 300;
                            }
                            break;
                        case 302:
                            if (this.F == 97) {
                                int i252 = this.u;
                                this.u = i252 + 1;
                                iArr6[i252] = 301;
                            }
                            break;
                        case 303:
                            if (this.F == 102) {
                                int i253 = this.u;
                                this.u = i253 + 1;
                                iArr6[i253] = 302;
                            }
                            break;
                        case 304:
                            if (this.F == 101) {
                                int i254 = this.u;
                                this.u = i254 + 1;
                                iArr6[i254] = 303;
                            }
                            break;
                        case 305:
                            if (this.F == 100) {
                                int i255 = this.u;
                                this.u = i255 + 1;
                                iArr6[i255] = 304;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_PREDELAY /* 306 */:
                            if (this.F == 100) {
                                p(198, 200);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_START_PLAY_BUFFER_THRES /* 309 */:
                            if (this.F == 93 && i6 > 65) {
                                i6 = 65;
                            }
                            break;
                        case 310:
                            if (this.F == 101) {
                                int i256 = this.u;
                                this.u = i256 + 1;
                                iArr6[i256] = 306;
                            }
                            break;
                        case 311:
                            if (this.F == 116) {
                                int i257 = this.u;
                                this.u = i257 + 1;
                                iArr6[i257] = 310;
                            }
                            break;
                        case 312:
                            if (this.F == 115) {
                                int i258 = this.u;
                                this.u = i258 + 1;
                                iArr6[i258] = 311;
                            }
                            break;
                        case 313:
                            if (this.F == 101) {
                                int i259 = this.u;
                                this.u = i259 + 1;
                                iArr6[i259] = 312;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_WAIT_TIME_AFTER_FIRST_FRAME /* 314 */:
                            if (this.F == 110) {
                                int i260 = this.u;
                                this.u = i260 + 1;
                                iArr6[i260] = 313;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_STREAM_FORMAT /* 315 */:
                            if (this.F == 100) {
                                int i261 = this.u;
                                this.u = i261 + 1;
                                iArr6[i261] = 316;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CHECK_PACKET_CORRUPT /* 317 */:
                            if (this.F == 101) {
                                int i262 = this.u;
                                this.u = i262 + 1;
                                iArr6[i262] = 315;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_TFO_FALL_BACK_TIME /* 318 */:
                            if (this.F == 116) {
                                int i263 = this.u;
                                this.u = i263 + 1;
                                iArr6[i263] = 317;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_RENDER_TIME /* 319 */:
                            if (this.F == 115) {
                                int i264 = this.u;
                                this.u = i264 + 1;
                                iArr6[i264] = 318;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME /* 320 */:
                            if (this.F == 101) {
                                int i265 = this.u;
                                this.u = i265 + 1;
                                iArr6[i265] = 319;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RENDER_STALL_THRESHOLD /* 321 */:
                            if (this.F == 110) {
                                int i266 = this.u;
                                this.u = i266 + 1;
                                iArr6[i266] = 320;
                            }
                            break;
                        case 322:
                            if (this.F == 101) {
                                p(201, 203);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE /* 325 */:
                            if (this.F == 93 && i6 > 67) {
                                i6 = 67;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE /* 326 */:
                            if (this.F == 115) {
                                int i267 = this.u;
                                this.u = i267 + 1;
                                iArr6[i267] = 322;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_MAXDURATION /* 327 */:
                            if (this.F == 114) {
                                int i268 = this.u;
                                this.u = i268 + 1;
                                iArr6[i268] = 326;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_PROBESIZE /* 328 */:
                            if (this.F == 117) {
                                int i269 = this.u;
                                this.u = i269 + 1;
                                iArr6[i269] = 327;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_MAXDURATION /* 329 */:
                            if (this.F == 99) {
                                int i270 = this.u;
                                this.u = i270 + 1;
                                iArr6[i270] = 328;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST /* 330 */:
                            if (this.F == 101) {
                                int i271 = this.u;
                                this.u = i271 + 1;
                                iArr6[i271] = 329;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_MAX_AV_DIFF /* 331 */:
                            if (this.F == 114) {
                                int i272 = this.u;
                                this.u = i272 + 1;
                                iArr6[i272] = 330;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN /* 332 */:
                            if (this.F == 101) {
                                int i273 = this.u;
                                this.u = i273 + 1;
                                iArr6[i273] = 333;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_CACHE_SEI /* 334 */:
                            if (this.F == 115) {
                                int i274 = this.u;
                                this.u = i274 + 1;
                                iArr6[i274] = 332;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS /* 335 */:
                            if (this.F == 114) {
                                int i275 = this.u;
                                this.u = i275 + 1;
                                iArr6[i275] = 334;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME /* 336 */:
                            if (this.F == 117) {
                                int i276 = this.u;
                                this.u = i276 + 1;
                                iArr6[i276] = 335;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME /* 337 */:
                            if (this.F == 99) {
                                int i277 = this.u;
                                this.u = i277 + 1;
                                iArr6[i277] = 336;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_STREAM_INFO_FIND_END_TIME /* 338 */:
                            if (this.F == 101) {
                                int i278 = this.u;
                                this.u = i278 + 1;
                                iArr6[i278] = 337;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL /* 339 */:
                            if (this.F == 114) {
                                int i279 = this.u;
                                this.u = i279 + 1;
                                iArr6[i279] = 338;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO /* 340 */:
                            if (this.F == 107) {
                                p(204, 206);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS /* 343 */:
                            if (this.F == 93 && i6 > 69) {
                                i6 = 69;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS /* 344 */:
                            if (this.F == 99) {
                                int i280 = this.u;
                                this.u = i280 + 1;
                                iArr6[i280] = 340;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS /* 345 */:
                            if (this.F == 97) {
                                int i281 = this.u;
                                this.u = i281 + 1;
                                iArr6[i281] = 344;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME /* 346 */:
                            if (this.F == 98) {
                                int i282 = this.u;
                                this.u = i282 + 1;
                                iArr6[i282] = 345;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AV_NO_SYNC_THRESHOLD /* 347 */:
                            if (this.F == 108) {
                                int i283 = this.u;
                                this.u = i283 + 1;
                                iArr6[i283] = 346;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC /* 348 */:
                            if (this.F == 108) {
                                int i284 = this.u;
                                this.u = i284 + 1;
                                iArr6[i284] = 347;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_IS_TOO_LARGE_AV_DIFF /* 349 */:
                            if (this.F == 97) {
                                int i285 = this.u;
                                this.u = i285 + 1;
                                iArr6[i285] = 348;
                            }
                            break;
                        case 350:
                            if (this.F == 102) {
                                int i286 = this.u;
                                this.u = i286 + 1;
                                iArr6[i286] = 349;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED /* 351 */:
                            if (this.F == 101) {
                                int i287 = this.u;
                                this.u = i287 + 1;
                                iArr6[i287] = 352;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS /* 353 */:
                            if (this.F == 112) {
                                int i288 = this.u;
                                this.u = i288 + 1;
                                iArr6[i288] = 351;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY /* 354 */:
                            if (this.F == 97) {
                                int i289 = this.u;
                                this.u = i289 + 1;
                                iArr6[i289] = 353;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT /* 355 */:
                            if (this.F == 99) {
                                int i290 = this.u;
                                this.u = i290 + 1;
                                iArr6[i290] = 354;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU /* 356 */:
                            if (this.F == 115) {
                                int i291 = this.u;
                                this.u = i291 + 1;
                                iArr6[i291] = 355;
                            }
                            break;
                        case 357:
                            if (this.F == 101) {
                                int i292 = this.u;
                                this.u = i292 + 1;
                                iArr6[i292] = 356;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP /* 358 */:
                            if (this.F == 111) {
                                int i293 = this.u;
                                this.u = i293 + 1;
                                iArr6[i293] = 359;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP_FPS_LIMIT /* 359 */:
                            if ((137438953504L & j3) != 0) {
                                int i294 = this.u;
                                this.u = i294 + 1;
                                iArr6[i294] = 366;
                            }
                            break;
                        case 360:
                            if (this.F == 101) {
                                p(207, 208);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD /* 362 */:
                            if (this.F == 93 && i6 > 72) {
                                i6 = 72;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD /* 363 */:
                            if (this.F == 112) {
                                int i295 = this.u;
                                this.u = i295 + 1;
                                iArr6[i295] = 360;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME /* 364 */:
                            if (this.F == 97) {
                                int i296 = this.u;
                                this.u = i296 + 1;
                                iArr6[i296] = 363;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DEMUX_TIME /* 365 */:
                            if (this.F == 99) {
                                int i297 = this.u;
                                this.u = i297 + 1;
                                iArr6[i297] = 364;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DECODE_TIME /* 366 */:
                            if (this.F == 115) {
                                int i298 = this.u;
                                this.u = i298 + 1;
                                iArr6[i298] = 365;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LAST_AUDIO_DECODE_TIME /* 367 */:
                            if (this.F == 110) {
                                int i299 = this.u;
                                this.u = i299 + 1;
                                iArr6[i299] = 358;
                            }
                            break;
                        case 399:
                            if (this.F == 102) {
                                p(209, 210);
                            }
                            break;
                        case 401:
                            if (this.F == 93 && i6 > 36) {
                                i6 = 36;
                            }
                            break;
                        case 402:
                            if (this.F == 105) {
                                int i300 = this.u;
                                this.u = i300 + 1;
                                iArr6[i300] = 399;
                            }
                            break;
                        case 406:
                            if (this.F == 116) {
                                p(211, 212);
                            }
                            break;
                        case TTAdConstant.INTERACTION_TYPE_CODE /* 408 */:
                            if (this.F == 93 && i6 > 37) {
                                i6 = 37;
                            }
                            break;
                        case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                            if (this.F == 115) {
                                int i301 = this.u;
                                this.u = i301 + 1;
                                iArr6[i301] = 406;
                            }
                            break;
                        case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                            if (this.F == 105) {
                                int i302 = this.u;
                                this.u = i302 + 1;
                                iArr6[i302] = 409;
                            }
                            break;
                        case TTAdConstant.IMAGE_CODE /* 411 */:
                            if (this.F == 108) {
                                int i303 = this.u;
                                this.u = i303 + 1;
                                iArr6[i303] = 410;
                            }
                            break;
                        case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                            if (this.F == 115) {
                                p(213, 214);
                            }
                            break;
                        case TTAdConstant.LIVE_FEED_URL_CODE /* 417 */:
                            if (this.F == 93 && i6 > 38) {
                                i6 = 38;
                            }
                            break;
                        case TTAdConstant.DEEPLINK_FALL_BACK_CODE /* 418 */:
                            if (this.F == 109) {
                                int i304 = this.u;
                                this.u = i304 + 1;
                                iArr6[i304] = 415;
                            }
                            break;
                        case 419:
                            if (this.F == 101) {
                                int i305 = this.u;
                                this.u = i305 + 1;
                                iArr6[i305] = 418;
                            }
                            break;
                        case FlowControl.STATUS_FLOW_CTRL_ALL /* 420 */:
                            if (this.F == 116) {
                                int i306 = this.u;
                                this.u = i306 + 1;
                                iArr6[i306] = 419;
                            }
                            break;
                        case FlowControl.STATUS_FLOW_CTRL_CUR /* 421 */:
                            if (this.F == 105) {
                                int i307 = this.u;
                                this.u = i307 + 1;
                                iArr6[i307] = 420;
                            }
                            break;
                        case 425:
                            if (this.F == 112) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF);
                            }
                            break;
                        case 427:
                            if (this.F == 93 && i6 > 39) {
                                i6 = 39;
                            }
                            break;
                        case 428:
                            if (this.F == 101) {
                                int i308 = this.u;
                                this.u = i308 + 1;
                                iArr6[i308] = 425;
                            }
                            break;
                        case 429:
                            if (this.F == 115) {
                                int i309 = this.u;
                                this.u = i309 + 1;
                                iArr6[i309] = 428;
                            }
                            break;
                        case 433:
                            if (this.F == 114) {
                                p(217, 218);
                            }
                            break;
                        case 435:
                            if (this.F == 93 && i6 > 40) {
                                i6 = 40;
                            }
                            break;
                        case 436:
                            if (this.F == 101) {
                                int i310 = this.u;
                                this.u = i310 + 1;
                                iArr6[i310] = 433;
                            }
                            break;
                        case 437:
                            if (this.F == 118) {
                                int i311 = this.u;
                                this.u = i311 + 1;
                                iArr6[i311] = 436;
                            }
                            break;
                        case 438:
                            if (this.F == 111) {
                                int i312 = this.u;
                                this.u = i312 + 1;
                                iArr6[i312] = 437;
                            }
                            break;
                        case 439:
                            if (this.F == 99) {
                                int i313 = this.u;
                                this.u = i313 + 1;
                                iArr6[i313] = 438;
                            }
                            break;
                        case 440:
                            if (this.F == 101) {
                                int i314 = this.u;
                                this.u = i314 + 1;
                                iArr6[i314] = 439;
                            }
                            break;
                        case 441:
                            if (this.F == 114) {
                                int i315 = this.u;
                                this.u = i315 + 1;
                                iArr6[i315] = 440;
                            }
                            break;
                        case 445:
                            if (this.F == 116) {
                                p(219, MediaPlayer.MEDIA_PLAYER_OPTION_FASTOPEN_LIVE_STREAM);
                            }
                            break;
                        case 447:
                            if (this.F == 93 && i6 > 41) {
                                i6 = 41;
                            }
                            break;
                        case FileUtils.S_IRWXU /* 448 */:
                            if (this.F == 112) {
                                int i316 = this.u;
                                this.u = i316 + 1;
                                iArr6[i316] = 445;
                            }
                            break;
                        case 449:
                            if (this.F == 109) {
                                int i317 = this.u;
                                this.u = i317 + 1;
                                iArr6[i317] = 448;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME /* 450 */:
                            if (this.F == 101) {
                                int i318 = this.u;
                                this.u = i318 + 1;
                                iArr6[i318] = 449;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_PACKET_RECV_TIME /* 451 */:
                            if (this.F == 116) {
                                int i319 = this.u;
                                this.u = i319 + 1;
                                iArr6[i319] = 450;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_CONNECT_TIME /* 452 */:
                            if (this.F == 116) {
                                int i320 = this.u;
                                this.u = i320 + 1;
                                iArr6[i320] = 451;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_AUDIO_FIRSTSEG_CONNECT_TIME /* 453 */:
                            if (this.F == 97) {
                                int i321 = this.u;
                                this.u = i321 + 1;
                                iArr6[i321] = 452;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_DNS_TIME /* 457 */:
                            if (this.F == 114) {
                                int i322 = this.u;
                                this.u = i322 + 1;
                                iArr6[i322] = 458;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_PARAM_SEND_OUTLET_TIME /* 458 */:
                            if ((137438953504L & j3) != 0) {
                                int i323 = this.u;
                                this.u = i323 + 1;
                                iArr6[i323] = 463;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FIRST_VIDEO_SEND_OUTLET_TIME /* 459 */:
                            if (this.F == 104) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_ERROR, 222);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AVNOSYNC_REPORT_THRES /* 461 */:
                            if (this.F == 93 && i6 > 42) {
                                i6 = 42;
                            }
                            break;
                        case 462:
                            if (this.F == 99) {
                                int i324 = this.u;
                                this.u = i324 + 1;
                                iArr6[i324] = 459;
                            }
                            break;
                        case 463:
                            if (this.F == 97) {
                                int i325 = this.u;
                                this.u = i325 + 1;
                                iArr6[i325] = 462;
                            }
                            break;
                        case 464:
                            if (this.F == 111) {
                                int i326 = this.u;
                                this.u = i326 + 1;
                                iArr6[i326] = 457;
                            }
                            break;
                        case 465:
                            if (this.F == 102) {
                                int i327 = this.u;
                                this.u = i327 + 1;
                                iArr6[i327] = 464;
                            }
                            break;
                        case 469:
                            if (this.F == 108) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, 224);
                            }
                            break;
                        case 471:
                            if (this.F == 93 && i6 > 43) {
                                i6 = 43;
                            }
                            break;
                        case TTVideoEngine.PLAYER_OPTION_OUTPUT_LOG /* 472 */:
                            if (this.F == 97) {
                                int i328 = this.u;
                                this.u = i328 + 1;
                                iArr6[i328] = 469;
                            }
                            break;
                        case 473:
                            if (this.F == 99) {
                                int i329 = this.u;
                                this.u = i329 + 1;
                                iArr6[i329] = 472;
                            }
                            break;
                        case 474:
                            if (this.F == 111) {
                                int i330 = this.u;
                                this.u = i330 + 1;
                                iArr6[i330] = 473;
                            }
                            break;
                        case 475:
                            if (this.F == 108) {
                                int i331 = this.u;
                                this.u = i331 + 1;
                                iArr6[i331] = 474;
                            }
                            break;
                        case 479:
                            if (this.F == 108) {
                                p(225, 226);
                            }
                            break;
                        case 481:
                            if (this.F == 93 && i6 > 44) {
                                i6 = 44;
                            }
                            break;
                        case 482:
                            if (this.F == 97) {
                                int i332 = this.u;
                                this.u = i332 + 1;
                                iArr6[i332] = 479;
                            }
                            break;
                        case 483:
                            if (this.F == 98) {
                                int i333 = this.u;
                                this.u = i333 + 1;
                                iArr6[i333] = 482;
                            }
                            break;
                        case BuildConfig.VERSION_CODE /* 484 */:
                            if (this.F == 111) {
                                int i334 = this.u;
                                this.u = i334 + 1;
                                iArr6[i334] = 483;
                            }
                            break;
                        case 485:
                            if (this.F == 108) {
                                int i335 = this.u;
                                this.u = i335 + 1;
                                iArr6[i335] = 484;
                            }
                            break;
                        case 486:
                            if (this.F == 103) {
                                int i336 = this.u;
                                this.u = i336 + 1;
                                iArr6[i336] = 485;
                            }
                            break;
                        case 490:
                            if (this.F == 110) {
                                p(227, 228);
                            }
                            break;
                        case 492:
                            if (this.F == 93 && i6 > 45) {
                                i6 = 45;
                            }
                            break;
                        case 493:
                            if (this.F == 103) {
                                int i337 = this.u;
                                this.u = i337 + 1;
                                iArr6[i337] = 490;
                            }
                            break;
                        case 494:
                            if (this.F == 105) {
                                int i338 = this.u;
                                this.u = i338 + 1;
                                iArr6[i338] = 493;
                            }
                            break;
                        case 495:
                            if (this.F == 115) {
                                int i339 = this.u;
                                this.u = i339 + 1;
                                iArr6[i339] = 494;
                            }
                            break;
                        case 496:
                            if (this.F == 115) {
                                int i340 = this.u;
                                this.u = i340 + 1;
                                iArr6[i340] = 495;
                            }
                            break;
                        case 497:
                            if (this.F == 97) {
                                int i341 = this.u;
                                this.u = i341 + 1;
                                iArr6[i341] = 496;
                            }
                            break;
                        case 501:
                            if (this.F == 110) {
                                p(229, MediaPlayer.MEDIA_PLAYER_OPTION_NETWORK_TRY_COUNT);
                            }
                            break;
                        case 503:
                            if (this.F == 93 && i6 > 46) {
                                i6 = 46;
                            }
                            break;
                        case 504:
                            if (this.F == 111) {
                                int i342 = this.u;
                                this.u = i342 + 1;
                                iArr6[i342] = 501;
                            }
                            break;
                        case 505:
                            if (this.F == 105) {
                                int i343 = this.u;
                                this.u = i343 + 1;
                                iArr6[i343] = 504;
                            }
                            break;
                        case 506:
                            if (this.F == 116) {
                                int i344 = this.u;
                                this.u = i344 + 1;
                                iArr6[i344] = 505;
                            }
                            break;
                        case 507:
                            if (this.F == 99) {
                                int i345 = this.u;
                                this.u = i345 + 1;
                                iArr6[i345] = 506;
                            }
                            break;
                        case 508:
                            if (this.F == 110) {
                                int i346 = this.u;
                                this.u = i346 + 1;
                                iArr6[i346] = 507;
                            }
                            break;
                        case 509:
                            if (this.F == 117) {
                                int i347 = this.u;
                                this.u = i347 + 1;
                                iArr6[i347] = 508;
                            }
                            break;
                        case 510:
                            if (this.F == 102) {
                                int i348 = this.u;
                                this.u = i348 + 1;
                                iArr6[i348] = 509;
                            }
                            break;
                        case 514:
                            if (this.F == 111) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ALOG_WRITE_FUNC_ADDR, 232);
                            }
                            break;
                        case 516:
                            if (this.F == 93) {
                                if (i6 > 47) {
                                    i6 = 47;
                                }
                            }
                            break;
                        case 517:
                            if (this.F == 114) {
                                int i349 = this.u;
                                this.u = i349 + 1;
                                iArr6[i349] = 514;
                            }
                            break;
                        case 518:
                            if (this.F == 99) {
                                int i350 = this.u;
                                this.u = i350 + 1;
                                iArr6[i350] = 517;
                            }
                            break;
                        case 519:
                            if (this.F == 97) {
                                int i351 = this.u;
                                this.u = i351 + 1;
                                iArr6[i351] = 518;
                            }
                            break;
                        case 520:
                            if (this.F == 109) {
                                int i352 = this.u;
                                this.u = i352 + 1;
                                iArr6[i352] = 519;
                            }
                            break;
                        case 524:
                            if (this.F == 116) {
                                int i353 = this.u;
                                this.u = i353 + 1;
                                iArr6[i353] = 525;
                            }
                            break;
                        case UIMsg.MsgDefine.MSG_MSG_CENTER /* 525 */:
                            if ((274877907008L & j3) != 0) {
                                int i354 = this.u;
                                this.u = i354 + 1;
                                iArr6[i354] = 532;
                            }
                            break;
                        case 526:
                            if (this.F == 116) {
                                p(233, 234);
                            }
                            break;
                        case 528:
                            if (this.F == 93 && i6 > 48) {
                                i6 = 48;
                            }
                            break;
                        case 529:
                            if (this.F == 97) {
                                int i355 = this.u;
                                this.u = i355 + 1;
                                iArr6[i355] = 526;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE /* 530 */:
                            if (this.F == 109) {
                                int i356 = this.u;
                                this.u = i356 + 1;
                                iArr6[i356] = 529;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FORMATER_AUDIO_QUEUE_SIZE /* 531 */:
                            if (this.F == 114) {
                                int i357 = this.u;
                                this.u = i357 + 1;
                                iArr6[i357] = 530;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LLASH_FAST_OPEN /* 532 */:
                            if (this.F == 111) {
                                int i358 = this.u;
                                this.u = i358 + 1;
                                iArr6[i358] = 531;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE /* 533 */:
                            if (this.F == 117) {
                                int i359 = this.u;
                                this.u = i359 + 1;
                                iArr6[i359] = 524;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_INTERVAL /* 534 */:
                            if (this.F == 112) {
                                int i360 = this.u;
                                this.u = i360 + 1;
                                iArr6[i360] = 533;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_METHOD /* 535 */:
                            if (this.F == 116) {
                                int i361 = this.u;
                                this.u = i361 + 1;
                                iArr6[i361] = 534;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_SIZE /* 536 */:
                            if (this.F == 117) {
                                int i362 = this.u;
                                this.u = i362 + 1;
                                iArr6[i362] = 535;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_DURATION /* 537 */:
                            if (this.F == 111) {
                                int i363 = this.u;
                                this.u = i363 + 1;
                                iArr6[i363] = 536;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED /* 541 */:
                            if (this.F == 111) {
                                int i364 = this.u;
                                this.u = i364 + 1;
                                iArr6[i364] = 542;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_NATIVE_YV12_RENDER /* 542 */:
                            if ((137438953504L & j3) != 0) {
                                int i365 = this.u;
                                this.u = i365 + 1;
                                iArr6[i365] = 546;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_NON_KEY_FRAME_SWITCH_BUFFER_THRESHOLD /* 543 */:
                            if (this.F == 99) {
                                p(235, 236);
                            }
                            break;
                        case 545:
                            if (this.F == 93 && i6 > 49) {
                                i6 = 49;
                            }
                            break;
                        case 546:
                            if (this.F == 115) {
                                int i366 = this.u;
                                this.u = i366 + 1;
                                iArr6[i366] = 543;
                            }
                            break;
                        case 547:
                            if (this.F == 116) {
                                int i367 = this.u;
                                this.u = i367 + 1;
                                iArr6[i367] = 541;
                            }
                            break;
                        case 548:
                            if (this.F == 117) {
                                int i368 = this.u;
                                this.u = i368 + 1;
                                iArr6[i368] = 547;
                            }
                            break;
                        case 549:
                            if (this.F == 97) {
                                int i369 = this.u;
                                this.u = i369 + 1;
                                iArr6[i369] = 548;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CHANNELS /* 553 */:
                            if (this.F == 111) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_GET_RES_HEADERS, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_SAMPLE_RATE /* 554 */:
                            if (this.F == 101) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_TIMESTAMP_MONOTONIC);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ROTATION /* 555 */:
                            if (this.F == 99) {
                                p(237, 238);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET /* 557 */:
                            if (this.F == 93 && i6 > 50) {
                                i6 = 50;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_TIMESTAMP_MONOTONIC /* 558 */:
                            if (this.F == 115) {
                                int i370 = this.u;
                                this.u = i370 + 1;
                                iArr6[i370] = 555;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FEED_PACKET_UNTIL_EMPTY /* 559 */:
                            if (this.F == 111) {
                                int i371 = this.u;
                                this.u = i371 + 1;
                                iArr6[i371] = 554;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUX_NONBLOCK_READ /* 560 */:
                            if (this.F == 116) {
                                int i372 = this.u;
                                this.u = i372 + 1;
                                iArr6[i372] = 559;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_THREAD_PRIORITY /* 561 */:
                            if (this.F == 117) {
                                int i373 = this.u;
                                this.u = i373 + 1;
                                iArr6[i373] = 560;
                            }
                            break;
                        case 562:
                            if (this.F == 97) {
                                int i374 = this.u;
                                this.u = i374 + 1;
                                iArr6[i374] = 561;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AUDIOTRACK_SMOOTH_CLOCK /* 563 */:
                            if (this.F == 69) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_VIDEO_TIMESTAMP_MONOTONIC);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_SPILT_VOICE_WRITE /* 564 */:
                            if (this.F == 111) {
                                int i375 = this.u;
                                this.u = i375 + 1;
                                iArr6[i375] = 563;
                            }
                            break;
                        case MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT /* 565 */:
                            if (this.F == 116) {
                                int i376 = this.u;
                                this.u = i376 + 1;
                                iArr6[i376] = 564;
                            }
                            break;
                        case MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING /* 566 */:
                            if (this.F == 117) {
                                int i377 = this.u;
                                this.u = i377 + 1;
                                iArr6[i377] = 565;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LATENCYTIME /* 567 */:
                            if (this.F == 65) {
                                int i378 = this.u;
                                this.u = i378 + 1;
                                iArr6[i378] = 566;
                            }
                            break;
                        case 568:
                            if (this.F == 110) {
                                int i379 = this.u;
                                this.u = i379 + 1;
                                iArr6[i379] = 553;
                            }
                            break;
                        case 572:
                            if (this.F == 115) {
                                p(239, MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA);
                            }
                            break;
                        case 574:
                            if (this.F == 93 && i6 > 51) {
                                i6 = 51;
                            }
                            break;
                        case 575:
                            if (this.F == 115) {
                                int i380 = this.u;
                                this.u = i380 + 1;
                                iArr6[i380] = 572;
                            }
                            break;
                        case 576:
                            if (this.F == 101) {
                                int i381 = this.u;
                                this.u = i381 + 1;
                                iArr6[i381] = 575;
                            }
                            break;
                        case 577:
                            if (this.F == 114) {
                                int i382 = this.u;
                                this.u = i382 + 1;
                                iArr6[i382] = 576;
                            }
                            break;
                        case 578:
                            if (this.F == 112) {
                                int i383 = this.u;
                                this.u = i383 + 1;
                                iArr6[i383] = 577;
                            }
                            break;
                        case 579:
                            if (this.F == 109) {
                                int i384 = this.u;
                                this.u = i384 + 1;
                                iArr6[i384] = 578;
                            }
                            break;
                        case 580:
                            if (this.F == 111) {
                                int i385 = this.u;
                                this.u = i385 + 1;
                                iArr6[i385] = 579;
                            }
                            break;
                        case 581:
                            if (this.F == 99) {
                                int i386 = this.u;
                                this.u = i386 + 1;
                                iArr6[i386] = 580;
                            }
                            break;
                        case 585:
                            if (this.F == 109) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE);
                            }
                            break;
                        case 587:
                            if (this.F == 93 && i6 > 52) {
                                i6 = 52;
                            }
                            break;
                        case 588:
                            if (this.F == 114) {
                                int i387 = this.u;
                                this.u = i387 + 1;
                                iArr6[i387] = 585;
                            }
                            break;
                        case 589:
                            if (this.F == 111) {
                                int i388 = this.u;
                                this.u = i388 + 1;
                                iArr6[i388] = 588;
                            }
                            break;
                        case 590:
                            if (this.F == 102) {
                                int i389 = this.u;
                                this.u = i389 + 1;
                                iArr6[i389] = 589;
                            }
                            break;
                        case 591:
                            if (this.F == 115) {
                                int i390 = this.u;
                                this.u = i390 + 1;
                                iArr6[i390] = 590;
                            }
                            break;
                        case 592:
                            if (this.F == 110) {
                                int i391 = this.u;
                                this.u = i391 + 1;
                                iArr6[i391] = 591;
                            }
                            break;
                        case 593:
                            if (this.F == 97) {
                                int i392 = this.u;
                                this.u = i392 + 1;
                                iArr6[i392] = 592;
                            }
                            break;
                        case 594:
                            if (this.F == 114) {
                                int i393 = this.u;
                                this.u = i393 + 1;
                                iArr6[i393] = 593;
                            }
                            break;
                        case 595:
                            if (this.F == 116) {
                                int i394 = this.u;
                                this.u = i394 + 1;
                                iArr6[i394] = 594;
                            }
                            break;
                        case 599:
                            if (this.F == 104) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_SIZE, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_SIZE);
                            }
                            break;
                        case 601:
                            if (this.F == 93 && i6 > 53) {
                                i6 = 53;
                            }
                            break;
                        case 602:
                            if (this.F == 99) {
                                int i395 = this.u;
                                this.u = i395 + 1;
                                iArr6[i395] = 599;
                            }
                            break;
                        case 603:
                            if (this.F == 116) {
                                int i396 = this.u;
                                this.u = i396 + 1;
                                iArr6[i396] = 602;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_VIDEO_BUFLEN /* 604 */:
                            if (this.F == 105) {
                                int i397 = this.u;
                                this.u = i397 + 1;
                                iArr6[i397] = 603;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN /* 605 */:
                            if (this.F == 119) {
                                int i398 = this.u;
                                this.u = i398 + 1;
                                iArr6[i398] = 604;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_MAX_AV_POS_GAP /* 606 */:
                            if (this.F == 115) {
                                int i399 = this.u;
                                this.u = i399 + 1;
                                iArr6[i399] = 605;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_CREATE_TIME /* 627 */:
                            if (this.F == 101) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME /* 629 */:
                            if (this.F == 93 && i6 > 71) {
                                i6 = 71;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OPENED_TIME /* 630 */:
                            if (this.F == 112) {
                                int i400 = this.u;
                                this.u = i400 + 1;
                                iArr6[i400] = 627;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_START_TIME /* 631 */:
                            if (this.F == 97) {
                                int i401 = this.u;
                                this.u = i401 + 1;
                                iArr6[i401] = 630;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME /* 632 */:
                            if (this.F == 99) {
                                int i402 = this.u;
                                this.u = i402 + 1;
                                iArr6[i402] = 631;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_TERMINATED_DTS /* 633 */:
                            if (this.F == 115) {
                                int i403 = this.u;
                                this.u = i403 + 1;
                                iArr6[i403] = 632;
                            }
                            break;
                        case 634:
                            if (this.F == 101) {
                                int i404 = this.u;
                                this.u = i404 + 1;
                                iArr6[i404] = 633;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TOTAL_CACHED_LEN /* 639 */:
                            if (this.F == 111) {
                                int i405 = this.u;
                                this.u = i405 + 1;
                                iArr6[i405] = 640;
                            }
                            break;
                        case 640:
                            if ((137438953504L & j3) != 0) {
                                int i406 = this.u;
                                this.u = i406 + 1;
                                iArr6[i406] = 647;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PREVENT_DTS_BACK /* 641 */:
                            if (this.F == 101) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_LOOPER_TIMEOUT, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_EFFECT_TYPE /* 643 */:
                            if (this.F == 93 && i6 > 73) {
                                i6 = 73;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_LUFS /* 644 */:
                            if (this.F == 112) {
                                int i407 = this.u;
                                this.u = i407 + 1;
                                iArr6[i407] = 641;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AE_TAR_LUFS /* 645 */:
                            if (this.F == 97) {
                                int i408 = this.u;
                                this.u = i408 + 1;
                                iArr6[i408] = 644;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AE_SRC_PEAK /* 646 */:
                            if (this.F == 99) {
                                int i409 = this.u;
                                this.u = i409 + 1;
                                iArr6[i409] = 645;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL /* 647 */:
                            if (this.F == 115) {
                                int i410 = this.u;
                                this.u = i410 + 1;
                                iArr6[i410] = 646;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_SEI_ONCE /* 648 */:
                            if (this.F == 110) {
                                int i411 = this.u;
                                this.u = i411 + 1;
                                iArr6[i411] = 639;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ALGORITHM /* 651 */:
                        case 697:
                            if (this.F == 64 && i6 > 74) {
                                i6 = 74;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG /* 652 */:
                            if (this.F == 108) {
                                int i412 = this.u;
                                this.u = i412 + 1;
                                iArr6[i412] = 653;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS /* 654 */:
                        case 687:
                            if (this.F == 116) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SKIP_NULL_TAG);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_AVPH_DNS_PARSE /* 655 */:
                            if (this.F == 102) {
                                int i413 = this.u;
                                this.u = i413 + 1;
                                iArr6[i413] = 654;
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL /* 657 */:
                            if (this.F == 108) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_END_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_GET_STREAM_INFO_FIND_END_TIME);
                            }
                            break;
                        case 659:
                            if (this.F == 93 && i6 > 77) {
                                i6 = 77;
                            }
                            break;
                        case 660:
                        case 690:
                            if (this.F == 116) {
                                s(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL);
                            }
                            break;
                        case 661:
                            if (this.F == 102) {
                                int i414 = this.u;
                                this.u = i414 + 1;
                                iArr6[i414] = 660;
                            }
                            break;
                        case 664:
                            if ((576460745995190270L & j3) != 0) {
                                if (i6 > 78) {
                                    i6 = 78;
                                }
                                int i415 = this.u;
                                this.u = i415 + 1;
                                iArr6[i415] = 664;
                            }
                            break;
                        case TTAdConstant.STYLE_SIZE_RADIO_2_3 /* 666 */:
                            if (this.F == 91) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUTO_REOPEN);
                            }
                            break;
                        case 688:
                            if (this.F == 102) {
                                int i416 = this.u;
                                this.u = i416 + 1;
                                iArr6[i416] = 687;
                            }
                            break;
                        case 691:
                            if (this.F == 102) {
                                int i417 = this.u;
                                this.u = i417 + 1;
                                iArr6[i417] = 690;
                            }
                            break;
                        case 694:
                            if (this.F == 91) {
                                p(7, 8);
                            }
                            break;
                        case 698:
                            if (this.F == 64) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL, MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_POS);
                            }
                            break;
                        case 699:
                        case 700:
                            if ((576460745995190271L & j3) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                            }
                            break;
                        case 701:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_VIDEO_DIFF_THRESHOLD /* 711 */:
                            if (this.F == 92) {
                                s(702);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_REF_LEVEL /* 704 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_PRESENTATION_ID /* 705 */:
                            if ((576460745995190271L & j3) != 0) {
                                t(256, 260);
                            }
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_DOLBY_MIX_LEVEL /* 706 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_AVPH_STREAM_INFO /* 710 */:
                            if (this.F == 92) {
                                s(707);
                            }
                            break;
                        case 709:
                            if (this.F == 93 && i6 > 75) {
                                i6 = 75;
                            }
                            break;
                    }
                } while (i7 != i5);
            } else {
                int i418 = i9 >> 8;
                int i419 = i418 >> 6;
                long j4 = 1 << (i418 & 63);
                int i420 = (i9 & 255) >> 6;
                long j5 = 1 << (i9 & 63);
                do {
                    i7--;
                    int i421 = this.A[i7];
                    if (i421 == 1 || i421 == 2) {
                        if (q(i418, i419, i420, j4, j5)) {
                            if (i6 > 80) {
                                i6 = 80;
                            }
                            s(1);
                        }
                    } else if (i421 == 699 || i421 == 700) {
                        if (r(i418, i419, i420, j4, j5)) {
                            t(MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN, MediaPlayer.MEDIA_PLAYER_OPTION_ACCURATE_LAYOUT);
                        }
                    } else if (i421 == 704 || i421 == 705) {
                        if (r(i418, i419, i420, j4, j5)) {
                            t(256, 260);
                        }
                    } else if (i419 != 0) {
                        int i422 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
                    }
                } while (i7 != i5);
                if (i6 != Integer.MAX_VALUE) {
                }
                i4++;
                i7 = this.u;
                this.u = i5;
                i5 = 713 - i5;
                if (i7 == i5) {
                }
            }
            if (i6 != Integer.MAX_VALUE) {
            }
            i4++;
            i7 = this.u;
            this.u = i5;
            i5 = 713 - i5;
            if (i7 == i5) {
            }
        }
    }

    private TokenMgrError w0(Token token) {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append("Naming convention mismatch. Identifiers that are part of the template language (not the user specified ones) ");
        sb.append(this.n == 10 ? "must consistently use the same naming convention within the same template. This template uses " : "must use the configured naming convention, which is the ");
        int i = this.o;
        sb.append(i == 12 ? "camel case naming convention (like: exampleName) " : i == 11 ? "legacy naming convention (directive (tag) names are like examplename, everything else is like example_name) " : "??? (internal error)");
        if (this.p != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("estabilished by auto-detection at ");
            Token token2 = this.p;
            sb2.append(k8.h(token2.beginLine, token2.beginColumn));
            sb2.append(" by token ");
            sb2.append(iq3.G(this.p.image.trim()));
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append(", but the problematic token, ");
        sb.append(iq3.G(token.image.trim()));
        sb.append(", uses a different convention.");
        return new TokenMgrError(sb.toString(), 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
    }

    private int x(int i, int i2) {
        this.u = 3;
        int i3 = 0;
        this.A[0] = i;
        int i4 = i2;
        int i5 = 1;
        int i6 = Integer.MAX_VALUE;
        int i7 = 0;
        while (true) {
            int i8 = this.v + 1;
            this.v = i8;
            if (i8 == Integer.MAX_VALUE) {
                a();
            }
            int i9 = this.F;
            if (i9 < 64) {
                long j = 1 << i9;
                do {
                    i5--;
                    int i10 = this.A[i5];
                    if (i10 != 0) {
                        if (i10 != 1) {
                            if (i10 == 2) {
                                if ((j & (-1152921611981039105L)) != 0) {
                                    if (i6 > 80) {
                                        i6 = 80;
                                    }
                                    s(1);
                                } else if ((j & 4294977024L) != 0) {
                                    if (i6 > 79) {
                                        i6 = 79;
                                    }
                                    s(i3);
                                } else if ((j & 1152921607686062080L) != 0 && i6 > 81) {
                                    i6 = 81;
                                }
                            }
                        } else if ((j & (-1152921611981039105L)) != 0) {
                            s(1);
                            i6 = 80;
                        }
                    } else if ((j & 4294977024L) != 0) {
                        s(i3);
                        i6 = 79;
                    }
                } while (i5 != i7);
            } else if (i9 < 128) {
                long j2 = 1 << (i9 & 63);
                do {
                    i5--;
                    int i11 = this.A[i5];
                    if (i11 != 1) {
                        if (i11 == 2) {
                            if ((j2 & (-576460752437641217L)) != 0) {
                                if (i6 > 80) {
                                    i6 = 80;
                                }
                                s(1);
                            } else if ((j2 & 576460752437641216L) != 0 && i6 > 81) {
                                i6 = 81;
                            }
                        }
                    } else if ((j2 & (-576460752437641217L)) != 0) {
                        s(1);
                        i6 = 80;
                    }
                } while (i5 != i7);
            } else {
                int i12 = i9 >> 8;
                int i13 = i12 >> 6;
                long j3 = 1 << (i12 & 63);
                int i14 = (i9 & 255) >> 6;
                long j4 = 1 << (i9 & 63);
                do {
                    i5--;
                    int i15 = this.A[i5];
                    if (i15 == 1 || i15 == 2) {
                        if (q(i12, i13, i14, j3, j4)) {
                            if (i6 > 80) {
                                i6 = 80;
                            }
                            s(1);
                        }
                    } else if (i13 != 0) {
                        int i16 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    }
                } while (i5 != i7);
            }
            if (i6 != Integer.MAX_VALUE) {
                this.x = i6;
                this.w = i4;
                i6 = Integer.MAX_VALUE;
            }
            i4++;
            i5 = this.u;
            this.u = i7;
            i7 = 3 - i7;
            if (i5 == i7) {
                return i4;
            }
            try {
                this.F = this.y.l();
                i3 = 0;
            } catch (IOException unused) {
                return i4;
            }
        }
    }

    private TokenMgrError x0(Token token) {
        return new TokenMgrError("You can't have an \"" + token.image + "\" here, as there's nothing open that it could close.", 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:710:0x0470 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int y(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        this.u = 104;
        this.A[0] = i;
        int i10 = 1;
        int i11 = i2;
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 1;
        while (true) {
            int i15 = this.v + i10;
            this.v = i15;
            if (i15 == Integer.MAX_VALUE) {
                a();
            }
            int i16 = this.F;
            int i17 = 97;
            if (i16 < 64) {
                long j = 1 << i16;
                do {
                    int[] iArr = this.A;
                    i14--;
                    switch (iArr[i14]) {
                        case 0:
                            if ((j & 4294977024L) != 0) {
                                if (i13 > 85) {
                                    i13 = 85;
                                }
                                s(0);
                            }
                            break;
                        case 1:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS);
                            } else if ((j & 4294977024L) != 0) {
                                if (i13 > 85) {
                                    i13 = 85;
                                }
                                s(0);
                            } else {
                                int i18 = this.F;
                                if (i18 == 38) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED);
                                } else if (i18 == 46) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS);
                                } else if (i18 == 45) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT);
                                } else if (i18 == 47) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 357);
                                } else if (i18 == 35 || i18 == 36) {
                                    s(38);
                                } else if (i18 == 60) {
                                    s(27);
                                } else if (i18 != 39) {
                                    i8 = 34;
                                    if (i18 == 34) {
                                        t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                    }
                                    i9 = this.F;
                                    if (i9 != 36) {
                                        if (i13 > 142) {
                                            i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                        }
                                        u(i8, 35);
                                    } else if (i9 == 38) {
                                        if (i13 > 127) {
                                            i13 = 127;
                                        }
                                    } else if (i9 == 60 && i13 > 115) {
                                        i13 = 115;
                                    }
                                    if (this.F != 60) {
                                        int[] iArr2 = this.A;
                                        int i19 = this.u;
                                        this.u = i19 + 1;
                                        iArr2[i19] = 2;
                                    }
                                } else {
                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                }
                            }
                            i8 = 34;
                            i9 = this.F;
                            if (i9 != 36) {
                            }
                            if (this.F != 60) {
                            }
                            break;
                        case 2:
                            if ((j & 42949672960L) != 0) {
                                int i20 = this.u;
                                this.u = i20 + 1;
                                iArr[i20] = 4;
                            } else if (this.F == 61 && i13 > 143) {
                                i13 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 3:
                            if (this.F == 45 && i13 > 86) {
                                i13 = 86;
                            }
                            break;
                        case 4:
                            if (this.F == 45) {
                                int i21 = this.u;
                                this.u = i21 + 1;
                                iArr[i21] = 3;
                            }
                            break;
                        case 5:
                            if (this.F == 34) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 6:
                            if ((j & (-17179869185L)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 9:
                            if ((j & 287948901175001088L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 10:
                            if (this.F == 34 && i13 > 93) {
                                i13 = 93;
                            }
                            break;
                        case 11:
                            if ((j & 2305843576149377024L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 12:
                            if (this.F == 39) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 13:
                            if ((j & (-549755813889L)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 16:
                            if ((j & 287948901175001088L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 17:
                            if (this.F != 39 || i13 <= 93) {
                                break;
                            }
                            break;
                        case 18:
                            if ((j & 2305843576149377024L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 20:
                            if (this.F == 34) {
                                u(21, 22);
                            }
                            break;
                        case 21:
                            if ((j & (-17179869185L)) != 0) {
                                u(21, 22);
                            }
                            break;
                        case 22:
                            if (this.F == 34 && i13 > 94) {
                                i13 = 94;
                            }
                            break;
                        case 23:
                            if (this.F == 39) {
                                u(24, 25);
                            }
                            break;
                        case 24:
                            if ((j & (-549755813889L)) != 0) {
                                u(24, 25);
                            }
                            break;
                        case 25:
                            if (this.F != 39 || i13 <= 94) {
                                break;
                            }
                            break;
                        case 26:
                            if (this.F == 60 && i13 > 115) {
                                i13 = 115;
                            }
                            break;
                        case 27:
                            if (this.F == 61 && i13 > 116) {
                                i13 = 116;
                            }
                            break;
                        case 28:
                            if (this.F == 60) {
                                s(27);
                            }
                            break;
                        case 29:
                        case 92:
                            if (this.F == 38 && i13 > 127) {
                                i13 = 127;
                            }
                            break;
                        case 33:
                            if (this.F == 36) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 34:
                        case 104:
                            if ((j & 287948969894477824L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 36:
                            if ((j & 288335929267978240L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 39:
                            if (this.F == 36) {
                                s(38);
                            }
                            break;
                        case 40:
                            if (this.F == 35) {
                                s(38);
                            }
                            break;
                        case 41:
                            if (this.F != 61 || i13 <= 143) {
                                break;
                            }
                            break;
                        case 43:
                            if (this.F == 47) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 357);
                            }
                            break;
                        case 44:
                            if (this.F == 62 && i13 > 149) {
                                i13 = Opcodes.FCMPL;
                            }
                            break;
                        case 46:
                            if (this.F == 45) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT);
                            }
                            break;
                        case 47:
                            int i22 = this.F;
                            if (i22 == 38) {
                                int i23 = this.u;
                                this.u = i23 + 1;
                                iArr[i23] = 50;
                            } else if (i22 == 62 && i13 > 119) {
                                i13 = 119;
                            }
                            break;
                        case 48:
                            if (this.F != 59 || i13 <= 119) {
                                break;
                            }
                            break;
                        case 51:
                            if (this.F == 38) {
                                int i24 = this.u;
                                this.u = i24 + 1;
                                iArr[i24] = 50;
                            }
                            break;
                        case 52:
                            if (this.F == 46) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS);
                            }
                            break;
                        case 53:
                            int i25 = this.F;
                            if (i25 == 33) {
                                if (i13 > 101) {
                                    i13 = 101;
                                }
                                break;
                            } else if (i25 != 60 || i13 <= 101) {
                                break;
                            }
                            break;
                        case 54:
                            int i26 = this.F;
                            if (i26 == 46) {
                                int i27 = this.u;
                                this.u = i27 + 1;
                                iArr[i27] = 55;
                            }
                            if (i26 == 46) {
                                int i28 = this.u;
                                this.u = i28 + 1;
                                iArr[i28] = 53;
                            }
                            break;
                        case 55:
                            if (this.F != 33 || i13 <= 101) {
                                break;
                            }
                            break;
                        case 56:
                            if (this.F == 46) {
                                int i29 = this.u;
                                this.u = i29 + 1;
                                iArr[i29] = 55;
                            }
                            break;
                        case 57:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_VIDEO_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_PTS);
                            }
                            break;
                        case 58:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 97) {
                                    i13 = 97;
                                }
                                s(58);
                            }
                            break;
                        case 59:
                            if ((j & 287948901175001088L) != 0) {
                                u(59, 60);
                            }
                            break;
                        case 60:
                            if (this.F == 46) {
                                s(61);
                            }
                            break;
                        case 61:
                            if ((j & 287948901175001088L) != 0) {
                                if (i13 > 98) {
                                    i13 = 98;
                                }
                                s(61);
                            }
                            break;
                        case 78:
                            if (this.F == 38) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_DROP_AUDIO_COST_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED);
                            }
                            break;
                        case 79:
                            if (this.F != 59 || i13 <= 115) {
                                break;
                            }
                            break;
                        case 82:
                            if (this.F == 59) {
                                s(27);
                            }
                            break;
                        case 85:
                            if (this.F == 59 && i13 > 117) {
                                i13 = 117;
                            }
                            break;
                        case 88:
                            if (this.F == 61 && i13 > 118) {
                                i13 = 118;
                            }
                            break;
                        case 89:
                            if (this.F == 59) {
                                int i30 = this.u;
                                this.u = i30 + 1;
                                iArr[i30] = 88;
                            }
                            break;
                        case 93:
                            if (this.F != 59 || i13 <= 127) {
                                break;
                            }
                            break;
                        case 97:
                            if (this.F == 38) {
                                int i31 = this.u;
                                this.u = i31 + 1;
                                iArr[i31] = 96;
                            }
                            break;
                        case 98:
                            if (this.F == 59) {
                                int i32 = this.u;
                                this.u = i32 + 1;
                                iArr[i32] = 97;
                            }
                            break;
                    }
                } while (i14 != i12);
            } else if (i16 < 128) {
                long j2 = 1 << (i16 & 63);
                while (true) {
                    int[] iArr3 = this.A;
                    i14--;
                    switch (iArr3[i14]) {
                        case 1:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i13 > 142) {
                                    i5 = 34;
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i5 = 34;
                                }
                                u(i5, 35);
                            } else {
                                int i33 = this.F;
                                if (i33 == 92) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION);
                                } else if (i33 == 91) {
                                    int i34 = this.u;
                                    this.u = i34 + 1;
                                    iArr3[i34] = 41;
                                } else if (i33 == 124) {
                                    int i35 = this.u;
                                    this.u = i35 + 1;
                                    iArr3[i35] = 31;
                                }
                            }
                            int i36 = this.F;
                            if (i36 == 103) {
                                u(70, 103);
                            } else if (i36 == 108) {
                                u(63, 65);
                            } else if (i36 == 92) {
                                s(36);
                            } else if (i36 != 124) {
                                if (i36 == 114) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                                } else if (i36 == 91) {
                                    int[] iArr4 = this.A;
                                    int i37 = this.u;
                                    this.u = i37 + 1;
                                    iArr4[i37] = 2;
                                }
                            } else if (i13 > 128) {
                                i13 = 128;
                            }
                            break;
                        case 6:
                            if ((j2 & (-268435457)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 7:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI);
                            }
                            break;
                        case 8:
                            if (this.F == 120) {
                                int i38 = this.u;
                                this.u = i38 + 1;
                                iArr3[i38] = 9;
                            }
                            break;
                        case 9:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 11:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 13:
                            if ((j2 & (-268435457)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 14:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS);
                            }
                            break;
                        case 15:
                            if (this.F == 120) {
                                int i39 = this.u;
                                this.u = i39 + 1;
                                iArr3[i39] = 16;
                            }
                            break;
                        case 16:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 18:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 19:
                            if (this.F == 114) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                            }
                            break;
                        case 21:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                            break;
                        case 24:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                            break;
                        case 30:
                        case 31:
                            if (this.F == 124 && i13 > 128) {
                            }
                            break;
                        case 32:
                            if (this.F == 124) {
                                int i40 = this.u;
                                this.u = i40 + 1;
                                iArr3[i40] = 31;
                            }
                            break;
                        case 33:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 34:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i13 > 142) {
                                    i7 = 34;
                                    i6 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i6 = i13;
                                    i7 = 34;
                                }
                                u(i7, 35);
                                i13 = i6;
                            }
                            break;
                        case 35:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 37:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 38:
                            if (this.F == 123 && i13 > 143) {
                                i13 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 42:
                            if (this.F == 91) {
                                int i41 = this.u;
                                this.u = i41 + 1;
                                iArr3[i41] = 41;
                            }
                            break;
                        case 44:
                            if (this.F == 93 && i13 > 149) {
                                i13 = Opcodes.FCMPL;
                            }
                            break;
                        case 49:
                            if (this.F == 116) {
                                int i42 = this.u;
                                this.u = i42 + 1;
                                iArr3[i42] = 48;
                            }
                            break;
                        case 50:
                            if (this.F == 103) {
                                int i43 = this.u;
                                this.u = i43 + 1;
                                iArr3[i43] = 49;
                            }
                            break;
                        case 62:
                            if (this.F == 108) {
                                u(63, 65);
                            }
                            break;
                        case 63:
                            if (this.F == 116 && i13 > 115) {
                                i13 = 115;
                            }
                            break;
                        case 64:
                            if (this.F == 101 && i13 > 116) {
                                i13 = 116;
                            }
                            break;
                        case 65:
                        case 68:
                            if (this.F == 116) {
                                s(64);
                            }
                            break;
                        case 66:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_DEMUX_TIME, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_PTS_SYNCED_SEI_NOTIFICATION);
                            }
                            break;
                        case 67:
                            if (this.F == 108) {
                                s(63);
                            }
                            break;
                        case 69:
                            if (this.F == 108) {
                                int i44 = this.u;
                                this.u = i44 + 1;
                                iArr3[i44] = 68;
                            }
                            break;
                        case 70:
                            if (this.F == 116 && i13 > 117) {
                                i13 = 117;
                            }
                            break;
                        case 71:
                            if (this.F == 103) {
                                s(70);
                            }
                            break;
                        case 72:
                            if (this.F == 101 && i13 > 118) {
                                i13 = 118;
                            }
                            break;
                        case 73:
                        case 103:
                            if (this.F == 116) {
                                s(72);
                            }
                            break;
                        case 74:
                            if (this.F == 103) {
                                int i45 = this.u;
                                this.u = i45 + 1;
                                iArr3[i45] = 73;
                            }
                            break;
                        case 75:
                            if (this.F == 100 && i13 > 127) {
                                i13 = 127;
                            }
                            break;
                        case 76:
                            if (this.F == 110) {
                                int i46 = this.u;
                                this.u = i46 + 1;
                                iArr3[i46] = 75;
                            }
                            break;
                        case 77:
                            if (this.F == i17) {
                                int i47 = this.u;
                                this.u = i47 + 1;
                                iArr3[i47] = 76;
                            }
                            break;
                        case 80:
                            if (this.F == 116) {
                                int i48 = this.u;
                                this.u = i48 + 1;
                                iArr3[i48] = 79;
                            }
                            break;
                        case 81:
                            if (this.F == 108) {
                                int i49 = this.u;
                                this.u = i49 + 1;
                                iArr3[i49] = 80;
                            }
                            break;
                        case 83:
                            if (this.F == 116) {
                                int i50 = this.u;
                                this.u = i50 + 1;
                                iArr3[i50] = 82;
                            }
                            break;
                        case 84:
                            if (this.F == 108) {
                                int i51 = this.u;
                                this.u = i51 + 1;
                                iArr3[i51] = 83;
                            }
                            break;
                        case 86:
                            if (this.F == 116) {
                                int i52 = this.u;
                                this.u = i52 + 1;
                                iArr3[i52] = 85;
                            }
                            break;
                        case 87:
                            if (this.F == 103) {
                                int i53 = this.u;
                                this.u = i53 + 1;
                                iArr3[i53] = 86;
                            }
                            break;
                        case 90:
                            if (this.F == 116) {
                                int i54 = this.u;
                                this.u = i54 + 1;
                                iArr3[i54] = 89;
                            }
                            break;
                        case 91:
                            if (this.F == 103) {
                                int i55 = this.u;
                                this.u = i55 + 1;
                                iArr3[i55] = 90;
                            }
                            break;
                        case 94:
                            if (this.F == 112) {
                                int i56 = this.u;
                                this.u = i56 + 1;
                                iArr3[i56] = 93;
                            }
                            break;
                        case 95:
                            if (this.F == 109) {
                                int i57 = this.u;
                                this.u = i57 + 1;
                                iArr3[i57] = 94;
                            }
                            break;
                        case 96:
                            if (this.F == i17) {
                                int i58 = this.u;
                                this.u = i58 + 1;
                                iArr3[i58] = 95;
                            }
                            break;
                        case 99:
                            if (this.F == 112) {
                                int i59 = this.u;
                                this.u = i59 + 1;
                                iArr3[i59] = 98;
                            }
                            break;
                        case 100:
                            if (this.F == 109) {
                                int i60 = this.u;
                                this.u = i60 + 1;
                                iArr3[i60] = 99;
                            }
                            break;
                        case 101:
                            if (this.F == i17) {
                                int i61 = this.u;
                                this.u = i61 + 1;
                                iArr3[i61] = 100;
                            }
                            break;
                        case 102:
                            if (this.F == 103) {
                                u(70, 103);
                            }
                            break;
                        case 104:
                            if ((576460745995190271L & j2) != 0) {
                                if (i13 > 142) {
                                    i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            } else if (this.F == 92) {
                                s(36);
                            }
                            break;
                    }
                    if (i14 != i12) {
                        i17 = 97;
                    }
                }
            } else {
                int i62 = i16 >> 8;
                int i63 = i62 >> 6;
                long j3 = 1 << (i62 & 63);
                int i64 = (i16 & 255) >> 6;
                long j4 = 1 << (i16 & 63);
                do {
                    i14--;
                    int i65 = this.A[i14];
                    if (i65 != 1) {
                        if (i65 != 6) {
                            if (i65 != 13) {
                                if (i65 != 21) {
                                    if (i65 != 24) {
                                        if (i65 == 34 || i65 == 104) {
                                            if (r(i62, i63, i64, j3, j4)) {
                                                if (i13 > 142) {
                                                    i4 = 34;
                                                    i3 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                } else {
                                                    i3 = i13;
                                                    i4 = 34;
                                                }
                                                u(i4, 35);
                                                i13 = i3;
                                            }
                                        } else if (i63 != 0) {
                                            int i66 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                        }
                                    } else if (q(i62, i63, i64, j3, j4)) {
                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                                    }
                                } else if (q(i62, i63, i64, j3, j4)) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                                }
                            } else if (q(i62, i63, i64, j3, j4)) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                        } else if (q(i62, i63, i64, j3, j4)) {
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                        }
                    } else if (r(i62, i63, i64, j3, j4)) {
                        if (i13 > 142) {
                            i13 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                        }
                        u(34, 35);
                    }
                } while (i14 != i12);
            }
            if (i13 != Integer.MAX_VALUE) {
                this.x = i13;
                this.w = i11;
                i13 = Integer.MAX_VALUE;
            }
            i11++;
            i14 = this.u;
            this.u = i12;
            i12 = 104 - i12;
            if (i14 == i12) {
                return i11;
            }
            try {
                this.F = this.y.l();
                i10 = 1;
            } catch (IOException unused) {
                return i11;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0a27 A[LOOP:3: B:545:0x091e->B:600:0x0a27, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:606:0x09ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int z(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 101;
        this.u = 101;
        this.A[0] = i;
        int i12 = 1;
        int i13 = i2;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = 1;
        while (true) {
            int i17 = this.v + i12;
            this.v = i17;
            if (i17 == Integer.MAX_VALUE) {
                a();
            }
            int i18 = this.F;
            int i19 = 46;
            int i20 = 34;
            if (i18 < 64) {
                long j = 1 << i18;
                while (true) {
                    int[] iArr = this.A;
                    i16--;
                    int i21 = iArr[i16];
                    if (i21 != 33) {
                        if (i21 == i20) {
                            if ((j & 287948969894477824L) != 0) {
                                if (i15 > 142) {
                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                        } else if (i21 != 75) {
                            if (i21 != 76) {
                                if (i21 != 85) {
                                    if (i21 != 86) {
                                        switch (i21) {
                                            case 0:
                                                if ((j & 4294977024L) != 0) {
                                                    if (i15 > 85) {
                                                        i15 = 85;
                                                    }
                                                    s(0);
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if ((j & 287948901175001088L) != 0) {
                                                    if (i15 > 97) {
                                                        i15 = 97;
                                                    }
                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200);
                                                } else if ((j & 4294977024L) != 0) {
                                                    if (i15 > 85) {
                                                        i15 = 85;
                                                    }
                                                    s(0);
                                                } else {
                                                    int i22 = this.F;
                                                    if (i22 == 38) {
                                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500);
                                                    } else if (i22 == 46) {
                                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS);
                                                    } else if (i22 == 45) {
                                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS);
                                                    } else if (i22 == 35 || i22 == 36) {
                                                        s(38);
                                                    } else if (i22 == 60) {
                                                        s(27);
                                                    } else if (i22 == 39) {
                                                        t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                                    } else {
                                                        i7 = 34;
                                                        if (i22 == 34) {
                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                                        }
                                                        i8 = this.F;
                                                        if (i8 != 36) {
                                                            if (i15 > 142) {
                                                                i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                            }
                                                            u(i7, 35);
                                                        } else if (i8 != 38) {
                                                            i9 = 60;
                                                            if (i8 == 60 && i15 > 115) {
                                                                i15 = 115;
                                                            }
                                                            if (this.F == i9) {
                                                                int[] iArr2 = this.A;
                                                                int i23 = this.u;
                                                                this.u = i23 + 1;
                                                                iArr2[i23] = 2;
                                                            }
                                                        } else if (i15 > 127) {
                                                            i15 = 127;
                                                        }
                                                        i9 = 60;
                                                        if (this.F == i9) {
                                                        }
                                                    }
                                                }
                                                i7 = 34;
                                                i8 = this.F;
                                                if (i8 != 36) {
                                                }
                                                i9 = 60;
                                                if (this.F == i9) {
                                                }
                                                break;
                                            case 2:
                                                if ((j & 42949672960L) != 0) {
                                                    int i24 = this.u;
                                                    this.u = i24 + 1;
                                                    iArr[i24] = 4;
                                                    break;
                                                } else if (this.F == 61 && i15 > 143) {
                                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                if (this.F == 45 && i15 > 86) {
                                                    i15 = 86;
                                                    break;
                                                }
                                                break;
                                            case 4:
                                                if (this.F == 45) {
                                                    int i25 = this.u;
                                                    this.u = i25 + 1;
                                                    iArr[i25] = 3;
                                                }
                                                break;
                                            case 5:
                                                if (this.F == 34) {
                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                                }
                                                break;
                                            case 6:
                                                if ((j & (-17179869185L)) != 0) {
                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                                }
                                                break;
                                            default:
                                                switch (i21) {
                                                    case 9:
                                                        if ((j & 287948901175001088L) != 0) {
                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                                        }
                                                        break;
                                                    case 10:
                                                        if (this.F == 34 && i15 > 93) {
                                                            i15 = 93;
                                                            break;
                                                        }
                                                        break;
                                                    case 11:
                                                        if ((j & 2305843576149377024L) != 0) {
                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                                                        }
                                                        break;
                                                    case 12:
                                                        if (this.F == 39) {
                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                                        }
                                                        break;
                                                    case 13:
                                                        if ((j & (-549755813889L)) != 0) {
                                                            t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                                        }
                                                        break;
                                                    default:
                                                        switch (i21) {
                                                            case 16:
                                                                if ((j & 287948901175001088L) != 0) {
                                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                                                }
                                                                break;
                                                            case 17:
                                                                if (this.F != 39 || i15 <= 93) {
                                                                }
                                                                break;
                                                            case 18:
                                                                if ((j & 2305843576149377024L) != 0) {
                                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                                                                }
                                                                break;
                                                            default:
                                                                switch (i21) {
                                                                    case 20:
                                                                        if (this.F == 34) {
                                                                            u(21, 22);
                                                                        }
                                                                        break;
                                                                    case 21:
                                                                        if ((j & (-17179869185L)) != 0) {
                                                                            u(21, 22);
                                                                        }
                                                                        break;
                                                                    case 22:
                                                                        if (this.F == 34 && i15 > 94) {
                                                                            i15 = 94;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 23:
                                                                        if (this.F == 39) {
                                                                            u(24, 25);
                                                                        }
                                                                        break;
                                                                    case 24:
                                                                        if ((j & (-549755813889L)) != 0) {
                                                                            u(24, 25);
                                                                        }
                                                                        break;
                                                                    case 25:
                                                                        if (this.F != 39 || i15 <= 94) {
                                                                        }
                                                                        break;
                                                                    case 26:
                                                                        if (this.F == 60 && i15 > 115) {
                                                                            i15 = 115;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 27:
                                                                        if (this.F == 61 && i15 > 116) {
                                                                            i15 = 116;
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 28:
                                                                        if (this.F == 60) {
                                                                            s(27);
                                                                        }
                                                                        break;
                                                                    default:
                                                                        switch (i21) {
                                                                            case 36:
                                                                                if ((j & 288335929267978240L) != 0) {
                                                                                    if (i15 > 142) {
                                                                                        i10 = 34;
                                                                                        i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                                                    } else {
                                                                                        i10 = 34;
                                                                                    }
                                                                                    u(i10, 35);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 48:
                                                                                if (this.F == 38) {
                                                                                    int i26 = this.u;
                                                                                    this.u = i26 + 1;
                                                                                    iArr[i26] = 47;
                                                                                }
                                                                                break;
                                                                            case 49:
                                                                                if (this.F == 46) {
                                                                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSIONS);
                                                                                }
                                                                                break;
                                                                            case 50:
                                                                                int i27 = this.F;
                                                                                if (i27 != 33 ? !(i27 != 60 || i15 <= i11) : i15 > i11) {
                                                                                    i15 = 101;
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 51:
                                                                                int i28 = this.F;
                                                                                if (i28 == 46) {
                                                                                    int i29 = this.u;
                                                                                    this.u = i29 + 1;
                                                                                    iArr[i29] = 52;
                                                                                }
                                                                                if (i28 == 46) {
                                                                                    int i30 = this.u;
                                                                                    this.u = i30 + 1;
                                                                                    iArr[i30] = 50;
                                                                                }
                                                                                break;
                                                                            case 52:
                                                                                if (this.F != 33 || i15 <= i11) {
                                                                                }
                                                                                break;
                                                                            case 53:
                                                                                if (this.F == 46) {
                                                                                    int i31 = this.u;
                                                                                    this.u = i31 + 1;
                                                                                    iArr[i31] = 52;
                                                                                }
                                                                                break;
                                                                            case 54:
                                                                                if ((j & 287948901175001088L) != 0) {
                                                                                    if (i15 > 97) {
                                                                                        i15 = 97;
                                                                                    }
                                                                                    t(MediaPlayer.MEDIA_PLAYER_OPTION_QUEUE_MAX_FULL, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_200);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 55:
                                                                                if ((j & 287948901175001088L) != 0) {
                                                                                    if (i15 > 97) {
                                                                                        i15 = 97;
                                                                                    }
                                                                                    s(55);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 56:
                                                                                if ((j & 287948901175001088L) != 0) {
                                                                                    u(56, 57);
                                                                                }
                                                                                break;
                                                                            case 57:
                                                                                if (this.F == 46) {
                                                                                    s(58);
                                                                                }
                                                                                break;
                                                                            case 58:
                                                                                if ((j & 287948901175001088L) != 0) {
                                                                                    if (i15 > 98) {
                                                                                        i15 = 98;
                                                                                    }
                                                                                    s(58);
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 79:
                                                                                if (this.F == 59) {
                                                                                    s(27);
                                                                                }
                                                                                break;
                                                                            case 82:
                                                                                if (this.F == 59 && i15 > 117) {
                                                                                    i15 = 117;
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 89:
                                                                                break;
                                                                            case 90:
                                                                                if (this.F == 59 && i15 > 127) {
                                                                                    i15 = 127;
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            case 94:
                                                                                if (this.F == 38) {
                                                                                    int i32 = this.u;
                                                                                    this.u = i32 + 1;
                                                                                    iArr[i32] = 93;
                                                                                }
                                                                                break;
                                                                            case 95:
                                                                                if (this.F == 59) {
                                                                                    int i33 = this.u;
                                                                                    this.u = i33 + 1;
                                                                                    iArr[i33] = 94;
                                                                                }
                                                                                break;
                                                                            case 101:
                                                                                break;
                                                                            default:
                                                                                switch (i21) {
                                                                                    case 39:
                                                                                        if (this.F == 36) {
                                                                                            s(38);
                                                                                        }
                                                                                        break;
                                                                                    case 40:
                                                                                        if (this.F == 35) {
                                                                                            s(38);
                                                                                        }
                                                                                        break;
                                                                                    case 41:
                                                                                        if (this.F != 61 || i15 <= 143) {
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        switch (i21) {
                                                                                            case 43:
                                                                                                if (this.F == 45) {
                                                                                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSIONS);
                                                                                                }
                                                                                                break;
                                                                                            case 44:
                                                                                                int i34 = this.F;
                                                                                                if (i34 == 38) {
                                                                                                    int i35 = this.u;
                                                                                                    this.u = i35 + 1;
                                                                                                    iArr[i35] = 47;
                                                                                                    break;
                                                                                                } else if (i34 == 62 && i15 > 119) {
                                                                                                    i15 = 119;
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 45:
                                                                                                if (this.F != 59 || i15 <= 119) {
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                    case 29:
                                                                        if (this.F != 38 || i15 <= 127) {
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (this.F == 59) {
                                        int i36 = this.u;
                                        this.u = i36 + 1;
                                        iArr[i36] = 85;
                                    }
                                } else if (this.F == 61 && i15 > 118) {
                                    i15 = 118;
                                }
                            } else if (this.F != 59 || i15 <= 115) {
                            }
                        } else if (this.F == 38) {
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_300, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_POST_STALL_500);
                        }
                    } else if (this.F == 36) {
                        if (i15 > 142) {
                            i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                        }
                        u(34, 35);
                    }
                    if (i16 != i14) {
                        i20 = 34;
                    }
                }
            } else if (i18 < 128) {
                long j2 = 1 << (i18 & 63);
                while (true) {
                    int[] iArr3 = this.A;
                    i16--;
                    switch (iArr3[i16]) {
                        case 1:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i15 > 142) {
                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            } else {
                                int i37 = this.F;
                                if (i37 == 92) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE);
                                } else if (i37 == 91) {
                                    int i38 = this.u;
                                    this.u = i38 + 1;
                                    iArr3[i38] = 41;
                                } else if (i37 == 124) {
                                    int i39 = this.u;
                                    this.u = i39 + 1;
                                    iArr3[i39] = 31;
                                }
                            }
                            int i40 = this.F;
                            if (i40 == 103) {
                                u(67, 100);
                            } else if (i40 == 108) {
                                u(60, 62);
                            } else if (i40 == 92) {
                                s(36);
                            } else if (i40 != 124) {
                                if (i40 == 114) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                                } else if (i40 == 91) {
                                    int[] iArr4 = this.A;
                                    int i41 = this.u;
                                    this.u = i41 + 1;
                                    iArr4[i41] = 2;
                                }
                            } else if (i15 > 128) {
                                i15 = 128;
                            }
                            break;
                        case 6:
                            if ((j2 & (-268435457)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 7:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_PRIMING_WORK_AROUND, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODE_MULTI_SEI);
                            }
                            break;
                        case 8:
                            if (this.F == 120) {
                                int i42 = this.u;
                                this.u = i42 + 1;
                                iArr3[i42] = 9;
                            }
                            break;
                        case 9:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 11:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                            }
                            break;
                        case 13:
                            if ((j2 & (-268435457)) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 14:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_SWITCH, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_DECODE_MS_GAPS);
                            }
                            break;
                        case 15:
                            if (this.F == 120) {
                                int i43 = this.u;
                                this.u = i43 + 1;
                                iArr3[i43] = 16;
                            }
                            break;
                        case 16:
                            if ((j2 & 541165879422L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 18:
                            if ((j2 & 582179063439818752L) != 0) {
                                t(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                            break;
                        case 19:
                            if (this.F == 114) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_NOTIFY_ALL_SEI_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_LOADCONTROL_BUFFERINGTIMEOUT);
                            }
                            break;
                        case 21:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                            break;
                        case 24:
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                            break;
                        case 30:
                        case 31:
                            if (this.F == 124 && i15 > 128) {
                                i15 = 128;
                            }
                            break;
                        case 32:
                            if (this.F == 124) {
                                int i44 = this.u;
                                this.u = i44 + 1;
                                iArr3[i44] = 31;
                            }
                            break;
                        case 33:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i15 > 142) {
                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                }
                                u(34, 35);
                            }
                            break;
                        case 34:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i15 > 142) {
                                    i5 = 34;
                                    i4 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i4 = i15;
                                    i5 = 34;
                                }
                                u(i5, 35);
                                i15 = i4;
                            }
                            break;
                        case 35:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 37:
                            if (this.F == 92) {
                                s(36);
                            }
                            break;
                        case 38:
                            if (this.F == 123 && i15 > 143) {
                                i15 = MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE;
                            }
                            break;
                        case 42:
                            if (this.F == 91) {
                                int i45 = this.u;
                                this.u = i45 + 1;
                                iArr3[i45] = 41;
                            }
                            break;
                        case 46:
                            if (this.F == 116) {
                                int i46 = this.u;
                                this.u = i46 + 1;
                                iArr3[i46] = 45;
                            }
                            break;
                        case 47:
                            if (this.F == 103) {
                                int i47 = this.u;
                                this.u = i47 + 1;
                                iArr3[i47] = i19;
                            }
                            break;
                        case 59:
                            if (this.F == 108) {
                                u(60, 62);
                            }
                            break;
                        case 60:
                            if (this.F == 116 && i15 > 115) {
                                i15 = 115;
                            }
                            break;
                        case 61:
                            if (this.F == i11 && i15 > 116) {
                                i15 = 116;
                            }
                            break;
                        case 62:
                        case 65:
                            if (this.F == 116) {
                                s(61);
                            }
                            break;
                        case 63:
                            if (this.F == 92) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE);
                            }
                            break;
                        case 64:
                            if (this.F == 108) {
                                s(60);
                            }
                            break;
                        case 66:
                            if (this.F == 108) {
                                int i48 = this.u;
                                this.u = i48 + 1;
                                iArr3[i48] = 65;
                            }
                            break;
                        case 67:
                            if (this.F == 116 && i15 > 117) {
                                i15 = 117;
                            }
                            break;
                        case 68:
                            if (this.F == 103) {
                                s(67);
                            }
                            break;
                        case 69:
                            if (this.F == i11 && i15 > 118) {
                                i15 = 118;
                            }
                            break;
                        case 70:
                        case 100:
                            if (this.F == 116) {
                                s(69);
                            }
                            break;
                        case 71:
                            if (this.F == 103) {
                                int i49 = this.u;
                                this.u = i49 + 1;
                                iArr3[i49] = 70;
                            }
                            break;
                        case 72:
                            if (this.F == 100 && i15 > 127) {
                                i15 = 127;
                            }
                            break;
                        case 73:
                            if (this.F == 110) {
                                int i50 = this.u;
                                this.u = i50 + 1;
                                iArr3[i50] = 72;
                            }
                            break;
                        case 74:
                            if (this.F == 97) {
                                int i51 = this.u;
                                this.u = i51 + 1;
                                iArr3[i51] = 73;
                            }
                            break;
                        case 77:
                            if (this.F == 116) {
                                int i52 = this.u;
                                this.u = i52 + 1;
                                iArr3[i52] = 76;
                            }
                            break;
                        case 78:
                            if (this.F == 108) {
                                int i53 = this.u;
                                this.u = i53 + 1;
                                iArr3[i53] = 77;
                            }
                            break;
                        case 80:
                            if (this.F == 116) {
                                int i54 = this.u;
                                this.u = i54 + 1;
                                iArr3[i54] = 79;
                            }
                            break;
                        case 81:
                            if (this.F == 108) {
                                int i55 = this.u;
                                this.u = i55 + 1;
                                iArr3[i55] = 80;
                            }
                            break;
                        case 83:
                            if (this.F == 116) {
                                int i56 = this.u;
                                this.u = i56 + 1;
                                iArr3[i56] = 82;
                            }
                            break;
                        case 84:
                            if (this.F == 103) {
                                int i57 = this.u;
                                this.u = i57 + 1;
                                iArr3[i57] = 83;
                            }
                            break;
                        case 87:
                            if (this.F == 116) {
                                int i58 = this.u;
                                this.u = i58 + 1;
                                iArr3[i58] = 86;
                            }
                            break;
                        case 88:
                            if (this.F == 103) {
                                int i59 = this.u;
                                this.u = i59 + 1;
                                iArr3[i59] = 87;
                            }
                            break;
                        case 91:
                            if (this.F == 112) {
                                int i60 = this.u;
                                this.u = i60 + 1;
                                iArr3[i60] = 90;
                            }
                            break;
                        case 92:
                            if (this.F == 109) {
                                int i61 = this.u;
                                this.u = i61 + 1;
                                iArr3[i61] = 91;
                            }
                            break;
                        case 93:
                            if (this.F == 97) {
                                int i62 = this.u;
                                this.u = i62 + 1;
                                iArr3[i62] = 92;
                            }
                            break;
                        case 96:
                            if (this.F == 112) {
                                int i63 = this.u;
                                this.u = i63 + 1;
                                iArr3[i63] = 95;
                            }
                            break;
                        case 97:
                            if (this.F == 109) {
                                int i64 = this.u;
                                this.u = i64 + 1;
                                iArr3[i64] = 96;
                            }
                            break;
                        case 98:
                            if (this.F == 97) {
                                int i65 = this.u;
                                this.u = i65 + 1;
                                iArr3[i65] = 97;
                            }
                            break;
                        case 99:
                            if (this.F == 103) {
                                u(67, 100);
                            }
                            break;
                        case 101:
                            if ((j2 & 576460745995190271L) != 0) {
                                if (i15 > 142) {
                                    i6 = 34;
                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                } else {
                                    i6 = 34;
                                }
                                u(i6, 35);
                            } else if (this.F == 92) {
                                s(36);
                            }
                            break;
                    }
                    if (i16 != i14) {
                        i19 = 46;
                    }
                }
            } else {
                int i66 = i18 >> 8;
                int i67 = i66 >> 6;
                long j3 = 1 << (i66 & 63);
                int i68 = (i18 & 255) >> 6;
                long j4 = 1 << (i18 & 63);
                while (true) {
                    i16--;
                    int i69 = this.A[i16];
                    if (i69 != 1) {
                        if (i69 != 6) {
                            if (i69 != 13) {
                                if (i69 != 21) {
                                    if (i69 != 24) {
                                        if (i69 == 34 || i69 == i11) {
                                            if (r(i66, i67, i68, j3, j4)) {
                                                if (i15 > 142) {
                                                    i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                                                }
                                                u(34, 35);
                                                if (i16 != i14) {
                                                    i11 = 101;
                                                }
                                            }
                                        } else if (i67 != 0) {
                                            int i70 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                                        }
                                    } else if (q(i66, i67, i68, j3, j4)) {
                                        p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_QUERY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AUDIO_DEVICE_TYPE);
                                    }
                                } else if (q(i66, i67, i68, j3, j4)) {
                                    p(MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS, MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_AUDIO_QUERY);
                                }
                            } else if (q(i66, i67, i68, j3, j4)) {
                                p(MediaPlayer.MEDIA_PLAYER_OPTION_SPEEDX_DROP, 360);
                            }
                        } else if (q(i66, i67, i68, j3, j4)) {
                            p(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DECODER_STALL, MediaPlayer.MEDIA_PLAYER_OPTION_DECODER_STALL_THRESHOLD);
                        }
                        if (i16 != i14) {
                        }
                    } else {
                        if (r(i66, i67, i68, j3, j4)) {
                            if (i15 > 142) {
                                i3 = 34;
                                i15 = MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO;
                            } else {
                                i3 = 34;
                            }
                            u(i3, 35);
                        }
                        if (i16 != i14) {
                        }
                    }
                }
            }
            if (i15 != Integer.MAX_VALUE) {
                this.x = i15;
                this.w = i13;
                i15 = Integer.MAX_VALUE;
            }
            i13++;
            i16 = this.u;
            this.u = i14;
            i14 = 101 - i14;
            if (i16 == i14) {
                return i13;
            }
            try {
                this.F = this.y.l();
                i11 = 101;
                i12 = 1;
            } catch (IOException unused) {
                return i13;
            }
        }
    }

    private void z0(Token token) {
        int i = this.m;
        if ((i == 20 && token.kind == 84) || ((i == 21 && token.kind != 82) || (i == 22 && token.kind != 84))) {
            token.kind = 80;
            return;
        }
        if (this.f21087c == -1) {
            this.f21087c = this.s;
            c(2);
            return;
        }
        token.image.charAt(0);
        StringBuilder sb = new StringBuilder();
        sb.append("You can't start an interpolation (");
        sb.append(token.image);
        sb.append("...");
        sb.append(this.m == 22 ? "]" : "}");
        sb.append(") here as you are inside another interpolation.)");
        throw new TokenMgrError(sb.toString(), 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
    }

    void b(Token token) {
        if (this.x != 91) {
            return;
        }
        StringBuilder sb = this.C;
        pl3 pl3Var = this.y;
        int i = this.D;
        int i2 = this.w + 1;
        this.E = i2;
        sb.append(pl3Var.e(i + i2));
        if (this.e > 0) {
            c(3);
        } else if (this.l) {
            c(4);
        } else {
            c(2);
        }
    }

    public void c(int i) {
        if (i < 8 && i >= 0) {
            this.s = i;
            return;
        }
        throw new TokenMgrError("Error: Ignoring invalid lexical state : " + i + ". State unchanged.", 2);
    }

    void d(Token token) {
        String str;
        int i = this.x;
        if (i == 142) {
            StringBuilder sb = this.C;
            pl3 pl3Var = this.y;
            int i2 = this.D;
            int i3 = this.w + 1;
            this.E = i3;
            sb.append(pl3Var.e(i2 + i3));
            String str2 = token.image;
            if (str2.indexOf(92) != -1) {
                int length = str2.length();
                char[] cArr = new char[length - 1];
                int i4 = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    char cCharAt = str2.charAt(i5);
                    if (cCharAt != '\\') {
                        cArr[i4] = cCharAt;
                        i4++;
                    }
                }
                token.image = new String(cArr, 0, i4);
                return;
            }
            return;
        }
        if (i == 143) {
            StringBuilder sb2 = this.C;
            pl3 pl3Var2 = this.y;
            int i6 = this.D;
            int i7 = this.w + 1;
            this.E = i7;
            sb2.append(pl3Var2.e(i6 + i7));
            char c2 = token.image.charAt(0) != '[' ? '}' : ']';
            throw new TokenMgrError("You can't use " + token.image + "..." + c2 + " (an interpolation) here as you are already in FreeMarker-expression-mode. Thus, instead of " + token.image + "myExpression" + c2 + ", just write myExpression. (" + token.image + "..." + c2 + " is only used where otherwise static text is expected, i.e., outside FreeMarker tags and interpolations, or inside string literals.)", 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
        }
        if (i == 148) {
            StringBuilder sb3 = this.C;
            String[] strArr = s0;
            sb3.append(strArr[148]);
            this.E = strArr[148].length();
            if (this.g) {
                g();
                this.g = false;
            }
            if (this.i || this.f21087c != -1) {
                token.kind = MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS;
                return;
            } else {
                c(0);
                return;
            }
        }
        if (i == 149) {
            StringBuilder sb4 = this.C;
            pl3 pl3Var3 = this.y;
            int i8 = this.D;
            int i9 = this.w + 1;
            this.E = i9;
            sb4.append(pl3Var3.e(i8 + i9));
            if (this.k && (this.q >= freemarker.template.n.k || this.m == 22)) {
                String str3 = token.image;
                char cCharAt2 = str3.charAt(str3.length() - 1);
                boolean z = this.i;
                if ((!z && cCharAt2 != '>') || (z && cCharAt2 != ']')) {
                    throw new TokenMgrError("The tag shouldn't end with \"" + cCharAt2 + "\".", 0, token.beginLine, token.beginColumn, token.endLine, token.endColumn);
                }
            }
            if (this.g) {
                g();
                this.g = false;
            }
            c(0);
            return;
        }
        if (i == 154) {
            StringBuilder sb5 = this.C;
            pl3 pl3Var4 = this.y;
            int i10 = this.D;
            int i11 = this.w + 1;
            this.E = i11;
            sb5.append(pl3Var4.e(i10 + i11));
            if (this.f21085a.equals("-->")) {
                boolean zEndsWith = token.image.endsWith("]");
                boolean z2 = this.i;
                if (!(z2 && zEndsWith) && (z2 || zEndsWith)) {
                    return;
                }
                token.image += ";";
                c(0);
                return;
            }
            return;
        }
        if (i == 155) {
            StringBuilder sb6 = this.C;
            pl3 pl3Var5 = this.y;
            int i12 = this.D;
            int i13 = this.w + 1;
            this.E = i13;
            sb6.append(pl3Var5.e(i12 + i13));
            if (new StringTokenizer(this.C.toString(), " \t\n\r<>[]/#", false).nextToken().equals(this.f21085a)) {
                token.image += ";";
                c(0);
                return;
            }
            return;
        }
        switch (i) {
            case 6:
                StringBuilder sb7 = this.C;
                pl3 pl3Var6 = this.y;
                int i14 = this.D;
                int i15 = this.w + 1;
                this.E = i15;
                sb7.append(pl3Var6.e(i14 + i15));
                m(token, 0);
                return;
            case 7:
                StringBuilder sb8 = this.C;
                pl3 pl3Var7 = this.y;
                int i16 = this.D;
                int i17 = this.w + 1;
                this.E = i17;
                sb8.append(pl3Var7.e(i16 + i17));
                m(token, 0);
                return;
            case 8:
                StringBuilder sb9 = this.C;
                pl3 pl3Var8 = this.y;
                int i18 = this.D;
                int i19 = this.w + 1;
                this.E = i19;
                sb9.append(pl3Var8.e(i18 + i19));
                m(token, 2);
                return;
            case 9:
                StringBuilder sb10 = this.C;
                pl3 pl3Var9 = this.y;
                int i20 = this.D;
                int i21 = this.w + 1;
                this.E = i21;
                sb10.append(pl3Var9.e(i20 + i21));
                n(token, l(token, 4), 2);
                return;
            case 10:
                StringBuilder sb11 = this.C;
                pl3 pl3Var10 = this.y;
                int i22 = this.D;
                int i23 = this.w + 1;
                this.E = i23;
                sb11.append(pl3Var10.e(i22 + i23));
                m(token, 2);
                return;
            case 11:
                StringBuilder sb12 = this.C;
                pl3 pl3Var11 = this.y;
                int i24 = this.D;
                int i25 = this.w + 1;
                this.E = i25;
                sb12.append(pl3Var11.e(i24 + i25));
                m(token, 2);
                return;
            default:
                switch (i) {
                    case 13:
                        StringBuilder sb13 = this.C;
                        pl3 pl3Var12 = this.y;
                        int i26 = this.D;
                        int i27 = this.w + 1;
                        this.E = i27;
                        sb13.append(pl3Var12.e(i26 + i27));
                        n(token, l(token, 3), 2);
                        return;
                    case 14:
                        StringBuilder sb14 = this.C;
                        pl3 pl3Var13 = this.y;
                        int i28 = this.D;
                        int i29 = this.w + 1;
                        this.E = i29;
                        sb14.append(pl3Var13.e(i28 + i29));
                        m(token, 2);
                        return;
                    case 15:
                        StringBuilder sb15 = this.C;
                        pl3 pl3Var14 = this.y;
                        int i30 = this.D;
                        int i31 = this.w + 1;
                        this.E = i31;
                        sb15.append(pl3Var14.e(i30 + i31));
                        m(token, 2);
                        return;
                    case 16:
                        StringBuilder sb16 = this.C;
                        pl3 pl3Var15 = this.y;
                        int i32 = this.D;
                        int i33 = this.w + 1;
                        this.E = i33;
                        sb16.append(pl3Var15.e(i32 + i33));
                        m(token, 2);
                        return;
                    case 17:
                        StringBuilder sb17 = this.C;
                        pl3 pl3Var16 = this.y;
                        int i34 = this.D;
                        int i35 = this.w + 1;
                        this.E = i35;
                        sb17.append(pl3Var16.e(i34 + i35));
                        m(token, 2);
                        return;
                    case 18:
                        StringBuilder sb18 = this.C;
                        pl3 pl3Var17 = this.y;
                        int i36 = this.D;
                        int i37 = this.w + 1;
                        this.E = i37;
                        sb18.append(pl3Var17.e(i36 + i37));
                        m(token, 2);
                        return;
                    case 19:
                        StringBuilder sb19 = this.C;
                        pl3 pl3Var18 = this.y;
                        int i38 = this.D;
                        int i39 = this.w + 1;
                        this.E = i39;
                        sb19.append(pl3Var18.e(i38 + i39));
                        m(token, 2);
                        return;
                    case 20:
                        StringBuilder sb20 = this.C;
                        pl3 pl3Var19 = this.y;
                        int i40 = this.D;
                        int i41 = this.w + 1;
                        this.E = i41;
                        sb20.append(pl3Var19.e(i40 + i41));
                        m(token, 2);
                        return;
                    case 21:
                        StringBuilder sb21 = this.C;
                        pl3 pl3Var20 = this.y;
                        int i42 = this.D;
                        int i43 = this.w + 1;
                        this.E = i43;
                        sb21.append(pl3Var20.e(i42 + i43));
                        m(token, 2);
                        return;
                    case 22:
                        StringBuilder sb22 = this.C;
                        pl3 pl3Var21 = this.y;
                        int i44 = this.D;
                        int i45 = this.w + 1;
                        this.E = i45;
                        sb22.append(pl3Var21.e(i44 + i45));
                        m(token, 2);
                        return;
                    case 23:
                        StringBuilder sb23 = this.C;
                        pl3 pl3Var22 = this.y;
                        int i46 = this.D;
                        int i47 = this.w + 1;
                        this.E = i47;
                        sb23.append(pl3Var22.e(i46 + i47));
                        m(token, 2);
                        return;
                    case 24:
                        StringBuilder sb24 = this.C;
                        pl3 pl3Var23 = this.y;
                        int i48 = this.D;
                        int i49 = this.w + 1;
                        this.E = i49;
                        sb24.append(pl3Var23.e(i48 + i49));
                        m(token, 2);
                        return;
                    case 25:
                        StringBuilder sb25 = this.C;
                        pl3 pl3Var24 = this.y;
                        int i50 = this.D;
                        int i51 = this.w + 1;
                        this.E = i51;
                        sb25.append(pl3Var24.e(i50 + i51));
                        m(token, 2);
                        return;
                    case 26:
                        StringBuilder sb26 = this.C;
                        pl3 pl3Var25 = this.y;
                        int i52 = this.D;
                        int i53 = this.w + 1;
                        this.E = i53;
                        sb26.append(pl3Var25.e(i52 + i53));
                        m(token, 2);
                        return;
                    case 27:
                        StringBuilder sb27 = this.C;
                        pl3 pl3Var26 = this.y;
                        int i54 = this.D;
                        int i55 = this.w + 1;
                        this.E = i55;
                        sb27.append(pl3Var26.e(i54 + i55));
                        m(token, 2);
                        return;
                    case 28:
                        StringBuilder sb28 = this.C;
                        pl3 pl3Var27 = this.y;
                        int i56 = this.D;
                        int i57 = this.w + 1;
                        this.E = i57;
                        sb28.append(pl3Var27.e(i56 + i57));
                        m(token, 2);
                        return;
                    case 29:
                        StringBuilder sb29 = this.C;
                        pl3 pl3Var28 = this.y;
                        int i58 = this.D;
                        int i59 = this.w + 1;
                        this.E = i59;
                        sb29.append(pl3Var28.e(i58 + i59));
                        n(token, l(token, 6), 2);
                        return;
                    case 30:
                        StringBuilder sb30 = this.C;
                        pl3 pl3Var29 = this.y;
                        int i60 = this.D;
                        int i61 = this.w + 1;
                        this.E = i61;
                        sb30.append(pl3Var29.e(i60 + i61));
                        n(token, l(token, 4), 0);
                        return;
                    case 31:
                        StringBuilder sb31 = this.C;
                        pl3 pl3Var30 = this.y;
                        int i62 = this.D;
                        int i63 = this.w + 1;
                        this.E = i63;
                        sb31.append(pl3Var30.e(i62 + i63));
                        n(token, l(token, 2), 0);
                        return;
                    case 32:
                        StringBuilder sb32 = this.C;
                        pl3 pl3Var31 = this.y;
                        int i64 = this.D;
                        int i65 = this.w + 1;
                        this.E = i65;
                        sb32.append(pl3Var31.e(i64 + i65));
                        m(token, 0);
                        return;
                    case 33:
                        StringBuilder sb33 = this.C;
                        pl3 pl3Var32 = this.y;
                        int i66 = this.D;
                        int i67 = this.w + 1;
                        this.E = i67;
                        sb33.append(pl3Var32.e(i66 + i67));
                        m(token, 7);
                        this.f21085a = "comment";
                        return;
                    case 34:
                        StringBuilder sb34 = this.C;
                        pl3 pl3Var33 = this.y;
                        int i68 = this.D;
                        int i69 = this.w + 1;
                        this.E = i69;
                        sb34.append(pl3Var33.e(i68 + i69));
                        this.f21085a = "-->";
                        m(token, 7);
                        return;
                    case 35:
                        StringBuilder sb35 = this.C;
                        pl3 pl3Var34 = this.y;
                        int i70 = this.D;
                        int i71 = this.w + 1;
                        this.E = i71;
                        sb35.append(pl3Var34.e(i70 + i71));
                        int iL = l(token, 2);
                        n(token, iL, 7);
                        this.f21085a = iL == 12 ? "noParse" : "noparse";
                        return;
                    case 36:
                        StringBuilder sb36 = this.C;
                        pl3 pl3Var35 = this.y;
                        int i72 = this.D;
                        int i73 = this.w + 1;
                        this.E = i73;
                        sb36.append(pl3Var35.e(i72 + i73));
                        m(token, 0);
                        return;
                    case 37:
                        StringBuilder sb37 = this.C;
                        pl3 pl3Var36 = this.y;
                        int i74 = this.D;
                        int i75 = this.w + 1;
                        this.E = i75;
                        sb37.append(pl3Var36.e(i74 + i75));
                        m(token, 0);
                        return;
                    case 38:
                        StringBuilder sb38 = this.C;
                        pl3 pl3Var37 = this.y;
                        int i76 = this.D;
                        int i77 = this.w + 1;
                        this.E = i77;
                        sb38.append(pl3Var37.e(i76 + i77));
                        m(token, 0);
                        return;
                    case 39:
                        StringBuilder sb39 = this.C;
                        pl3 pl3Var38 = this.y;
                        int i78 = this.D;
                        int i79 = this.w + 1;
                        this.E = i79;
                        sb39.append(pl3Var38.e(i78 + i79));
                        m(token, 0);
                        return;
                    case 40:
                        StringBuilder sb40 = this.C;
                        pl3 pl3Var39 = this.y;
                        int i80 = this.D;
                        int i81 = this.w + 1;
                        this.E = i81;
                        sb40.append(pl3Var39.e(i80 + i81));
                        m(token, 0);
                        return;
                    case 41:
                        StringBuilder sb41 = this.C;
                        pl3 pl3Var40 = this.y;
                        int i82 = this.D;
                        int i83 = this.w + 1;
                        this.E = i83;
                        sb41.append(pl3Var40.e(i82 + i83));
                        m(token, 0);
                        return;
                    case 42:
                        StringBuilder sb42 = this.C;
                        pl3 pl3Var41 = this.y;
                        int i84 = this.D;
                        int i85 = this.w + 1;
                        this.E = i85;
                        sb42.append(pl3Var41.e(i84 + i85));
                        n(token, l(token, 3), 0);
                        return;
                    case 43:
                        StringBuilder sb43 = this.C;
                        pl3 pl3Var42 = this.y;
                        int i86 = this.D;
                        int i87 = this.w + 1;
                        this.E = i87;
                        sb43.append(pl3Var42.e(i86 + i87));
                        m(token, 0);
                        return;
                    case 44:
                        StringBuilder sb44 = this.C;
                        pl3 pl3Var43 = this.y;
                        int i88 = this.D;
                        int i89 = this.w + 1;
                        this.E = i89;
                        sb44.append(pl3Var43.e(i88 + i89));
                        m(token, 0);
                        return;
                    case 45:
                        StringBuilder sb45 = this.C;
                        pl3 pl3Var44 = this.y;
                        int i90 = this.D;
                        int i91 = this.w + 1;
                        this.E = i91;
                        sb45.append(pl3Var44.e(i90 + i91));
                        m(token, 0);
                        return;
                    case 46:
                        StringBuilder sb46 = this.C;
                        pl3 pl3Var45 = this.y;
                        int i92 = this.D;
                        int i93 = this.w + 1;
                        this.E = i93;
                        sb46.append(pl3Var45.e(i92 + i93));
                        m(token, 0);
                        return;
                    case 47:
                        StringBuilder sb47 = this.C;
                        pl3 pl3Var46 = this.y;
                        int i94 = this.D;
                        int i95 = this.w + 1;
                        this.E = i95;
                        sb47.append(pl3Var46.e(i94 + i95));
                        m(token, 0);
                        return;
                    case 48:
                        StringBuilder sb48 = this.C;
                        pl3 pl3Var47 = this.y;
                        int i96 = this.D;
                        int i97 = this.w + 1;
                        this.E = i97;
                        sb48.append(pl3Var47.e(i96 + i97));
                        n(token, l(token, 6), 0);
                        return;
                    case 49:
                        StringBuilder sb49 = this.C;
                        pl3 pl3Var48 = this.y;
                        int i98 = this.D;
                        int i99 = this.w + 1;
                        this.E = i99;
                        sb49.append(pl3Var48.e(i98 + i99));
                        n(token, l(token, 4), 0);
                        return;
                    case 50:
                        StringBuilder sb50 = this.C;
                        pl3 pl3Var49 = this.y;
                        int i100 = this.D;
                        int i101 = this.w + 1;
                        this.E = i101;
                        sb50.append(pl3Var49.e(i100 + i101));
                        n(token, l(token, 2), 0);
                        return;
                    case 51:
                        StringBuilder sb51 = this.C;
                        pl3 pl3Var50 = this.y;
                        int i102 = this.D;
                        int i103 = this.w + 1;
                        this.E = i103;
                        sb51.append(pl3Var50.e(i102 + i103));
                        m(token, 0);
                        return;
                    case 52:
                        StringBuilder sb52 = this.C;
                        pl3 pl3Var51 = this.y;
                        int i104 = this.D;
                        int i105 = this.w + 1;
                        this.E = i105;
                        sb52.append(pl3Var51.e(i104 + i105));
                        m(token, 0);
                        return;
                    case 53:
                        StringBuilder sb53 = this.C;
                        pl3 pl3Var52 = this.y;
                        int i106 = this.D;
                        int i107 = this.w + 1;
                        this.E = i107;
                        sb53.append(pl3Var52.e(i106 + i107));
                        m(token, 0);
                        return;
                    case 54:
                        StringBuilder sb54 = this.C;
                        pl3 pl3Var53 = this.y;
                        int i108 = this.D;
                        int i109 = this.w + 1;
                        this.E = i109;
                        sb54.append(pl3Var53.e(i108 + i109));
                        m(token, 0);
                        return;
                    case 55:
                        StringBuilder sb55 = this.C;
                        pl3 pl3Var54 = this.y;
                        int i110 = this.D;
                        int i111 = this.w + 1;
                        this.E = i111;
                        sb55.append(pl3Var54.e(i110 + i111));
                        m(token, 0);
                        return;
                    case 56:
                        StringBuilder sb56 = this.C;
                        pl3 pl3Var55 = this.y;
                        int i112 = this.D;
                        int i113 = this.w + 1;
                        this.E = i113;
                        sb56.append(pl3Var55.e(i112 + i113));
                        m(token, 0);
                        return;
                    case 57:
                        StringBuilder sb57 = this.C;
                        pl3 pl3Var56 = this.y;
                        int i114 = this.D;
                        int i115 = this.w + 1;
                        this.E = i115;
                        sb57.append(pl3Var56.e(i114 + i115));
                        m(token, 0);
                        return;
                    case 58:
                        StringBuilder sb58 = this.C;
                        pl3 pl3Var57 = this.y;
                        int i116 = this.D;
                        int i117 = this.w + 1;
                        this.E = i117;
                        sb58.append(pl3Var57.e(i116 + i117));
                        m(token, 0);
                        return;
                    case 59:
                        StringBuilder sb59 = this.C;
                        pl3 pl3Var58 = this.y;
                        int i118 = this.D;
                        int i119 = this.w + 1;
                        this.E = i119;
                        sb59.append(pl3Var58.e(i118 + i119));
                        m(token, 0);
                        return;
                    case 60:
                        StringBuilder sb60 = this.C;
                        pl3 pl3Var59 = this.y;
                        int i120 = this.D;
                        int i121 = this.w + 1;
                        this.E = i121;
                        sb60.append(pl3Var59.e(i120 + i121));
                        m(token, 0);
                        return;
                    case 61:
                        StringBuilder sb61 = this.C;
                        pl3 pl3Var60 = this.y;
                        int i122 = this.D;
                        int i123 = this.w + 1;
                        this.E = i123;
                        sb61.append(pl3Var60.e(i122 + i123));
                        m(token, 0);
                        return;
                    case 62:
                        StringBuilder sb62 = this.C;
                        pl3 pl3Var61 = this.y;
                        int i124 = this.D;
                        int i125 = this.w + 1;
                        this.E = i125;
                        sb62.append(pl3Var61.e(i124 + i125));
                        m(token, 0);
                        return;
                    case 63:
                        StringBuilder sb63 = this.C;
                        pl3 pl3Var62 = this.y;
                        int i126 = this.D;
                        int i127 = this.w + 1;
                        this.E = i127;
                        sb63.append(pl3Var62.e(i126 + i127));
                        m(token, 0);
                        return;
                    case 64:
                        StringBuilder sb64 = this.C;
                        pl3 pl3Var63 = this.y;
                        int i128 = this.D;
                        int i129 = this.w + 1;
                        this.E = i129;
                        sb64.append(pl3Var63.e(i128 + i129));
                        m(token, 0);
                        return;
                    case 65:
                        StringBuilder sb65 = this.C;
                        pl3 pl3Var64 = this.y;
                        int i130 = this.D;
                        int i131 = this.w + 1;
                        this.E = i131;
                        sb65.append(pl3Var64.e(i130 + i131));
                        m(token, 0);
                        return;
                    case 66:
                        StringBuilder sb66 = this.C;
                        pl3 pl3Var65 = this.y;
                        int i132 = this.D;
                        int i133 = this.w + 1;
                        this.E = i133;
                        sb66.append(pl3Var65.e(i132 + i133));
                        m(token, 2);
                        return;
                    case 67:
                        StringBuilder sb67 = this.C;
                        pl3 pl3Var66 = this.y;
                        int i134 = this.D;
                        int i135 = this.w + 1;
                        this.E = i135;
                        sb67.append(pl3Var66.e(i134 + i135));
                        m(token, 0);
                        return;
                    case 68:
                        StringBuilder sb68 = this.C;
                        pl3 pl3Var67 = this.y;
                        int i136 = this.D;
                        int i137 = this.w + 1;
                        this.E = i137;
                        sb68.append(pl3Var67.e(i136 + i137));
                        m(token, 2);
                        return;
                    case 69:
                        StringBuilder sb69 = this.C;
                        pl3 pl3Var68 = this.y;
                        int i138 = this.D;
                        int i139 = this.w + 1;
                        this.E = i139;
                        sb69.append(pl3Var68.e(i138 + i139));
                        m(token, 0);
                        return;
                    case 70:
                        StringBuilder sb70 = this.C;
                        pl3 pl3Var69 = this.y;
                        int i140 = this.D;
                        int i141 = this.w + 1;
                        this.E = i141;
                        sb70.append(pl3Var69.e(i140 + i141));
                        m(token, 2);
                        return;
                    case 71:
                        StringBuilder sb71 = this.C;
                        pl3 pl3Var70 = this.y;
                        int i142 = this.D;
                        int i143 = this.w + 1;
                        this.E = i143;
                        sb71.append(pl3Var70.e(i142 + i143));
                        m(token, 0);
                        return;
                    case 72:
                        StringBuilder sb72 = this.C;
                        pl3 pl3Var71 = this.y;
                        int i144 = this.D;
                        int i145 = this.w + 1;
                        this.E = i145;
                        sb72.append(pl3Var71.e(i144 + i145));
                        n(token, l(token, 2), 0);
                        return;
                    case 73:
                        StringBuilder sb73 = this.C;
                        pl3 pl3Var72 = this.y;
                        int i146 = this.D;
                        int i147 = this.w + 1;
                        this.E = i147;
                        sb73.append(pl3Var72.e(i146 + i147));
                        n(token, l(token, 2), 0);
                        return;
                    case 74:
                        StringBuilder sb74 = this.C;
                        pl3 pl3Var73 = this.y;
                        int i148 = this.D;
                        int i149 = this.w + 1;
                        this.E = i149;
                        sb74.append(pl3Var73.e(i148 + i149));
                        A0(token);
                        return;
                    case 75:
                        StringBuilder sb75 = this.C;
                        pl3 pl3Var74 = this.y;
                        int i150 = this.D;
                        int i151 = this.w + 1;
                        this.E = i151;
                        sb75.append(pl3Var74.e(i150 + i151));
                        B0(token);
                        return;
                    case 76:
                        StringBuilder sb76 = this.C;
                        pl3 pl3Var75 = this.y;
                        int i152 = this.D;
                        int i153 = this.w + 1;
                        this.E = i153;
                        sb76.append(pl3Var75.e(i152 + i153));
                        i(token);
                        return;
                    case 77:
                        StringBuilder sb77 = this.C;
                        pl3 pl3Var76 = this.y;
                        int i154 = this.D;
                        int i155 = this.w + 1;
                        this.E = i155;
                        sb77.append(pl3Var76.e(i154 + i155));
                        i(token);
                        return;
                    case 78:
                        StringBuilder sb78 = this.C;
                        pl3 pl3Var77 = this.y;
                        int i156 = this.D;
                        int i157 = this.w + 1;
                        this.E = i157;
                        sb78.append(pl3Var77.e(i156 + i157));
                        if (!this.k && this.q < freemarker.template.n.f21331b) {
                            token.kind = 80;
                            return;
                        }
                        char cCharAt3 = token.image.charAt(0);
                        if (!this.k && this.j) {
                            this.i = cCharAt3 == '[';
                            this.k = true;
                        }
                        if (cCharAt3 == '<' && this.i) {
                            token.kind = 80;
                            return;
                        }
                        if (cCharAt3 == '[' && !this.i) {
                            token.kind = 80;
                            return;
                        }
                        if (this.h) {
                            String str4 = token.image;
                            String strSubstring = str4.substring(str4.indexOf(35) + 1);
                            if (i8.f21089a.contains(strSubstring)) {
                                throw new TokenMgrError("#" + strSubstring + " is an existing directive, but the tag is malformed.  (See FreeMarker Manual / Directive Reference.)", 0, token.beginLine, token.beginColumn + 1, token.endLine, token.endColumn);
                            }
                            if (strSubstring.equals("set") || strSubstring.equals("var")) {
                                str = "Use #assign or #local or #global, depending on the intented scope (#assign is template-scope). (If you have seen this directive in use elsewhere, this was a planned directive, so maybe you need to upgrade FreeMarker.)";
                            } else if (strSubstring.equals("else_if") || strSubstring.equals("elif")) {
                                str = "Use #elseif.";
                            } else if (strSubstring.equals("no_escape")) {
                                str = "Use #noescape instead.";
                            } else if (strSubstring.equals("method")) {
                                str = "Use #function instead.";
                            } else if (strSubstring.equals("head") || strSubstring.equals("template") || strSubstring.equals("fm")) {
                                str = "You may meant #ftl.";
                            } else if (strSubstring.equals("try") || strSubstring.equals("atempt")) {
                                str = "You may meant #attempt.";
                            } else if (strSubstring.equals("for") || strSubstring.equals("each") || strSubstring.equals("iterate") || strSubstring.equals("iterator")) {
                                str = "You may meant #list (http://freemarker.org/docs/ref_directive_list.html).";
                            } else if (strSubstring.equals("prefix")) {
                                str = "You may meant #import. (If you have seen this directive in use elsewhere, this was a planned directive, so maybe you need to upgrade FreeMarker.)";
                            } else if (strSubstring.equals(MapController.ITEM_LAYER_TAG) || strSubstring.equals("row") || strSubstring.equals("rows")) {
                                str = "You may meant #items.";
                            } else if (strSubstring.equals("separator") || strSubstring.equals("separate") || strSubstring.equals("separ")) {
                                str = "You may meant #sep.";
                            } else {
                                str = "Help (latest version): http://freemarker.org/docs/ref_directive_alphaidx.html; you're using FreeMarker " + freemarker.template.a.x2() + ".";
                            }
                            StringBuilder sb79 = new StringBuilder();
                            sb79.append("Unknown directive: #");
                            sb79.append(strSubstring);
                            sb79.append(str != null ? ". " + str : "");
                            throw new TokenMgrError(sb79.toString(), 0, token.beginLine, token.beginColumn + 1, token.endLine, token.endColumn);
                        }
                        return;
                    default:
                        switch (i) {
                            case 82:
                                StringBuilder sb80 = this.C;
                                String[] strArr2 = s0;
                                sb80.append(strArr2[82]);
                                this.E = strArr2[82].length();
                                z0(token);
                                return;
                            case 83:
                                StringBuilder sb81 = this.C;
                                String[] strArr3 = s0;
                                sb81.append(strArr3[83]);
                                this.E = strArr3[83].length();
                                z0(token);
                                return;
                            case 84:
                                StringBuilder sb82 = this.C;
                                String[] strArr4 = s0;
                                sb82.append(strArr4[84]);
                                this.E = strArr4[84].length();
                                z0(token);
                                return;
                            default:
                                switch (i) {
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                                        StringBuilder sb83 = this.C;
                                        String[] strArr5 = s0;
                                        sb83.append(strArr5[133]);
                                        this.E = strArr5[133].length();
                                        this.f++;
                                        return;
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                                        StringBuilder sb84 = this.C;
                                        String[] strArr6 = s0;
                                        sb84.append(strArr6[134]);
                                        this.E = strArr6[134].length();
                                        int i158 = this.f;
                                        if (i158 > 0) {
                                            this.f = i158 - 1;
                                            return;
                                        }
                                        int i159 = this.m;
                                        if (i159 == 22 && this.f21087c != -1) {
                                            h(token);
                                            return;
                                        }
                                        if ((!this.i && (this.q >= freemarker.template.n.k || i159 == 22)) || this.f21087c != -1) {
                                            throw x0(token);
                                        }
                                        token.kind = 148;
                                        if (this.g) {
                                            g();
                                            this.g = false;
                                        }
                                        c(0);
                                        return;
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                                        StringBuilder sb85 = this.C;
                                        String[] strArr7 = s0;
                                        sb85.append(strArr7[135]);
                                        this.E = strArr7[135].length();
                                        int i160 = this.e + 1;
                                        this.e = i160;
                                        if (i160 == 1) {
                                            c(3);
                                            return;
                                        }
                                        return;
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                                        StringBuilder sb86 = this.C;
                                        String[] strArr8 = s0;
                                        sb86.append(strArr8[136]);
                                        this.E = strArr8[136].length();
                                        int i161 = this.e - 1;
                                        this.e = i161;
                                        if (i161 == 0) {
                                            if (this.l) {
                                                c(4);
                                                return;
                                            } else {
                                                c(2);
                                                return;
                                            }
                                        }
                                        return;
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                                        StringBuilder sb87 = this.C;
                                        String[] strArr9 = s0;
                                        sb87.append(strArr9[137]);
                                        this.E = strArr9[137].length();
                                        this.d++;
                                        return;
                                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                                        StringBuilder sb88 = this.C;
                                        String[] strArr10 = s0;
                                        sb88.append(strArr10[138]);
                                        this.E = strArr10[138].length();
                                        int i162 = this.d;
                                        if (i162 > 0) {
                                            this.d = i162 - 1;
                                            return;
                                        } else {
                                            if (this.m == 22 || this.f21087c == -1) {
                                                throw x0(token);
                                            }
                                            h(token);
                                            return;
                                        }
                                    default:
                                        return;
                                }
                        }
                }
        }
    }

    void e(Token token) {
        f(token, yi4.b(token.image));
    }

    void f(Token token, int i) {
        if (i != 10) {
            int i2 = this.o;
            if (i2 == 10) {
                this.o = i;
                this.p = token;
            } else if (i2 != i) {
                throw w0(token);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Token j() {
        int i;
        boolean z;
        int i2;
        String strD;
        int iE = 0;
        while (true) {
            try {
                this.F = this.y.a();
                StringBuilder sb = this.B;
                this.C = sb;
                sb.setLength(0);
                this.D = 0;
                switch (this.s) {
                    case 0:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = E();
                        String strD2 = null;
                        if (this.x == Integer.MAX_VALUE) {
                            int iK = this.y.k();
                            int iJ = this.y.j();
                            try {
                                this.y.l();
                                this.y.g(1);
                                i = iK;
                                i2 = iJ;
                                z = false;
                            } catch (IOException unused) {
                                strD2 = iE <= 1 ? "" : this.y.d();
                                int i3 = this.F;
                                if (i3 == 10 || i3 == 13) {
                                    i = iK + 1;
                                    z = true;
                                    i2 = 0;
                                } else {
                                    i2 = iJ + 1;
                                    i = iK;
                                    z = true;
                                }
                            }
                            if (z) {
                                strD = strD2;
                            } else {
                                this.y.g(1);
                                strD = iE > 1 ? this.y.d() : "";
                            }
                            throw new TokenMgrError(z, this.s, i, i2, strD, this.F, 0);
                        }
                        int i4 = this.w;
                        if (i4 + 1 < iE) {
                            this.y.g((iE - i4) - 1);
                        }
                        long[] jArr = v0;
                        int i5 = this.x;
                        if (((1 << (i5 & 63)) & jArr[i5 >> 6]) != 0) {
                            Token tokenV = v();
                            d(tokenV);
                            int i6 = u0[this.x];
                            if (i6 != -1) {
                                this.s = i6;
                            }
                            return tokenV;
                        }
                        b(null);
                        int i7 = u0[this.x];
                        if (i7 != -1) {
                            this.s = i7;
                        }
                        break;
                        break;
                    case 1:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = F();
                        String strD22 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    case 2:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = G();
                        String strD222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    case 3:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = H();
                        String strD2222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    case 4:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = I();
                        String strD22222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    case 5:
                        try {
                            this.y.g(0);
                            while (true) {
                                int i8 = this.F;
                                if ((i8 < 64 && ((1 << i8) & 4611686018427387904L) != 0) || ((i8 >> 6) == 1 && ((1 << (i8 & 63)) & 536870912) != 0)) {
                                    this.F = this.y.a();
                                }
                            }
                            this.x = Integer.MAX_VALUE;
                            this.w = 0;
                            iE = J();
                            String strD222222 = null;
                            if (this.x == Integer.MAX_VALUE) {
                            }
                        } catch (IOException unused2) {
                            continue;
                        }
                        break;
                    case 6:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = K();
                        String strD2222222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    case 7:
                        this.x = Integer.MAX_VALUE;
                        this.w = 0;
                        iE = L();
                        String strD22222222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                    default:
                        String strD222222222 = null;
                        if (this.x == Integer.MAX_VALUE) {
                        }
                        break;
                }
            } catch (Exception unused3) {
                this.x = 0;
                this.w = -1;
                return v();
            }
        }
    }

    protected Token v() {
        String strD = s0[this.x];
        if (strD == null) {
            strD = this.y.d();
        }
        int i = this.y.i();
        int iH = this.y.h();
        int iK = this.y.k();
        int iJ = this.y.j();
        Token tokenNewToken = Token.newToken(this.x, strD);
        tokenNewToken.beginLine = i;
        tokenNewToken.endLine = iK;
        tokenNewToken.beginColumn = iH;
        tokenNewToken.endColumn = iJ;
        return tokenNewToken;
    }

    void y0(FMParser fMParser) {
        this.f21086b = fMParser;
    }
}
