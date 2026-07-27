package kotlinx.coroutines.internal;

import defpackage.nw3;
import defpackage.pn1;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f23662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f23663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final nw3<Object>[] f23664c;
    private int d;

    public c(CoroutineContext coroutineContext, int i) {
        this.f23662a = coroutineContext;
        this.f23663b = new Object[i];
        this.f23664c = new nw3[i];
    }

    public final void a(nw3<?> nw3Var, Object obj) {
        Object[] objArr = this.f23663b;
        int i = this.d;
        objArr[i] = obj;
        nw3<Object>[] nw3VarArr = this.f23664c;
        this.d = i + 1;
        nw3VarArr[i] = nw3Var;
    }

    public final void b(CoroutineContext coroutineContext) {
        int length = this.f23664c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            nw3<Object> nw3Var = this.f23664c[length];
            pn1.c(nw3Var);
            nw3Var.r(coroutineContext, this.f23663b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
