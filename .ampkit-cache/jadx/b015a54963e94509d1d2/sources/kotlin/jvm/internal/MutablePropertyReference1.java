package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.t43;
import defpackage.us1;
import defpackage.ys1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements us1 {
    public MutablePropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.e(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // defpackage.ys1
    public Object getDelegate(Object obj) {
        return ((us1) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.e31
    public Object invoke(Object obj) {
        return get(obj);
    }

    public abstract /* synthetic */ void set(Object obj, Object obj2);

    public MutablePropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference, kotlin.jvm.internal.PropertyReference
    public ys1.a getGetter() {
        return ((us1) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.internal.MutablePropertyReference
    public us1.a getSetter() {
        return ((us1) getReflected()).getSetter();
    }

    public MutablePropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
