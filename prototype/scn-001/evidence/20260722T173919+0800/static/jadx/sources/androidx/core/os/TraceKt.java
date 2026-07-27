package androidx.core.os;

import defpackage.c31;
import defpackage.cl1;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class TraceKt {
    public static final <T> T trace(String str, c31<? extends T> c31Var) {
        pn1.f(str, "sectionName");
        pn1.f(c31Var, "block");
        TraceCompat.beginSection(str);
        try {
            return c31Var.invoke();
        } finally {
            cl1.b(1);
            TraceCompat.endSection();
            cl1.a(1);
        }
    }
}
