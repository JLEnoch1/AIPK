package com.baidu.b.b;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.baidu.b.b.a;
import com.baidu.b.e.a;
import com.baidu.b.h;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.baidu.b.b.a {
    a.C0058a d;
    private a e;

    class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f3697c;
        private h.a d;
        private boolean e;
        private int g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.baidu.b.f.b f3696b = new com.baidu.b.f.b();
        private boolean f = true;

        a() {
        }

        private boolean a(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f3697c = jSONObject.getLong("pub_lst_ts");
                    this.d = h.a(jSONObject.getString("pub_info"));
                    this.g = jSONObject.getInt("d_form_ver");
                    this.e = false;
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }

        public long a() {
            return this.f3697c;
        }

        public boolean a(PackageInfo packageInfo) {
            String strA = d.this.d.a(new File(packageInfo.applicationInfo.dataDir)).a("pub.dat", true);
            this.f = false;
            return a(strA);
        }

        public h.a b() {
            return this.d;
        }
    }

    class b extends a.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f3699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3700c;
        private long d;
        private long e;
        private long f;
        private h.a g;

        public b(String str) {
            super(d.this.d, str);
        }

        public void a(a aVar) {
            a(aVar.b());
            b(aVar.a());
        }

        @Override // com.baidu.b.b.a.b
        public void a(JSONObject jSONObject) throws JSONException {
            this.f3700c = jSONObject.getString("pkg");
            this.e = jSONObject.getInt("tar_pkg_lst_pub_ts");
            this.d = jSONObject.getLong("last_fe_ts");
            this.g = h.a(jSONObject.getString("info"));
            this.f = jSONObject.getLong("tar_pkg_lst_up_ts");
            this.f3699b = jSONObject.getInt("d_form_ver");
        }

        public boolean a(long j) {
            if (this.d == j) {
                return false;
            }
            this.d = j;
            a(true);
            return true;
        }

        public boolean a(h.a aVar) {
            if (aVar.equals(this.g)) {
                return false;
            }
            this.g = aVar;
            a(true);
            return true;
        }

        public boolean a(String str) {
            if (str.equals(this.f3700c)) {
                return false;
            }
            this.f3700c = str;
            a(true);
            return true;
        }

        @Override // com.baidu.b.b.a.b
        public void b(JSONObject jSONObject) throws JSONException {
            jSONObject.put("pkg", this.f3700c);
            jSONObject.put("last_fe_ts", this.d);
            jSONObject.put("tar_pkg_lst_pub_ts", this.e);
            jSONObject.put("info", this.g.a());
            jSONObject.put("tar_pkg_lst_up_ts", this.f);
            jSONObject.put("d_form_ver", 1);
        }

        public boolean b(long j) {
            if (this.e == j) {
                return false;
            }
            this.e = j;
            a(true);
            return true;
        }

        public String c() {
            return this.f3700c;
        }

        public boolean c(long j) {
            if (this.f == j) {
                return false;
            }
            this.f = j;
            a(true);
            return true;
        }

        public h.a d() {
            return this.g;
        }

        public long e() {
            return this.f;
        }
    }

    public d() {
        super("isc", 8000000L);
        this.e = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[PHI: r2
      0x0042: PHI (r2v1 com.baidu.b.b.d$b) = (r2v0 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b), (r2v2 com.baidu.b.b.d$b) binds: [B:11:0x001b, B:13:0x002d, B:15:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.baidu.b.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.baidu.b.b.a.e a(java.lang.String r9, com.baidu.b.b.a.d r10) {
        /*
            r8 = this;
            com.baidu.b.b.a$a r0 = r8.f3682b
            android.content.Context r0 = r0.f3684a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r1 = 0
            r2 = 0
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r9, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lf
            goto L11
        Lf:
            r0 = r2
        L11:
            r1 = -2
            if (r0 != 0) goto L19
            com.baidu.b.b.a$e r9 = com.baidu.b.b.a.e.a(r1)
            return r9
        L19:
            boolean r3 = r10.f3689a
            if (r3 == 0) goto L42
            com.baidu.b.b.d$b r2 = new com.baidu.b.b.d$b
            r2.<init>(r9)
            r2.a()
            java.lang.String r3 = r2.c()
            boolean r3 = r9.equals(r3)
            if (r3 == 0) goto L42
            long r3 = r0.lastUpdateTime
            long r5 = r2.e()
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L42
            com.baidu.b.h$a r9 = r2.d()
        L3d:
            com.baidu.b.b.a$e r9 = com.baidu.b.b.a.e.a(r9)
            return r9
        L42:
            com.baidu.b.b.d$a r3 = new com.baidu.b.b.d$a
            r3.<init>()
            boolean r4 = r3.a(r0)
            if (r4 != 0) goto L52
            com.baidu.b.b.a$e r9 = com.baidu.b.b.a.e.a(r1)
            return r9
        L52:
            boolean r10 = r10.f3689a
            if (r10 == 0) goto L6d
            if (r2 == 0) goto L6d
            r2.a(r3)
            long r4 = java.lang.System.currentTimeMillis()
            r2.a(r4)
            long r0 = r0.lastUpdateTime
            r2.c(r0)
            r2.a(r9)
            r2.b()
        L6d:
            com.baidu.b.h$a r9 = r3.b()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.b.b.d.a(java.lang.String, com.baidu.b.b.a$d):com.baidu.b.b.a$e");
    }

    @Override // com.baidu.b.b.a
    public void a(a.c cVar) {
        this.d = this.f3683c.a("isc");
    }
}
