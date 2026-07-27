package androidx.fragment.app;

import androidx.lifecycle.c;

/* JADX INFO: loaded from: classes.dex */
class p implements androidx.lifecycle.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.lifecycle.g f1953b = null;

    p() {
    }

    void c(c.a aVar) {
        this.f1953b.i(aVar);
    }

    void d() {
        if (this.f1953b == null) {
            this.f1953b = new androidx.lifecycle.g(this);
        }
    }

    boolean e() {
        return this.f1953b != null;
    }

    @Override // androidx.lifecycle.f
    public androidx.lifecycle.c h() {
        d();
        return this.f1953b;
    }
}
