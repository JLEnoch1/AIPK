package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.a;
import defpackage.pz2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a.InterfaceC0169a<?> f7761b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, a.InterfaceC0169a<?>> f7762a = new HashMap();

    class a implements a.InterfaceC0169a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0169a
        @NonNull
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.a.InterfaceC0169a
        @NonNull
        public com.bumptech.glide.load.data.a<Object> b(@NonNull Object obj) {
            return new C0170b(obj);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.b$b, reason: collision with other inner class name */
    private static final class C0170b implements com.bumptech.glide.load.data.a<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7763a;

        C0170b(@NonNull Object obj) {
            this.f7763a = obj;
        }

        @Override // com.bumptech.glide.load.data.a
        @NonNull
        public Object a() {
            return this.f7763a;
        }

        @Override // com.bumptech.glide.load.data.a
        public void b() {
        }
    }

    @NonNull
    public synchronized <T> com.bumptech.glide.load.data.a<T> a(@NonNull T t) {
        a.InterfaceC0169a<?> interfaceC0169a;
        pz2.d(t);
        interfaceC0169a = this.f7762a.get(t.getClass());
        if (interfaceC0169a == null) {
            Iterator<a.InterfaceC0169a<?>> it = this.f7762a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                a.InterfaceC0169a<?> next = it.next();
                if (next.a().isAssignableFrom(t.getClass())) {
                    interfaceC0169a = next;
                    break;
                }
            }
        }
        if (interfaceC0169a == null) {
            interfaceC0169a = f7761b;
        }
        return (com.bumptech.glide.load.data.a<T>) interfaceC0169a.b(t);
    }

    public synchronized void b(@NonNull a.InterfaceC0169a<?> interfaceC0169a) {
        this.f7762a.put(interfaceC0169a.a(), interfaceC0169a);
    }
}
