package defpackage;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class c83 extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Class<?>> f2430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Class<?>> f2431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<Class<?>> f2432c;
    private final Set<Class<?>> d;
    private final Set<Class<?>> e;
    private final Set<Class<?>> f;
    private final w00 g;

    private static class a implements o23 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<Class<?>> f2433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o23 f2434b;

        public a(Set<Class<?>> set, o23 o23Var) {
            this.f2433a = set;
            this.f2434b = o23Var;
        }
    }

    c83(r00<?> r00Var, w00 w00Var) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (qh0 qh0Var : r00Var.c()) {
            if (qh0Var.d()) {
                if (qh0Var.f()) {
                    hashSet4.add(qh0Var.b());
                } else {
                    hashSet.add(qh0Var.b());
                }
            } else if (qh0Var.c()) {
                hashSet3.add(qh0Var.b());
            } else if (qh0Var.f()) {
                hashSet5.add(qh0Var.b());
            } else {
                hashSet2.add(qh0Var.b());
            }
        }
        if (!r00Var.f().isEmpty()) {
            hashSet.add(o23.class);
        }
        this.f2430a = Collections.unmodifiableSet(hashSet);
        this.f2431b = Collections.unmodifiableSet(hashSet2);
        this.f2432c = Collections.unmodifiableSet(hashSet3);
        this.d = Collections.unmodifiableSet(hashSet4);
        this.e = Collections.unmodifiableSet(hashSet5);
        this.f = r00Var.f();
        this.g = w00Var;
    }

    @Override // defpackage.w00
    public <T> g23<Set<T>> a(Class<T> cls) {
        if (this.e.contains(cls)) {
            return this.g.a(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }

    @Override // defpackage.r, defpackage.w00
    public <T> Set<T> b(Class<T> cls) {
        if (this.d.contains(cls)) {
            return this.g.b(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // defpackage.w00
    public <T> g23<T> c(Class<T> cls) {
        if (this.f2431b.contains(cls)) {
            return this.g.c(cls);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // defpackage.r, defpackage.w00
    public <T> T get(Class<T> cls) {
        if (!this.f2430a.contains(cls)) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        T t = (T) this.g.get(cls);
        return !cls.equals(o23.class) ? t : (T) new a(this.f, (o23) t);
    }
}
