package com.facebook.common.time;

import android.os.SystemClock;
import defpackage.bc2;
import defpackage.fk0;

/* JADX INFO: loaded from: classes3.dex */
@fk0
public class AwakeTimeSinceBootClock implements bc2 {

    @fk0
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @fk0
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // defpackage.bc2
    @fk0
    public long now() {
        return SystemClock.uptimeMillis();
    }
}
