package androidx.lifecycle;

import androidx.lifecycle.a;
import androidx.lifecycle.c;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.C0017a f1977b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f1976a = obj;
        this.f1977b = a.f1978c.c(obj.getClass());
    }

    @Override // androidx.lifecycle.d
    public void a(f fVar, c.a aVar) {
        this.f1977b.a(fVar, aVar, this.f1976a);
    }
}
