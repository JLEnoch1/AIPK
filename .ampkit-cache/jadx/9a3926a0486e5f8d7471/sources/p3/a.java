package p3;

import com.google.gson.internal.b;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class f12861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Type f12862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f12863c;

    a(Type type) {
        Type typeB = b.b((Type) com.google.gson.internal.a.b(type));
        this.f12862b = typeB;
        this.f12861a = b.k(typeB);
        this.f12863c = typeB.hashCode();
    }

    public static a a(Class cls) {
        return new a(cls);
    }

    public static a b(Type type) {
        return new a(type);
    }

    public final Class c() {
        return this.f12861a;
    }

    public final Type d() {
        return this.f12862b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && b.f(this.f12862b, ((a) obj).f12862b);
    }

    public final int hashCode() {
        return this.f12863c;
    }

    public final String toString() {
        return b.u(this.f12862b);
    }
}
