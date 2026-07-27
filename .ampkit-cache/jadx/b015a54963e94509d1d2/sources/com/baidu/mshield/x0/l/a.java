package com.baidu.mshield.x0.l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mshield.x0.d.d;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f5647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SharedPreferences.Editor f5648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f5649c;
    public SharedPreferences d;
    public SharedPreferences.Editor e;

    public a(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("msgzpfc", 4);
            this.f5647a = sharedPreferences;
            this.f5648b = sharedPreferences.edit();
            this.f5649c = context.getSharedPreferences("msre_po_rt", 4);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("msfffppcfg", 4);
            this.d = sharedPreferences2;
            this.e = sharedPreferences2.edit();
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public void a(String str, String str2) {
        this.f5648b.putString(str, str2);
        this.f5648b.commit();
    }

    public void b(String str, String str2) {
        this.f5648b.putString(str, str2);
        this.f5648b.commit();
    }

    public String c(String str) {
        return this.f5647a.getString(str, "");
    }

    public void d(int i) {
        this.f5648b.putInt("pl_p_p_itl", i);
        this.f5648b.commit();
    }

    public void e(int i) {
        this.f5648b.putInt("rst", i);
        this.f5648b.commit();
    }

    public void f(long j) {
        this.e.putLong("g_u_tk_ti", j);
        this.e.apply();
    }

    public void g(String str) {
        this.f5648b.putString("se-s-v", str);
        this.f5648b.commit();
    }

    public long h() {
        return this.f5647a.getLong("l_apd_ti", 0L);
    }

    public long i() {
        return this.f5647a.getLong("la_ice_in_t", 0L);
    }

    public long j() {
        return this.f5647a.getLong("pl_l_p_p_t", 0L);
    }

    public String k() {
        return this.f5649c.getString("re_a_lc", "");
    }

    public int l() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strC = c("plc62");
            if (!TextUtils.isEmpty(strC) && (jSONObjectOptJSONObject = new JSONObject(strC).optJSONObject("3")) != null) {
                return jSONObjectOptJSONObject.optInt("2", 1);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return 1;
    }

    public int m() {
        return this.f5647a.getInt("pl_p_p_itl", 180);
    }

    public long n() {
        return this.f5647a.getLong("s_al_tri_t", 0L);
    }

    public long o() {
        return this.d.getLong("g_u_tk_ti", 0L);
    }

    public String p() {
        return this.f5647a.getString("xgz_wl_sha1", "");
    }

    public void c(long j) {
        this.f5648b.putLong("pl_l_p_p_t", j);
        this.f5648b.commit();
    }

    public void a(boolean z) {
        this.f5648b.putBoolean("s_ph_pl", z);
        this.f5648b.putLong("s_p_p_t", System.currentTimeMillis());
        this.f5648b.commit();
    }

    public String b(String str) {
        return this.f5647a.getString(str, "");
    }

    public String d(String str) {
        return this.f5647a.getString("re_net_ali4_" + str, "");
    }

    public List<b> e() {
        String string = this.f5649c.getString("re_con", "");
        com.baidu.mshield.b.c.a.b("re_con==" + string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : string.split("\\|\\|")) {
                if (!TextUtils.isEmpty(str)) {
                    b bVarA = b.a(str);
                    if (bVarA == null) {
                        com.baidu.mshield.b.c.a.b("re_con==empty");
                    } else {
                        com.baidu.mshield.b.c.a.b("re_con==" + bVarA.toString());
                        arrayList.add(bVarA);
                    }
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return arrayList;
    }

    public void f(int i) {
        this.f5648b.putInt("wm_d_c_s", i);
        this.f5648b.commit();
    }

    public void g(int i) {
        this.f5648b.putInt("wm_in_ma_cco", i);
        this.f5648b.commit();
    }

    public void b(int i) {
        this.f5648b.putInt("cloud_sw", i);
        this.f5648b.commit();
    }

    public void c(String str, String str2) {
        this.f5648b.putString("re_net_ali4_" + str, str2);
        this.f5648b.commit();
    }

    public void d(long j) {
        this.f5648b.putLong("po_fe_su_la_tm", j);
        this.f5648b.commit();
    }

    public void f(String str) {
        this.f5648b.putString("a_de_ti_in_tm", str);
        this.f5648b.commit();
    }

    public int g() {
        JSONObject jSONObjectOptJSONObject;
        try {
            String strC = c("plc03");
            if (!TextUtils.isEmpty(strC) && (jSONObjectOptJSONObject = new JSONObject(strC).optJSONObject("5")) != null) {
                return jSONObjectOptJSONObject.optInt("1", 1);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return 1;
    }

    public String a() {
        return this.f5649c.getString("li_pk_s", "");
    }

    public int b() {
        return this.f5647a.getInt("apd_inte", 24);
    }

    public String c() {
        return this.f5649c.getString("re_a_cv", "");
    }

    public boolean d() {
        return this.f5647a.getInt("cloud_sw", 0) == 1;
    }

    public String a(String str) {
        return this.f5649c.getString("al_da" + str, "");
    }

    public void b(long j) {
        this.f5648b.putLong("la_ice_in_t", j);
        this.f5648b.commit();
    }

    public void c(int i) {
        this.f5648b.putInt("ice_inv_int", i);
        this.f5648b.commit();
    }

    public int f() {
        return this.f5647a.getInt("ice_inv_int", 60);
    }

    public void a(int i) {
        this.f5648b.putInt("apd_inte", i);
        this.f5648b.commit();
    }

    public void a(long j) {
        this.f5648b.putLong("l_apd_ti", j);
        this.f5648b.commit();
    }

    public void e(long j) {
        this.f5648b.putLong("s_al_tri_t", j);
        this.f5648b.commit();
    }

    public void e(String str) {
        this.f5648b.putString("apd_taid", str);
        this.f5648b.commit();
    }
}
