package kotlin.jvm.internal;

import defpackage.c41;
import defpackage.js1;
import defpackage.ns1;
import defpackage.pn1;
import defpackage.t43;

/* JADX INFO: loaded from: classes5.dex */
public class FunctionReference extends CallableReference implements c41, ns1 {
    private final int arity;
    private final int flags;

    public FunctionReference(int i) {
        this(i, CallableReference.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FunctionReference) {
            FunctionReference functionReference = (FunctionReference) obj;
            return getName().equals(functionReference.getName()) && getSignature().equals(functionReference.getSignature()) && this.flags == functionReference.flags && this.arity == functionReference.arity && pn1.a(getBoundReceiver(), functionReference.getBoundReceiver()) && pn1.a(getOwner(), functionReference.getOwner());
        }
        if (obj instanceof ns1) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // defpackage.c41
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return (((getOwner() == null ? 0 : getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.ns1
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // defpackage.ns1
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // defpackage.ns1
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // defpackage.ns1
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.CallableReference, defpackage.js1
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        js1 js1VarCompute = compute();
        if (js1VarCompute != this) {
            return js1VarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public FunctionReference(int i, Object obj) {
        this(i, obj, null, null, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public ns1 getReflected() {
        return (ns1) super.getReflected();
    }

    public FunctionReference(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }
}
