package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.t43;
import defpackage.ts1;
import defpackage.xs1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements ts1 {
    public MutablePropertyReference0() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.d(this);
    }

    public abstract /* synthetic */ Object get();

    @Override // defpackage.xs1
    public Object getDelegate() {
        return ((ts1) getReflected()).getDelegate();
    }

    @Override // defpackage.c31
    public Object invoke() {
        return get();
    }

    public abstract /* synthetic */ void set(Object obj);

    public MutablePropertyReference0(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public xs1.a getGetter() {
        return ((ts1) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public ts1.a getSetter() {
        return ((ts1) getReflected()).getSetter();
    }

    public MutablePropertyReference0(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
