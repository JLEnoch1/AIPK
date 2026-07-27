package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class tj1 {
    private static final CancellationException m = new CancellationException("Prefetching is not enabled");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h13 f26515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s63 f26516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final er3<Boolean> f26517c;
    private final t62<xr, vx> d;
    private final t62<xr, PooledByteBuffer> e;
    private final eq f;
    private final eq g;
    private final bs h;
    private final qw3 i;
    private final er3<Boolean> j;
    private AtomicLong k = new AtomicLong();
    private final er3<Boolean> l;

    public tj1(h13 h13Var, Set<s63> set, er3<Boolean> er3Var, t62<xr, vx> t62Var, t62<xr, PooledByteBuffer> t62Var2, eq eqVar, eq eqVar2, bs bsVar, qw3 qw3Var, er3<Boolean> er3Var2, er3<Boolean> er3Var3) {
        this.f26515a = h13Var;
        this.f26516b = new e21(set);
        this.f26517c = er3Var;
        this.d = t62Var;
        this.e = t62Var2;
        this.f = eqVar;
        this.g = eqVar2;
        this.h = bsVar;
        this.i = qw3Var;
        this.j = er3Var2;
        this.l = er3Var3;
    }

    private String b() {
        return String.valueOf(this.k.getAndIncrement());
    }

    private s63 e(ImageRequest imageRequest, @Nullable s63 s63Var) {
        return s63Var == null ? imageRequest.k() == null ? this.f26516b : new e21(this.f26516b, imageRequest.k()) : imageRequest.k() == null ? new e21(this.f26516b, s63Var) : new e21(this.f26516b, s63Var, imageRequest.k());
    }

    private <T> y70<yx<T>> f(b13<yx<T>> b13Var, ImageRequest imageRequest, ImageRequest.RequestLevel requestLevel, Object obj, @Nullable s63 s63Var) {
        if (z21.d()) {
            z21.a("ImagePipeline#submitFetchRequest");
        }
        s63 s63VarE = e(imageRequest, s63Var);
        try {
            try {
                y70<yx<T>> y70VarY = xx.y(b13Var, new hi3(imageRequest, b(), s63VarE, obj, ImageRequest.RequestLevel.getMax(imageRequest.e(), requestLevel), false, imageRequest.j() || !r44.k(imageRequest.o()), imageRequest.i()), s63VarE);
                if (z21.d()) {
                    z21.b();
                }
                return y70VarY;
            } catch (Exception e) {
                y70<yx<T>> y70VarB = b80.b(e);
                if (z21.d()) {
                    z21.b();
                }
                return y70VarB;
            }
        } catch (Throwable th) {
            if (z21.d()) {
                z21.b();
            }
            throw th;
        }
    }

    public y70<yx<vx>> a(ImageRequest imageRequest, Object obj, ImageRequest.RequestLevel requestLevel, @Nullable s63 s63Var) {
        try {
            return f(this.f26515a.e(imageRequest), imageRequest, requestLevel, obj, s63Var);
        } catch (Exception e) {
            return b80.b(e);
        }
    }

    public t62<xr, vx> c() {
        return this.d;
    }

    public bs d() {
        return this.h;
    }
}
