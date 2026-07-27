package com.bytedance.pangle.plugin;

import android.content.pm.PackageInfo;
import androidx.annotation.NonNull;
import com.bytedance.pangle.GlobalParam;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.j.j;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.m.ae;
import com.bytedance.pangle.m.m;
import com.bytedance.pangle.oq;
import com.bytedance.pangle.r.xt;
import com.bytedance.pangle.util.g;
import com.bytedance.pangle.util.jy;
import com.bytedance.pangle.util.tl;
import com.taobao.agoo.a.a.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static final oq j = oq.j();

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, List<ZipEntry>> ae(File file, String str, int i, StringBuffer stringBuffer) throws j {
        String str2 = "插件包包含so不符合宿主ABI类型";
        if (!GlobalParam.getInstance().checkMatchHostAbi()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                com.bytedance.pangle.util.up<Boolean, Map<String, List<ZipEntry>>> upVarJ = com.bytedance.pangle.up.xt.j(file);
                boolean zBooleanValue = upVarJ.j.booleanValue();
                Map<String, List<ZipEntry>> map = upVarJ.xt;
                if (zBooleanValue) {
                    return map;
                }
                throw new j(str2);
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.f8086a, str, i, -1L, null);
                j.j(1100, -5, str, i, e);
                throw new j(str2, e);
            }
        } finally {
            stringBuffer.append("checkMatchHostAbi cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
        stringBuffer.append("checkMatchHostAbi cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String g(File file, String str, int i, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strXt = com.bytedance.pangle.up.cw.xt(str, i);
        try {
            try {
                tl.j(file.getAbsolutePath(), strXt);
                return strXt;
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.v, str, i, -1L, null);
                j.j(1100, -6, str, i, e);
                throw new j("安装包拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copyApk cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(File file, String str, int i, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (com.bytedance.pangle.tl.up.j(file.getAbsolutePath(), str)) {
                    return;
                } else {
                    throw new RuntimeException("安装包签名校验失败[1]");
                }
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.tj, str, i, -1L, null);
                j.j(1100, -3, str, i, e);
                throw new j(e.getMessage(), e);
            }
        } finally {
            stringBuffer.append("checkSignature cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
        stringBuffer.append("checkSignature cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(File file, String str, int i, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (g.cw()) {
                    ae.j(file, str, i);
                    com.bytedance.pangle.m.xt.j(Zeus.getAppApplication()).edit().putInt(str, i).apply();
                    m.j();
                } else if (g.tl()) {
                    String strCw = com.bytedance.pangle.up.cw.cw(str, i);
                    String strXt = com.bytedance.pangle.up.cw.xt(str, i);
                    StringBuilder sb = new StringBuilder();
                    sb.append(strCw);
                    String str2 = File.separator;
                    sb.append(str2);
                    sb.append(com.bytedance.pangle.m.xt.j(strXt));
                    String string = sb.toString();
                    if (com.bytedance.pangle.m.xt.j(strXt, strCw + str2 + com.bytedance.pangle.m.xt.j(strXt)) && com.bytedance.pangle.m.xt.j(string)) {
                        return true;
                    }
                }
                return false;
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.s, str, i, -1L, null);
                throw new j("dexOpt1失败", e);
            }
        } finally {
            stringBuffer.append("dexOpt1 cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tl(File file, String str, int i, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                PackageInfo packageInfo = Zeus.getAppApplication().getPackageManager().getPackageInfo(Zeus.getAppApplication().getPackageName(), 4096);
                PackageInfo packageArchiveInfo = Zeus.getAppApplication().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 4096);
                List listAsList = Arrays.asList(packageInfo.requestedPermissions);
                String[] strArr = packageArchiveInfo.requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : packageArchiveInfo.requestedPermissions) {
                        if (!listAsList.contains(str2)) {
                            arrayList.add(str2);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ZeusLogger.w("PluginInstaller", "The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        if (GlobalParam.getInstance().checkPermission()) {
                            throw new j("The following permissions are declared in the plugin but not in the host: ".concat(String.valueOf(arrayList)));
                        }
                    }
                }
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.f, str, i, -1L, null);
                j.j(1100, -4, str, i, e);
                throw new j("安装包权限校验失败", e);
            }
        } finally {
            stringBuffer.append("checkPermissions cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static class j extends IOException {
        private j(String str) {
            super(str);
        }

        private j(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void cw(String str, int i) throws j {
        try {
            if (g.ae() || g.g()) {
                jy.j().cw(str, i, false);
                com.bytedance.pangle.m.xt.j(Zeus.getAppApplication()).edit().putInt(str, i).apply();
                m.j();
            }
        } catch (Exception e) {
            j(com.bytedance.pangle.r.xt.up, xt.j.s, str, i, -1L, null);
            throw new j("dexOpt2失败", e);
        }
    }

    private static void xt(String str, int i) {
        int iXt = jy.j().xt(str, i, "install");
        int iXt2 = jy.j().xt(str, i, "load");
        int removeApkEntryFlag = GlobalParam.getInstance().getRemoveApkEntryFlag(str);
        if (iXt > 3 || iXt2 > 3) {
            removeApkEntryFlag = 0;
        }
        jy.j().j(str, i, removeApkEntryFlag);
        jy.j().r(str, i, false);
    }

    static boolean j(final File file, final String str, final int i) {
        final StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("useOpt;");
        final boolean[] zArr = {false};
        try {
            oq oqVar = j;
            oqVar.j(1000, 0, str, i, null);
            com.bytedance.pangle.log.j jVarJ = com.bytedance.pangle.log.j.j(ZeusLogger.TAG_INSTALL, "PluginInstaller", "install:".concat(String.valueOf(str)));
            j(com.bytedance.pangle.r.xt.r, xt.j.w, str, i, -1L, null);
            xt(str, i);
            com.bytedance.pangle.util.ae.j(com.bytedance.pangle.up.cw.j(str, i));
            com.bytedance.pangle.j.j.j(false, new j.InterfaceC0263j() { // from class: com.bytedance.pangle.plugin.cw.1
                @Override // com.bytedance.pangle.j.j.InterfaceC0263j
                public void j() throws Throwable {
                    cw.m(file, str, i, stringBuffer);
                }
            }, new j.InterfaceC0263j() { // from class: com.bytedance.pangle.plugin.cw.2
                @Override // com.bytedance.pangle.j.j.InterfaceC0263j
                public void j() throws Throwable {
                    final Map mapAe = cw.ae(file, str, i, stringBuffer);
                    cw.tl(file, str, i, stringBuffer);
                    cw.xt(cw.g(file, str, i, stringBuffer), str, i, stringBuffer);
                    if (g.tl() || g.cw()) {
                        final boolean[] zArr2 = {false};
                        com.bytedance.pangle.j.j.j(false, new j.InterfaceC0263j() { // from class: com.bytedance.pangle.plugin.cw.2.1
                            @Override // com.bytedance.pangle.j.j.InterfaceC0263j
                            public void j() throws Throwable {
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                cw.xt(str, i, (Map<String, List<ZipEntry>>) mapAe, stringBuffer);
                            }
                        }, new j.InterfaceC0263j() { // from class: com.bytedance.pangle.plugin.cw.2.2
                            @Override // com.bytedance.pangle.j.j.InterfaceC0263j
                            public void j() throws Throwable {
                                boolean[] zArr3 = zArr2;
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                zArr3[0] = cw.oq(file, str, i, stringBuffer);
                            }
                        });
                        zArr[0] = cw.xt(str, i, zArr2[0], stringBuffer);
                    } else {
                        cw.xt(str, i, (Map<String, List<ZipEntry>>) mapAe, stringBuffer);
                        zArr[0] = cw.xt(str, i, false, stringBuffer);
                        cw.cw(str, i);
                    }
                }
            });
            com.bytedance.pangle.util.ae.j(file);
            j(com.bytedance.pangle.r.xt.up, xt.j.mi, str, i, jVarJ.j(), stringBuffer.toString());
            jVarJ.j(b.JSON_SUCCESS);
            oqVar.j(1100, 0, str, i, null);
            return true;
        } catch (Throwable th) {
            if (th instanceof j) {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed.", th);
            } else {
                ZeusLogger.w(ZeusLogger.TAG_INSTALL, "PluginInstaller " + str + " install failed unknown error.", th);
                j(com.bytedance.pangle.r.xt.up, xt.j.kt, str, i, -1L, stringBuffer.toString());
                j.j(1100, -1, str, i, th);
            }
            if (zArr[0]) {
                jy.j().j(str, i, "install");
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean xt(String str, int i, boolean z, StringBuffer stringBuffer) {
        int iG = jy.j().g(str, i);
        boolean z2 = (iG & 1) != 0;
        boolean z3 = (iG & 2) != 0;
        if (!z2 && !z3) {
            stringBuffer.append("removeEntry skip;");
            return false;
        }
        boolean z4 = z && z2;
        String strXt = com.bytedance.pangle.up.cw.xt(str, i);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zJ = com.bytedance.pangle.util.xt.xt.j(strXt, z4, z3, str, i, 1);
        stringBuffer.append("removeEntry cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        return zJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(String str, String str2, int i, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        int iJ = new com.bytedance.pangle.res.j.cw().j(new File(str), false, sb);
        stringBuffer.append(iJ == 100 ? "modifyRes" : "noModifyRes");
        stringBuffer.append(" cost:");
        stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
        stringBuffer.append(";");
        if (iJ == 100 || iJ == 200) {
            return;
        }
        String string = sb.toString();
        j(com.bytedance.pangle.r.xt.up, xt.j.l, str2, i, -1L, string);
        j.j(1100, -2, str2, i, null);
        throw new j("modifyRes failed. result = " + iJ + ", errorLog = " + string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(String str, int i, Map<String, List<ZipEntry>> map, StringBuffer stringBuffer) throws j {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                com.bytedance.pangle.up.xt.j(new File(com.bytedance.pangle.up.cw.xt(str, i)), new File(com.bytedance.pangle.up.cw.r(str, i)), str, map);
            } catch (Exception e) {
                j(com.bytedance.pangle.r.xt.up, xt.j.x, str, i, -1L, com.bytedance.pangle.log.xt.j((Object) e));
                j.j(1100, -7, str, i, e);
                throw new j("安装包动态库拷贝失败", e);
            }
        } finally {
            stringBuffer.append("copySo cost:");
            stringBuffer.append(System.currentTimeMillis() - jCurrentTimeMillis);
            stringBuffer.append(";");
        }
    }

    public static void j(String str, int i, @NonNull String str2, int i2, long j2, String str3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject.putOpt("status_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i)));
            jSONObject.putOpt("plugin_package_name", com.bytedance.pangle.log.xt.j(str2));
            jSONObject.putOpt("version_code", com.bytedance.pangle.log.xt.j(Integer.valueOf(i2)));
            jSONObject3.putOpt("duration", Integer.valueOf(com.bytedance.pangle.log.xt.xt(Long.valueOf(j2))));
            jSONObject2.putOpt("message", com.bytedance.pangle.log.xt.j(str3));
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.api.m.j(e);
        }
        com.bytedance.pangle.r.xt.j().j(str, jSONObject, jSONObject3, jSONObject2);
    }
}
