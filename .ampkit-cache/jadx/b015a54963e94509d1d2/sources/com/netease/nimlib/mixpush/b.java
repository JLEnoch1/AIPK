package com.netease.nimlib.mixpush;

import android.text.TextUtils;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.netease.nimlib.sdk.mixpush.MixPushMessageHandler;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MixPushConfig f15420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.netease.nimlib.mixpush.b.b f15421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.netease.nimlib.mixpush.b.b f15422c;
    private static com.netease.nimlib.mixpush.b.b d;
    private static com.netease.nimlib.mixpush.b.b e;
    private static com.netease.nimlib.mixpush.b.b f;
    private static com.netease.nimlib.mixpush.b.b g;
    private static com.netease.nimlib.mixpush.b.b h;
    private static MixPushMessageHandler i;

    public static void a(MixPushConfig mixPushConfig) {
        f15420a = mixPushConfig;
        if (mixPushConfig == null) {
            com.netease.nimlib.log.b.l("mix push init config = null");
            return;
        }
        if (!a(mixPushConfig.xmAppId, mixPushConfig.xmAppKey, mixPushConfig.xmCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init xm register");
            f15421b = new com.netease.nimlib.mixpush.b.b(5, mixPushConfig.xmAppId, mixPushConfig.xmAppKey, mixPushConfig.xmCertificateName);
        }
        if (!a(mixPushConfig.mzAppId, mixPushConfig.mzAppKey, mixPushConfig.mzCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init mz register");
            d = new com.netease.nimlib.mixpush.b.b(7, mixPushConfig.mzAppId, mixPushConfig.mzAppKey, mixPushConfig.mzCertificateName);
        }
        if (!a(mixPushConfig.hwAppId, mixPushConfig.hwCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init hw register");
            f15422c = new com.netease.nimlib.mixpush.b.b(6, mixPushConfig.hwAppId, null, mixPushConfig.hwCertificateName);
        }
        if (!TextUtils.isEmpty(mixPushConfig.fcmCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init fcm register");
            e = new com.netease.nimlib.mixpush.b.b(8, mixPushConfig.fcmCertificateName);
        }
        if (!TextUtils.isEmpty(mixPushConfig.vivoCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init vivo register");
            f = new com.netease.nimlib.mixpush.b.b(9, mixPushConfig.vivoCertificateName);
        }
        if (!a(mixPushConfig.oppoAppId, mixPushConfig.oppoAppKey, mixPushConfig.oppoAppSercet, mixPushConfig.oppoCertificateName)) {
            com.netease.nimlib.log.b.l("mixpush init oppo register");
            g = new com.netease.nimlib.mixpush.b.b(10, mixPushConfig.oppoAppId, mixPushConfig.oppoAppKey, mixPushConfig.oppoAppSercet, mixPushConfig.oppoCertificateName);
        }
        if (TextUtils.isEmpty(mixPushConfig.honorCertificateName)) {
            return;
        }
        com.netease.nimlib.log.b.l("mixpush init honor register");
        h = new com.netease.nimlib.mixpush.b.b(11, mixPushConfig.honorCertificateName);
    }

    public static com.netease.nimlib.mixpush.b.b b(int i2) {
        switch (i2) {
            case 5:
                return f15421b;
            case 6:
                return f15422c;
            case 7:
                return d;
            case 8:
                return e;
            case 9:
                return f;
            case 10:
                return g;
            case 11:
                return h;
            default:
                return null;
        }
    }

    public static String c(int i2) {
        com.netease.nimlib.mixpush.b.b bVar;
        switch (i2) {
            case 5:
                bVar = f15421b;
                break;
            case 6:
                bVar = f15422c;
                break;
            case 7:
                bVar = d;
                break;
            case 8:
                bVar = e;
                break;
            case 9:
                bVar = f;
                break;
            case 10:
                bVar = g;
                break;
            case 11:
                bVar = h;
                break;
            default:
                return null;
        }
        if (bVar == null) {
            return null;
        }
        return bVar.e;
    }

    public static MixPushMessageHandler b() {
        return i;
    }

    public static boolean a(String... strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean a() {
        return e != null;
    }

    public static boolean a(int i2) {
        return b(i2) != null;
    }

    public static void a(MixPushMessageHandler mixPushMessageHandler) {
        i = mixPushMessageHandler;
    }
}
