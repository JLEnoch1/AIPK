package defpackage;

import defpackage.ws1;

/* JADX INFO: loaded from: classes5.dex */
public interface ys1<T, V> extends ws1<V>, e31<T, V> {

    public interface a<T, V> extends ws1.a<V>, e31<T, V> {
        @Override // ws1.a, defpackage.ns1, defpackage.js1
        /* synthetic */ Object call(Object... objArr);
    }

    @Override // defpackage.ws1, defpackage.js1
    /* synthetic */ Object call(Object... objArr);

    Object getDelegate(T t);

    a<T, V> getGetter();
}
