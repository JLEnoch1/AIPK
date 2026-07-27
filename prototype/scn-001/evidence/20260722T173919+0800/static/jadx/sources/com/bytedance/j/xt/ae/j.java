package com.bytedance.j.xt.ae;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.av;
import com.bytedance.sdk.component.utils.vl;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile j j;
    private volatile Context xt;

    private j(@NonNull Context context) {
        this.xt = context;
    }

    public static j j() {
        if (j == null) {
            j = new j(tl.r());
        }
        return j;
    }

    public void cw(final JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        av.j(new Runnable() { // from class: com.bytedance.j.xt.ae.j.1
            @Override // java.lang.Runnable
            public void run() {
                String strJ = xt.j(tl.j().j());
                try {
                    jSONObject.put("upload_scene", "direct");
                } catch (JSONException e) {
                    vl.j(e);
                }
                xt.j(strJ, jSONObject.toString());
            }
        });
    }

    public void xt(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            return;
        }
        try {
            String strJ = xt.j(tl.j().j());
            String strJ2 = com.bytedance.j.xt.tl.r.j(com.bytedance.j.xt.tl.tl.j(this.xt), com.bytedance.j.xt.tl.tl.xt(), strJ, jSONObject, xt.xt());
            jSONObject.put("upload_scene", "direct");
            if (xt.j(strJ, jSONObject.toString()).j()) {
                com.bytedance.j.xt.tl.r.j(strJ2);
            }
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public String j(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            try {
                return com.bytedance.j.xt.tl.r.j(com.bytedance.j.xt.tl.tl.j(this.xt), com.bytedance.j.xt.tl.tl.j(), xt.j(tl.j().j()), jSONObject, xt.j());
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
