package com.facebook.common.time;

import android.os.SystemClock;
import defpackage.bc2;
import defpackage.fk0;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class RealtimeSinceBootClock implements bc2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final RealtimeSinceBootClock f9023a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @fk0
    public static RealtimeSinceBootClock get() {
        return f9023a;
    }

    @Override // defpackage.bc2
    public long now() {
        return SystemClock.elapsedRealtime();
    }
}
