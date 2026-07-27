package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.pn1;
import defpackage.ws1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PropertyReference extends CallableReference implements ws1 {
    private final boolean syntheticJavaProperty;

    public PropertyReference() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public js1 compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PropertyReference) {
            PropertyReference propertyReference = (PropertyReference) obj;
            return getOwner().equals(propertyReference.getOwner()) && getName().equals(propertyReference.getName()) && getSignature().equals(propertyReference.getSignature()) && pn1.a(getBoundReceiver(), propertyReference.getBoundReceiver());
        }
        if (obj instanceof ws1) {
            return obj.equals(compute());
        }
        return false;
    }

    public abstract /* synthetic */ ws1.a getGetter();

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // defpackage.ws1
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // defpackage.ws1
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        js1 js1VarCompute = compute();
        if (js1VarCompute != this) {
            return js1VarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.CallableReference
    public ws1 getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        return (ws1) super.getReflected();
    }

    public PropertyReference(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public PropertyReference(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
        this.syntheticJavaProperty = (i & 2) == 2;
    }
}
