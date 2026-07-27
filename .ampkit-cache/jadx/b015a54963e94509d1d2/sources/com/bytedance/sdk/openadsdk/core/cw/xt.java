package com.bytedance.sdk.openadsdk.core.cw;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static volatile xt j;
    private volatile SharedPreferences xt = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sp_dynamic_tmpl_config", 0);
    private volatile SharedPreferences cw = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sp_dynamic_tmpl_config_v3", 0);

    public static xt j() {
        if (j == null) {
            synchronized (xt.class) {
                if (j == null) {
                    j = new xt();
                }
            }
        }
        return j;
    }

    public void delete(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strXt = xt(str, null, z);
            if (TextUtils.isEmpty(strXt)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(strXt);
            if (jSONArray.length() > 0) {
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        i = -1;
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && str2.equals(jSONObjectOptJSONObject.getString("id"))) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i != -1) {
                    jSONArray.remove(i);
                    j(str, jSONArray.toString(), z);
                }
            }
        } catch (Exception unused) {
        }
    }

    public void update(String str, com.bytedance.sdk.component.adexpress.j.cw.cw cwVar, boolean z) {
        if (cwVar == null || cwVar.xt() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strXt = xt(str, null, z);
            JSONArray jSONArray = strXt == null ? new JSONArray() : new JSONArray(strXt);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", cwVar.xt());
            jSONObject.put(FileAttachment.KEY_MD5, cwVar.cw());
            jSONArray.put(jSONObject);
            j(str, jSONArray.toString(), z);
        } catch (Exception unused) {
        }
    }

    public JSONArray xt(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!cw.j().j(i)) {
            return j(str);
        }
        try {
            final String strXt = xt(str, null, true);
            ae.xt(new g("tmpl_updatetime") { // from class: com.bytedance.sdk.openadsdk.core.cw.xt.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<com.bytedance.sdk.openadsdk.core.nativeexpress.j.j> setJ = com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.j().j(str);
                        JSONArray jSONArray = new JSONArray();
                        if (setJ == null || setJ.size() <= 0) {
                            z = false;
                        } else {
                            for (com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar : setJ) {
                                if (jVar != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    String[] strArrSplit = jVar.j().split(HXBridgeUtil.UNDERLINE_STR);
                                    if (strArrSplit.length == 2) {
                                        jSONObject.put("id", strArrSplit[1]);
                                        jSONObject.put(FileAttachment.KEY_MD5, jVar.xt());
                                        jSONArray.put(jSONObject);
                                    }
                                }
                            }
                            z = true;
                        }
                        if (!(strXt == null && z) && jSONArray.toString().equals(strXt)) {
                            return;
                        }
                        xt.this.j(str, jSONArray.toString(), true);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            return new JSONArray(strXt);
        } catch (Exception unused) {
            return null;
        }
    }

    public void j(String str, String str2) {
        delete(str, str2, false);
    }

    public void j(String str, com.bytedance.sdk.component.adexpress.j.cw.cw cwVar) {
        update(str, cwVar, false);
    }

    public String xt(String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        String str3;
        try {
            if (z) {
                sharedPreferences = this.cw;
                str3 = "sp_dynamic_tmpl_config_v3";
            } else {
                sharedPreferences = this.xt;
                str3 = "sp_dynamic_tmpl_config";
            }
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.xt(str3, str, str2);
            }
            return sharedPreferences.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public JSONArray j(final String str, int i) {
        try {
            final String strXt = xt(str, null, false);
            ae.xt(new g("tmpl_updatetime") { // from class: com.bytedance.sdk.openadsdk.core.cw.xt.1
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    try {
                        Set<com.bytedance.sdk.component.adexpress.j.cw.xt> setJ = com.bytedance.sdk.component.adexpress.j.xt.xt.j(str, false);
                        JSONArray jSONArray = new JSONArray();
                        if (setJ == null || setJ.size() <= 0) {
                            z = false;
                        } else {
                            for (com.bytedance.sdk.component.adexpress.j.cw.xt xtVar : setJ) {
                                if (xtVar != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("id", xtVar.xt());
                                    jSONObject.put(FileAttachment.KEY_MD5, xtVar.cw());
                                    jSONArray.put(jSONObject);
                                }
                            }
                            z = true;
                        }
                        if (!(strXt == null && z) && jSONArray.toString().equals(strXt)) {
                            return;
                        }
                        xt.this.j(str, jSONArray.toString(), false);
                    } catch (Exception unused) {
                    }
                }
            });
            if (TextUtils.isEmpty(strXt)) {
                return null;
            }
            return new JSONArray(strXt);
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONArray j(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.nativeexpress.j.j> setJ = com.bytedance.sdk.openadsdk.core.nativeexpress.j.xt.j().j(str);
            if (setJ != null && setJ.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.nativeexpress.j.j jVar : setJ) {
                    if (jVar != null) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = jVar.j().split(HXBridgeUtil.UNDERLINE_STR);
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put(FileAttachment.KEY_MD5, jVar.xt());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            vl.cw("BidOptTmplManager", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    public void j(String str, String str2, boolean z) {
        SharedPreferences sharedPreferences;
        String str3;
        try {
            if (z) {
                sharedPreferences = this.cw;
                str3 = "sp_dynamic_tmpl_config_v3";
            } else {
                sharedPreferences = this.xt;
                str3 = "sp_dynamic_tmpl_config";
            }
            if (cw.j().xt()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j(str3, str, str2);
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
