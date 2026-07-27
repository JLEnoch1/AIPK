package defpackage;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import defpackage.vu0;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public class gb3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i02<ct1, String> f21511a = new i02<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<b> f21512b = vu0.d(10, new a());

    class a implements vu0.d<b> {
        a() {
        }

        @Override // vu0.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private static final class b implements vu0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MessageDigest f21514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gp3 f21515b = gp3.a();

        b(MessageDigest messageDigest) {
            this.f21514a = messageDigest;
        }

        @Override // vu0.f
        @NonNull
        public gp3 d() {
            return this.f21515b;
        }
    }

    private String a(ct1 ct1Var) {
        b bVar = (b) pz2.d(this.f21512b.acquire());
        try {
            ct1Var.b(bVar.f21514a);
            return o54.w(bVar.f21514a.digest());
        } finally {
            this.f21512b.release(bVar);
        }
    }

    public String b(ct1 ct1Var) {
        String strG;
        synchronized (this.f21511a) {
            strG = this.f21511a.g(ct1Var);
        }
        if (strG == null) {
            strG = a(ct1Var);
        }
        synchronized (this.f21511a) {
            this.f21511a.k(ct1Var, strG);
        }
        return strG;
    }
}
