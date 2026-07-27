package defpackage;

import com.facebook.cache.common.CacheEventListener;
import com.facebook.cache.common.a;
import com.facebook.infer.annotation.ReturnsOwnership;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class fi3 implements a {
    private static final Object i = new Object();
    private static fi3 j;
    private static int k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private xr f20826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f20827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f20828c;
    private long d;
    private long e;
    private IOException f;
    private CacheEventListener.EvictionReason g;
    private fi3 h;

    private fi3() {
    }

    @ReturnsOwnership
    public static fi3 a() {
        synchronized (i) {
            fi3 fi3Var = j;
            if (fi3Var == null) {
                return new fi3();
            }
            j = fi3Var.h;
            fi3Var.h = null;
            k--;
            return fi3Var;
        }
    }

    private void c() {
        this.f20826a = null;
        this.f20827b = null;
        this.f20828c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = null;
        this.g = null;
    }

    public void b() {
        synchronized (i) {
            if (k < 5) {
                c();
                k++;
                fi3 fi3Var = j;
                if (fi3Var != null) {
                    this.h = fi3Var;
                }
                j = this;
            }
        }
    }

    public fi3 d(xr xrVar) {
        this.f20826a = xrVar;
        return this;
    }

    public fi3 e(long j2) {
        this.d = j2;
        return this;
    }

    public fi3 f(long j2) {
        this.e = j2;
        return this;
    }

    public fi3 g(CacheEventListener.EvictionReason evictionReason) {
        this.g = evictionReason;
        return this;
    }

    public fi3 h(IOException iOException) {
        this.f = iOException;
        return this;
    }

    public fi3 i(long j2) {
        this.f20828c = j2;
        return this;
    }

    public fi3 j(String str) {
        this.f20827b = str;
        return this;
    }
}
