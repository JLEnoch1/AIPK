package kotlin.jvm.internal;

import defpackage.js1;
import defpackage.t43;
import defpackage.ys1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PropertyReference1 extends PropertyReference implements ys1 {
    public PropertyReference1() {
    }

    @Override // kotlin.jvm.internal.CallableReference
    protected js1 computeReflected() {
        return t43.h(this);
    }

    public abstract /* synthetic */ Object get(Object obj);

    @Override // defpackage.ys1
    public Object getDelegate(Object obj) {
        return ((ys1) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.e31
    public Object invoke(Object obj) {
        return get(obj);
    }

    public PropertyReference1(Object obj) {
        super(obj);
    }

    @Override // kotlin.jvm.internal.PropertyReference
    public ys1.a getGetter() {
        return ((ys1) getReflected()).getGetter();
    }

    public PropertyReference1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }
}
