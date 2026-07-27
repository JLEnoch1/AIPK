package defpackage;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public class cl implements c13 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageRequest f2518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f13 f2520c;
    private final Object d;
    private final ImageRequest.RequestLevel e;

    @GuardedBy
    private boolean f;

    @GuardedBy
    private Priority g;

    @GuardedBy
    private boolean h;

    @GuardedBy
    private boolean i = false;

    @GuardedBy
    private final List<d13> j = new ArrayList();

    public cl(ImageRequest imageRequest, String str, f13 f13Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority) {
        this.f2518a = imageRequest;
        this.f2519b = str;
        this.f2520c = f13Var;
        this.d = obj;
        this.e = requestLevel;
        this.f = z;
        this.g = priority;
        this.h = z2;
    }

    public static void h(@Nullable List<d13> list) {
        if (list == null) {
            return;
        }
        Iterator<d13> it = list.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public static void i(@Nullable List<d13> list) {
        if (list == null) {
            return;
        }
        Iterator<d13> it = list.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static void j(@Nullable List<d13> list) {
        if (list == null) {
            return;
        }
        Iterator<d13> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public static void k(@Nullable List<d13> list) {
        if (list == null) {
            return;
        }
        Iterator<d13> it = list.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // defpackage.c13
    public Object a() {
        return this.d;
    }

    @Override // defpackage.c13
    public synchronized boolean b() {
        return this.h;
    }

    @Override // defpackage.c13
    public ImageRequest c() {
        return this.f2518a;
    }

    @Override // defpackage.c13
    public synchronized boolean d() {
        return this.f;
    }

    @Override // defpackage.c13
    public f13 e() {
        return this.f2520c;
    }

    @Override // defpackage.c13
    public ImageRequest.RequestLevel f() {
        return this.e;
    }

    @Override // defpackage.c13
    public void g(d13 d13Var) {
        boolean z;
        synchronized (this) {
            this.j.add(d13Var);
            z = this.i;
        }
        if (z) {
            d13Var.b();
        }
    }

    @Override // defpackage.c13
    public String getId() {
        return this.f2519b;
    }

    @Override // defpackage.c13
    public synchronized Priority getPriority() {
        return this.g;
    }

    public void l() {
        h(m());
    }

    @Nullable
    public synchronized List<d13> m() {
        if (this.i) {
            return null;
        }
        this.i = true;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<d13> n(boolean z) {
        if (z == this.h) {
            return null;
        }
        this.h = z;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<d13> o(boolean z) {
        if (z == this.f) {
            return null;
        }
        this.f = z;
        return new ArrayList(this.j);
    }

    @Nullable
    public synchronized List<d13> p(Priority priority) {
        if (priority == this.g) {
            return null;
        }
        this.g = priority;
        return new ArrayList(this.j);
    }
}
