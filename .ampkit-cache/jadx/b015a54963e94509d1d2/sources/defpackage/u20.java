package defpackage;

import com.google.gson.JsonIOException;
import com.google.gson.internal.LinkedTreeMap;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes4.dex */
public final class u20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Type, tl1<?>> f26675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v43 f26676b = v43.a();

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements el2<T> {
        a() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new ConcurrentHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class b<T> implements el2<T> {
        b() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new TreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements el2<T> {
        c() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new LinkedHashMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements el2<T> {
        d() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new LinkedTreeMap();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class e<T> implements el2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x34 f26681a = x34.b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f26682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f26683c;

        e(Class cls, Type type) {
            this.f26682b = cls;
            this.f26683c = type;
        }

        @Override // defpackage.el2
        public T a() {
            try {
                return (T) this.f26681a.c(this.f26682b);
            } catch (Exception e) {
                throw new RuntimeException("Unable to invoke no-args constructor for " + this.f26683c + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class f<T> implements el2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tl1 f26684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f26685b;

        f(tl1 tl1Var, Type type) {
            this.f26684a = tl1Var;
            this.f26685b = type;
        }

        @Override // defpackage.el2
        public T a() {
            return (T) this.f26684a.a(this.f26685b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class g<T> implements el2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ tl1 f26687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Type f26688b;

        g(tl1 tl1Var, Type type) {
            this.f26687a = tl1Var;
            this.f26688b = type;
        }

        @Override // defpackage.el2
        public T a() {
            return (T) this.f26687a.a(this.f26688b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class h<T> implements el2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Constructor f26690a;

        h(Constructor constructor) {
            this.f26690a = constructor;
        }

        @Override // defpackage.el2
        public T a() {
            try {
                return (T) this.f26690a.newInstance(null);
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Failed to invoke " + this.f26690a + " with no args", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("Failed to invoke " + this.f26690a + " with no args", e3.getTargetException());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class i<T> implements el2<T> {
        i() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new TreeSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class j<T> implements el2<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Type f26693a;

        j(Type type) {
            this.f26693a = type;
        }

        @Override // defpackage.el2
        public T a() {
            Type type = this.f26693a;
            if (!(type instanceof ParameterizedType)) {
                throw new JsonIOException("Invalid EnumSet type: " + this.f26693a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return (T) EnumSet.noneOf((Class) type2);
            }
            throw new JsonIOException("Invalid EnumSet type: " + this.f26693a.toString());
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class k<T> implements el2<T> {
        k() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new LinkedHashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class l<T> implements el2<T> {
        l() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new ArrayDeque();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class m<T> implements el2<T> {
        m() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new ArrayList();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class n<T> implements el2<T> {
        n() {
        }

        @Override // defpackage.el2
        public T a() {
            return (T) new ConcurrentSkipListMap();
        }
    }

    public u20(Map<Type, tl1<?>> map) {
        this.f26675a = map;
    }

    private <T> el2<T> b(Class<? super T> cls) {
        try {
            Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.f26676b.b(declaredConstructor);
            }
            return new h(declaredConstructor);
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> el2<T> c(Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            return SortedSet.class.isAssignableFrom(cls) ? new i() : EnumSet.class.isAssignableFrom(cls) ? new j(type) : Set.class.isAssignableFrom(cls) ? new k() : Queue.class.isAssignableFrom(cls) ? new l() : new m();
        }
        if (Map.class.isAssignableFrom(cls)) {
            return ConcurrentNavigableMap.class.isAssignableFrom(cls) ? new n() : ConcurrentMap.class.isAssignableFrom(cls) ? new a() : SortedMap.class.isAssignableFrom(cls) ? new b() : (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(com.google.gson.reflect.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new d() : new c();
        }
        return null;
    }

    private <T> el2<T> d(Type type, Class<? super T> cls) {
        return new e(cls, type);
    }

    public <T> el2<T> a(com.google.gson.reflect.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        tl1<?> tl1Var = this.f26675a.get(type);
        if (tl1Var != null) {
            return new f(tl1Var, type);
        }
        tl1<?> tl1Var2 = this.f26675a.get(rawType);
        if (tl1Var2 != null) {
            return new g(tl1Var2, type);
        }
        el2<T> el2VarB = b(rawType);
        if (el2VarB != null) {
            return el2VarB;
        }
        el2<T> el2VarC = c(type, rawType);
        return el2VarC != null ? el2VarC : d(type, rawType);
    }

    public String toString() {
        return this.f26675a.toString();
    }
}
