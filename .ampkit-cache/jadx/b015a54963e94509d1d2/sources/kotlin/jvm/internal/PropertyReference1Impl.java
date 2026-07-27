package kotlin.jvm.internal;

import defpackage.cx;
import defpackage.ks1;
import defpackage.ms1;

/* JADX INFO: loaded from: classes5.dex */
public class PropertyReference1Impl extends PropertyReference1 {
    public PropertyReference1Impl(ms1 ms1Var, String str, String str2) {
        super(CallableReference.NO_RECEIVER, ((cx) ms1Var).a(), str, str2, !(ms1Var instanceof ks1) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference1
    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public PropertyReference1Impl(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    public PropertyReference1Impl(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
