package com.google.mlkit.common.sdkinternal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.mlkit.common.MlKitException;
import defpackage.Task1;
import defpackage.ns3;
import defpackage.sp5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f11599b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @GuardedBy("lock")
    private static a f11600c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f11601a;

    private a(Looper looper) {
        this.f11601a = new sp5(looper);
    }

    @NonNull
    public static a a() {
        a aVar;
        synchronized (f11599b) {
            if (f11600c == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                f11600c = new a(handlerThread.getLooper());
            }
            aVar = f11600c;
        }
        return aVar;
    }

    @NonNull
    public static Executor d() {
        return zzh.zza;
    }

    @NonNull
    public <ResultT> Task1<ResultT> b(@NonNull final Callable<ResultT> callable) {
        final ns3 ns3Var = new ns3();
        c(new Runnable() { // from class: n16
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                ns3 ns3Var2 = ns3Var;
                try {
                    ns3Var2.setResult(callable2.call());
                } catch (MlKitException e) {
                    ns3Var2.b(e);
                } catch (Exception e2) {
                    ns3Var2.b(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e2));
                }
            }
        });
        return ns3Var.a();
    }

    public void c(@NonNull Runnable runnable) {
        d().execute(runnable);
    }
}
