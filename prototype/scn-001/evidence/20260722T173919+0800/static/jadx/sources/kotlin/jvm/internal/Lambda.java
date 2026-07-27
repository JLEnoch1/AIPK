package kotlin.jvm.internal;

import defpackage.c41;
import defpackage.pn1;
import defpackage.t43;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Lambda<R> implements c41<R>, Serializable {
    private final int arity;

    public Lambda(int i) {
        this.arity = i;
    }

    @Override // defpackage.c41
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strK = t43.k(this);
        pn1.e(strK, "renderLambdaToString(this)");
        return strK;
    }
}
