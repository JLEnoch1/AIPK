package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.t43;
import defpackage.xs1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PropertyReference0 extends PropertyReference implements xs1 {
    public PropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.g(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // defpackage.xs1
    public Object getDelegate() {
        return ((xs1) getReflected()).getDelegate();
    }

    @Override // defpackage.c31
    public Object invoke() {
        return get();
    }

    public PropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public xs1.a getGetter() {
        return ((xs1) getReflected()).getGetter();
    }

    public PropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
