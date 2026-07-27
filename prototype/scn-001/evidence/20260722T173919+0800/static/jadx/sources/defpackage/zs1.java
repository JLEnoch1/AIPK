package defpackage;

import defpackage.ws1;

/* JADX INFO: loaded from: classes5.dex */
public interface zs1<D, E, V> extends ws1<V>, s31<D, E, V> {

    public interface a<D, E, V> extends ws1.a<V>, s31<D, E, V> {
        @Override // ws1.a, defpackage.ns1, defpackage.js1
        /* synthetic */ Object call(Object... objArr);
    }

    @Override // defpackage.ws1, defpackage.js1
    /* synthetic */ Object call(Object... objArr);

    Object getDelegate(D d, E e);

    a<D, E, V> getGetter();
}
