package defpackage;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s02 extends CoroutineDispatcher {
    public abstract s02 J();

    protected final String M() {
        s02 s02VarJ;
        s02 s02VarC = jj0.c();
        if (this == s02VarC) {
            return "Dispatchers.Main";
        }
        try {
            s02VarJ = s02VarC.J();
        } catch (UnsupportedOperationException unused) {
            s02VarJ = null;
        }
        if (this == s02VarJ) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public CoroutineDispatcher limitedParallelism(int i) {
        qu1.a(i);
        return this;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        String strM = M();
        if (strM != null) {
            return strM;
        }
        return n90.a(this) + '@' + n90.b(this);
    }
}
