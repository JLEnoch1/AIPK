package com.google.gson.internal;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n3.b f5900b = n3.b.a();

    class a implements com.google.gson.internal.i {
        a() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new ConcurrentHashMap();
        }
    }

    class b implements com.google.gson.internal.i {
        b() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.c$c, reason: collision with other inner class name */
    class C0060c implements com.google.gson.internal.i {
        C0060c() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new LinkedHashMap();
        }
    }

    class d implements com.google.gson.internal.i {
        d() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new com.google.gson.internal.h();
        }
    }

    class e implements com.google.gson.internal.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f5905a = m.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f5906b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f5907c;

        e(Class cls, Type type) {
            this.f5906b = cls;
            this.f5907c = type;
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            try {
                return this.f5905a.c(this.f5906b);
            } catch (Exception e6) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f5907c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e6);
            }
        }
    }

    class f implements com.google.gson.internal.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f5909a;

        f(Constructor constructor) {
            this.f5909a = constructor;
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            try {
                return this.f5909a.newInstance(null);
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (InstantiationException e7) {
                throw new RuntimeException("Failed to invoke " + this.f5909a + " with no args", e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Failed to invoke " + this.f5909a + " with no args", e8.getTargetException());
            }
        }
    }

    class g implements com.google.gson.internal.i {
        g() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new TreeSet();
        }
    }

    class h implements com.google.gson.internal.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f5912a;

        h(Type type) {
            this.f5912a = type;
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            Type type = this.f5912a;
            if (!(type instanceof ParameterizedType)) {
                throw new com.google.gson.g("Invalid EnumSet type: " + this.f5912a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new com.google.gson.g("Invalid EnumSet type: " + this.f5912a.toString());
        }
    }

    class i implements com.google.gson.internal.i {
        i() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new LinkedHashSet();
        }
    }

    class j implements com.google.gson.internal.i {
        j() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new ArrayDeque();
        }
    }

    class k implements com.google.gson.internal.i {
        k() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new ArrayList();
        }
    }

    class l implements com.google.gson.internal.i {
        l() {
        }

        @Override // com.google.gson.internal.i
        public Object a() {
            return new ConcurrentSkipListMap();
        }
    }

    public c(Map map) {
        this.f5899a = map;
    }

    private com.google.gson.internal.i b(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f5900b.b(declaredConstructor);
            }
            return new f(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private com.google.gson.internal.i c(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new g() : EnumSet.class.isAssignableFrom(cls) ? new h(type) : Set.class.isAssignableFrom(cls) ? new i() : Queue.class.isAssignableFrom(cls) ? new j() : new k();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new l() : ConcurrentMap.class.isAssignableFrom(cls) ? new a() : SortedMap.class.isAssignableFrom(cls) ? new b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(p3.a.b(((ParameterizedType) type).getActualTypeArguments()[0]).c())) ? new d() : new C0060c();
        }
        return null;
    }

    private com.google.gson.internal.i d(Type type, Class cls) {
        return new e(cls, type);
    }

    public com.google.gson.internal.i a(p3.a aVar) {
        Type typeD = aVar.d();
        Class clsC = aVar.c();
        android.support.v4.media.a.a(this.f5899a.get(typeD));
        android.support.v4.media.a.a(this.f5899a.get(clsC));
        com.google.gson.internal.i iVarB = b(clsC);
        if (iVarB != null) {
            return iVarB;
        }
        com.google.gson.internal.i iVarC = c(typeD, clsC);
        return iVarC != null ? iVarC : d(typeD, clsC);
    }

    public String toString() {
        return this.f5899a.toString();
    }
}
