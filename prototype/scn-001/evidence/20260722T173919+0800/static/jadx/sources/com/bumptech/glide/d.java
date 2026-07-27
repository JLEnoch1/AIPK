package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, b> f7734a;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<Class<?>, b> f7735a = new HashMap();

        a() {
        }

        a b(b bVar) {
            this.f7735a.put(bVar.getClass(), bVar);
            return this;
        }

        d c() {
            return new d(this);
        }

        a update(b bVar, boolean z) {
            if (z) {
                b(bVar);
            } else {
                this.f7735a.remove(bVar.getClass());
            }
            return this;
        }
    }

    interface b {
    }

    d(a aVar) {
        this.f7734a = Collections.unmodifiableMap(new HashMap(aVar.f7735a));
    }

    public boolean a(Class<? extends b> cls) {
        return this.f7734a.containsKey(cls);
    }
}
