package com.bytedance.sdk.openadsdk.core.s.j;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.oq.ae;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.i.r;
import com.bytedance.sdk.openadsdk.i.up;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.o95;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.function.Function;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static final HashMap<String, String> ae;
    private static final String cw;
    private static long g;
    private static final String j;
    private static long tl;
    private static final xt up;
    private static final String xt;
    private Function<SparseArray<Object>, Object> m;
    private FileOutputStream r;

    private static final class j {
        public boolean ae;
        public String cw;
        public int g;
        public String j;
        public String m;
        public int oq;
        public String qv;
        public String r;
        public int tl;
        public String up;
        public int xt;

        private j() {
        }

        public boolean j() {
            return TextUtils.equals(this.j, "com.byted.mixed");
        }

        public String toString() {
            try {
                return new JSONObject().put("package_name", this.j).put("version_code", this.xt).put("sign", this.up).put("max_version", this.g).put("min_version", this.tl).put("is_revert", this.ae).put(FileAttachment.KEY_MD5, this.m).put("plugin_file", this.qv).toString();
            } catch (JSONException unused) {
                return "";
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.s.j.xt$xt, reason: collision with other inner class name */
    private static final class C0352xt extends Exception {
        private int j;

        public C0352xt(int i, String str) {
            super(str);
            this.j = i;
        }

        int j() {
            return this.j;
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        String str = File.separator;
        sb.append(str);
        sb.append("next");
        j = sb.toString();
        xt = str + "tmp";
        cw = str + "conf";
        up = new xt();
        ae = new HashMap<>();
    }

    private xt() {
    }

    private static File cw(Context context) {
        return com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, "tt_pangle_bykv_file", 0);
    }

    private static File m(Context context) {
        return new File(cw(context), cw);
    }

    private static File r(Context context) {
        return new File(cw(context), xt);
    }

    private static File up(Context context) {
        return new File(cw(context), j);
    }

    private static boolean cw(j jVar) {
        if (j(jVar)) {
            return 7012 == jVar.xt;
        }
        JSONObject jSONObjectOptJSONObject = oq.i().rn().optJSONObject(jVar.j);
        return (jSONObjectOptJSONObject != null ? xt(jSONObjectOptJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0) == jVar.xt;
    }

    private static int r(j jVar) {
        int iXt;
        if (j(jVar)) {
            iXt = 7012;
        } else {
            if (!oq.i().rn().has(jVar.j)) {
                return 0;
            }
            JSONObject jSONObjectOptJSONObject = oq.i().rn().optJSONObject(jVar.j);
            iXt = jSONObjectOptJSONObject != null ? xt(jSONObjectOptJSONObject.optString(PluginConstants.KEY_PLUGIN_VERSION)) : 0;
        }
        return iXt;
    }

    private void xt(Context context) {
        FileOutputStream fileOutputStream = this.r;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Exception e) {
                vl.j(e);
            }
        }
        File fileR = r(context);
        if (fileR.exists()) {
            for (File file : fileR.listFiles()) {
                try {
                    if (!"update.lock".equals(file.getName())) {
                        file.delete();
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static xt j() {
        return up;
    }

    public void j(final JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        final Context applicationContext = v.getContext().getApplicationContext();
        ae.xt(new g("updatePlugin") { // from class: com.bytedance.sdk.openadsdk.core.s.j.xt.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    xt.this.j(applicationContext, (List<j>) xt.cw(jSONArray));
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<j> cw(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray == null) {
            return arrayList;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                j jVar = new j();
                jVar.j = j(jSONObjectOptJSONObject.optString("package_name"));
                jVar.xt = jSONObjectOptJSONObject.optInt("version_code");
                jVar.cw = jSONObjectOptJSONObject.optString(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME);
                jVar.r = jSONObjectOptJSONObject.optString("download_url");
                jVar.up = jSONObjectOptJSONObject.optString("sign");
                jVar.tl = xt(jSONObjectOptJSONObject.optString("min_version"));
                jVar.g = xt(jSONObjectOptJSONObject.optString("max_version"));
                jVar.oq = jSONObjectOptJSONObject.optInt("plugin_update_network", -2);
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean j(Context context, int i, String str) {
        int iJ = oq.i().s().j(str);
        if (oq.i().hl()) {
            return j(iJ);
        }
        if (i == -1) {
            i = iJ;
        } else if (i != 1 && i != 2 && i != 3) {
            if (i == 4 || i == 5) {
                return false;
            }
            if (iJ == 3) {
                i = 1;
            }
        }
        return j(i);
    }

    private boolean xt(j jVar, int i) {
        j(jVar);
        return (i == 21 || i == 18) ? false : true;
    }

    private static boolean xt(j jVar) {
        int iXt;
        JSONObject jSONObjectOptJSONObject;
        if (j(jVar)) {
            iXt = h.xt;
        } else {
            iXt = (!oq.i().rn().has(jVar.j) || (jSONObjectOptJSONObject = oq.i().rn().optJSONObject(jVar.j)) == null) ? 0 : xt(jSONObjectOptJSONObject.optString("sdk_version"));
        }
        return iXt >= jVar.tl && iXt <= jVar.g;
    }

    private boolean j(int i) {
        if (i != 1) {
            if (i == 3 || i == 4 || i == 5) {
                return false;
            }
        } else if (!ws.r(v.getContext())) {
            return false;
        }
        return true;
    }

    public void j(Function<SparseArray<Object>, Object> function) {
        this.m = function;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final Context context, List<j> list) {
        synchronized ("__tt_pl_up_lock__") {
            try {
                try {
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.core.kt.ws.j().j("", 7012, 0, "", 14, e.getMessage(), 0L);
                    vl.xt("PluginUpdater", "Handle file error: " + e);
                }
                if (j(context)) {
                    list.size();
                    final CountDownLatch countDownLatch = new CountDownLatch(list.size());
                    for (final j jVar : list) {
                        ae.xt(new g("pl download") { // from class: com.bytedance.sdk.openadsdk.core.s.j.xt.2
                            @Override // java.lang.Runnable
                            public void run() throws Exception {
                                xt.this.j(context, jVar);
                                countDownLatch.countDown();
                            }
                        });
                    }
                    countDownLatch.await();
                }
            } finally {
                xt(context);
            }
        }
    }

    private static boolean xt(int i) {
        File fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(v.getContext());
        if (fileJ == null) {
            return false;
        }
        return new File(fileJ.getParent() + "/pangle_p/com.byted.pangle/version-" + i).exists();
    }

    public static String xt() {
        String str;
        String strJ = com.bytedance.sdk.openadsdk.core.s.xt.xt.j();
        if ("arm64-v8a".equals(strJ)) {
            str = "@64";
        } else if ("armeabi-v7a".equals(strJ)) {
            str = "@32";
        } else {
            str = "armeabi".equals(strJ) ? "@armeabi" : "";
        }
        return "com.byted.live.lite" + str;
    }

    private static int xt(String str) {
        if (str != null) {
            try {
                return Integer.parseInt(str.replace(".", ""));
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    private boolean j(Context context) {
        try {
            File fileR = r(context);
            if (!fileR.exists()) {
                fileR.mkdirs();
            }
            File file = new File(fileR, "update.lock");
            if (!file.exists()) {
                file.createNewFile();
            }
            if (!file.exists()) {
                vl.xt("PluginUpdater", "create lock file failed");
                return false;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            this.r = fileOutputStream;
            FileLock fileLockTryLock = fileOutputStream.getChannel().tryLock();
            if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                return true;
            }
            vl.xt("PluginUpdater", "Acquire file lock failed");
            this.r.close();
            return false;
        } catch (Throwable th) {
            FileOutputStream fileOutputStream2 = this.r;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
            }
            vl.xt("PluginUpdater", "Try get file lock failed:" + th);
            return false;
        }
    }

    private static boolean j(j jVar) {
        return "com.byted.pangle".equals(jVar.j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(Context context, j jVar) throws Exception {
        int iJ;
        String message;
        String str;
        int i;
        try {
        } catch (C0352xt e) {
            iJ = e.j();
            message = e.getMessage();
            j(jVar.j, 1004);
        }
        if (!j(context, jVar.oq, jVar.j)) {
            str = oq.i().s() + Constants.COLON_SEPARATOR + jVar.oq;
            i = 20;
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(jVar.j, !j(jVar) ? 7012 : 0, jVar.xt, jVar.r, i, str, g - tl);
        }
        iJ = j(context, r(context), jVar);
        j(jVar, iJ);
        message = "";
        str = message;
        i = iJ;
        com.bytedance.sdk.openadsdk.core.kt.ws.j().j(jVar.j, !j(jVar) ? 7012 : 0, jVar.xt, jVar.r, i, str, g - tl);
    }

    private void j(j jVar, int i) {
        SparseArray<Object> sparseArrayXt;
        PluginValueSet pluginValueSetK;
        if (this.m == null || !xt(jVar, i)) {
            return;
        }
        SparseArray<Object> sparseArrayXt2 = r.j().j(2, jVar.toString()).j(3, jVar.j).xt();
        boolean z = i == 6 || i == 10 || i == 16;
        SparseArray<Object> sparseArrayXt3 = up.j().j(z).j(z ? 0 : 1004).j(sparseArrayXt2).xt();
        try {
            if (com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt)) {
                sparseArrayXt = r.j(sparseArrayXt3).j(1).j(SparseArray.class).xt();
            } else {
                sparseArrayXt = r.j().j(1).j(SparseArray.class).j(-99999979, sparseArrayXt3).xt();
            }
            Object objApply = this.m.apply(sparseArrayXt);
            if (objApply instanceof SparseArray) {
                pluginValueSetK = o95.i((SparseArray) objApply).k();
            } else {
                pluginValueSetK = (com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt) && (objApply instanceof PluginValueSet)) ? (PluginValueSet) objApply : null;
            }
            if (pluginValueSetK == null || !pluginValueSetK.booleanValue(4) || jVar.qv == null) {
                return;
            }
            HashMap<String, String> map = ae;
            map.put(jVar.j, new File(jVar.qv).getName());
            j(jVar.j, jVar.cw);
            map.values();
        } catch (Exception e) {
            vl.cw("PluginUpdater", "Download pl done, but install error:" + e.getMessage());
        }
    }

    private static void j(String str, String str2) {
        if (str == null) {
            return;
        }
        oq.i().j(str, str2);
    }

    private static int j(Context context, File file, j jVar) throws Exception {
        String str;
        if (jVar == null) {
            return 2;
        }
        try {
            if (TextUtils.isEmpty(jVar.r)) {
                return 2;
            }
            if (TextUtils.isEmpty(jVar.j)) {
                return 12;
            }
            if (!j(jVar) && !oq.i().rn().has(jVar.j)) {
                return 17;
            }
            if (cw(jVar)) {
                return 18;
            }
            if (xt(jVar.xt)) {
                return 21;
            }
            if (!xt(jVar)) {
                return 19;
            }
            File fileM = m(context);
            if (!fileM.exists()) {
                fileM.mkdirs();
            }
            boolean z = true;
            if (j(jVar) && h.xt >= jVar.xt) {
                String str2 = Constants.ACCEPT_TIME_SEPARATOR_SERVER + com.bytedance.sdk.component.utils.up.xt(jVar.j) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + h.xt + Constants.ACCEPT_TIME_SEPARATOR_SERVER + h.xt;
                int i = h.xt;
                jVar.g = i;
                jVar.tl = i;
                jVar.ae = true;
                j(new File(fileM, str2 + ".conf"), jVar);
                return 10;
            }
            if (TextUtils.isEmpty(jVar.up) && !jVar.j()) {
                return 1;
            }
            String strXt = com.bytedance.sdk.component.utils.up.xt(jVar.j);
            StringBuilder sb = new StringBuilder();
            String strXt2 = com.bytedance.sdk.component.utils.up.xt(jVar.up);
            if (!TextUtils.isEmpty(strXt2)) {
                sb.append(strXt2);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            sb.append(strXt);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(jVar.tl);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb.append(jVar.g);
            String string = sb.toString();
            File fileUp = up(context);
            if (!fileUp.exists()) {
                fileUp.mkdirs();
            }
            File file2 = new File(fileUp, string + (jVar.j() ? ".dex.zip" : ".apk"));
            if (file2.exists()) {
                jVar.m = com.bytedance.sdk.component.utils.up.j(file2);
                jVar.qv = file2.getAbsolutePath();
                return 16;
            }
            if (file2.getName().equals(ae.get(jVar.j))) {
                return 21;
            }
            com.bytedance.sdk.openadsdk.core.kt.ws.j().j(jVar.j, j(jVar) ? 7012 : 0, jVar.xt, jVar.r, 7, "", 0L);
            File file3 = new File(file, string);
            com.bytedance.sdk.component.g.xt.xt xtVarR = com.bytedance.sdk.openadsdk.core.v.up.j().xt().r();
            xtVarR.j(jVar.r);
            xtVarR.j(file.getAbsolutePath(), string);
            tl = System.currentTimeMillis();
            com.bytedance.sdk.component.g.xt xtVarJ = xtVarR.j();
            if (xtVarJ != null && xtVarJ.tl()) {
                g = System.currentTimeMillis();
                if (!file3.exists()) {
                    return 13;
                }
                j(fileUp, strXt);
                j(fileM, strXt);
                if (!file3.renameTo(file2)) {
                    return 5;
                }
                File file4 = new File(fileM, file3.getName() + ".conf");
                jVar.m = com.bytedance.sdk.component.utils.up.j(file2);
                jVar.qv = file2.getAbsolutePath();
                if (jVar.xt >= r(jVar)) {
                    z = false;
                }
                jVar.ae = z;
                return j(file4, jVar) ? 6 : 15;
            }
            if (xtVarJ != null) {
                str = xtVarJ.j() + " : " + xtVarJ.xt();
            } else {
                str = "no response";
            }
            throw new C0352xt(9, str);
        } catch (Exception e) {
            vl.xt("PluginUpdater", "Download file error: " + e);
            if (e instanceof C0352xt) {
                throw e;
            }
            throw new C0352xt(14, e.getMessage());
        }
    }

    private static boolean j(File file, j jVar) {
        try {
            FileWriter fileWriter = new FileWriter(file);
            fileWriter.write(jVar.toString());
            fileWriter.close();
            return true;
        } catch (IOException unused) {
            vl.xt("PluginUpdater", "Write config failed;");
            return false;
        }
    }

    private static void j(File file, final String str) {
        file.listFiles(new FilenameFilter() { // from class: com.bytedance.sdk.openadsdk.core.s.j.xt.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str2) {
                if (str2 == null || !str2.contains(str)) {
                    return false;
                }
                new File(file2, str2).delete();
                vl.xt("PluginUpdater", "Delete file: ".concat(str2));
                return false;
            }
        });
    }

    public static String j(String str) {
        return ("com.byted.live.lite@64".equals(str) || "com.byted.live.lite@32".equals(str) || "com.byted.live.lite@armeabi".equals(str)) ? "com.byted.live.lite" : str;
    }

    public void j(String str, int i) {
        SparseArray<Object> sparseArrayXt;
        if (this.m == null) {
            return;
        }
        SparseArray<Object> sparseArrayXt2 = up.j().j(false).j(i).j(r.j().j(3, str).xt()).xt();
        int i2 = h.xt;
        if (i2 < 7000 && i2 >= 6800) {
            sparseArrayXt = r.j(sparseArrayXt2).j(1).j(Void.class).xt();
        } else {
            sparseArrayXt = r.j().j(1).j(Void.class).j(-99999979, sparseArrayXt2).xt();
        }
        this.m.apply(sparseArrayXt);
    }
}
