package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.wk6;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f10504a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static a0 f10505b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    static HandlerThread f10506c = null;

    @Nullable
    private static Executor d = null;
    private static boolean e = false;

    public static int a() {
        return 4225;
    }

    @NonNull
    public static d b(@NonNull Context context) {
        synchronized (f10504a) {
            if (f10505b == null) {
                f10505b = new a0(context.getApplicationContext(), e ? c().getLooper() : context.getMainLooper(), d);
            }
        }
        return f10505b;
    }

    @NonNull
    public static HandlerThread c() {
        synchronized (f10504a) {
            HandlerThread handlerThread = f10506c;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            f10506c = handlerThread2;
            handlerThread2.start();
            return f10506c;
        }
    }

    public boolean bindService(@NonNull ComponentName componentName, @NonNull ServiceConnection serviceConnection, @NonNull String str) {
        return f(new wk6(componentName, 4225), serviceConnection, str, null);
    }

    protected abstract void d(wk6 wk6Var, ServiceConnection serviceConnection, String str);

    public final void e(@NonNull String str, @NonNull String str2, int i, @NonNull ServiceConnection serviceConnection, @NonNull String str3, boolean z) {
        d(new wk6(str, str2, 4225, z), serviceConnection, str3);
    }

    protected abstract boolean f(wk6 wk6Var, ServiceConnection serviceConnection, String str, @Nullable Executor executor);

    public void unbindService(@NonNull ComponentName componentName, @NonNull ServiceConnection serviceConnection, @NonNull String str) {
        d(new wk6(componentName, 4225), serviceConnection, str);
    }

    public boolean bindService(@NonNull ComponentName componentName, @NonNull ServiceConnection serviceConnection, @NonNull String str, @Nullable Executor executor) {
        return f(new wk6(componentName, 4225), serviceConnection, str, executor);
    }

    public void unbindService(@NonNull String str, @NonNull ServiceConnection serviceConnection, @NonNull String str2) {
        d(new wk6(str, 4225, false), serviceConnection, str2);
    }

    @ResultIgnorabilityUnspecified
    public boolean bindService(@NonNull String str, @NonNull ServiceConnection serviceConnection, @NonNull String str2) {
        return f(new wk6(str, 4225, false), serviceConnection, str2, null);
    }
}
