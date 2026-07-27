package kotlin.jvm.internal;

import defpackage.cx;
import defpackage.ks1;
import defpackage.ms1;

/* JADX INFO: loaded from: classes5.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(ms1 ms1Var, String str, String str2) {
        super(((cx) ms1Var).a(), str, str2, !(ms1Var instanceof ks1) ? 1 : 0);
    }

    @Override // kotlin.jvm.internal.PropertyReference2
    public Object get(Object obj, Object obj2) {
        return getGetter().call(obj, obj2);
    }

    public PropertyReference2Impl(Class cls, String str, String str2, int i) {
        super(cls, str, str2, i);
    }
}
