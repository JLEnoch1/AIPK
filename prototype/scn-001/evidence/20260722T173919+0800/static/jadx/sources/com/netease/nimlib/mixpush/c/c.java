package com.netease.nimlib.mixpush.c;

import com.netease.nimlib.mixpush.fcm.FCM;
import com.netease.nimlib.mixpush.honor.HonorPush;
import com.netease.nimlib.mixpush.hw.HWPush;
import com.netease.nimlib.mixpush.oppo.OppoPush;
import com.netease.nimlib.mixpush.vivo.VivoPush;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static b a(int i) {
        switch (i) {
            case 5:
                return new com.netease.nimlib.mixpush.mi.c();
            case 6:
                return new HWPush();
            case 7:
                return new com.netease.nimlib.mixpush.mz.b();
            case 8:
                return new FCM();
            case 9:
                return new VivoPush();
            case 10:
                return new OppoPush();
            case 11:
                return new HonorPush();
            default:
                return null;
        }
    }
}
