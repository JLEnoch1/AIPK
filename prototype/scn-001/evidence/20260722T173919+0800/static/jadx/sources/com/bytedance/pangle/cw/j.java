package com.bytedance.pangle.cw;

import android.text.TextUtils;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.oq;
import com.bytedance.pangle.util.m;
import com.taobao.accs.common.Constants;
import com.taobao.agoo.a.a.b;
import java.io.File;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private String ae;
    private JSONObject cw;
    private String j;
    private JSONObject m;
    private List<File> r;
    private File up;
    private String xt;

    private boolean g() {
        JSONObject jSONObject;
        List<File> list = this.r;
        boolean z = false;
        if (list == null || list.size() == 0 || (jSONObject = this.cw) == null || jSONObject.length() == 0) {
            StringBuilder sb = new StringBuilder("DexPluginConfig check md5 fail, packageName=");
            sb.append(this.xt);
            sb.append(" dexlist is ");
            sb.append(this.r);
            sb.append(" dexlist size is ");
            List<File> list2 = this.r;
            sb.append(list2 == null ? -1 : list2.size());
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, sb.toString());
            return false;
        }
        int size = this.r.size();
        int length = this.cw.length();
        for (File file : this.r) {
            String strJ = m.j(file);
            if (strJ != null) {
                strJ = strJ.toLowerCase();
            }
            String strJ2 = j(file.getName());
            if (TextUtils.equals(strJ2, strJ)) {
                size--;
                length--;
            } else {
                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check md5 fail, packageName=" + this.xt + "downloadFileMd5=" + strJ + " configMd5=" + strJ2);
            }
        }
        if (size == 0 && length == 0) {
            z = true;
        }
        StringBuilder sb2 = new StringBuilder("DexPluginConfig check md5 ");
        sb2.append(z ? b.JSON_SUCCESS : "fail");
        sb2.append(", packageName=");
        sb2.append(this.xt);
        sb2.append(" fileSize=");
        sb2.append(size);
        sb2.append(" configFileSize=");
        sb2.append(length);
        ZeusLogger.i(ZeusLogger.TAG_INSTALL, sb2.toString());
        return z;
    }

    public static j j(JSONObject jSONObject, File file, List<File> list) {
        j jVar = new j();
        jVar.j = jSONObject.optString("version");
        jVar.xt = jSONObject.optString("package_name");
        jVar.cw = jSONObject.optJSONObject("adn_adapter_md5");
        jVar.ae = jSONObject.optString("alias_package_name");
        jVar.r = list;
        jVar.up = file;
        jVar.m = jSONObject;
        return jVar;
    }

    private boolean tl() {
        JSONObject jSONObject;
        Map<String, JSONObject> mapUp = oq.j().up();
        if (mapUp != null && mapUp.size() > 0 && (jSONObject = mapUp.get(this.xt)) != null && jSONObject.has(Constants.KEY_PACKAGE_NAME) && TextUtils.equals(jSONObject.optString(Constants.KEY_PACKAGE_NAME), this.xt)) {
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName success , packageName=" + this.xt);
            return true;
        }
        ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginConfig check packageName fail, packageName=" + this.xt + ", packageManager=" + mapUp);
        return false;
    }

    public String ae() {
        return this.ae;
    }

    public int cw() {
        if (TextUtils.isEmpty(this.j)) {
            return -1;
        }
        String strReplace = this.j.replace(".", "");
        if (TextUtils.isEmpty(strReplace)) {
            return -1;
        }
        try {
            return Integer.valueOf(strReplace).intValue();
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public JSONObject m() {
        return this.m;
    }

    public List<File> r() {
        return this.r;
    }

    public String toString() {
        return "DexPluginConfig{mVersion='" + this.j + "', mPackageName='" + this.xt + "'}";
    }

    public File up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public boolean j() {
        return tl() && g();
    }

    public String j(String str) {
        JSONObject jSONObject;
        return (TextUtils.isEmpty(str) || (jSONObject = this.cw) == null || !jSONObject.has(str)) ? "" : this.cw.optString(str);
    }
}
