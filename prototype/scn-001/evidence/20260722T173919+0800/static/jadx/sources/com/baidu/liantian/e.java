package com.baidu.liantian;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f3934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences f3935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences.Editor f3936c;
    public SharedPreferences.Editor d;
    public SharedPreferences e;
    public SharedPreferences.Editor f;
    private Context g;

    public e(Context context) {
        try {
            this.g = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences("leroadliantiancfg", 4);
            this.f3934a = sharedPreferences;
            this.f3936c = sharedPreferences.edit();
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("leroadcfg", 4);
            this.f3935b = sharedPreferences2;
            this.d = sharedPreferences2.edit();
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("reliantian_po_rt", 4);
            this.e = sharedPreferences3;
            this.f = sharedPreferences3.edit();
        } catch (Throwable th) {
            th.getMessage();
            b.c();
        }
    }

    public final boolean A() {
        return this.f3934a.getBoolean("s_c_c", true);
    }

    public final boolean a() {
        return this.f3934a.getBoolean("iio", false);
    }

    public final String b() {
        return this.f3934a.getString("svi_n", "");
    }

    public final boolean c() {
        return this.f3934a.getBoolean("bka", true);
    }

    public final void d() {
        this.f3936c.putLong("pu_ap_fd", System.currentTimeMillis());
        this.f3936c.commit();
    }

    public final int e() {
        return this.f3934a.getInt("wi_fa_pu_ap", 0);
    }

    public final int f() {
        return this.f3934a.getInt("mo_fa_pu_ap", 0);
    }

    public final void g() {
        this.f3936c.putLong("pu_cl_fd", System.currentTimeMillis());
        this.f3936c.commit();
    }

    public final void h() {
        this.f3936c.putLong("se_ae_fd", System.currentTimeMillis());
        this.f3936c.commit();
    }

    public final int i() {
        return this.f3934a.getInt("wi_fa_pu_cl", 0);
    }

    public final int j() {
        return this.f3934a.getInt("mo_fa_pu_cl", 0);
    }

    public final int k() {
        return this.f3934a.getInt("mo_ae_fa_ct", 0);
    }

    public final String l() {
        return this.f3935b.getString("xyus", "");
    }

    public final String m() {
        return this.f3935b.getString("xyusec", "");
    }

    public final String n() {
        String string = this.f3935b.getString("xyglsn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(com.baidu.liantian.g.a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), Base64.decode(string, 10), true), "UTF-8");
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return "";
        }
    }

    public final String o() {
        String string = this.f3935b.getString("rpiiemn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(com.baidu.liantian.g.a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), Base64.decode(string, 10), true), "UTF-8");
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return "";
        }
    }

    public final String p() {
        String string = this.f3935b.getString("rpnewuidn", "");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        try {
            return new String(com.baidu.liantian.g.a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), Base64.decode(string, 10), true), "UTF-8");
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return "";
        }
    }

    public final List<Integer> q() {
        String[] strArrSplit;
        ArrayList arrayList = new ArrayList();
        String string = this.f3934a.getString("hcpk", "");
        if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) != null && strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException e) {
                    e.getMessage();
                    b.c();
                }
            }
        }
        return arrayList;
    }

    public final List<Integer> r() {
        String[] strArrSplit;
        ArrayList arrayList = new ArrayList();
        String string = this.f3934a.getString("glspk", "");
        if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) != null && strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                try {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str)));
                } catch (NumberFormatException e) {
                    e.getMessage();
                    b.c();
                }
            }
        }
        return arrayList;
    }

    public final void s() {
        this.f3936c.putBoolean("lpcf", true);
        this.f3936c.commit();
    }

    public final boolean t() {
        return this.f3934a.getBoolean("lpcf", false);
    }

    public final int u() {
        return this.f3934a.getInt("appal_te", 24);
    }

    public final int v() {
        return this.f3934a.getInt("sustfd", 0);
    }

    public final int w() {
        return this.f3934a.getInt("sufzfd", 0);
    }

    public final List<com.baidu.liantian.b.a> x() {
        com.baidu.liantian.b.a aVarA;
        String string = this.e.getString("re_con", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : string.split("\\|\\|")) {
            if (!TextUtils.isEmpty(str) && (aVarA = com.baidu.liantian.b.a.a(str)) != null) {
                arrayList.add(aVarA);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int y() {
        /*
            r5 = this;
            android.content.Context r0 = r5.g
            java.lang.String r0 = r0.getPackageName()
            java.lang.String r1 = "com.baidu.BaiduMap.meizu"
            boolean r0 = r1.equals(r0)
            java.lang.String r1 = "re_net_hr"
            r2 = 24
            if (r0 == 0) goto L19
            android.content.SharedPreferences r0 = r5.e
            int r0 = r0.getInt(r1, r2)
            return r0
        L19:
            android.content.SharedPreferences r0 = r5.e
            r3 = 3
            int r0 = r0.getInt(r1, r3)
            android.content.Context r1 = r5.g     // Catch: java.lang.Throwable -> L5b
            java.lang.String[] r1 = com.baidu.liantian.g.e.g(r1)     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L59
            int r3 = r1.length     // Catch: java.lang.Throwable -> L5b
            r4 = 2
            if (r3 != r4) goto L59
            r3 = 0
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L5b
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L5b
            if (r4 != 0) goto L59
            r4 = 1
            r4 = r1[r4]     // Catch: java.lang.Throwable -> L5b
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L5b
            if (r4 != 0) goto L59
            java.lang.String r4 = "200080"
            r1 = r1[r3]     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r4.equals(r1)     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L59
            java.lang.String r1 = "com.baidu.BaiduMap"
            android.content.Context r3 = r5.g     // Catch: java.lang.Throwable -> L5b
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L59
            if (r0 >= r2) goto L59
            goto L5a
        L59:
            r2 = r0
        L5a:
            r0 = r2
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.e.y():int");
    }

    public final int z() {
        return this.e.getInt("up_nu_li", 100);
    }

    public final void a(int i) {
        this.f3936c.putInt("wi_fa_pu_ap", i);
        this.f3936c.commit();
    }

    public final void b(int i) {
        this.f3936c.putInt("mo_fa_pu_ap", i);
        this.f3936c.commit();
    }

    public final void c(int i) {
        this.f3936c.putInt("mo_ae_fa_ct", i);
        this.f3936c.commit();
    }

    public final void e(int i) {
        this.f3936c.putInt("appal_te", i);
        this.f3936c.commit();
    }

    public final void f(int i) {
        this.f3936c.putInt("sustfd", i);
        this.f3936c.commit();
    }

    public final void d(int i) {
        this.f3936c.putInt("appal_daa", i);
        this.f3936c.commit();
    }

    public final void g(int i) {
        this.f3936c.putInt("sufzfd", i);
        this.f3936c.commit();
    }

    public final void h(int i) {
        this.f.putInt("g_r_d_d_n", i);
        this.f.commit();
    }

    public final void a(String str) {
        this.d.putString("xyus", str);
        this.d.commit();
    }

    public final void b(String str) {
        this.d.putString("xyusec", str);
        this.d.commit();
    }

    public final void c(String str) {
        if (TextUtils.isEmpty(str)) {
            this.d.putString("rpnewuidn", "");
            this.d.commit();
            return;
        }
        try {
            this.d.putString("rpnewuidn", new String(Base64.encode(com.baidu.liantian.g.a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), str.getBytes("UTF-8")), 10), "UTF-8"));
            this.d.commit();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    public final void d(long j) {
        this.f.putLong("re_day_b_t", j);
        this.f.commit();
    }

    public final void a(int... iArr) {
        if (iArr != null && iArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < iArr.length; i++) {
                sb.append(iArr[i]);
                if (i != iArr.length - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            this.f3936c.putString("hcpk", sb.toString());
        } else {
            this.f3936c.putString("hcpk", "");
        }
        this.f3936c.commit();
    }

    public final void b(long j) {
        this.f.putLong("re_last_ofline_time", j);
        this.f.commit();
    }

    public final String d(String str) {
        return this.e.getString("al_da" + str, "");
    }

    public final void b(boolean z) {
        this.f3936c.putBoolean("a_a_c_b", z);
        this.f3936c.commit();
    }

    public final void c(long j) {
        this.f.putLong("re_day_len", j);
        this.f.commit();
    }

    public final void a(List<Integer> list) {
        if (list.size() == 0) {
            this.f3936c.putString("glspk", "");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i));
                if (i != list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            this.f3936c.putString("glspk", sb.toString());
        }
        this.f3936c.commit();
    }

    public final void a(long j) {
        this.f3936c.putLong("slruct", j);
        this.f3936c.commit();
    }

    public final void a(int i, int i2, int i3) {
        String str = i != 0 ? i != 1 ? "" : "suetfite" : "sustfits";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f3936c.putInt(str + i2, i3);
        this.f3936c.commit();
    }

    public final int a(int i, int i2) {
        String str = i != 0 ? i != 1 ? "" : "suetfite" : "sustfits";
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return this.f3934a.getInt(str + i2, 0);
    }

    public final void a(com.baidu.liantian.b.a aVar) {
        String string = this.e.getString("re_con", "");
        this.f.putString("re_con", string + "||" + com.baidu.liantian.b.a.a(aVar));
        this.f.commit();
    }

    public final void a(boolean z) {
        this.f3936c.putBoolean("se_fg_s", z);
        this.f3936c.commit();
    }
}
