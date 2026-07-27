package com.baidu.liantian.core;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.baidu.liantian.ac.U;
import com.baidu.liantian.g.j;
import com.baidu.liantian.g.q;
import com.baidu.liantian.rp.Report;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Context f3892b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f3893c = false;
    public static List<Integer> d = new ArrayList();
    private static c f;
    private static int h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.baidu.liantian.e f3894a;
    private volatile boolean e = false;
    private com.baidu.liantian.g g;
    private com.baidu.liantian.a.a i;

    private c(Context context) {
        com.baidu.liantian.b.a();
        Context applicationContext = context.getApplicationContext();
        f3892b = applicationContext;
        this.i = com.baidu.liantian.a.a.a(applicationContext);
        this.f3894a = new com.baidu.liantian.e(f3892b);
        com.baidu.liantian.g gVar = new com.baidu.liantian.g(f3892b);
        this.g = gVar;
        SharedPreferences sharedPreferences = gVar.f3942a;
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
    }

    public final synchronized void b() {
        try {
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return;
        }
        if (this.e) {
            return;
        }
        this.e = true;
        com.baidu.liantian.g.e.n(f3892b);
        com.baidu.liantian.e eVar = this.f3894a;
        eVar.f3936c.putBoolean("s_c_c", true);
        eVar.f3936c.commit();
        JSONObject jSONObjectO = com.baidu.liantian.g.e.o(f3892b);
        com.baidu.liantian.g.e.d(f3892b);
        com.baidu.liantian.b.a();
        com.baidu.liantian.e eVar2 = this.f3894a;
        eVar2.f3936c.putString("ssv", "3.4.0.0");
        eVar2.f3936c.commit();
        Report.getInstance(f3892b).n();
        Iterator<ApkInfo> it = this.i.a().iterator();
        while (true) {
            String canonicalPath = null;
            if (!it.hasNext()) {
                break;
            }
            ApkInfo next = it.next();
            try {
                canonicalPath = f3892b.getFilesDir().getCanonicalPath();
            } catch (IOException unused2) {
                com.baidu.liantian.g.e.a();
            }
            if (canonicalPath != null) {
                next.dataDir = canonicalPath + "/.liantian_" + next.key;
                StringBuilder sb = new StringBuilder();
                sb.append(next.dataDir);
                sb.append("/lib");
                com.baidu.liantian.g.e.d(sb.toString());
            }
            com.baidu.liantian.g.e.a();
            return;
        }
        this.i.d();
        com.baidu.liantian.b.a();
        this.f3894a.a();
        com.baidu.liantian.b.a();
        if (this.f3894a.a()) {
            com.baidu.liantian.a.a aVar = this.i;
            ContentValues contentValues = new ContentValues();
            contentValues.put("n", (Integer) 0);
            try {
                aVar.f3872c.update("tbchliantian", contentValues, "n=-1", null);
            } catch (Throwable unused3) {
                com.baidu.liantian.g.e.a();
            }
        } else {
            com.baidu.liantian.e eVar3 = this.f3894a;
            eVar3.f3936c.putBoolean("iio", true);
            eVar3.f3936c.commit();
        }
        new U(f3892b, 1, false, jSONObjectO).start();
        return;
    }

    public final void c() {
        boolean z;
        try {
            List<ApkInfo> listA = this.i.a();
            Objects.toString(listA);
            com.baidu.liantian.b.a();
            final List<Integer> listR = this.f3894a.r();
            List<Integer> listQ = this.f3894a.q();
            for (int i = 0; i < listQ.size(); i++) {
                if (!listR.contains(listQ.get(i))) {
                    listR.add(listQ.get(i));
                }
            }
            Collections.sort(listA, new Comparator<ApkInfo>() { // from class: com.baidu.liantian.core.c.1
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(ApkInfo apkInfo, ApkInfo apkInfo2) {
                    int i2;
                    ApkInfo apkInfo3 = apkInfo;
                    ApkInfo apkInfo4 = apkInfo2;
                    int i3 = apkInfo3.priority;
                    if (i3 == -1 && apkInfo4.priority != -1) {
                        return 1;
                    }
                    if ((i3 != -1 && apkInfo4.priority == -1) || i3 < (i2 = apkInfo4.priority)) {
                        return -1;
                    }
                    if (i3 > i2) {
                        return 1;
                    }
                    List list = listR;
                    int iIndexOf = (list == null || !list.contains(Integer.valueOf(apkInfo3.key))) ? -1 : listR.indexOf(Integer.valueOf(apkInfo3.key));
                    List list2 = listR;
                    int iIndexOf2 = (list2 == null || !list2.contains(Integer.valueOf(apkInfo4.key))) ? -1 : listR.indexOf(Integer.valueOf(apkInfo4.key));
                    if (iIndexOf != -1 && iIndexOf2 == -1) {
                        return -1;
                    }
                    if ((iIndexOf != -1 || iIndexOf2 == -1) && iIndexOf <= iIndexOf2) {
                        return iIndexOf < iIndexOf2 ? -1 : 0;
                    }
                    return 1;
                }
            });
            for (ApkInfo apkInfo : listA) {
                f fVarA = f.a();
                if ((fVarA != null ? fVarA.d(apkInfo.packageName) : null) == null) {
                    if (this.i.g(apkInfo.key) == 3) {
                        com.baidu.liantian.b.a();
                        z = false;
                    } else {
                        z = true;
                    }
                    if (this.f3894a.c() && z) {
                        File file = new File(f3892b.getFilesDir(), ".b_liantian");
                        if (!file.exists()) {
                            file.mkdir();
                        }
                        File file2 = new File(apkInfo.pkgPath);
                        File file3 = new File(file, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName);
                        if (!com.baidu.liantian.g.e.a(file3)) {
                            com.baidu.liantian.g.e.a(file2, file3);
                        }
                        com.baidu.liantian.c.a(f3892b, apkInfo.key, file2, file3);
                    } else {
                        File file4 = new File(f3892b.getFilesDir(), ".b_liantian");
                        if (file4.exists()) {
                            File file5 = new File(file4, apkInfo.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfo.versionName);
                            if (com.baidu.liantian.g.e.a(file5)) {
                                com.baidu.liantian.c.a(file5);
                                file5.delete();
                                file5.getAbsolutePath();
                                com.baidu.liantian.b.a();
                            }
                        }
                    }
                    a(apkInfo.key, apkInfo.versionName, null);
                }
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null) {
            try {
                if (str.equals("xytk")) {
                    com.baidu.liantian.b.a();
                    d.f3902a = this.g.a();
                }
                if (str.equals("xyus")) {
                    this.f3894a.l();
                    com.baidu.liantian.b.a();
                }
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
    }

    public static c a() {
        return f;
    }

    public static synchronized c a(Context context) {
        if (f == null) {
            f = new c(context.getApplicationContext());
        }
        return f;
    }

    public final void a(JSONObject jSONObject) {
        PackageInfo packageInfo;
        HashMap<Integer, ApkInfo> map;
        ApkInfo apkInfo;
        try {
            if (!this.f3894a.t() && jSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(GlobalSetting.NATIVE_UNIFIED_AD);
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    this.f3894a.s();
                }
                if (jSONArrayOptJSONArray == null) {
                    return;
                }
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("errno");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("l");
                    if (iOptInt == 1) {
                        try {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("detail");
                            PackageInfo packageInfo2 = new PackageInfo();
                            packageInfo2.packageName = jSONObjectOptJSONObject2.optString("p");
                            packageInfo2.versionName = jSONObjectOptJSONObject2.optString("v");
                            ApplicationInfo applicationInfo = new ApplicationInfo();
                            String strOptString = jSONObjectOptJSONObject2.optString("n");
                            applicationInfo.className = strOptString;
                            if (!TextUtils.isEmpty(strOptString) && applicationInfo.className.startsWith(".")) {
                                applicationInfo.className = packageInfo2.packageName + applicationInfo.className;
                            }
                            applicationInfo.theme = jSONObjectOptJSONObject2.optInt("t");
                            packageInfo2.applicationInfo = applicationInfo;
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(bt.at);
                            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                    try {
                                        JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                                        if (jSONObject2 != null) {
                                            ActivityInfo activityInfo = new ActivityInfo();
                                            String strOptString2 = jSONObject2.optString("n");
                                            activityInfo.name = strOptString2;
                                            if (!TextUtils.isEmpty(strOptString2) && activityInfo.name.startsWith(".")) {
                                                activityInfo.name = packageInfo2.packageName + activityInfo.name;
                                            }
                                            activityInfo.packageName = packageInfo2.packageName;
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
                                    packageInfo2.activities = (ActivityInfo[]) arrayList.toArray(new ActivityInfo[arrayList.size()]);
                                }
                            }
                            packageInfo = packageInfo2;
                        } catch (Throwable unused2) {
                            com.baidu.liantian.g.e.a();
                            packageInfo = null;
                            map = com.baidu.liantian.g.e.h;
                            if (map == null) {
                            }
                        }
                        map = com.baidu.liantian.g.e.h;
                        if (map == null && (apkInfo = map.get(Integer.valueOf(iOptInt2))) != null && packageInfo != null && !TextUtils.isEmpty(packageInfo.packageName)) {
                            a(apkInfo.key, apkInfo.versionName, apkInfo.apkMD5, packageInfo);
                        }
                    }
                }
                HashMap<Integer, ApkInfo> map2 = com.baidu.liantian.g.e.h;
                if (map2 != null) {
                    map2.clear();
                    com.baidu.liantian.g.e.h = null;
                }
            }
        } catch (Throwable unused3) {
            com.baidu.liantian.g.e.a();
        }
    }

    private static void b(String str) {
        f fVarA;
        ApkInfo apkInfoD;
        com.baidu.liantian.b.a();
        try {
            if (TextUtils.isEmpty(str) || (fVarA = f.a()) == null || (apkInfoD = fVarA.d(str)) == null) {
                return;
            }
            Class<?> clsA = ((e) apkInfoD.classLoader).a("com.baidu.liantian.engine.EngineImpl");
            Object objInvoke = clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, f3892b);
            if (objInvoke == null) {
                return;
            }
            Objects.toString(com.baidu.liantian.g.e.a(objInvoke, "unload", (Class<?>[]) null, new Object[0]));
            com.baidu.liantian.b.a();
            fVarA.b(str);
        } catch (Throwable th) {
            th.getMessage();
            com.baidu.liantian.b.c();
        }
    }

    private void a(int i, String str, String str2, PackageInfo packageInfo) {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        boolean z;
        try {
            ApkInfo apkInfoA = this.i.a(i);
            if (apkInfoA != null) {
                if (!com.baidu.liantian.g.e.b(str, apkInfoA.versionName)) {
                    return;
                }
                try {
                    ApkInfo apkInfoA2 = this.i.a(i);
                    if (apkInfoA2 != null) {
                        this.i.h(i);
                        File file = new File(apkInfoA2.pkgPath);
                        file.getAbsolutePath();
                        file.exists();
                        com.baidu.liantian.b.a();
                        if (file.exists()) {
                            com.baidu.liantian.c.a(file);
                            file.delete();
                            file.getAbsolutePath();
                            com.baidu.liantian.b.a();
                        }
                    }
                } catch (Throwable unused) {
                    com.baidu.liantian.g.e.a();
                }
            }
        } catch (Throwable unused2) {
            com.baidu.liantian.g.e.a();
        }
        File file2 = null;
        InputStream inputStreamOpen = null;
        try {
            if (TextUtils.isEmpty(str)) {
                fileOutputStream = null;
            } else {
                File file3 = new File(f3892b.getFilesDir(), ".tmp_liantian");
                if (!file3.exists()) {
                    file3.mkdir();
                }
                File file4 = new File(file3, i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str + ".zip");
                try {
                    fileOutputStream = new FileOutputStream(file4);
                    try {
                        inputStreamOpen = f3892b.getAssets().open(String.valueOf(i));
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i2 = inputStreamOpen.read(bArr);
                            z = false;
                            if (i2 == -1) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i2);
                            }
                        }
                        fileOutputStream.flush();
                        com.baidu.liantian.g.e.a(file4.getAbsolutePath(), true);
                        String strA = q.a(file4);
                        if (strA != null && strA.equalsIgnoreCase(str2)) {
                            ApkInfo apkInfo = new ApkInfo(i, str, file4.getAbsolutePath());
                            apkInfo.apkMD5 = strA;
                            apkInfo.priority = 1;
                            this.i.a(apkInfo);
                            if (this.i.g(i) == 3) {
                                com.baidu.liantian.b.a();
                            } else {
                                z = true;
                            }
                            if (this.f3894a.c() && z) {
                                File file5 = new File(f3892b.getFilesDir(), ".b_liantian");
                                if (!file5.exists()) {
                                    file5.mkdir();
                                }
                                File file6 = new File(file5, i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
                                if (!com.baidu.liantian.g.e.a(file6)) {
                                    com.baidu.liantian.g.e.a(file4, file6);
                                }
                                com.baidu.liantian.c.a(f3892b, i, file4, file6);
                            } else {
                                File file7 = new File(f3892b.getFilesDir(), ".b_liantian");
                                if (file7.exists()) {
                                    File file8 = new File(file7, i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + str);
                                    if (com.baidu.liantian.g.e.a(file8)) {
                                        com.baidu.liantian.c.a(file8);
                                        file8.delete();
                                    }
                                }
                            }
                        }
                        file4.delete();
                        try {
                            inputStreamOpen.close();
                        } catch (IOException unused3) {
                        }
                        try {
                            fileOutputStream.close();
                            return;
                        } catch (IOException unused4) {
                            return;
                        }
                    } catch (Throwable unused5) {
                        inputStream = null;
                        file2 = file4;
                        try {
                            com.baidu.liantian.g.e.a();
                            if (file2 == null || !file2.exists()) {
                                if (inputStream != null) {
                                    try {
                                        inputStream.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                        return;
                                    } catch (IOException unused7) {
                                        return;
                                    }
                                }
                                return;
                            }
                            com.baidu.liantian.c.a(file2);
                            this.i.h(i);
                            file2.delete();
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException unused8) {
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                    return;
                                } catch (IOException unused9) {
                                    return;
                                }
                            }
                            return;
                        } finally {
                        }
                    }
                } catch (Throwable unused10) {
                    inputStream = null;
                    fileOutputStream = null;
                }
            }
            ApkInfo apkInfoA3 = this.i.a(i);
            if (apkInfoA3 != null && com.baidu.liantian.g.e.c(apkInfoA3.pkgPath)) {
                if (a(i, str, packageInfo)) {
                    d.add(Integer.valueOf(i));
                }
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused11) {
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                        return;
                    } catch (IOException unused12) {
                        return;
                    }
                }
                return;
            }
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException unused13) {
                }
            }
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused14) {
                }
            }
        } catch (Throwable unused15) {
            inputStream = null;
            fileOutputStream = null;
        }
    }

    public final synchronized boolean a(int i, String str, PackageInfo packageInfo) {
        return a(i, str, false, packageInfo);
    }

    private synchronized boolean a(int i, String str, boolean z, PackageInfo packageInfo) {
        String str2;
        String str3;
        try {
            com.baidu.liantian.b.a();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return false;
        }
        if (z && this.i.c(i) != 1) {
            return false;
        }
        ApkInfo apkInfoA = this.i.a(i);
        if (apkInfoA == null) {
            com.baidu.liantian.b.a();
            HashMap map = new HashMap();
            map.put("0", 1);
            map.put("1", String.valueOf(i));
            map.put("2", str);
            if (!z) {
                com.baidu.liantian.g.e.a(f3892b, "1003105", map);
            }
            return false;
        }
        File file = new File(apkInfoA.pkgPath);
        file.getAbsolutePath();
        com.baidu.liantian.b.a();
        if (!com.baidu.liantian.g.e.a(file)) {
            com.baidu.liantian.b.a();
            this.i.f(i);
            HashMap map2 = new HashMap();
            map2.put("0", 3);
            map2.put("1", String.valueOf(i));
            map2.put("2", str);
            if (!z) {
                com.baidu.liantian.g.e.a(f3892b, "1003105", map2);
            }
            return false;
        }
        if (packageInfo != null) {
            apkInfoA.cloudPkgInfo = packageInfo;
        }
        f fVarA = f.a(f3892b.getApplicationContext());
        com.baidu.liantian.b.a();
        if (!fVarA.a(apkInfoA, false)) {
            this.i.f(i);
            fVarA.a(apkInfoA.pkgPath);
            HashMap map3 = new HashMap();
            map3.put("0", 4);
            map3.put("1", String.valueOf(i));
            map3.put("2", str);
            if (!z) {
                com.baidu.liantian.g.e.a(f3892b, "1003105", map3);
            }
            com.baidu.liantian.b.a();
            return false;
        }
        com.baidu.liantian.b.a();
        try {
            String[] strArrG = com.baidu.liantian.g.e.g(f3892b);
            if (strArrG != null && strArrG.length == 2 && !TextUtils.isEmpty(strArrG[0]) && !TextUtils.isEmpty(strArrG[1])) {
                str2 = strArrG[0];
                str3 = strArrG[1];
            } else {
                str2 = com.baidu.liantian.g.e.e;
                str3 = com.baidu.liantian.g.e.f;
            }
            com.baidu.liantian.b.a();
            apkInfoA = fVarA.c(apkInfoA.pkgPath);
            e eVar = (e) apkInfoA.classLoader;
            Class<?> clsA = eVar.a("com.baidu.liantian.engine.EngineImpl");
            if (clsA == null) {
                com.baidu.liantian.b.a();
                Class<?> clsA2 = eVar.a("java.lang.String");
                HashMap map4 = new HashMap();
                map4.put("0", 9);
                map4.put("1", String.valueOf(i));
                map4.put("2", str);
                map4.put("3", Base64.encodeToString(("classloader=" + eVar + ",StringClass=" + clsA2).getBytes(), 0).replace("\n", "").replace("\t", "").replace("\r", ""));
                if (!z) {
                    com.baidu.liantian.g.e.a(f3892b, "1003105", map4);
                }
                this.i.f(i);
                return false;
            }
            Object objInvoke = clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, f3892b);
            Objects.toString(objInvoke);
            com.baidu.liantian.b.a();
            try {
                com.baidu.liantian.g.e.a(objInvoke, "setSecurityVerifyInfo", (Class<?>[]) new Class[]{String.class, String.class}, str2, str3);
            } catch (Throwable unused2) {
                com.baidu.liantian.g.e.a();
            }
            if (!((Boolean) com.baidu.liantian.g.e.a(objInvoke, "init", (Class<?>[]) new Class[]{Integer.TYPE, Boolean.TYPE}, 0, Boolean.TRUE)).booleanValue()) {
                HashMap map5 = new HashMap();
                map5.put("0", 6);
                map5.put("1", String.valueOf(i));
                map5.put("2", str);
                if (!z) {
                    com.baidu.liantian.g.e.a(f3892b, "1003105", map5);
                }
                this.i.f(i);
                fVarA.a(apkInfoA.pkgPath);
                com.baidu.liantian.b.a();
                return false;
            }
            apkInfoA.initStatus = 1;
            apkInfoA.apkParseSuc = 1;
            this.i.a(apkInfoA);
            com.baidu.liantian.b.a();
            int iG = this.i.g(apkInfoA.key);
            com.baidu.liantian.b.a();
            if (iG < 3 && iG != -1) {
                this.i.b(apkInfoA.key, iG + 1);
            }
            HashMap map6 = new HashMap();
            map6.put("0", 0);
            map6.put("1", Integer.valueOf(i));
            map6.put("2", str);
            if (!z) {
                com.baidu.liantian.g.e.a(f3892b, "1003105", map6);
            }
            com.baidu.liantian.g.e.c(f3892b);
            return true;
        } catch (Throwable th) {
            try {
                com.baidu.liantian.b.c();
                this.i.f(i);
                String strA = j.a(f3892b, com.baidu.liantian.b.a(th), apkInfoA.packageName);
                fVarA.a(apkInfoA.pkgPath);
                HashMap map7 = new HashMap();
                map7.put("0", 7);
                map7.put("1", String.valueOf(i));
                map7.put("2", str);
                map7.put("3", Base64.encodeToString(strA.getBytes(), 0).replace("\n", "").replace("\t", "").replace("\r", ""));
                if (!z) {
                    com.baidu.liantian.g.e.a(f3892b, "1003105", map7);
                }
            } catch (Throwable unused3) {
                com.baidu.liantian.g.e.a();
            }
            return false;
        }
        com.baidu.liantian.g.e.a();
        return false;
    }

    public final void a(String str, String str2) {
        try {
            this.i.a(str);
            File file = new File(str2);
            file.getAbsolutePath();
            file.exists();
            com.baidu.liantian.b.a();
            if (file.exists()) {
                com.baidu.liantian.c.a(file);
                file.delete();
                file.getAbsolutePath();
                com.baidu.liantian.b.a();
            }
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0380: MOVE (r9 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:104:0x037b */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0191 A[Catch: all -> 0x0369, TryCatch #4 {all -> 0x0369, blocks: (B:24:0x0126, B:31:0x0152, B:33:0x015e, B:35:0x0166, B:37:0x016f, B:39:0x0178, B:42:0x0187, B:46:0x0191, B:48:0x019d, B:41:0x0183), top: B:122:0x0101 }] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(com.baidu.liantian.core.ApkInfo r24, java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.core.c.a(com.baidu.liantian.core.ApkInfo, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r20, java.lang.String r21, com.baidu.liantian.ac.Callback r22, java.lang.Class<?>[] r23, java.lang.Object... r24) {
        /*
            Method dump skipped, instruction units count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.core.c.a(int, java.lang.String, com.baidu.liantian.ac.Callback, java.lang.Class[], java.lang.Object[]):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, Object> a(int i, String str, Class<?>[] clsArr, Object... objArr) {
        com.baidu.liantian.b.a();
        HashMap map = new HashMap();
        map.put("0", Integer.toString(i));
        map.put("1", !TextUtils.isEmpty(str) ? str : " ");
        map.put("2", "1");
        com.baidu.liantian.g.e.a(f3892b, "1003136", map);
        if (TextUtils.isEmpty(str)) {
            map.put("3", "1");
            com.baidu.liantian.g.e.a(f3892b, "1003141", map);
            return new Pair<>(1, null);
        }
        try {
            try {
                try {
                    try {
                        try {
                            boolean zD = this.i.d(i);
                            com.baidu.liantian.b.a();
                            if (zD) {
                                Pair<Integer, Object> pair = new Pair<>(3, null);
                                try {
                                    map.put("3", Integer.toString(2));
                                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                                } catch (Throwable unused) {
                                }
                                return pair;
                            }
                            if (!this.e) {
                                Pair<Integer, Object> pair2 = new Pair<>(3, null);
                                try {
                                    map.put("3", Integer.toString(3));
                                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                                } catch (Throwable unused2) {
                                }
                                return pair2;
                            }
                            f fVarA = f.a();
                            if (fVarA == null) {
                                Pair<Integer, Object> pair3 = new Pair<>(3, null);
                                try {
                                    map.put("3", Integer.toString(4));
                                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                                } catch (Throwable unused3) {
                                }
                                return pair3;
                            }
                            ApkInfo apkInfoA = this.i.a(i);
                            if (!((apkInfoA == null || fVarA.d(apkInfoA.packageName) == null) ? false : true)) {
                                Pair<Integer, Object> pair4 = new Pair<>(4, null);
                                try {
                                    map.put("3", Integer.toString(5));
                                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                                } catch (Throwable unused4) {
                                }
                                return pair4;
                            }
                            Class<?> clsA = ((e) fVarA.d(apkInfoA.packageName).classLoader).a("com.baidu.liantian.engine.EngineImpl");
                            Object objA = com.baidu.liantian.g.e.a(clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, f3892b), str, clsArr, objArr);
                            try {
                                Objects.toString(objA);
                                com.baidu.liantian.b.a();
                            } catch (Throwable unused5) {
                                com.baidu.liantian.g.e.a();
                            }
                            return new Pair<>(0, objA);
                        } catch (Throwable th) {
                            if (str != 0) {
                                try {
                                    map.put("3", Integer.toString(str));
                                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                                } catch (Throwable unused6) {
                                }
                            }
                            throw th;
                        }
                    } catch (NoSuchMethodException e) {
                        e.getMessage();
                        com.baidu.liantian.b.c();
                        Pair<Integer, Object> pair5 = new Pair<>(2, null);
                        try {
                            map.put("3", Integer.toString(6));
                            com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                        } catch (Throwable unused7) {
                        }
                        return pair5;
                    }
                } catch (InvocationTargetException e2) {
                    e2.getMessage();
                    com.baidu.liantian.b.c();
                    Pair<Integer, Object> pair6 = new Pair<>(2, null);
                    try {
                        map.put("3", Integer.toString(7));
                        com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                    } catch (Throwable unused8) {
                    }
                    return pair6;
                }
            } catch (IllegalAccessException e3) {
                e3.getMessage();
                com.baidu.liantian.b.c();
                Pair<Integer, Object> pair7 = new Pair<>(2, null);
                try {
                    map.put("3", Integer.toString(8));
                    com.baidu.liantian.g.e.a(f3892b, "1003141", map);
                } catch (Throwable unused9) {
                }
                return pair7;
            }
        } catch (IllegalArgumentException e4) {
            e4.getMessage();
            com.baidu.liantian.b.c();
            Pair<Integer, Object> pair8 = new Pair<>(2, null);
            try {
                map.put("3", Integer.toString(9));
                com.baidu.liantian.g.e.a(f3892b, "1003141", map);
            } catch (Throwable unused10) {
            }
            return pair8;
        } catch (Throwable th2) {
            th2.getMessage();
            com.baidu.liantian.b.c();
            Pair<Integer, Object> pair9 = new Pair<>(3, null);
            try {
                map.put("3", Integer.toString(10));
                com.baidu.liantian.g.e.a(f3892b, "1003141", map);
            } catch (Throwable unused11) {
            }
            return pair9;
        }
    }

    public final void a(final String str) {
        try {
            com.baidu.liantian.b.a();
            new Thread() { // from class: com.baidu.liantian.core.c.2
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    super.run();
                    try {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        final f fVarA = f.a(c.f3892b.getApplicationContext());
                        Objects.toString(fVarA);
                        com.baidu.liantian.b.a();
                        if (fVarA == null) {
                            return;
                        }
                        final File file = new File(c.f3892b.getFilesDir(), ".b_liantian");
                        final ApkInfo apkInfoD = fVarA.d(str);
                        Objects.toString(apkInfoD);
                        com.baidu.liantian.b.a();
                        if (apkInfoD == null) {
                            ApkInfo apkInfoB = c.this.i.b(str);
                            if (apkInfoB == null) {
                                return;
                            }
                            c.this.a(str, apkInfoB.pkgPath);
                            if (file.exists()) {
                                File file2 = new File(file, apkInfoB.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfoB.versionName);
                                if (com.baidu.liantian.g.e.a(file2)) {
                                    file2.delete();
                                    file2.getAbsolutePath();
                                    com.baidu.liantian.b.a();
                                }
                            }
                            com.baidu.liantian.g.e.d(c.f3892b.getFilesDir().getCanonicalPath() + "/.liantian_" + apkInfoB.key);
                            com.baidu.liantian.g.e.d(c.f3892b.getFileStreamPath(apkInfoB.packageName).getAbsolutePath());
                            String string = new StringBuilder(str).reverse().toString();
                            ApkInfo apkInfoB2 = c.this.i.b(string);
                            if (apkInfoB2 != null) {
                                c.this.a(string, apkInfoB2.pkgPath);
                                return;
                            }
                            return;
                        }
                        Class<?> clsA = ((e) apkInfoD.classLoader).a("com.baidu.liantian.engine.EngineImpl");
                        Object objInvoke = clsA.getDeclaredMethod("getInstance", Context.class).invoke(clsA, c.f3892b);
                        Objects.toString(objInvoke);
                        com.baidu.liantian.b.a();
                        if (objInvoke == null) {
                            return;
                        }
                        System.currentTimeMillis();
                        com.baidu.liantian.b.a();
                        new Timer().schedule(new TimerTask() { // from class: com.baidu.liantian.core.c.2.1
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                String str2;
                                System.currentTimeMillis();
                                com.baidu.liantian.b.a();
                                ApkInfo apkInfoD2 = fVarA.d(str);
                                if (apkInfoD2 == null || (str2 = apkInfoD2.versionName) == null || !str2.equals(apkInfoD.versionName)) {
                                    return;
                                }
                                fVarA.b(str);
                                c.this.i.a(str);
                                com.baidu.liantian.g.e.c(c.f3892b);
                                File file3 = new File(apkInfoD.pkgPath);
                                file3.getAbsolutePath();
                                file3.exists();
                                com.baidu.liantian.b.a();
                                if (file3.exists()) {
                                    com.baidu.liantian.c.a(file3);
                                    file3.delete();
                                    file3.getAbsolutePath();
                                    com.baidu.liantian.b.a();
                                }
                                if (file.exists()) {
                                    File file4 = new File(file, apkInfoD.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfoD.versionName);
                                    if (com.baidu.liantian.g.e.a(file4)) {
                                        file4.delete();
                                        file4.getAbsolutePath();
                                        com.baidu.liantian.b.a();
                                    }
                                }
                                String string2 = new StringBuilder(str).reverse().toString();
                                ApkInfo apkInfoB3 = c.this.i.b(string2);
                                if (apkInfoB3 != null) {
                                    c.this.a(string2, apkInfoB3.pkgPath);
                                }
                            }
                        }, TTAdConstant.AD_MAX_EVENT_TIME);
                        Objects.toString(com.baidu.liantian.g.e.a(objInvoke, "unload", (Class<?>[]) null, new Object[0]));
                        com.baidu.liantian.b.a();
                        fVarA.b(str);
                        c.this.i.a(str);
                        com.baidu.liantian.g.e.c(c.f3892b);
                        File file3 = new File(apkInfoD.pkgPath);
                        file3.getAbsolutePath();
                        file3.exists();
                        com.baidu.liantian.b.a();
                        if (file3.exists()) {
                            com.baidu.liantian.c.a(file3);
                            file3.delete();
                            file3.getAbsolutePath();
                            com.baidu.liantian.b.a();
                        }
                        if (file.exists()) {
                            File file4 = new File(file, apkInfoD.key + Constants.ACCEPT_TIME_SEPARATOR_SERVER + apkInfoD.versionName);
                            if (com.baidu.liantian.g.e.a(file4)) {
                                file4.delete();
                                file4.getAbsolutePath();
                                com.baidu.liantian.b.a();
                            }
                        }
                        String string2 = new StringBuilder(str).reverse().toString();
                        ApkInfo apkInfoB3 = c.this.i.b(string2);
                        if (apkInfoB3 != null) {
                            c.this.a(string2, apkInfoB3.pkgPath);
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                        com.baidu.liantian.b.c();
                    }
                }
            }.start();
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
        }
    }

    public static void a(int i) {
        if (h == 0) {
            h = i;
        }
    }
}
