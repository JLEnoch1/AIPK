package com.bytedance.sdk.openadsdk.core.s.xt;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.bun.miitmdid.core.Utils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.v;
import java.io.File;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static Map<String, Integer> cw = new HashMap();
    private static String j;
    private static String xt;

    static {
        if (cw.j()) {
            xt = Build.SUPPORTED_ABIS[0];
        } else {
            xt = Build.CPU_ABI;
        }
        cw.put("arm64-v8a", 64);
        cw.put("armeabi-v7a", 32);
        cw.put("armeabi", 32);
        cw.put("x86_64", 64);
        cw.put(Utils.CPU_ABI_X86, 32);
        cw.put("mips64", 64);
        cw.put("mips", 32);
        j = xt();
    }

    private static JSONObject cw() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("primaryCpuAbi", "0");
            jSONObject.put("processMode", "0");
            jSONObject.put("supportedABI0", "0");
            jSONObject.put("matchCpuAbi", "0");
            jSONObject.put("defaultABI0", "0");
            jSONObject.put("defaultABI", "0");
            jSONObject.put("autoError", "0");
            jSONObject.put("manualError", "0");
        } catch (JSONException e) {
            vl.j(e);
        }
        return jSONObject;
    }

    private static Map<String, List<ZipEntry>> j(ZipFile zipFile) {
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCompile = Pattern.compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory() && patternCompile.matcher(zipEntryNextElement.getName()).matches() && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                String str = strArrSplit[strArrSplit.length - 2];
                if (cw.containsKey(str)) {
                    if (map.get(str) == null) {
                        map.put(str, new LinkedList());
                    }
                    ((List) map.get(str)).add(zipEntryNextElement);
                }
            }
        }
        vl.j("NativeLibHelper", "NativeLibHelper getAllSoZipEntries, zipFile=" + zipFile.getName() + ", soEntries=" + map.toString());
        return map;
    }

    private static String xt() {
        JSONObject jSONObjectCw = cw();
        String strJ = j(jSONObjectCw);
        return strJ == null ? xt(jSONObjectCw) : strJ;
    }

    private static String xt(JSONObject jSONObject) {
        HashSet hashSet;
        String[] strArr;
        try {
            Context context = v.getContext();
            ZipFile zipFile = new ZipFile(new File(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir));
            hashSet = new HashSet(j(zipFile).keySet());
            try {
                zipFile.close();
            } catch (IOException unused) {
                vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiManual, close sourceApkZipFile error!");
            }
            strArr = cw.j() ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
        } catch (Throwable th) {
            vl.cw("NativeLibHelper", "NativeLibHelper inferHostAbiManual failed!", th);
            j(jSONObject, "manualError", "1");
        }
        if (hashSet.isEmpty()) {
            vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiManual, host source apk .so is empty, use supportedABIs[0]=" + strArr[0]);
            j(jSONObject, "supportedABI0", strArr[0]);
            return strArr[0];
        }
        for (String str : strArr) {
            if (hashSet.contains(str)) {
                vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiManual, match cpuAbi=".concat(String.valueOf(str)));
                j(jSONObject, "matchCpuAbi", str);
                return str;
            }
        }
        if (cw.j()) {
            String[] strArr2 = Build.SUPPORTED_ABIS;
            j(jSONObject, "defaultABI0", strArr2[0]);
            return strArr2[0];
        }
        String str2 = Build.CPU_ABI;
        j(jSONObject, "defaultABI", str2);
        return str2;
    }

    public static String j() {
        String str = j;
        if (str != null) {
            return str;
        }
        String strXt = xt();
        j = strXt;
        return strXt;
    }

    private static String j(JSONObject jSONObject) {
        if (!cw.j()) {
            return null;
        }
        try {
            String str = (String) j.j(v.getContext().getApplicationInfo(), "primaryCpuAbi");
            vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, primaryCpuAbi=".concat(String.valueOf(str)));
            j(jSONObject, "primaryCpuAbi", str);
            if (str == null) {
                return null;
            }
            int i = 0;
            if (cw.xt()) {
                try {
                    i = Process.is64Bit() ? 64 : 32;
                    vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode=".concat(String.valueOf(i)));
                } catch (Exception unused) {
                    vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode exception default=".concat(String.valueOf(i)));
                }
            } else {
                vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto, processMode default=0");
            }
            j(jSONObject, "processMode", String.valueOf(i));
            if (i != 0) {
                if (cw.get(str).intValue() != i) {
                    return null;
                }
                vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto2, sHostAbi=".concat(str));
                return str;
            }
            vl.xt("NativeLibHelper", "NativeLibHelper inferHostAbiAuto1, sHostAbi=".concat(str));
            return str;
        } catch (Exception e) {
            vl.cw("NativeLibHelper", "NativeLibHelper inferHostAbiAuto failed!", e);
            j(jSONObject, "autoError", "1");
            return null;
        }
    }

    private static void j(JSONObject jSONObject, String str, String str2) {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            vl.j(e);
        }
    }
}
