package com.bytedance.sdk.component.cw.j;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes2.dex */
final class av {
    static az j;
    static long xt;

    private av() {
    }

    static az j() {
        synchronized (av.class) {
            az azVar = j;
            if (azVar == null) {
                return new az();
            }
            j = azVar.m;
            azVar.m = null;
            xt -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return azVar;
        }
    }

    static void j(az azVar) {
        if (azVar.m == null && azVar.ae == null) {
            if (azVar.r) {
                return;
            }
            synchronized (av.class) {
                long j2 = xt;
                if (j2 + PlaybackStateCompat.ACTION_PLAY_FROM_URI > 65536) {
                    return;
                }
                xt = j2 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                azVar.m = j;
                azVar.cw = 0;
                azVar.xt = 0;
                j = azVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
