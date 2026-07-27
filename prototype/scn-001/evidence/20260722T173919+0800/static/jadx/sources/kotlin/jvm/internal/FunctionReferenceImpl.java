package kotlin.jvm.internal;

import defpackage.cx;
import defpackage.ks1;
import defpackage.ms1;

/* JADX INFO: loaded from: classes5.dex */
public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int i, ms1 ms1Var, String str, String str2) {
        super(i, CallableReference.NO_RECEIVER, ((cx) ms1Var).a(), str, str2, !(ms1Var instanceof ks1) ? 1 : 0);
    }

    public FunctionReferenceImpl(int i, Class cls, String str, String str2, int i2) {
        super(i, CallableReference.NO_RECEIVER, cls, str, str2, i2);
    }

    public FunctionReferenceImpl(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(i, obj, cls, str, str2, i2);
    }
}
