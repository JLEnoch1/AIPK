package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import defpackage.ym5;

/* JADX INFO: loaded from: classes3.dex */
final class l0 extends ym5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f10403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ m0 f10404b;

    l0(m0 m0Var, Dialog dialog) {
        this.f10404b = m0Var;
        this.f10403a = dialog;
    }

    @Override // defpackage.ym5
    public final void a() {
        this.f10404b.f10406b.n();
        if (this.f10403a.isShowing()) {
            this.f10403a.dismiss();
        }
    }
}
