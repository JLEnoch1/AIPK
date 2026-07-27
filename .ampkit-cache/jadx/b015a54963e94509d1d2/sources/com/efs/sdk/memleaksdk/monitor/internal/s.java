package com.efs.sdk.memleaksdk.monitor.internal;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes3.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static r f8824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static long f8825b;

    private s() {
    }

    static r a() {
        synchronized (s.class) {
            r rVar = f8824a;
            if (rVar == null) {
                return new r();
            }
            f8824a = rVar.f;
            rVar.f = null;
            f8825b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            return rVar;
        }
    }

    static void a(r rVar) {
        if (rVar.f == null && rVar.g == null) {
            if (rVar.d) {
                return;
            }
            synchronized (s.class) {
                long j = f8825b;
                if (j + PlaybackStateCompat.ACTION_PLAY_FROM_URI > 65536) {
                    return;
                }
                f8825b = j + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                rVar.f = f8824a;
                rVar.f8823c = 0;
                rVar.f8822b = 0;
                f8824a = rVar;
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}
