package com.bytedance.sdk.openadsdk.core.component.reward.j.j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.m;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.up.r.r;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;
import java.io.FileFilter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile xt j;
    private final cw cw;
    private long r;
    private final Context xt;

    private xt(Context context) {
        this.xt = context == null ? v.getContext() : context.getApplicationContext();
        this.cw = new cw();
    }

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt(v.getContext());
                }
            }
        }
        return j;
    }

    public void xt() {
        File[] fileArrListFiles;
        r.j(7).j();
        r.j(8).j();
        File fileCw = (("mounted".equals(com.bytedance.sdk.openadsdk.l.cw.j()) || !Environment.isExternalStorageRemovable()) && com.bytedance.sdk.openadsdk.api.plugin.xt.cw(this.xt) != null) ? com.bytedance.sdk.openadsdk.api.plugin.xt.cw(this.xt) : com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.xt);
        if (fileCw == null || !fileCw.exists() || !fileCw.isDirectory() || (fileArrListFiles = fileCw.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.j.j.xt.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null) {
                    return file.getName().contains("reward_video_cache");
                }
                return false;
            }
        })) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                m.cw(file);
            } catch (Throwable unused) {
            }
        }
    }

    public String j(boolean z, String str) {
        long jCw = v.xt().cw(str);
        if (jCw > 0 && System.currentTimeMillis() - this.r < jCw) {
            return "1";
        }
        int i = z ? 7 : 8;
        n nVarXt = xt(z, str);
        if (nVarXt == null) {
            return "0";
        }
        if (nVarXt.c() + nVarXt.ch() < System.currentTimeMillis()) {
            r.j(i).j(str);
            return "1";
        }
        JSONObject jSONObjectJ = j(nVarXt);
        if (jSONObjectJ == null) {
            return "0";
        }
        this.r = System.currentTimeMillis();
        return jSONObjectJ.toString();
    }

    public void xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j(xtVar, str);
    }

    public synchronized n xt(boolean z, String str) {
        n nVarJ = com.bytedance.sdk.openadsdk.core.component.reward.j.r.j(z, false).j(str, 0L);
        if (nVarJ == null) {
            return null;
        }
        if (tj.cw(nVarJ)) {
            if (TextUtils.isEmpty(str) || !str.endsWith("again")) {
                return nVarJ;
            }
            return null;
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVarJ)) {
            return nVarJ;
        }
        if (ln.ws(nVarJ) == null) {
            return null;
        }
        return nVarJ;
    }

    private JSONObject j(n nVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("req_id", nVar.la());
            jSONObject.put("aid", Long.valueOf(nVar.so()));
            jSONObject.put("cid", Long.valueOf(nVar.fs()));
            jSONObject.put("price", nVar.ed());
            jSONObject.put("material_key", nVar.wq());
            jSONObject.put("s_send_ts", nVar.c());
            jSONObject.put("cache_time", nVar.ch());
            jSONObject.put("ext", nVar.s());
            return jSONObject;
        } catch (JSONException e) {
            vl.j(e);
            return null;
        }
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        this.cw.j(str, xtVar);
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt j(String str) {
        return this.cw.j(str);
    }
}
