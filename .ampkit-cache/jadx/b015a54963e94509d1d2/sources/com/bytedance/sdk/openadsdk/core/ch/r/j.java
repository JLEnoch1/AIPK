package com.bytedance.sdk.openadsdk.core.ch.r;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.openadsdk.ats.cw;
import com.bytedance.sdk.openadsdk.core.ch.g;
import com.bytedance.sdk.openadsdk.core.ch.tl;
import com.bytedance.sdk.openadsdk.core.ch.xt;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends g implements xt {
    private static volatile j xt;
    private AtomicBoolean j = new AtomicBoolean(false);

    private j() {
    }

    public static j cw() {
        if (xt == null) {
            synchronized (j.class) {
                if (xt == null) {
                    xt = new j();
                }
            }
        }
        return xt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        try {
            AtomicBoolean atomicBoolean = this.j;
            if (atomicBoolean == null || atomicBoolean.getAndSet(true)) {
                return;
            }
            j(v.getContext());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void up() {
        cw().r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j() {
        return "splash";
    }

    public void r() {
        ae.xt(new com.bytedance.sdk.component.oq.g("pity_splopt") { // from class: com.bytedance.sdk.openadsdk.core.ch.r.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.m();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public JSONObject xt(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("business_name", "common");
            jSONObject.put("business_type", 2);
            jSONObject.put("general_params", new JSONObject());
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public void j(int i, tl tlVar) {
        if (oq.i().hl()) {
            try {
                Field[] declaredFields = tlVar.cw().getClass().getDeclaredFields();
                for (int i2 = 0; i2 < declaredFields.length; i2++) {
                    declaredFields[i2].setAccessible(true);
                    declaredFields[i2].get(tlVar.cw());
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if ("spl_load_strategy".equalsIgnoreCase(str)) {
            return r.j().f();
        }
        return cw.xt(j()).xt(str, "");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.g
    public boolean xt() {
        return com.bytedance.sdk.openadsdk.core.ch.oq.cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ch.xt
    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if ("spl_load_strategy".equalsIgnoreCase(str)) {
            r.j().av(str2);
        } else {
            cw.xt(j()).j(str, str2);
        }
    }
}
