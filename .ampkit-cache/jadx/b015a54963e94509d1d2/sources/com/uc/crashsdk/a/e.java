package com.uc.crashsdk.a;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes5.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f18134a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f18136c;

    public e(int i) {
        this.f18135b = i;
        this.f18136c = null;
    }

    public final boolean a() {
        int i = this.f18135b;
        if (i == 451 || i == 452) {
            return com.uc.crashsdk.e.b(i, this.f18136c);
        }
        switch (i) {
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED /* 351 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT /* 352 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS /* 353 */:
            case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY /* 354 */:
                return h.b(i, this.f18136c);
            default:
                switch (i) {
                    case 751:
                    case 752:
                    case 753:
                    case 754:
                    case 755:
                    case 756:
                        return com.uc.crashsdk.f.a(i, this.f18136c);
                    default:
                        a.d("crashsdk", "Unknown sync runnable: " + toString());
                        if (f18134a) {
                            return false;
                        }
                        throw new AssertionError();
                }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.f18135b;
        if (i == 10) {
            f.a(i, this.f18136c);
            return;
        }
        if (i == 500) {
            d.a(i);
            return;
        }
        if (i == 700) {
            com.uc.crashsdk.f.b(i);
            return;
        }
        if (i == 800) {
            g.a(i);
            return;
        }
        if (i == 201 || i == 202) {
            com.uc.crashsdk.a.a(i);
            return;
        }
        switch (i) {
            case 100:
            case 101:
            case 102:
            case 103:
            case 104:
                com.uc.crashsdk.b.a(i);
                return;
            default:
                switch (i) {
                    case 301:
                    case 302:
                    case 303:
                        h.a(i, this.f18136c);
                        return;
                    default:
                        switch (i) {
                            case 401:
                            case 402:
                            case 403:
                                break;
                            default:
                                switch (i) {
                                    case 405:
                                    case 406:
                                    case 407:
                                    case TTAdConstant.INTERACTION_TYPE_CODE /* 408 */:
                                    case TTAdConstant.IMAGE_LIST_CODE /* 409 */:
                                    case TTAdConstant.IMAGE_LIST_SIZE_CODE /* 410 */:
                                    case TTAdConstant.IMAGE_CODE /* 411 */:
                                    case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                    case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                    case 414:
                                    case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                    case 416:
                                        break;
                                    default:
                                        a.d("crashsdk", "Unknown async runnable: " + toString());
                                        if (!f18134a) {
                                            throw new AssertionError();
                                        }
                                        return;
                                }
                                break;
                        }
                        com.uc.crashsdk.e.a(i, this.f18136c);
                        return;
                }
        }
    }

    public String toString() {
        return super.toString() + "@action_" + this.f18135b;
    }

    public e(int i, Object[] objArr) {
        this.f18135b = i;
        this.f18136c = objArr;
    }
}
