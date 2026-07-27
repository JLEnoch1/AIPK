package com.bytedance.pangle.cw;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.pangle.PluginClassLoader;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.ZeusPluginDecodeCallback;
import com.bytedance.pangle.ZeusPluginStateListener;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.oq;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.pangle.plugin.r;
import com.bytedance.pangle.r.xt;
import com.bytedance.pangle.up.cw;
import com.bytedance.pangle.util.ae;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.jy;
import com.bytedance.pangle.util.tl;
import com.bytedance.sdk.openadsdk.api.m;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static int j(String str) {
        String strJ;
        File[] fileArrQv;
        int i = -1;
        if (TextUtils.isEmpty(str) || (strJ = cw.j(str)) == null) {
            return -1;
        }
        File[] fileArrListFiles = new File(strJ).listFiles(new FileFilter() { // from class: com.bytedance.pangle.cw.xt.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file != null && file.getName().matches("^version-(\\d+)$");
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            for (File file : fileArrListFiles) {
                int i2 = Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]);
                if (i2 > i && jy.j().r(str, i2) && (fileArrQv = cw.qv(str, i2)) != null && fileArrQv.length > 0) {
                    i = i2;
                }
            }
        }
        return i;
    }

    private static String xt(String str) {
        return (str == null || !str.endsWith(Constants.COLON_SEPARATOR)) ? str : str.substring(0, str.length() - 1);
    }

    public static void j(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strJ = cw.j(str);
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        final String strConcat = "version-".concat(String.valueOf(i));
        new File(strJ).listFiles(new FileFilter() { // from class: com.bytedance.pangle.cw.xt.2
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                if (file != null && !strConcat.equals(file.getName())) {
                    ae.j(file.getAbsolutePath());
                    if (file.getName().matches("^version-(\\d+)$")) {
                        jy.j().xt(str, Integer.parseInt(file.getName().split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)[1]), false);
                    }
                }
                return false;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static j j(File file, List<File> list) throws JSONException, IOException {
        FileInputStream fileInputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        if (file != null && list != null && list.size() > 0) {
            try {
                StringBuilder sb = new StringBuilder();
                fileInputStream = new FileInputStream(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail throw error ".concat(String.valueOf(th)));
                                    return null;
                                } finally {
                                    if (fileInputStream != null) {
                                        fileInputStream.close();
                                    }
                                    if (inputStreamReader != null) {
                                        inputStreamReader.close();
                                    }
                                    if (bufferedReader != 0) {
                                        bufferedReader.close();
                                    }
                                }
                            }
                        }
                        ZeusPluginDecodeCallback zeusPluginDecodeCallbackR = oq.j().r();
                        if (zeusPluginDecodeCallbackR != null) {
                            String strDecode = zeusPluginDecodeCallbackR.decode(sb.toString());
                            if (!TextUtils.isEmpty(strDecode)) {
                                JSONObject jSONObject = new JSONObject(strDecode);
                                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config json success");
                                j jVarJ = j.j(jSONObject, file, list);
                                fileInputStream.close();
                                inputStreamReader.close();
                                bufferedReader.close();
                                return jVarJ;
                            }
                            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail decode content is empty");
                        } else {
                            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail decode callback is null");
                        }
                        fileInputStream.close();
                        inputStreamReader.close();
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = 0;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStreamReader = null;
                    bufferedReader = inputStreamReader;
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils parse dex config fail throw error ".concat(String.valueOf(th)));
                    return null;
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
                inputStreamReader = null;
            }
        }
        return null;
    }

    public static boolean j(j jVar, long j) {
        List<File> listR;
        File fileUp;
        if (jVar != null) {
            listR = jVar.r();
            fileUp = jVar.up();
        } else {
            listR = null;
            fileUp = null;
        }
        if (fileUp != null && listR != null && listR.size() > 0) {
            int iCw = jVar.cw();
            String strXt = jVar.xt();
            ZeusPluginStateListener.postStateChange(strXt, 11, new Object[0]);
            com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.r, xt.j.w, strXt, iCw, -1L, null);
            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex start packageName = " + strXt + " version is " + iCw);
            String strQv = jy.j().qv(strXt);
            if (!TextUtils.isEmpty(strQv) && j(strQv) >= iCw) {
                com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.up, xt.j.kt, strXt, iCw, -1L, "dex installed version more than download version can no install new dex zip");
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("dex installed version more than download version can no install new dex zip"));
                return false;
            }
            String strAe = TextUtils.isEmpty(jVar.ae()) ? strXt : jVar.ae();
            if (!cw.oq(strAe, iCw)) {
                try {
                    ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex no dir need install packageName=" + strXt + " version=" + iCw);
                    for (File file : listR) {
                        if (file.getName().endsWith(".dex")) {
                            String strJ = cw.j(strAe, iCw, file.getName());
                            ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex = " + file.getName());
                            tl.j(file.getAbsolutePath(), strJ);
                        }
                    }
                    if (fileUp.getName().endsWith(".json")) {
                        String strVl = cw.vl(strAe, iCw);
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex config = " + fileUp.getName());
                        tl.j(fileUp.getAbsolutePath(), strVl);
                    }
                    if (cw.oq(strAe, iCw)) {
                        ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex success packageName = " + strXt + " version = " + iCw);
                        ZeusPluginStateListener.postStateChange(strXt, 12, new Object[0]);
                        com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.up, xt.j.mi, strXt, iCw, SystemClock.elapsedRealtime() - j, "install success");
                        jy.j().xt(strAe, iCw, true);
                        if (!TextUtils.isEmpty(jVar.ae())) {
                            jy.j().cw(strXt, strAe);
                            jy.j().r(strXt, strQv);
                        }
                        return true;
                    }
                    com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.up, xt.j.kt, strXt, iCw, -1L, "install dir not exists");
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils ".concat("install dir not exists"));
                } catch (Exception e) {
                    com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.up, xt.j.kt, strXt, iCw, -1L, "throw exception: ".concat(String.valueOf(e)));
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail throw exception");
                    m.j(e);
                }
            } else {
                com.bytedance.pangle.plugin.cw.j(com.bytedance.pangle.r.xt.up, xt.j.mi, strXt, iCw, SystemClock.elapsedRealtime() - j, "install success 已经安装完成");
                ZeusLogger.i(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex already install packageName = " + strXt + " version = " + iCw);
                return true;
            }
        } else {
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "DexPluginUtils install dex fail config is null");
        }
        return false;
    }

    public static boolean j(Plugin plugin, StringBuilder sb) {
        try {
            if (plugin == null) {
                sb.append("loadDexPlugin fail, plugin == null;");
                return false;
            }
            if (!plugin.isInstalled()) {
                sb.append("loadDexPlugin fail, plugin is not installed");
                return false;
            }
            if (!(plugin instanceof com.bytedance.pangle.plugin.j)) {
                sb.append("loadDexPlugin fail, plugin must be dexPlugin");
                return false;
            }
            String strQv = jy.j().qv(plugin.mPkgName);
            if (TextUtils.isEmpty(strQv)) {
                strQv = plugin.mPkgName;
            }
            int iJ = j(strQv);
            if (iJ == -1) {
                sb.append("loadDexPlugin fail, get Plugin version is -1");
                return false;
            }
            File[] fileArrQv = cw.qv(strQv, iJ);
            if (fileArrQv != null && fileArrQv.length != 0) {
                String strVl = cw.vl(strQv, iJ);
                if (TextUtils.isEmpty(strVl)) {
                    sb.append("loadDexPlugin fail, configFileString is empty");
                    return false;
                }
                File file = new File(strVl);
                if (file.exists() && file.isFile()) {
                    j jVarJ = j(file, (List<File>) Arrays.asList(fileArrQv));
                    ((com.bytedance.pangle.plugin.j) plugin).j(jVarJ);
                    if (jVarJ == null) {
                        sb.append("loadDexPlugin fail, config is null");
                        return false;
                    }
                    if (!jVarJ.j()) {
                        sb.append("loadDexPlugin fail, check dex fail");
                        return false;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (File file2 : fileArrQv) {
                        if (file2.isFile()) {
                            sb2.append(file2.getAbsolutePath());
                            sb2.append(Constants.COLON_SEPARATOR);
                        }
                    }
                    String strXt = xt(sb2.toString());
                    if (TextUtils.isEmpty(strXt)) {
                        sb.append("loadDexPlugin fail, dexPath is empty");
                        return false;
                    }
                    Map<String, JSONObject> mapUp = oq.j().up();
                    if (mapUp != null && mapUp.size() != 0) {
                        JSONObject jSONObject = mapUp.get(plugin.mPkgName);
                        if (jSONObject != null && jSONObject.has("hostPackageName")) {
                            String strOptString = jSONObject.optString("hostPackageName");
                            if (TextUtils.isEmpty(strOptString)) {
                                sb.append("loadDexPlugin fail, hostPackageName is empty");
                                return false;
                            }
                            Plugin plugin2 = Zeus.getPlugin(strOptString);
                            if (plugin2 != null) {
                                if (g.qv()) {
                                    sb.append("loadDexPlugin addDexPath success dexPath=".concat(String.valueOf(strXt)));
                                    return r.j(plugin2.mClassLoader, strXt);
                                }
                                if (plugin2.mClassLoader != null) {
                                    ArrayList arrayList = new ArrayList(1);
                                    arrayList.add(new PluginClassLoader(strXt, null, null, null));
                                    sb.append("loadDexPlugin setOtherPluginClassLoader success dexPath=");
                                    sb.append(strXt);
                                    plugin2.mClassLoader.setOtherPluginClassLoader(arrayList);
                                    return true;
                                }
                                sb.append("loadDexPlugin fail classLoader is null");
                                return false;
                            }
                            sb.append("loadDexPlugin fail, hostPlugin is null hostPackageName=");
                            sb.append(strOptString);
                            return false;
                        }
                        sb.append("loadDexPlugin fail, dex config can not get hostPackageName");
                        return false;
                    }
                    sb.append("loadDexPlugin fail, getPackageDexManager is empty");
                    return false;
                }
                sb.append("loadDexPlugin fail, config file is not exists or is not file");
                return false;
            }
            sb.append("loadDexPlugin fail, get dex files is null or length is 0");
            return false;
        } catch (Throwable th) {
            sb.append("loadDexPlugin fail, throw error ");
            sb.append(th);
            return false;
        }
    }
}
