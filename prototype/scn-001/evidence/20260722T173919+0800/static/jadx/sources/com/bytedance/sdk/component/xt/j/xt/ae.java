package com.bytedance.sdk.component.xt.j.xt;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes2.dex */
final class ae {
    static m j;
    static long xt;

    private ae() {
    }

    static m j() {
        synchronized (ae.class) {
            m mVar = j;
            if (mVar == null) {
                return new m();
            }
            j = mVar.m;
            mVar.m = null;
            xt -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return mVar;
        }
    }

    static void j(m mVar) {
        if (mVar.m == null && mVar.ae == null) {
            if (mVar.r) {
                return;
            }
            synchronized (ae.class) {
                long j2 = xt;
                if (j2 + PlaybackStateCompat.ACTION_PLAY_FROM_URI > 65536) {
                    return;
                }
                xt = j2 + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                mVar.m = j;
                mVar.cw = 0;
                mVar.xt = 0;
                j = mVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
