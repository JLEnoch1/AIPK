package com.google.mlkit.common.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.internal.mlkit_common.zzaf;
import defpackage.a10;
import defpackage.c10;
import defpackage.hb2;
import defpackage.hx;
import defpackage.ib2;
import defpackage.ob2;
import defpackage.qh0;
import defpackage.r00;
import defpackage.r53;
import defpackage.sx;
import defpackage.yi3;
import defpackage.yq0;
import defpackage.z36;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class CommonComponentRegistrar implements c10 {
    @Override // defpackage.c10
    @NonNull
    public final List a() {
        return zzaf.zzi(yi3.f28422b, r00.a(ob2.class).b(qh0.g(hb2.class)).d(new a10() { // from class: lp5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new ob2((hb2) w00Var.get(hb2.class));
            }
        }).c(), r00.a(ib2.class).d(new a10() { // from class: jt5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new ib2();
            }
        }).c(), r00.a(r53.class).b(qh0.i(r53.a.class)).d(new a10() { // from class: hw5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new r53(w00Var.b(r53.a.class));
            }
        }).c(), r00.a(yq0.class).b(qh0.h(ib2.class)).d(new a10() { // from class: zx5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new yq0(w00Var.c(ib2.class));
            }
        }).c(), r00.a(hx.class).d(new a10() { // from class: rz5
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return hx.a();
            }
        }).c(), r00.a(sx.class).b(qh0.g(hx.class)).d(new a10() { // from class: m16
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new sx((hx) w00Var.get(hx.class));
            }
        }).c(), r00.a(z36.class).b(qh0.g(hb2.class)).d(new a10() { // from class: y36
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new z36((hb2) w00Var.get(hb2.class));
            }
        }).c(), r00.g(r53.a.class).b(qh0.h(z36.class)).d(new a10() { // from class: k66
            @Override // defpackage.a10
            public final Object a(w00 w00Var) {
                return new r53.a(u60.class, w00Var.c(z36.class));
            }
        }).c());
    }
}
