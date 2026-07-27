package kotlin.coroutines.jvm.internal;

import kotlin.jvm.internal.l;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends i implements kotlin.jvm.internal.h {
    private final int arity;

    public j(int i6) {
        this(i6, null);
    }

    @Override // kotlin.jvm.internal.h
    public int getArity() {
        return this.arity;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strD = s.d(this);
        l.c(strD, "renderLambdaToString(this)");
        return strD;
    }

    public j(int i6, j4.a aVar) {
        super(aVar);
        this.arity = i6;
    }
}
