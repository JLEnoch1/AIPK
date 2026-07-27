package com.google.android.gms.common.moduleinstall.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import defpackage.hm5;
import defpackage.ns3;
import defpackage.rl1;
import defpackage.us3;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class g extends hm5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f10557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ns3 f10558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ rl1 f10559c;
    final /* synthetic */ i d;

    g(i iVar, AtomicReference atomicReference, ns3 ns3Var, rl1 rl1Var) {
        this.d = iVar;
        this.f10557a = atomicReference;
        this.f10558b = ns3Var;
        this.f10559c = rl1Var;
    }

    @Override // defpackage.hm5, defpackage.do5
    public final void o0(Status status, @Nullable ModuleInstallResponse moduleInstallResponse) {
        if (moduleInstallResponse != null) {
            this.f10557a.set(moduleInstallResponse);
        }
        us3.d(status, null, this.f10558b);
        if (!status.F() || (moduleInstallResponse != null && moduleInstallResponse.w())) {
            this.d.m(com.google.android.gms.common.api.internal.e.c(this.f10559c, rl1.class.getSimpleName()), 27306);
        }
    }
}
