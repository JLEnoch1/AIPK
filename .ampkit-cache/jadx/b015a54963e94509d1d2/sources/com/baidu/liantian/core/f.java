package com.baidu.liantian.core;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.liantian.LiantianReceiver;
import com.baidu.liantian.ac.U;
import com.baidu.liantian.g.j;
import com.baidu.liantian.g.q;
import com.baidu.mapapi.http.HttpClient;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static f e;
    private static Application f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f3919c;
    private boolean d;
    private static Random g = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<Integer> f3917b = new ArrayList();
    private Map<String, ApkInfo> h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<String, ApkInfo> f3918a = new ConcurrentHashMap();
    private Map<String, LiantianReceiver> i = new HashMap();

    public static f a(Context context) {
        if (e == null) {
            f = (Application) context.getApplicationContext();
            e = new f();
        }
        return e;
    }

    private static boolean e(String str) {
        try {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            }
            if (file.exists()) {
                return true;
            }
            file.mkdirs();
            return true;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return false;
        }
    }

    public final synchronized void b(g gVar) {
        try {
            if (gVar.d == null) {
                return;
            }
            ApkInfo apkInfo = this.f3918a.get(gVar.f3920a);
            if (apkInfo != null && apkInfo.intentFilters != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < apkInfo.intentFilters.size(); i++) {
                    if (gVar.a(apkInfo.intentFilters.get(i))) {
                        arrayList.add(Integer.valueOf(i));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    List<g> list = apkInfo.intentFilters;
                    if (list != null) {
                        try {
                            list.remove(iIntValue);
                        } catch (Throwable unused) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                }
                List<g> list2 = apkInfo.intentFilters;
                if (list2 != null && list2.size() == 0) {
                    apkInfo.intentFilters = null;
                }
            }
            String strA = a(gVar.d);
            com.baidu.liantian.b.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            for (ApkInfo apkInfo2 : b()) {
                List<g> list3 = apkInfo2.intentFilters;
                if (list3 != null && list3.size() > 0) {
                    Iterator<g> it2 = apkInfo2.intentFilters.iterator();
                    while (it2.hasNext()) {
                        String strA2 = a(it2.next().d);
                        if (!TextUtils.isEmpty(strA2) && strA2.equals(strA)) {
                            com.baidu.liantian.b.a();
                            return;
                        }
                    }
                }
            }
            com.baidu.liantian.b.a();
            f.unregisterReceiver(this.i.get(strA));
            this.i.remove(strA);
            return;
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
        }
    }

    public final ApkInfo c(String str) {
        try {
            return this.h.get(str);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return null;
        }
    }

    public final ApkInfo d(String str) {
        try {
            return this.f3918a.get(str);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return null;
        }
    }

    public static f a() {
        return e;
    }

    public final synchronized void a(g gVar) {
        try {
            if (gVar.d == null) {
                return;
            }
            ApkInfo apkInfo = this.f3918a.get(gVar.f3920a);
            if (apkInfo != null) {
                if (apkInfo.intentFilters == null) {
                    apkInfo.intentFilters = new ArrayList();
                }
                for (int i = 0; i < apkInfo.intentFilters.size(); i++) {
                    if (gVar.a(apkInfo.intentFilters.get(i))) {
                        return;
                    }
                }
                apkInfo.intentFilters.add(gVar);
                String strA = a(gVar.d);
                com.baidu.liantian.b.a();
                if (!TextUtils.isEmpty(strA) && !strA.equals("____")) {
                    if (!this.i.keySet().contains(strA)) {
                        LiantianReceiver liantianReceiver = new LiantianReceiver();
                        if (!com.baidu.liantian.g.e.a(f, liantianReceiver, gVar.d)) {
                            try {
                                Thread.sleep(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                            } catch (InterruptedException unused) {
                                com.baidu.liantian.g.e.a();
                            }
                            com.baidu.liantian.g.e.a(f, liantianReceiver, gVar.d);
                        }
                        this.i.put(strA, liantianReceiver);
                    }
                }
                return;
            }
            return;
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
        }
    }

    private static String a(IntentFilter intentFilter) {
        if (intentFilter == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            int iCountActions = intentFilter.countActions();
            if (iCountActions > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < iCountActions; i++) {
                    try {
                        String action = intentFilter.getAction(i);
                        if (!TextUtils.isEmpty(action)) {
                            arrayList.add(action);
                        }
                    } catch (Throwable unused) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                if (arrayList.size() > 0) {
                    Collections.sort(arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                    }
                } else {
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                }
            } else {
                sb.append(HXBridgeUtil.UNDERLINE_STR);
            }
            int iCountCategories = intentFilter.countCategories();
            if (iCountCategories > 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < iCountCategories; i2++) {
                    try {
                        String category = intentFilter.getCategory(i2);
                        if (!TextUtils.isEmpty(category)) {
                            arrayList2.add(category);
                        }
                    } catch (Throwable unused2) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                if (arrayList2.size() > 0) {
                    Collections.sort(arrayList2);
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                    }
                } else {
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                }
            } else {
                sb.append(HXBridgeUtil.UNDERLINE_STR);
            }
            if (intentFilter.countDataTypes() > 0) {
                ArrayList arrayList3 = new ArrayList();
                for (int i3 = 0; i3 < iCountCategories; i3++) {
                    try {
                        String dataType = intentFilter.getDataType(i3);
                        if (!TextUtils.isEmpty(dataType)) {
                            arrayList3.add(dataType);
                        }
                    } catch (Throwable unused3) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                if (arrayList3.size() > 0) {
                    Collections.sort(arrayList3);
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        sb.append((String) it3.next());
                    }
                } else {
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                }
            } else {
                sb.append(HXBridgeUtil.UNDERLINE_STR);
            }
            int iCountDataSchemes = intentFilter.countDataSchemes();
            if (iCountDataSchemes > 0) {
                ArrayList arrayList4 = new ArrayList();
                for (int i4 = 0; i4 < iCountDataSchemes; i4++) {
                    try {
                        String dataScheme = intentFilter.getDataScheme(i4);
                        if (!TextUtils.isEmpty(dataScheme)) {
                            arrayList4.add(dataScheme);
                        }
                    } catch (Throwable unused4) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                if (arrayList4.size() > 0) {
                    Collections.sort(arrayList4);
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        sb.append((String) it4.next());
                    }
                } else {
                    sb.append(HXBridgeUtil.UNDERLINE_STR);
                }
            } else {
                sb.append(HXBridgeUtil.UNDERLINE_STR);
            }
            return sb.toString();
        } catch (Throwable unused5) {
            return "";
        }
    }

    public final List<ApkInfo> b() {
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = this.f3918a.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(this.f3918a.get(it.next()));
            }
            return arrayList;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            try {
                return new ArrayList();
            } catch (Throwable unused2) {
                com.baidu.liantian.g.e.a();
                return null;
            }
        }
    }

    public final boolean b(String str) {
        ApkInfo apkInfo = this.f3918a.get(str);
        if (apkInfo == null) {
            return false;
        }
        this.h.remove(apkInfo.pkgPath);
        this.f3918a.remove(str);
        com.baidu.liantian.g.e.d(apkInfo.dataDir);
        Application application = f;
        if (application != null) {
            com.baidu.liantian.g.e.d(application.getFileStreamPath(apkInfo.packageName).getAbsolutePath());
        }
        this.h.size();
        com.baidu.liantian.b.a();
        this.f3918a.size();
        com.baidu.liantian.b.a();
        return true;
    }

    public final boolean a(ApkInfo apkInfo, boolean z) {
        System.currentTimeMillis();
        this.d = z;
        this.f3919c = apkInfo.versionName;
        boolean zA = a(apkInfo);
        System.currentTimeMillis();
        com.baidu.liantian.b.a();
        return zA;
    }

    private synchronized boolean a(ApkInfo apkInfo) {
        boolean z;
        if (apkInfo != null) {
            if (!TextUtils.isEmpty(apkInfo.pkgPath)) {
                ApkInfo apkInfo2 = this.h.get(apkInfo.pkgPath);
                if (apkInfo2 != null) {
                    if (apkInfo2.versionName.equals(apkInfo.versionName)) {
                        com.baidu.liantian.b.a();
                        return true;
                    }
                    a(apkInfo.pkgPath);
                }
                if (!com.baidu.liantian.g.e.a(new File(apkInfo.pkgPath))) {
                    com.baidu.liantian.b.a();
                    HashMap map = new HashMap();
                    map.put("0", 1);
                    map.put("1", Integer.valueOf(apkInfo.key));
                    map.put("2", apkInfo.versionName);
                    com.baidu.liantian.g.e.a(f.getApplicationContext(), "1003117", map);
                    return false;
                }
                try {
                    apkInfo.hostContext = f;
                    if (apkInfo.apkParseSuc == 1) {
                        com.baidu.liantian.b.a();
                        try {
                            if (!TextUtils.isEmpty(apkInfo.packageName) && !TextUtils.isEmpty(apkInfo.pkgPath)) {
                                if (!a(apkInfo.key, apkInfo.versionName, apkInfo.apkMD5, apkInfo.pkgPath)) {
                                    return false;
                                }
                                apkInfo.dataDir = f.getFilesDir().getCanonicalPath() + "/.liantian_" + apkInfo.key;
                                String str = apkInfo.dataDir + "/dex";
                                String str2 = (apkInfo.dataDir + "/lib/" + this.f3919c) + HXBridgeUtil.SPLIT_MARK + g.nextInt();
                                e(str);
                                com.baidu.liantian.g.e.a(str, false);
                                e(str2);
                                a(apkInfo, str2, str);
                                this.h.put(apkInfo.pkgPath, apkInfo);
                                this.f3918a.put(apkInfo.packageName, apkInfo);
                                a(apkInfo, apkInfo.className);
                                z = false;
                            } else {
                                throw new RuntimeException("packageName or pkgPath miss");
                            }
                        } catch (Throwable unused) {
                            a(apkInfo.pkgPath);
                            com.baidu.liantian.g.e.a();
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    if (apkInfo.apkParseSuc != 1 || z) {
                        com.baidu.liantian.b.a();
                        PackageInfo packageArchiveInfo = apkInfo.cloudPkgInfo;
                        if (packageArchiveInfo != null && !TextUtils.isEmpty(packageArchiveInfo.packageName) && !TextUtils.isEmpty(packageArchiveInfo.versionName)) {
                            com.baidu.liantian.b.a();
                        } else {
                            packageArchiveInfo = f.getPackageManager().getPackageArchiveInfo(apkInfo.pkgPath, 1);
                            if (packageArchiveInfo == null || TextUtils.isEmpty(packageArchiveInfo.packageName) || TextUtils.isEmpty(packageArchiveInfo.versionName)) {
                                com.baidu.liantian.b.a();
                                packageArchiveInfo = a(apkInfo.packageName, apkInfo.apkMD5);
                                if (packageArchiveInfo == null || TextUtils.isEmpty(packageArchiveInfo.packageName) || TextUtils.isEmpty(packageArchiveInfo.versionName)) {
                                    throw new Exception("requestCloudPackageInfo failed");
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(packageArchiveInfo.packageName) && packageArchiveInfo.packageName.startsWith("com.baidu.liantian")) {
                            if (!a(apkInfo.key, packageArchiveInfo.versionName, apkInfo.apkMD5, apkInfo.pkgPath)) {
                                return false;
                            }
                            apkInfo.packageName = packageArchiveInfo.packageName;
                            com.baidu.liantian.b.a();
                            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
                            apkInfo.className = applicationInfo.className;
                            apkInfo.versionName = packageArchiveInfo.versionName;
                            apkInfo.activities = packageArchiveInfo.activities;
                            apkInfo.applicationTheme = applicationInfo.theme;
                            apkInfo.dataDir = f.getFilesDir().getCanonicalPath() + "/.liantian_" + apkInfo.key;
                            String str3 = apkInfo.dataDir + "/dex";
                            String str4 = (apkInfo.dataDir + "/lib/" + this.f3919c) + HXBridgeUtil.SPLIT_MARK + g.nextInt();
                            e(str3);
                            com.baidu.liantian.g.e.a(str3, false);
                            e(str4);
                            a(apkInfo, str4, str3);
                            this.h.put(apkInfo.pkgPath, apkInfo);
                            this.f3918a.put(apkInfo.packageName, apkInfo);
                            a(apkInfo, packageArchiveInfo.applicationInfo.className);
                        } else {
                            throw new Exception("package name check failed");
                        }
                    }
                    return true;
                } catch (Throwable th) {
                    try {
                        th.getMessage();
                        com.baidu.liantian.b.c();
                        a(apkInfo.pkgPath);
                        HashMap map2 = new HashMap();
                        String strA = com.baidu.liantian.b.a(th) + "\r\n isUpgrade=" + this.d;
                        if (strA.contains("space left")) {
                            strA = j.a(f, strA, apkInfo.packageName);
                        }
                        map2.put("0", 2);
                        map2.put("1", Integer.valueOf(apkInfo.key));
                        map2.put("2", apkInfo.versionName);
                        map2.put("3", Base64.encodeToString(strA.getBytes(), 0).replace("\n", "").replace("\t", "").replace("\r", ""));
                        com.baidu.liantian.g.e.a(f.getApplicationContext(), "1003117", map2);
                    } catch (Throwable unused2) {
                        com.baidu.liantian.g.e.a();
                    }
                    return false;
                }
            }
        }
        return false;
    }

    private static PackageInfo a(String str, String str2) {
        try {
            String str3 = com.baidu.liantian.g.e.b() + "p/1/pdl";
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.umeng.analytics.pro.f.S, str);
            jSONObject.put("m", str2);
            jSONArray.put(jSONObject);
            String string = jSONArray.toString();
            com.baidu.liantian.b.a();
            String strA = com.baidu.liantian.g.i.a(f, str3, string, false, true);
            com.baidu.liantian.b.a();
            JSONArray jSONArray2 = new JSONArray(strA);
            if (jSONArray2.length() <= 0) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(0);
            PackageInfo packageInfo = new PackageInfo();
            packageInfo.packageName = jSONObjectOptJSONObject.optString("p");
            packageInfo.versionName = jSONObjectOptJSONObject.optString("v");
            ApplicationInfo applicationInfo = new ApplicationInfo();
            String strOptString = jSONObjectOptJSONObject.optString("n");
            applicationInfo.className = strOptString;
            if (!TextUtils.isEmpty(strOptString) && applicationInfo.className.startsWith(".")) {
                applicationInfo.className = packageInfo.packageName + applicationInfo.className;
            }
            applicationInfo.theme = jSONObjectOptJSONObject.optInt("t");
            packageInfo.applicationInfo = applicationInfo;
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(bt.at);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        if (jSONObject2 != null) {
                            ActivityInfo activityInfo = new ActivityInfo();
                            String strOptString2 = jSONObject2.optString("n");
                            activityInfo.name = strOptString2;
                            if (!TextUtils.isEmpty(strOptString2) && activityInfo.name.startsWith(".")) {
                                activityInfo.name = packageInfo.packageName + activityInfo.name;
                            }
                            activityInfo.packageName = packageInfo.packageName;
                            activityInfo.theme = jSONObject2.optInt("t");
                            activityInfo.labelRes = jSONObject2.optInt("l");
                            if (!TextUtils.isEmpty(activityInfo.name)) {
                                arrayList.add(activityInfo);
                            }
                        }
                    } catch (Throwable unused) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                if (arrayList.size() > 0) {
                    packageInfo.activities = (ActivityInfo[]) arrayList.toArray(new ActivityInfo[arrayList.size()]);
                }
            }
            return packageInfo;
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
            return null;
        }
    }

    private static boolean a(int i, String str, String str2, String str3) {
        Pair pair;
        String str4 = i + str;
        Map<String, String> map = U.sRealtimeMd5Map;
        if (map != null) {
            String str5 = map.get(str4);
            if (!TextUtils.isEmpty(str5)) {
                com.baidu.liantian.b.a();
                str2 = str5;
            }
        }
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            File file = new File(str3);
            if (!com.baidu.liantian.g.e.a(file)) {
                pair = new Pair(Boolean.FALSE, "");
            } else {
                String strA = q.a(file);
                if (TextUtils.isEmpty(strA)) {
                    pair = new Pair(Boolean.FALSE, "");
                } else if (!strA.equalsIgnoreCase(str2)) {
                    pair = new Pair(Boolean.FALSE, strA);
                } else {
                    pair = new Pair(Boolean.TRUE, "");
                }
            }
        } else {
            pair = new Pair(Boolean.FALSE, "");
        }
        Objects.toString(pair.first);
        com.baidu.liantian.b.a();
        if (((Boolean) pair.first).booleanValue()) {
            return true;
        }
        HashMap map2 = new HashMap();
        map2.put("0", 3);
        map2.put("1", Integer.valueOf(i));
        map2.put("2", str);
        map2.put("3", Base64.encodeToString(((String) pair.second).getBytes(), 0).replace("\n", "").replace("\t", "").replace("\r", ""));
        com.baidu.liantian.g.e.a(f.getApplicationContext(), "1003117", map2);
        return false;
    }

    private static boolean a(ApkInfo apkInfo, String str) {
        try {
            com.baidu.liantian.b.a();
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            Application application = (Application) apkInfo.classLoader.loadClass(str).newInstance();
            com.baidu.liantian.f.a(Application.class, f, application);
            a(application, f);
            application.onCreate();
            return true;
        } catch (Throwable th) {
            th.getMessage();
            com.baidu.liantian.b.c();
            return false;
        }
    }

    private void a(ApkInfo apkInfo, String str, String str2) throws Throwable {
        String strA = a(apkInfo, str, true);
        String property = System.getProperty("java.library.path");
        String strA2 = "";
        if (Build.VERSION.SDK_INT >= 25 || TextUtils.isEmpty(property)) {
            property = "";
        }
        if (TextUtils.isEmpty(strA)) {
            strA = property;
        } else if (!TextUtils.isEmpty(property)) {
            strA = strA + Constants.COLON_SEPARATOR + property;
        }
        apkInfo.libPath = strA;
        ClassLoader classLoader = f.class.getClassLoader();
        com.baidu.liantian.b.a();
        try {
            String absolutePath = new File(str2, "apkDex").getAbsolutePath();
            com.baidu.liantian.g.e.d(absolutePath);
            e(absolutePath);
            e eVar = new e(apkInfo.pkgPath, absolutePath, strA, classLoader);
            apkInfo.classLoader = eVar;
            Class<?> clsLoadClass = eVar.loadClass("com.baidu.liantian.engine.EngineImpl");
            Objects.toString(clsLoadClass);
            com.baidu.liantian.b.a();
            if (clsLoadClass == null || TextUtils.isEmpty(clsLoadClass.getName())) {
                throw new Exception("class ForHostApp.ENGINE_IMPL_CLASS_FULL_PATH loaded is null");
            }
        } catch (Throwable unused) {
            com.baidu.liantian.b.a();
            try {
                com.baidu.liantian.g.e.d(new File(str2, "apkDex").getAbsolutePath());
                String absolutePath2 = new File(str2, "dexDex").getAbsolutePath();
                com.baidu.liantian.g.e.d(absolutePath2);
                e(absolutePath2);
                strA2 = a(apkInfo, str, false);
                com.baidu.liantian.b.a();
                e eVar2 = new e(strA2, absolutePath2, strA, classLoader);
                apkInfo.classLoader = eVar2;
                Class<?> clsLoadClass2 = eVar2.loadClass("com.baidu.liantian.engine.EngineImpl");
                Objects.toString(clsLoadClass2);
                com.baidu.liantian.b.a();
                com.baidu.liantian.b.a();
                File file = new File(strA2);
                if (file.exists()) {
                    file.delete();
                }
                if (clsLoadClass2 == null || TextUtils.isEmpty(clsLoadClass2.getName())) {
                    throw new Exception("class ForHostApp.ENGINE_IMPL_CLASS_FULL_PATH loaded is null");
                }
            } catch (Throwable unused2) {
                com.baidu.liantian.b.a();
                try {
                    com.baidu.liantian.g.e.d(apkInfo.dataDir);
                    Application application = f;
                    if (application != null) {
                        com.baidu.liantian.g.e.d(application.getFileStreamPath(apkInfo.packageName).getAbsolutePath());
                    }
                } catch (Throwable unused3) {
                    com.baidu.liantian.g.e.a();
                }
                throw new RuntimeException("can't load EngineImpl by both dexFile:" + strA2 + " and ZipFile:" + apkInfo.pkgPath);
            }
        }
    }

    public final boolean a(String str) {
        ApkInfo apkInfo = this.h.get(str);
        if (apkInfo == null) {
            return false;
        }
        this.h.remove(str);
        this.f3918a.remove(apkInfo.packageName);
        com.baidu.liantian.g.e.d(apkInfo.dataDir);
        Application application = f;
        if (application == null) {
            return true;
        }
        com.baidu.liantian.g.e.d(application.getFileStreamPath(apkInfo.packageName).getAbsolutePath());
        return true;
    }

    private static void a(Application application, Context context) {
        Class<?> cls = context.getClass();
        for (Class<Application> superclass = Application.class; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField("mBase");
                declaredField.setAccessible(true);
                if (declaredField.getType().isAssignableFrom(cls)) {
                    declaredField.set(application, context);
                }
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:9)(1:8)|10|155|(2:149|11)|12|146|26|27|(6:171|31|(3:151|33|36)(6:37|(1:53)(3:44|(2:46|(1:177)(3:48|(1:50)|51))(1:176)|76)|162|54|(1:180)(4:59|160|60|(2:62|181)(2:63|(2:65|185)(1:182)))|76)|166|28|29)|174|(3:167|80|(2:82|(3:84|(3:88|(4:91|92|93|89)|186)|94)))|156|98|101|(2:139|140)(1:141)) */
    /* JADX WARN: Can't wrap try/catch for region: R(4:(3:171|31|(3:151|33|36)(6:37|(1:53)(3:44|(2:46|(1:177)(3:48|(1:50)|51))(1:176)|76)|162|54|(1:180)(4:59|160|60|(2:62|181)(2:63|(2:65|185)(1:182)))|76))|166|28|29) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:37|(1:53)(3:44|(2:46|(1:177)(3:48|(1:50)|51))(1:176)|76)|162|54|(1:180)(4:59|160|60|(2:62|181)(2:63|(2:65|185)(1:182)))|76) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01f1, code lost:
    
        com.baidu.liantian.g.e.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0205, code lost:
    
        r9 = r11;
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x020d, code lost:
    
        r9 = r11;
        r7 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0157, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0158, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0293 A[Catch: all -> 0x02a3, TRY_ENTER, TryCatch #2 {all -> 0x02a3, blocks: (B:129:0x0293, B:134:0x029f), top: B:149:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029f A[Catch: all -> 0x02a3, TRY_LEAVE, TryCatch #2 {all -> 0x02a3, blocks: (B:129:0x0293, B:134:0x029f), top: B:149:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ae A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(ApkInfo apkInfo, String str, boolean z) throws Throwable {
        ZipFile zipFile;
        String str2;
        ZipFile zipFile2;
        String str3;
        String message;
        File file;
        ZipFile zipFile3;
        ZipFile zipFile4;
        String absolutePath;
        ZipFile zipFile5;
        String str4;
        String str5 = "";
        if (apkInfo == null) {
            return "";
        }
        String strReplace = (!z || TextUtils.isEmpty(apkInfo.versionName)) ? "" : apkInfo.versionName.replace(".", "");
        boolean z2 = true;
        try {
            try {
                try {
                    try {
                        zipFile3 = new ZipFile(apkInfo.pkgPath);
                    } catch (Throwable unused) {
                        com.baidu.liantian.g.e.a();
                        absolutePath = str5;
                        if (z2) {
                        }
                    }
                } catch (EOFException unused2) {
                    str3 = "";
                    str5 = str3;
                    zipFile4 = null;
                    if (zipFile4 != null) {
                    }
                    absolutePath = str5;
                    if (z2) {
                    }
                } catch (FileNotFoundException e2) {
                    try {
                        message = e2.getMessage();
                        file = new File(apkInfo.hostContext.getFilesDir(), ".b_liantian");
                    } catch (EOFException unused3) {
                        str3 = "";
                    } catch (ZipException unused4) {
                        str2 = "";
                    }
                    try {
                        if (file.exists()) {
                            File file2 = new File(file, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName);
                            if (file2.exists()) {
                                File file3 = new File(apkInfo.pkgPath);
                                com.baidu.liantian.g.e.a(file2, file3);
                                com.baidu.liantian.g.e.a(apkInfo.pkgPath, true);
                                com.baidu.liantian.c.a(file3);
                                com.baidu.liantian.c.a(apkInfo.hostContext, apkInfo.key, file3, file2);
                                if (file3.exists()) {
                                    try {
                                        zipFile3 = new ZipFile(apkInfo.pkgPath);
                                    } catch (Throwable th) {
                                        throw new FileNotFoundException(message + HttpClient.ENDFLAG + th.getMessage());
                                    }
                                } else {
                                    throw new FileNotFoundException(message + "--file not exists after copy");
                                }
                            } else {
                                throw new FileNotFoundException(message + "--backupFile not exists");
                            }
                        } else {
                            throw new FileNotFoundException(message + "--backupDir not exists");
                        }
                    } catch (EOFException unused5) {
                        str5 = str3;
                        zipFile4 = null;
                        if (zipFile4 != null) {
                        }
                        absolutePath = str5;
                        if (z2) {
                        }
                    } catch (ZipException unused6) {
                        str5 = str2;
                        zipFile2 = null;
                        if (zipFile2 != null) {
                        }
                        absolutePath = str5;
                        if (z2) {
                        }
                    }
                    str5 = str3;
                    zipFile4 = null;
                    if (zipFile4 != null) {
                    }
                    absolutePath = str5;
                    if (z2) {
                    }
                } catch (ZipException unused7) {
                    str2 = "";
                    str5 = str2;
                    zipFile2 = null;
                    if (zipFile2 != null) {
                    }
                    absolutePath = str5;
                    if (z2) {
                    }
                }
                HashMap map = new HashMap();
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile5.entries();
                absolutePath = "";
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        String name = zipEntryNextElement.getName();
                        if (name.contains("..")) {
                            try {
                                zipFile5.close();
                            } catch (Throwable unused8) {
                                com.baidu.liantian.g.e.a();
                            }
                            return str5;
                        }
                        if (TextUtils.isEmpty(name) || !name.startsWith("lib/") || zipEntryNextElement.isDirectory() || !z) {
                            str4 = str5;
                        } else {
                            String[] strArrSplit = name.split(HXBridgeUtil.SPLIT_MARK);
                            str4 = str5;
                            if (strArrSplit.length == 3) {
                                String str6 = strArrSplit[1];
                                if (!TextUtils.isEmpty(str6)) {
                                    List arrayList = (List) map.get(str6);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map.put(str6, arrayList);
                                    }
                                    arrayList.add(zipEntryNextElement);
                                }
                            }
                            str5 = str4;
                            z2 = true;
                        }
                        if (name.endsWith(".dex") && !zipEntryNextElement.isDirectory() && !z) {
                            String str7 = apkInfo.dataDir;
                            e(str7);
                            File file4 = new File(str7, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName + ".dex");
                            try {
                                file4.getAbsolutePath();
                                com.baidu.liantian.b.a();
                                if (a(zipFile5, zipEntryNextElement, file4)) {
                                    absolutePath = file4.getAbsolutePath();
                                } else if (file4.exists()) {
                                    file4.delete();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                th.getMessage();
                                com.baidu.liantian.b.a();
                                if (file4 != null && file4.exists()) {
                                    file4.delete();
                                }
                            }
                        }
                        str5 = str4;
                        z2 = true;
                    } catch (EOFException unused9) {
                        z2 = true;
                        zipFile4 = zipFile5;
                        str5 = absolutePath;
                        if (zipFile4 != null) {
                        }
                        absolutePath = str5;
                        if (z2) {
                        }
                    } catch (ZipException unused10) {
                        z2 = true;
                        zipFile2 = zipFile5;
                        str5 = absolutePath;
                        if (zipFile2 != null) {
                        }
                        absolutePath = str5;
                        if (z2) {
                        }
                    }
                }
                if (z) {
                    try {
                        if (map.size() > 0) {
                            String strA = a(apkInfo.hostContext, map.keySet());
                            if (!TextUtils.isEmpty(strA)) {
                                File file5 = new File(str, strA);
                                e(file5.getAbsolutePath());
                                List<ZipEntry> list = (List) map.get(strA);
                                if (list != null && list.size() > 0) {
                                    for (ZipEntry zipEntry : list) {
                                        String name2 = zipEntry.getName();
                                        a(zipFile5, zipEntry, new File(file5, name2.substring(name2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1).replace(".so", strReplace + ".so")));
                                    }
                                }
                                z2 = true;
                                absolutePath = file5.getAbsolutePath();
                            }
                        }
                    } catch (EOFException unused11) {
                        z2 = true;
                        zipFile4 = zipFile5;
                        str5 = absolutePath;
                        if (zipFile4 != null) {
                            zipFile4.close();
                        }
                        absolutePath = str5;
                    } catch (ZipException unused12) {
                        z2 = true;
                        zipFile2 = zipFile5;
                        str5 = absolutePath;
                        if (zipFile2 != null) {
                            zipFile2.close();
                        }
                        absolutePath = str5;
                    }
                }
                zipFile5.close();
                z2 = false;
                return z2 ? a(apkInfo, str, strReplace, z) : absolutePath;
            } catch (Throwable th3) {
                th = th3;
                zipFile = zipFile5;
                if (zipFile != null) {
                    try {
                        zipFile.close();
                    } catch (Throwable unused13) {
                        com.baidu.liantian.g.e.a();
                    }
                }
                throw th;
            }
            zipFile5 = zipFile3;
        } catch (Throwable th4) {
            th = th4;
            zipFile = null;
        }
    }

    private static String a(Context context, Collection<String> collection) {
        String[] strArr;
        String[] strArr2;
        String strP = com.baidu.liantian.g.e.p(context);
        if (!TextUtils.isEmpty(strP) && collection.contains(strP)) {
            return strP;
        }
        boolean zD = com.baidu.liantian.g.e.d();
        if (zD) {
            strArr = Build.SUPPORTED_64_BIT_ABIS;
        } else {
            strArr = Build.SUPPORTED_32_BIT_ABIS;
        }
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                if (collection.contains(str)) {
                    return str;
                }
            }
        }
        return (zD || !collection.contains("armeabi") || (strArr2 = Build.SUPPORTED_ABIS) == null || strArr2.length <= 0 || "mips".equals(strArr2[0])) ? "" : "armeabi";
    }

    private static boolean a(ZipFile zipFile, ZipEntry zipEntry, File file) {
        FileOutputStream fileOutputStream;
        if (zipEntry == null) {
            return false;
        }
        InputStream inputStream = null;
        try {
            InputStream inputStream2 = zipFile.getInputStream(zipEntry);
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable unused) {
                fileOutputStream = null;
            }
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = inputStream2.read(bArr);
                    if (i <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                fileOutputStream.flush();
                com.baidu.liantian.g.e.a(file.getAbsolutePath(), true);
                try {
                    inputStream2.close();
                } catch (Throwable unused2) {
                    com.baidu.liantian.g.e.a();
                }
                try {
                    fileOutputStream.close();
                } catch (Throwable unused3) {
                    com.baidu.liantian.g.e.a();
                }
                return true;
            } catch (Throwable unused4) {
                inputStream = inputStream2;
                try {
                    com.baidu.liantian.g.e.a();
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable unused5) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable unused6) {
                            com.baidu.liantian.g.e.a();
                        }
                    }
                    return false;
                } finally {
                }
            }
        } catch (Throwable unused7) {
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:15|(1:113)(3:20|(3:115|22|121)(3:114|23|(3:117|25|120)(3:116|26|(1:28)))|118)|29|99|30|(4:35|93|36|(1:38)(2:39|(1:41)))|51|119|118) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c3, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(ApkInfo apkInfo, String str, String str2, boolean z) throws Throwable {
        if (apkInfo == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(apkInfo.pkgPath));
        String absolutePath = "";
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    String name = nextEntry.getName();
                    if (name.contains("..")) {
                        return "";
                    }
                    if (name.startsWith("lib/") && !nextEntry.isDirectory() && z) {
                        String[] strArrSplit = name.split(HXBridgeUtil.SPLIT_MARK);
                        if (strArrSplit.length != 3) {
                            zipInputStream.closeEntry();
                        } else {
                            String str3 = strArrSplit[1];
                            if (TextUtils.isEmpty(str3)) {
                                zipInputStream.closeEntry();
                            } else if (!arrayList.contains(str3)) {
                                arrayList.add(str3);
                            }
                        }
                    }
                    File file = null;
                    if (name.endsWith(".dex") && !nextEntry.isDirectory() && !z) {
                        String str4 = apkInfo.dataDir;
                        e(str4);
                        File file2 = new File(str4, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName + ".dex");
                        try {
                            file2.getAbsolutePath();
                            com.baidu.liantian.b.a();
                            file2.delete();
                            file2.createNewFile();
                            if (a(file2, zipInputStream)) {
                                absolutePath = file2.getAbsolutePath();
                            } else if (file2.exists()) {
                                file2.delete();
                            }
                        } catch (Throwable th) {
                            th = th;
                            file = file2;
                            th.getMessage();
                            com.baidu.liantian.b.a();
                            if (file != null && file.exists()) {
                                file.delete();
                            }
                        }
                    }
                    zipInputStream.closeEntry();
                } else {
                    try {
                        zipInputStream.close();
                    } catch (Throwable unused) {
                        com.baidu.liantian.g.e.a();
                    }
                    if (z && arrayList.size() > 0) {
                        String strA = a(apkInfo.hostContext, arrayList);
                        if (!TextUtils.isEmpty(strA)) {
                            File file3 = new File(str, strA);
                            e(file3.getAbsolutePath());
                            zipInputStream = new ZipInputStream(new FileInputStream(apkInfo.pkgPath));
                            while (true) {
                                try {
                                    ZipEntry nextEntry2 = zipInputStream.getNextEntry();
                                    if (nextEntry2 == null) {
                                        break;
                                    }
                                    String name2 = nextEntry2.getName();
                                    if (name2.startsWith("lib/") && name2.endsWith(".so") && !nextEntry2.isDirectory()) {
                                        String[] strArrSplit2 = name2.split(HXBridgeUtil.SPLIT_MARK);
                                        if (strArrSplit2.length != 3) {
                                            zipInputStream.closeEntry();
                                        } else {
                                            if (strA.equals(strArrSplit2[1])) {
                                                File file4 = new File(file3, name2.substring(name2.lastIndexOf(HXBridgeUtil.SPLIT_MARK) + 1).replace(".so", str2 + ".so"));
                                                file4.toString();
                                                com.baidu.liantian.b.a();
                                                file4.delete();
                                                file4.createNewFile();
                                                a(file4, zipInputStream);
                                            }
                                            zipInputStream.closeEntry();
                                        }
                                    }
                                    zipInputStream.closeEntry();
                                } finally {
                                    try {
                                        zipInputStream.close();
                                    } catch (Throwable unused2) {
                                        com.baidu.liantian.g.e.a();
                                    }
                                }
                            }
                            absolutePath = file3.getAbsolutePath();
                            try {
                                zipInputStream.close();
                            } catch (Throwable unused3) {
                                com.baidu.liantian.g.e.a();
                            }
                        }
                    }
                    return absolutePath;
                }
            } finally {
                try {
                    zipInputStream.close();
                } catch (Throwable unused4) {
                    com.baidu.liantian.g.e.a();
                }
            }
        }
    }

    private static boolean a(File file, ZipInputStream zipInputStream) {
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable unused) {
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = zipInputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i);
            }
            fileOutputStream.flush();
            com.baidu.liantian.g.e.a(file.getAbsolutePath(), true);
            try {
                fileOutputStream.close();
            } catch (Throwable unused2) {
                com.baidu.liantian.g.e.a();
            }
            return true;
        } catch (Throwable unused3) {
            try {
                com.baidu.liantian.g.e.a();
                return false;
            } finally {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable unused4) {
                        com.baidu.liantian.g.e.a();
                    }
                }
            }
        }
    }
}
