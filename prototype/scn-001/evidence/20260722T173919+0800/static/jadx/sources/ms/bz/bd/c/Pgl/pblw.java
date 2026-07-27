package ms.bz.bd.c.Pgl;

import ms.bz.bd.c.Pgl.pbly;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class pblw extends pbly.pgla {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static pblw f24379a;

    public static class pgla {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f24380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f24381b;

        public final void a(String str) {
            this.f24381b = str;
            this.f24380a = System.currentTimeMillis();
        }

        public final void b(String str, int i) {
            pblw pblwVarC = pblw.c();
            if (pblwVarC == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f24380a;
            pblwVarC.d(jCurrentTimeMillis - j, j, this.f24381b, str, i);
        }

        public final void c(String str, int i) {
            pblw pblwVarC = pblw.c();
            if (pblwVarC == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.f24380a;
            pblwVarC.h(jCurrentTimeMillis - j, j, this.f24381b, str, i);
        }
    }

    public static synchronized pblw c() {
        return f24379a;
    }

    public static synchronized void f(pblw pblwVar) {
        f24379a = pblwVar;
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object a(int i, int i2, long j, String str, Object obj) throws Throwable {
        if (i == 131073) {
            if (str == null || !g(str)) {
                return null;
            }
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "f654b8", new byte[]{88, 31});
        }
        if (i == 131074) {
            String[] strArr = (String[]) obj;
            if (str != null && strArr != null && strArr.length != 0) {
                e(str, new JSONObject(strArr[0]), new JSONObject(strArr[1]), new JSONObject(strArr[2]));
            }
        }
        return null;
    }

    public abstract void d(long j, long j2, String str, String str2, int i);

    public abstract void e(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    public abstract boolean g(String str);

    public abstract void h(long j, long j2, String str, String str2, int i);
}
