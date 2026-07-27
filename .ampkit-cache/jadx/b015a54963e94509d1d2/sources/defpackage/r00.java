package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class r00<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<? super T>> f25763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<qh0> f25764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f25765c;
    private final int d;
    private final a10<T> e;
    private final Set<Class<?>> f;

    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<? super T>> f25766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set<qh0> f25767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f25768c;
        private int d;
        private a10<T> e;
        private Set<Class<?>> f;

        /* JADX INFO: Access modifiers changed from: private */
        public b<T> e() {
            this.d = 1;
            return this;
        }

        private void f(Class<?> cls) {
            oz2.a(!this.f25766a.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b<T> b(qh0 qh0Var) {
            oz2.c(qh0Var, "Null dependency");
            f(qh0Var.b());
            this.f25767b.add(qh0Var);
            return this;
        }

        public r00<T> c() {
            oz2.d(this.e != null, "Missing required property: factory.");
            return new r00<>(new HashSet(this.f25766a), new HashSet(this.f25767b), this.f25768c, this.d, this.e, this.f);
        }

        public b<T> d(a10<T> a10Var) {
            this.e = (a10) oz2.c(a10Var, "Null factory");
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            HashSet hashSet = new HashSet();
            this.f25766a = hashSet;
            this.f25767b = new HashSet();
            this.f25768c = 0;
            this.d = 0;
            this.f = new HashSet();
            oz2.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class<? super T> cls2 : clsArr) {
                oz2.c(cls2, "Null interface");
            }
            Collections.addAll(this.f25766a, clsArr);
        }
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    @SafeVarargs
    public static <T> b<T> b(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> b<T> g(Class<T> cls) {
        return a(cls).e();
    }

    static /* synthetic */ Object k(Object obj, w00 w00Var) {
        return obj;
    }

    @SafeVarargs
    public static <T> r00<T> l(T t, Class<T> cls, Class<? super T>... clsArr) {
        return b(cls, clsArr).d(q00.b(t)).c();
    }

    public Set<qh0> c() {
        return this.f25764b;
    }

    public a10<T> d() {
        return this.e;
    }

    public Set<Class<? super T>> e() {
        return this.f25763a;
    }

    public Set<Class<?>> f() {
        return this.f;
    }

    public boolean h() {
        return this.f25765c == 1;
    }

    public boolean i() {
        return this.f25765c == 2;
    }

    public boolean j() {
        return this.d == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f25763a.toArray()) + ">{" + this.f25765c + ", type=" + this.d + ", deps=" + Arrays.toString(this.f25764b.toArray()) + "}";
    }

    private r00(Set<Class<? super T>> set, Set<qh0> set2, int i, int i2, a10<T> a10Var, Set<Class<?>> set3) {
        this.f25763a = Collections.unmodifiableSet(set);
        this.f25764b = Collections.unmodifiableSet(set2);
        this.f25765c = i;
        this.d = i2;
        this.e = a10Var;
        this.f = Collections.unmodifiableSet(set3);
    }
}
