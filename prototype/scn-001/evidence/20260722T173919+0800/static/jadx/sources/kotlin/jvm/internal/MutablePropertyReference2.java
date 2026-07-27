package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.t43;
import defpackage.vs1;
import defpackage.zs1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MutablePropertyReference2 extends MutablePropertyReference implements vs1 {
    public MutablePropertyReference2() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.f(this);
    }

    public abstract /* synthetic */ Object get(Object obj, Object obj2);

    @Override // defpackage.zs1
    public Object getDelegate(Object obj, Object obj2) {
        return ((vs1) getReflected()).getDelegate(obj, obj2);
    }

    @Override // defpackage.s31
    public Object invoke(Object obj, Object obj2) {
        return get(obj, obj2);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2, Object obj3);

    public MutablePropertyReference2(Class cls, String str, String str2, int i) {
        super(CallableReference.NO_RECEIVER, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public zs1.a getGetter() {
        return ((vs1) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public vs1.a getSetter() {
        return ((vs1) getReflected()).getSetter();
    }
}
