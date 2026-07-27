package defpackage;

import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.a;

/* JADX INFO: loaded from: classes3.dex */
public class re2 implements CacheEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static re2 f25891a;

    private re2() {
    }

    public static synchronized re2 h() {
        if (f25891a == null) {
            f25891a = new re2();
        }
        return f25891a;
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void a(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void b(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void c(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void d(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void e(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void f(a aVar) {
    }

    @Override // com.facebook.cache.common.CacheEventListener
    public void g(a aVar) {
    }
}
