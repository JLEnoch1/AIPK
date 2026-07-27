package kotlin.coroutines.jvm.internal;

import defpackage.c41;
import defpackage.o40;
import defpackage.pn1;
import defpackage.t43;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RestrictedSuspendLambda extends RestrictedContinuationImpl implements c41<Object> {
    private final int arity;

    public RestrictedSuspendLambda(int i, o40<Object> o40Var) {
        super(o40Var);
        this.arity = i;
    }

    @Override // defpackage.c41
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strJ = t43.j(this);
        pn1.e(strJ, "renderLambdaToString(this)");
        return strJ;
    }

    public RestrictedSuspendLambda(int i) {
        this(i, null);
    }
}
