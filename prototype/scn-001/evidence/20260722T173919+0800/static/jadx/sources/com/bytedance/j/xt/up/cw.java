package com.bytedance.j.xt.up;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.j.xt.tl.oq;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    private Context j;

    public cw(Context context) {
        this.j = context;
    }

    private void xt() {
        File[] fileArrJ = j(com.bytedance.j.xt.tl.tl.j(this.j), ".npth");
        if (fileArrJ == null) {
            return;
        }
        Arrays.sort(fileArrJ, Collections.reverseOrder());
        for (int i = 0; i < fileArrJ.length && i < 50; i++) {
            File file = fileArrJ[i];
            try {
                if (com.bytedance.j.xt.xt.j.j().j(file.getAbsolutePath())) {
                    com.bytedance.j.xt.tl.r.j(file);
                } else {
                    com.bytedance.j.xt.cw.cw cwVarCw = com.bytedance.j.xt.tl.r.cw(file.getAbsolutePath());
                    if (cwVarCw != null && cwVarCw.xt() != null) {
                        JSONObject jSONObjectXt = cwVarCw.xt();
                        j(file.getName(), jSONObjectXt);
                        cwVarCw.xt().put("upload_scene", "launch_scan");
                        if (com.bytedance.j.xt.ae.xt.j(cwVarCw.j(), jSONObjectXt.toString(), cwVarCw.cw()).j() && !com.bytedance.j.xt.tl.r.j(file)) {
                            com.bytedance.j.xt.xt.j.j().j(com.bytedance.j.xt.xt.j.j.j(file.getAbsolutePath()));
                        }
                    }
                }
            } catch (Exception e) {
                oq.xt(e);
            }
        }
    }

    public void j(boolean z) {
        j();
        if (z) {
            xt();
        }
    }

    private void j() {
        try {
            SharedPreferences sharedPreferencesXt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(this.j, "npth", 0);
            long j = sharedPreferencesXt.getLong("history_time", -1L);
            if (j < 0) {
                sharedPreferencesXt.edit().putLong("history_time", System.currentTimeMillis()).apply();
            } else if (System.currentTimeMillis() - j > 86400000) {
                com.bytedance.j.xt.tl.r.j(com.bytedance.j.xt.tl.tl.xt(this.j));
                sharedPreferencesXt.edit().putLong("history_time", System.currentTimeMillis()).apply();
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private com.bytedance.j.xt.cw j(String str, JSONObject jSONObject) {
        if (jSONObject == null && TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("launch_")) {
            return com.bytedance.j.xt.cw.LAUNCH;
        }
        if (str.startsWith("anr_")) {
            return com.bytedance.j.xt.cw.ANR;
        }
        if (str.startsWith("java_")) {
            if (jSONObject.optInt("is_dart") == 1) {
                return com.bytedance.j.xt.cw.DART;
            }
            if (jSONObject.optInt("isJava") == 1) {
                return com.bytedance.j.xt.cw.JAVA;
            }
        }
        return null;
    }

    @Nullable
    private File[] j(File file, String str) {
        if (!file.exists()) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return file.listFiles();
        }
        return file.listFiles(new FilenameFilter() { // from class: com.bytedance.j.xt.up.cw.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                return str2 != null && str2.endsWith(".npth");
            }
        });
    }
}
