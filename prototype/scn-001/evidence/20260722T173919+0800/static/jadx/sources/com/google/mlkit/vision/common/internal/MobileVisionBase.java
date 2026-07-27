package com.google.mlkit.vision.common.internal;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import defpackage.Task1;
import defpackage.bh6;
import defpackage.kl1;
import defpackage.lm2;
import defpackage.mz2;
import defpackage.o02;
import defpackage.su;
import defpackage.vs3;
import defpackage.xa1;
import java.io.Closeable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class MobileVisionBase<DetectionResultT> implements Closeable, LifecycleObserver {
    private static final xa1 f = new xa1("MobileVisionBase", "");
    public static final /* synthetic */ int g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f11626a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o02 f11627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final su f11628c;
    private final Executor d;
    private final Task1 e;

    public MobileVisionBase(@NonNull o02<DetectionResultT, kl1> o02Var, @NonNull Executor executor) {
        this.f11627b = o02Var;
        su suVar = new su();
        this.f11628c = suVar;
        this.d = executor;
        o02Var.c();
        this.e = o02Var.a(executor, new Callable() { // from class: lt5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = MobileVisionBase.g;
                return null;
            }
        }, suVar.b()).d(new lm2() { // from class: com.google.mlkit.vision.common.internal.c
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                MobileVisionBase.f.d("MobileVisionBase", "Error preloading model resource", exc);
            }
        });
    }

    @NonNull
    public synchronized Task1<DetectionResultT> b(@NonNull final kl1 kl1Var) {
        mz2.l(kl1Var, "InputImage can not be null");
        if (this.f11626a.get()) {
            return vs3.c(new MlKitException("This detector is already closed!", 14));
        }
        if (kl1Var.k() < 32 || kl1Var.g() < 32) {
            return vs3.c(new MlKitException("InputImage width and height should be at least 32!", 3));
        }
        return this.f11627b.a(this.d, new Callable() { // from class: com.google.mlkit.vision.common.internal.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f11636a.d(kl1Var);
            }
        }, this.f11628c.b());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public synchronized void close() {
        if (this.f11626a.getAndSet(true)) {
            return;
        }
        this.f11628c.a();
        this.f11627b.e(this.d);
    }

    final /* synthetic */ Object d(kl1 kl1Var) throws Exception {
        bh6 bh6VarA = bh6.A("detectorTaskWithResource#run");
        bh6VarA.q();
        try {
            Object objI = this.f11627b.i(kl1Var);
            bh6VarA.close();
            return objI;
        } catch (Throwable th) {
            try {
                bh6VarA.close();
            } catch (Throwable th2) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                } catch (Exception unused) {
                }
            }
            throw th;
        }
    }
}
