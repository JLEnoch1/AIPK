package androidx.fragment.app;

import androidx.lifecycle.c;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f1866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f1867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f1869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f1870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f1871h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f1873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f1874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    CharSequence f1875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f1876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    CharSequence f1877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList f1878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList f1879p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList f1881r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f1864a = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f1872i = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f1880q = false;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f1883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1887f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        c.b f1888g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c.b f1889h;

        a() {
        }

        a(int i6, Fragment fragment) {
            this.f1882a = i6;
            this.f1883b = fragment;
            c.b bVar = c.b.RESUMED;
            this.f1888g = bVar;
            this.f1889h = bVar;
        }
    }

    void b(a aVar) {
        this.f1864a.add(aVar);
        aVar.f1884c = this.f1865b;
        aVar.f1885d = this.f1866c;
        aVar.f1886e = this.f1867d;
        aVar.f1887f = this.f1868e;
    }

    public abstract int c();

    public abstract int d();

    public abstract void e();

    public l f() {
        if (this.f1871h) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f1872i = false;
        return this;
    }

    void g(int i6, Fragment fragment, String str, int i7) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.f1713y;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f1713y + " now " + str);
            }
            fragment.f1713y = str;
        }
        if (i6 != 0) {
            if (i6 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i8 = fragment.f1711w;
            if (i8 != 0 && i8 != i6) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f1711w + " now " + i6);
            }
            fragment.f1711w = i6;
            fragment.f1712x = i6;
        }
        b(new a(i7, fragment));
    }

    public l h(Fragment fragment) {
        b(new a(3, fragment));
        return this;
    }

    public l i(int i6, Fragment fragment) {
        return j(i6, fragment, null);
    }

    public l j(int i6, Fragment fragment, String str) {
        if (i6 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        g(i6, fragment, str, 2);
        return this;
    }
}
