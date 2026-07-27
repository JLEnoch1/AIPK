package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import defpackage.j04;
import defpackage.oj;
import defpackage.p50;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class CctBackendFactory implements oj {
    @Override // defpackage.oj
    public j04 create(p50 p50Var) {
        return new d(p50Var.b(), p50Var.e(), p50Var.d());
    }
}
