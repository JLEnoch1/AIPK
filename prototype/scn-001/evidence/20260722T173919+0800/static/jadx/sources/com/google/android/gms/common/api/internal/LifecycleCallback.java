package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.ju1;
import defpackage.lu1;
import defpackage.mz2;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final lu1 f10359a;

    protected LifecycleCallback(@NonNull lu1 lu1Var) {
        this.f10359a = lu1Var;
    }

    @NonNull
    protected static lu1 b(@NonNull ju1 ju1Var) {
        if (ju1Var.d()) {
            return zzd.h(ju1Var.b());
        }
        if (ju1Var.c()) {
            return zzb.f(ju1Var.a());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @NonNull
    public static lu1 c(@NonNull Activity activity) {
        return b(new ju1(activity));
    }

    @Keep
    private static lu1 getChimeraLifecycleFragmentImpl(ju1 ju1Var) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    @MainThread
    public void a(@NonNull String str, @NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @NonNull String[] strArr) {
    }

    @MainThread
    public void d(int i, int i2, @NonNull Intent intent) {
    }

    @MainThread
    public void e(@Nullable Bundle bundle) {
    }

    @MainThread
    public void f() {
    }

    @MainThread
    public void g() {
    }

    @NonNull
    public Activity getActivity() {
        Activity activityC = this.f10359a.c();
        mz2.k(activityC);
        return activityC;
    }

    @MainThread
    public void h(@NonNull Bundle bundle) {
    }

    @MainThread
    public void i() {
    }

    @MainThread
    public void j() {
    }
}
