package com.google.common.util.concurrent;

import defpackage.gv1;
import defpackage.wf;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
class d implements wf<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Callable f11570a;

    @Override // defpackage.wf
    public gv1<Object> call() throws Exception {
        return f.c(this.f11570a.call());
    }

    public String toString() {
        return this.f11570a.toString();
    }
}
