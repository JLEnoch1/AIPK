package kotlin;

import defpackage.ce0;
import defpackage.pn1;

/* JADX INFO: loaded from: classes5.dex */
public final class NotImplementedError extends Error {
    /* JADX WARN: Multi-variable type inference failed */
    public NotImplementedError() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotImplementedError(String str) {
        super(str);
        pn1.f(str, "message");
    }

    public /* synthetic */ NotImplementedError(String str, int i, ce0 ce0Var) {
        this((i & 1) != 0 ? "An operation is not implemented." : str);
    }
}
