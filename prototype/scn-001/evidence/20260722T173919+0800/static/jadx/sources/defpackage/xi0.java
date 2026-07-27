package defpackage;

import android.util.Log;
import defpackage.mi0;
import defpackage.vi0;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class xi0 implements mi0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f27767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f27768c;
    private vi0 e;
    private final ri0 d = new ri0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb3 f27766a = new gb3();

    @Deprecated
    protected xi0(File file, long j) {
        this.f27767b = file;
        this.f27768c = j;
    }

    public static mi0 c(File file, long j) {
        return new xi0(file, j);
    }

    private synchronized vi0 d() throws IOException {
        if (this.e == null) {
            this.e = vi0.S(this.f27767b, 1, 1, this.f27768c);
        }
        return this.e;
    }

    private synchronized void e() {
        this.e = null;
    }

    @Override // defpackage.mi0
    public File a(ct1 ct1Var) {
        String strB = this.f27766a.b(ct1Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + ct1Var);
        }
        try {
            vi0.e eVarM = d().M(strB);
            if (eVarM != null) {
                return eVarM.a(0);
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // defpackage.mi0
    public void b(ct1 ct1Var, mi0.b bVar) {
        vi0 vi0VarD;
        String strB = this.f27766a.b(ct1Var);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + ct1Var);
            }
            try {
                vi0VarD = d();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            if (vi0VarD.M(strB) != null) {
                return;
            }
            vi0.c cVarH = vi0VarD.H(strB);
            if (cVarH == null) {
                throw new IllegalStateException("Had two simultaneous puts for: " + strB);
            }
            try {
                if (bVar.a(cVarH.f(0))) {
                    cVarH.e();
                }
                cVarH.b();
            } catch (Throwable th) {
                cVarH.b();
                throw th;
            }
        } finally {
            this.d.b(strB);
        }
    }

    @Override // defpackage.mi0
    public synchronized void clear() {
        try {
            try {
                d().delete();
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);
                }
            }
        } finally {
            e();
        }
    }

    @Override // defpackage.mi0
    public void delete(ct1 ct1Var) {
        try {
            d().k0(this.f27766a.b(ct1Var));
        } catch (IOException e) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", e);
            }
        }
    }
}
