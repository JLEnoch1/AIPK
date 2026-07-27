package com.bytedance.sdk.openadsdk.core.cw;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.apm.common.utility.Logger;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.rn.oq;
import com.bytedance.sdk.openadsdk.core.rn.s;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.tools.LogAdapter;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class cw {
    private static volatile cw xt;
    private SharedPreferences oq;
    private volatile boolean tl;
    private AtomicBoolean j = new AtomicBoolean(false);
    private AtomicBoolean cw = new AtomicBoolean(false);
    private AtomicInteger r = new AtomicInteger(Integer.MAX_VALUE);
    private AtomicInteger up = new AtomicInteger(Integer.MAX_VALUE);
    private volatile String m = null;
    private AtomicInteger ae = new AtomicInteger(Integer.MAX_VALUE);
    private AtomicInteger g = new AtomicInteger(Integer.MAX_VALUE);
    private AtomicInteger qv = new AtomicInteger(Integer.MAX_VALUE);
    private AtomicInteger vl = new AtomicInteger(Integer.MAX_VALUE);

    private cw() {
    }

    private boolean j(int i, int i2) {
        if (i2 == 0) {
            return false;
        }
        if (i2 == 1) {
            return true;
        }
        return i2 == 3 && i != 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jy() {
        boolean zCw = cw();
        if (zCw) {
            com.bytedance.sdk.openadsdk.core.component.splash.j.r.r();
            r.j();
            xt.j();
        }
        try {
            if (!com.bytedance.sdk.openadsdk.core.r.j.cw()) {
                String strJ = j("/api/ad/union/ping");
                if (!TextUtils.isEmpty(strJ)) {
                    com.bytedance.sdk.component.g.xt.cw cwVarCw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
                    cwVarCw.j(strJ);
                    cwVarCw.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.sdk.openadsdk.core.cw.cw.2
                        @Override // com.bytedance.sdk.component.g.j.j
                        public void j(com.bytedance.sdk.component.g.xt.r rVar, com.bytedance.sdk.component.g.xt xtVar) {
                        }

                        @Override // com.bytedance.sdk.component.g.j.j
                        public void j(com.bytedance.sdk.component.g.xt.r rVar, IOException iOException) {
                        }
                    });
                }
            }
        } catch (Throwable unused) {
        }
        if (zCw) {
            oq.xt(3);
            j.j(v.getContext(), 3);
            com.bytedance.sdk.openadsdk.core.rn.v.r();
            int i = com.bytedance.sdk.openadsdk.core.jy.cw.j;
            LogAdapter logAdapter = LogAdapter.j;
            ws();
            s.j(259200000L);
        }
    }

    private SharedPreferences vl() {
        return com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sp_bidding_opt_libra", 0);
    }

    private void ws() {
        com.bytedance.sdk.openadsdk.core.x.j jVar = new com.bytedance.sdk.openadsdk.core.x.j();
        kt.j(jVar);
        kt.m();
        kt.cw(jVar);
        kt.r(jVar);
        kt.xt(jVar);
        kt.up(jVar);
        kt.i();
    }

    public int ae() {
        try {
            if (this.g.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.g.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_req_build_opt", 1));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.g.set(this.oq.getInt("key_req_build_opt", 1));
                }
            }
            return this.g.get();
        } catch (Exception unused) {
            return 0;
        }
    }

    public boolean cw() {
        try {
            if (this.r.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.r.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_req_body_opt", 1));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.r.set(this.oq.getInt("key_req_body_opt", 1));
                }
            }
        } catch (Throwable unused) {
        }
        return this.r.get() == 1;
    }

    public boolean g() {
        try {
            if (this.vl.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.vl.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "boost_save_config", 0));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.vl.set(this.oq.getInt("boost_save_config", 0));
                }
                Logger.i("bstsdk", "isBstTwConf get: " + this.vl.get());
            }
            return this.vl.get() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    public int m() {
        try {
            if (this.ae.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.ae.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_network_module", 1));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.ae.set(this.oq.getInt("key_network_module", 1));
                }
            }
            return this.ae.get();
        } catch (Throwable unused) {
            return 1;
        }
    }

    public void oq() {
        try {
            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra");
            SharedPreferences.Editor editorEdit = vl().edit();
            editorEdit.clear();
            editorEdit.apply();
            this.r.set(0);
            this.up.set(7);
            this.g.set(0);
        } catch (Throwable unused) {
        }
    }

    public void qv() {
        ae.j(new g("advance_init_rb") { // from class: com.bytedance.sdk.openadsdk.core.cw.cw.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (cw.this.cw.get()) {
                        return;
                    }
                    cw.this.cw.set(true);
                    cw.this.jy();
                } catch (Throwable unused) {
                }
            }
        }, 10);
    }

    public String r() {
        try {
            if (TextUtils.isEmpty(this.m)) {
                if (this.j.get()) {
                    this.m = com.bytedance.sdk.component.ae.cw.j.xt.xt("sp_bidding_opt_libra", "key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.m = this.oq.getString("key_url_ads", "api-access.pangolin-sdk-toutiao.com");
                }
            }
        } catch (Throwable unused) {
        }
        this.m = TextUtils.isEmpty(this.m) ? "api-access.pangolin-sdk-toutiao.com" : this.m;
        return this.m;
    }

    public boolean tl() {
        try {
            if (this.qv.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.qv.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "_use_pl_", 0));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.qv.set(this.oq.getInt("_use_pl_", 0));
                }
            }
        } catch (Throwable unused) {
        }
        return this.qv.get() == 1;
    }

    public int up() {
        try {
            if (this.up.get() == Integer.MAX_VALUE) {
                if (this.j.get()) {
                    this.up.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_net_queue_limit", 7));
                } else {
                    if (this.oq == null) {
                        this.oq = vl();
                    }
                    this.up.set(this.oq.getInt("key_net_queue_limit", 7));
                }
            }
            return this.up.get();
        } catch (Throwable unused) {
            return 7;
        }
    }

    public static cw j() {
        if (xt == null) {
            synchronized (cw.class) {
                if (xt == null) {
                    xt = new cw();
                }
            }
        }
        return xt;
    }

    public boolean xt() {
        if (!this.tl) {
            this.j.set(com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_support_multiprocess", 2) == 1);
            this.tl = true;
        }
        return this.j.get();
    }

    public void j(boolean z) {
        this.j.set(z);
        if (z) {
            j("key_support_multiprocess", 1);
        }
    }

    private void j(String str, int i) {
        try {
            if (this.j.get()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", str, Integer.valueOf(i));
                return;
            }
            if (this.oq == null) {
                this.oq = vl();
            }
            SharedPreferences.Editor editorEdit = this.oq.edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    private void j(String str, String str2) {
        try {
            if (this.j.get()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", str, str2);
                return;
            }
            if (this.oq == null) {
                this.oq = vl();
            }
            SharedPreferences.Editor editorEdit = this.oq.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public static String j(String str) {
        String strR = j().r();
        if (TextUtils.isEmpty(strR)) {
            return null;
        }
        return String.format("https://%s%s", strR, str);
    }

    public void j(JSONObject jSONObject) {
        try {
            String strOptString = jSONObject.optString("ads_url", "api-access.pangolin-sdk-toutiao.com");
            this.m = strOptString;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app_common_config");
            if (jSONObjectOptJSONObject == null) {
                if (com.bytedance.sdk.openadsdk.core.r.j.m()) {
                    return;
                }
                j("key_url_ads", strOptString);
                return;
            }
            int i = 1;
            int iOptInt = jSONObjectOptJSONObject.optInt("network_module", 1);
            int iOptInt2 = jSONObjectOptJSONObject.optInt("if_req_body_opt", 1);
            this.r.set(iOptInt2);
            int iOptInt3 = jSONObjectOptJSONObject.optInt("net_queue_limit", 7);
            this.up.set(iOptInt3);
            int iOptInt4 = jSONObjectOptJSONObject.optInt("req_build_opt", 0);
            this.g.set(iOptInt4);
            if (!jSONObjectOptJSONObject.optBoolean("_use_pl_", false)) {
                i = 0;
            }
            int iOptInt5 = jSONObjectOptJSONObject.optInt("boost_save_config", 0);
            this.vl.set(iOptInt5);
            if (com.bytedance.sdk.openadsdk.core.r.j.m()) {
                return;
            }
            if (this.j.get()) {
                try {
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_network_module", Integer.valueOf(iOptInt));
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_req_body_opt", Integer.valueOf(iOptInt2));
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_net_queue_limit", Integer.valueOf(iOptInt3));
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_req_build_opt", Integer.valueOf(iOptInt4));
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "_use_pl_", Integer.valueOf(i));
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "key_url_ads", strOptString);
                    com.bytedance.sdk.component.ae.cw.j.xt.j("sp_bidding_opt_libra", "boost_save_config", Integer.valueOf(iOptInt5));
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            if (this.oq == null) {
                this.oq = vl();
            }
            SharedPreferences.Editor editorEdit = this.oq.edit();
            editorEdit.putInt("key_network_module", iOptInt);
            editorEdit.putInt("key_req_body_opt", iOptInt2);
            editorEdit.putInt("key_net_queue_limit", iOptInt3);
            editorEdit.putInt("key_req_build_opt", iOptInt4);
            editorEdit.putInt("_use_pl_", i);
            editorEdit.putString("key_url_ads", strOptString);
            editorEdit.putInt("boost_save_config", iOptInt5);
            editorEdit.commit();
        } catch (Throwable unused2) {
        }
    }

    public boolean j(int i) {
        if (i <= 0) {
            return false;
        }
        return j(i, ae());
    }
}
