package freemarker.core;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.webkit.ProxyConfig;
import anetwork.channel.util.RequestConstant;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.platform.comapi.map.MapController;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.framework.common.ContainerUtils;
import com.icinfo.fastjson.asm.Opcodes;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int A(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 3014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.A(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int B(int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.B(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int C(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 2920
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.C(int, int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int D(int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.D(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int w(int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 16364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.w(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int y(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 3020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.y(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int z(int r33, int r34) {
        /*
            Method dump skipped, instruction units count: 2974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.z(int, int):int");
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
        To view partially-correct add '--show-bad-code' argument
    */
    public freemarker.core.Token j() {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.i5.j():freemarker.core.Token");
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
