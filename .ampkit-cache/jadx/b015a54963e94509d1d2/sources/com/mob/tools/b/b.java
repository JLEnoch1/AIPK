package com.mob.tools.b;

import android.app.ActivityManager;
import android.app.Application;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.net.wifi.ScanResult;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.Looper;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.NeighboringCellInfo;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.mob.commons.CSCenter;
import com.mob.commons.MobMeta;
import com.mob.commons.a.l;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.NtFetcher;
import com.mob.tools.utils.ReflectHelper;
import com.mob.tools.utils.ResHelper;
import com.mob.tools.utils.b;
import com.xiaomi.mipush.sdk.Constants;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.BlockingQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f13784b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13785a;

    private b(Context context) {
        this.f13785a = context.getApplicationContext();
    }

    public static synchronized b a(Context context) {
        if (f13784b == null && context != null) {
            f13784b = new b(context);
        }
        return f13784b;
    }

    private Set<String> aA() {
        HashSet hashSet = new HashSet();
        if (com.mob.commons.d.b()) {
            for (int i = 10000; i <= 13000; i++) {
                String[] strArr = (String[]) ReflectHelper.invokeInstanceMethod(this.f13785a.getPackageManager(), "getPackagesForUid", new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE}, null);
                if (strArr != null && !TextUtils.isEmpty(strArr[0]) && !strArr[0].startsWith(l.a("035d0elegemfkelelfk%hgBemSefAedekelejedem4jDekej*di8ekeleg_ghUejggek8eNekfd"))) {
                    hashSet.add(strArr[0]);
                }
            }
        }
        return hashSet;
    }

    private boolean aB() {
        try {
            return ((Boolean) ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(l.a("016ef0edekelejedemelgjemgmQg ggehfk")), l.a("019;ejgjgm<g-ggehfkfkNg!ekfeelKffgdjg1ed"), new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    private String at() {
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + c.a(this.f13785a).d().l()));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private String au() {
        HashMap map;
        HashMap<String, Object> mapAv = av();
        if (mapAv == null || (map = (HashMap) mapAv.get(l.a("010[edIg.eeejQdgAff6f=fgel"))) == null) {
            return null;
        }
        try {
            return Data.byteToHex(Data.SHA1(((Object) null) + Constants.COLON_SEPARATOR + ((Object) null) + Constants.COLON_SEPARATOR + ((String) map.get(l.a("0050egeledBgh")))));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    private HashMap<String, Object> av() {
        FileInputStream fileInputStream;
        ObjectInputStream objectInputStream;
        HashMap<String, Object> mapA;
        File dataCacheFile = ResHelper.getDataCacheFile(this.f13785a, l.a("014dKelegeg!m(edgggjJm!emedehejed"), true);
        if (dataCacheFile.exists() && dataCacheFile.length() > 0) {
            try {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    objectInputStream = new ObjectInputStream(fileInputStream);
                } catch (Throwable unused) {
                    objectInputStream = null;
                }
            } catch (Throwable unused2) {
                fileInputStream = null;
                objectInputStream = null;
            }
            try {
                mapA = (HashMap) objectInputStream.readObject();
                v.a(objectInputStream, fileInputStream);
            } catch (Throwable unused3) {
                v.a(objectInputStream, fileInputStream);
                mapA = null;
            }
            if (mapA == null || mapA.isEmpty()) {
                mapA = a(dataCacheFile);
            }
            if (!mapA.isEmpty()) {
                return (HashMap) mapA.get(l.a("0101edXg1eeejDdgNff6f!fgel"));
            }
        }
        return null;
    }

    private String aw() {
        ObjectInputStream objectInputStream;
        FileInputStream fileInputStream;
        File cacheRootFile;
        File file = new File(t(), l.a("008,fm'ieBekGg'fmgmjd"));
        if (file.exists()) {
            File file2 = new File(file, l.a("003$emedfi"));
            if (file2.exists() && (cacheRootFile = ResHelper.getCacheRootFile(this.f13785a, l.a("003-emedfi"))) != null && file2.renameTo(cacheRootFile)) {
                file2.delete();
            }
        }
        File cacheRootFile2 = ResHelper.getCacheRootFile(this.f13785a, l.a("003%emedfi"));
        String strValueOf = null;
        if (cacheRootFile2 != null && !cacheRootFile2.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(cacheRootFile2);
            try {
                objectInputStream = new ObjectInputStream(fileInputStream);
                try {
                    Object object = objectInputStream.readObject();
                    if (object != null && (object instanceof char[])) {
                        strValueOf = String.valueOf((char[]) object);
                    }
                    v.a(objectInputStream, fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    try {
                        MobLog.getInstance().d(th);
                        v.a(objectInputStream, fileInputStream);
                    } catch (Throwable th2) {
                        v.a(objectInputStream, fileInputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
            fileInputStream = null;
        }
        return strValueOf;
    }

    private HashMap<String, String> ax() {
        try {
            return (HashMap) ResHelper.readObjectFromFile(ResHelper.getDataCacheFile(this.f13785a, l.a("004:em=efTgj")).getAbsolutePath());
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            ResHelper.getDataCacheFile(this.f13785a, l.a("004Xem7efAgj")).delete();
            return null;
        }
    }

    private Set<String> ay() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object objC;
        HashSet hashSet = new HashSet();
        if (com.mob.commons.d.b() && !l.a("0056egQgXejheeh").equalsIgnoreCase(c()) && j.a()) {
            try {
                try {
                    objC = v.c(l.a("016k5egjg^h_ejgj8j>jgFkedXfiVe<fk gZgj"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objC, l.a("014>fkJgj?ff1fk9eh1j^fm>jAek%geBeg"), new Object[0]);
                        try {
                            inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                        String strTrim = line.trim();
                                        if (strTrim.length() > 8 && strTrim.substring(0, 8).equalsIgnoreCase(l.a("008kedNfiUeAfk*gl"))) {
                                            String strTrim2 = strTrim.substring(8).trim();
                                            if (!TextUtils.isEmpty(strTrim2)) {
                                                hashSet.add(strTrim2);
                                            }
                                        }
                                    }
                                    v.a(bufferedReader, inputStreamReader, inputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        MobLog.getInstance().w(th);
                                        v.a(bufferedReader, inputStreamReader, inputStream);
                                        if (objC != null) {
                                            ReflectHelper.invokeInstanceMethod(objC, l.a("007Ged,g^gj>j-ekelfd"), new Object[0]);
                                        }
                                        return hashSet;
                                    } catch (Throwable th3) {
                                        v.a(bufferedReader, inputStreamReader, inputStream);
                                        if (objC != null) {
                                            try {
                                                ReflectHelper.invokeInstanceMethod(objC, l.a("007Ged,g^gj>j-ekelfd"), new Object[0]);
                                            } catch (Throwable unused) {
                                            }
                                        }
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                bufferedReader = null;
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            bufferedReader = null;
                            th = th5;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th7) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th = th7;
                objC = null;
            }
            if (objC != null) {
                ReflectHelper.invokeInstanceMethod(objC, l.a("007Ged,g^gj>j-ekelfd"), new Object[0]);
            }
        }
        return hashSet;
    }

    private Set<String> az() {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        Object objC;
        HashSet hashSet = new HashSet();
        if (com.mob.commons.d.b()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    objC = v.c(l.a("032d$egedjg9ked:fi[e'fk)gYjgefeh(g=ekfdil2edjPejeeej4j.ejPg^gjjgil1eWjg") + l.a("026efZedekelejedemejBfjgfj,emEedj1ejel!fFemidgefffh") + " " + l.a("008>ililehgj=gHekjggi"));
                    try {
                        inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objC, l.a("014Rfk5gjUff^fk ehCj[fm9jQekTgeIeg"), new Object[0]);
                        if (inputStream != null) {
                            try {
                                inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                                try {
                                    bufferedReader = new BufferedReader(inputStreamReader);
                                } catch (Throwable th2) {
                                    bufferedReader = null;
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                bufferedReader = null;
                                th = th3;
                                inputStreamReader = null;
                            }
                            try {
                                String strA = l.a("012kedRfi=eNfkXgBfh5e@eg!g4jj");
                                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                                    String strTrim = line.trim();
                                    if (strTrim.length() > strA.length() && strTrim.substring(0, strA.length()).equalsIgnoreCase(strA)) {
                                        String strTrim2 = strTrim.substring(strA.length()).trim();
                                        if (!TextUtils.isEmpty(strTrim2)) {
                                            hashSet.add(strTrim2);
                                        }
                                    }
                                }
                                bufferedReader2 = bufferedReader;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    MobLog.getInstance().w(th);
                                    v.a(bufferedReader, inputStreamReader, inputStream);
                                    if (objC != null) {
                                        ReflectHelper.invokeInstanceMethod(objC, l.a("007.ed8gTgjAj$ekelfd"), new Object[0]);
                                    }
                                    return hashSet;
                                } catch (Throwable th5) {
                                    v.a(bufferedReader, inputStreamReader, inputStream);
                                    if (objC != null) {
                                        try {
                                            ReflectHelper.invokeInstanceMethod(objC, l.a("007.ed8gTgjAj$ekelfd"), new Object[0]);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    throw th5;
                                }
                            }
                        } else {
                            inputStreamReader = null;
                        }
                        v.a(bufferedReader2, inputStreamReader, inputStream);
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        inputStream = null;
                    }
                } catch (Throwable unused2) {
                }
            } catch (Throwable th7) {
                inputStream = null;
                inputStreamReader = null;
                bufferedReader = null;
                th = th7;
                objC = null;
            }
            if (objC != null) {
                ReflectHelper.invokeInstanceMethod(objC, l.a("007.ed8gTgjAj$ekelfd"), new Object[0]);
            }
        }
        return hashSet;
    }

    public static Context x() {
        return v.a();
    }

    public boolean A() {
        Object systemServiceSafe;
        if (com.mob.commons.d.d() && CSCenter.getInstance().isWifiDataEnable() && DH.SyncMtd.checkPermission(l.a("036efCedekelejedemGkg0ekegejgjgjejel6fGemfeglgefhjehjeihgffhdffeifmgdgegdhj")) && (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("0041ghejfgej"))) != null) {
            return ((Boolean) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("0090gj8je[ek%jNfmDdef"), Boolean.FALSE, new Object[0])).booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r3.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (r5 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HashMap<String, Object> B() {
        FileReader fileReader;
        BufferedReader bufferedReader;
        ArrayList arrayList;
        HashMap<String, Object> map = new HashMap<>();
        try {
            fileReader = new FileReader(l.a("013mk$ekel6dmdkJehej fQfgel"));
            bufferedReader = new BufferedReader(fileReader);
            arrayList = new ArrayList();
            map.put(l.a("010k$ekel@dgNgjgjelekgj"), arrayList);
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        loop0: while (true) {
            HashMap map2 = null;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break loop0;
                }
                if (TextUtils.isEmpty(line)) {
                    break;
                }
                String strTrim = line.trim();
                if (strTrim.startsWith(l.a("009kAekel8dgDgjgjelek"))) {
                    if (map2 != null) {
                        arrayList.add(map2);
                    }
                    map2 = new HashMap();
                }
                String[] strArrSplit = strTrim.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length > 1) {
                    if (map2 == null) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    } else {
                        map2.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    }
                }
            }
            return map;
        }
        bufferedReader.close();
        fileReader.close();
        return map;
    }

    public ArrayList<ArrayList<String>> C() {
        ArrayList<ArrayList<String>> arrayList = new ArrayList<>();
        if (Build.VERSION.SDK_INT < 28) {
            try {
                FileReader fileReader = new FileReader(l.a("017mk.ekel9dmjjXfd m3edekejeeSgIekgj"));
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(line)) {
                        String[] strArrSplit = line.trim().split(" ");
                        if (strArrSplit.length > 1) {
                            ArrayList<String> arrayList2 = new ArrayList<>();
                            for (String str : strArrSplit) {
                                if (!TextUtils.isEmpty(str)) {
                                    arrayList2.add(str.trim());
                                }
                            }
                            arrayList.add(arrayList2);
                        }
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } catch (Throwable th) {
                MobLog.getInstance().d(th.getMessage(), new Object[0]);
            }
        }
        return arrayList;
    }

    public String D() {
        String strA = e.a(this.f13785a).a(l.a("014,ekelemfiGg2ek1fgh,emefOgBegeh"), "0");
        return strA == null ? "0" : strA;
    }

    public HashMap<String, HashMap<String, Long>> E() {
        HashMap<String, HashMap<String, Long>> map = new HashMap<>();
        String[] strArr = {l.a("006EgjedCde(eked"), l.a("004Red_eje")};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            HashMap<String, Long> map2 = new HashMap<>();
            map2.put("available", -1L);
            map2.put(l.a("004Vfgek9gg"), -1L);
            map2.put(l.a("005jKel?jeh"), -1L);
            map.put(str, map2);
        }
        HashMap map3 = new HashMap();
        String strT = t();
        if (strT != null) {
            map3.put(l.a("006 gjed[de<eked"), new StatFs(strT));
        }
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory != null) {
            map3.put(l.a("004Ued4eje"), new StatFs(dataDirectory.getPath()));
        }
        for (Map.Entry entry : map3.entrySet()) {
            StatFs statFs = (StatFs) entry.getValue();
            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            long freeBlocksLong = statFs.getFreeBlocksLong() * statFs.getBlockSizeLong();
            long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            HashMap<String, Long> map4 = map.get(entry.getKey());
            map4.put("available", Long.valueOf(availableBlocksLong));
            map4.put(l.a("004_fgek[gg"), Long.valueOf(freeBlocksLong));
            map4.put(l.a("005j<elTjeh"), Long.valueOf(blockCountLong));
        }
        return map;
    }

    public HashMap<String, Long> F() {
        HashMap<String, Long> map = new HashMap<>();
        map.put("available", -1L);
        map.put(l.a("005jCel*jeh"), -1L);
        map.put(l.a("005Cejgjgfelgh"), -1L);
        map.put(l.a("009ji+ekKg5gj1i;elWhMed"), -1L);
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("008edj,ejeeej j%fd"));
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("013-fk gj7id]g4egelekfdff%fMfgel"), null, memoryInfo);
        map.put("available", Long.valueOf(memoryInfo.availMem));
        map.put(l.a("005jTelSjeh"), Long.valueOf(memoryInfo.totalMem));
        map.put(l.a("005;ejgjgfelgh"), Long.valueOf(memoryInfo.lowMemory ? 1L : 0L));
        map.put(l.a("009jiUek.gDgj]i@el?h,ed"), Long.valueOf(memoryInfo.threshold));
        return map;
    }

    public String G() {
        return com.mob.tools.utils.g.a().b();
    }

    public boolean H() {
        BufferedReader bufferedReader;
        Throwable th;
        String[] strArr = {l.a("020dBelegem4j6elLkWihelIif2ghehemeg9eGfkejgjfi"), l.a("024GejelemfkejBjiMehggem+i5ehgjfifdedfkemegSe(fkejgjfi"), l.a("032AedJgBemekelggeeemFefJedekelejedemfjWkPelgjBg'edemej,fVgjAjehhgMek"), l.a("028:elekfkemeg?gAelghTdejSemKgQedfjAkAelgjXgFedemeg!efeLfk7g0ek"), l.a("0277egelEgSemgj3iMejheehfiehemekCg3edejek8gdj]gjKj]elekFe+fkOg"), l.a("018Veg6gSemghHgQejgj]i;ehemfi?gFek%fgh>gjeh"), l.a("027Aejelemfkej6jiLehggemeeeeggifgiiigiemeg?ei1elgjTi3elihel"), l.a("013'glelelfiemhfejehhgehemhh=k"), "club.youppgd.adhook", l.a("027Fej-dAehemNf0eh;hhkjSekemWekkh=ejgjWjGed^gjgdjXelek"), l.a("032Eejelemfkej:ji'ehggemEi6ehgjfifdedfkemeg,g9egelekfded]gjgdjZelek"), l.a("034d,elegemfkej-ji[ehggemUdekfjRekej?kEgjemfiSgWekQfgh'fg$heQgj@ig%ek")};
        for (int i = 0; i < 12; i++) {
            if (c.a(this.f13785a).d().a(strArr[i], 0) != null) {
                return true;
            }
        }
        try {
            throw new Exception("msk");
        } catch (Throwable th2) {
            for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                if (stackTraceElement.getClassName().contains(l.a("035Wed=g+emekelggeeemMefOedekelejedemfjVk)elgjMgOedemhhGkPelgjLgDedgkekejedfk6g"))) {
                    return true;
                }
            }
            try {
                try {
                    ClassLoader.getSystemClassLoader().loadClass(l.a("0369ed<g3emekelggeeem_efYedekelejedemfjTkXelgj3gNedemhhWkDelgj2gOedgl(ghkg4ekgj")).newInstance();
                    try {
                        ClassLoader.getSystemClassLoader().loadClass(l.a("035Ied!g9emekelggeeem6ef9edekelejedemfj.kIelgj=g+edemhh(k5elgj2gWedgkekejedfkTg")).newInstance();
                    } catch (IllegalAccessException | InstantiationException unused) {
                    }
                    return true;
                } catch (Throwable unused2) {
                    try {
                        bufferedReader = new BufferedReader(new FileReader(l.a("006mkLekel3dm") + Process.myPid() + l.a("005m6eg%ek?gj")));
                        boolean zContains = false;
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null || zContains) {
                                    break;
                                }
                                zContains = line.toLowerCase().contains(l.a("006PfjWkJelgj;gCed"));
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    MobLog.getInstance().d(th);
                                    v.a(bufferedReader);
                                    return false;
                                } catch (Throwable th4) {
                                    v.a(bufferedReader);
                                    throw th4;
                                }
                            }
                        }
                        v.a(bufferedReader);
                        return zContains;
                    } catch (Throwable th5) {
                        bufferedReader = null;
                        th = th5;
                    }
                }
            } catch (IllegalAccessException | InstantiationException unused3) {
                return true;
            }
        }
    }

    public boolean I() {
        return (this.f13785a.getResources().getConfiguration().screenLayout & 15) >= 3;
    }

    public boolean J() {
        try {
            return Settings.Secure.getInt(this.f13785a.getContentResolver(), "adb_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean K() {
        try {
            return Settings.Secure.getInt(this.f13785a.getContentResolver(), "development_settings_enabled", 0) > 0;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean L() {
        Intent intentA = v.a((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return intentA != null && intentA.getIntExtra("plugged", -1) == 2;
    }

    public boolean M() {
        return false;
    }

    public boolean N() {
        ApplicationInfo applicationInfoA = c.a(this.f13785a).d().a(false, DH.SyncMtd.getPackageName(), 1);
        return (applicationInfoA == null || (applicationInfoA.flags & 2) == 0) ? false : true;
    }

    public boolean O() {
        int i;
        try {
            String property = System.getProperty(l.a("014ijjk<emMkFekelfjfdglelgj(j"));
            String property2 = System.getProperty(l.a("014ijjkSemQk0ekelfjfdhmelek3j"));
            if (property2 == null) {
                property2 = "-1";
            }
            try {
                i = Integer.parseInt(property2);
            } catch (Throwable unused) {
                i = -1;
            }
            return (TextUtils.isEmpty(property) || i == -1) ? false : true;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public boolean P() {
        return (Build.VERSION.SDK_INT >= 29) && (c.a(this.f13785a).d().ak().targetSdkVersion >= 29);
    }

    public String Q() {
        try {
            String id = TimeZone.getDefault().getID();
            if (!TextUtils.isEmpty(id)) {
                return id;
            }
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(this.f13785a.getContentResolver(), configuration);
            Locale locale = configuration.locale;
            if (locale == null) {
                locale = Locale.getDefault();
            }
            return Calendar.getInstance(locale).getTimeZone().getID();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String R() {
        return c.a(this.f13785a).d().a(l.a("015YekelemggehejDh'edemfg*he0eeelek"));
    }

    public String S() {
        return c.a(this.f13785a).d().a(l.a("020>fkgjegemee3g6ekgjejelEf)emgg?eTgj9gJggSefGed"));
    }

    public String T() {
        return c.a(this.f13785a).d().a(l.a("016GekelemFkYekeledeh7dj4emggel*eSeked"));
    }

    public String U() {
        return c.a(this.f13785a).d().a(l.a("017.ekelemggel6e1ekedem_khej:fgelekeg"));
    }

    public int V() {
        if (com.mob.commons.d.i()) {
            return NtFetcher.getInstance(this.f13785a).getDtNtType();
        }
        return -1;
    }

    public String W() {
        return Build.BRAND;
    }

    public boolean X() {
        return b(this.f13785a) != 0;
    }

    public String Y() {
        String processName = "";
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                processName = Application.getProcessName();
            } else {
                Method declaredMethod = Class.forName(l.a("026ef.edekelejedemMekk%emge:dj.ejeeej!jOfdgd7i?ek4geNed"), false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                if (objInvoke instanceof String) {
                    processName = (String) objInvoke;
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d("getProcessName: " + th, new Object[0]);
        }
        return processName;
    }

    public long Z() {
        Object objB = c.a(this.f13785a).d().b(false, 0, o(), 0);
        if (objB != null) {
            return com.mob.tools.c.e(objB, DH.SyncMtd.getPackageName());
        }
        return 0L;
    }

    public String aa() {
        return Build.DEVICE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String ab() {
        Object objC;
        InputStream inputStream;
        ?? bufferedReader;
        String line;
        ?? r7;
        try {
            objC = v.c(l.a("021dejZjg3mkHekel+dmWgjEgh4fgHmd fkekeleh5k"));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("014OfkGgj%ffGfk'eh%j;fm^jNek=ge:eg"), null, new Object[0]);
                if (inputStream != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = 0;
                    }
                    try {
                        line = bufferedReader.readLine();
                        r7 = bufferedReader;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            MobLog.getInstance().d(th);
                            v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objC != null) {
                            }
                        } catch (Throwable th3) {
                            v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                            if (objC != null) {
                                ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007!edAg2gj3jWekelfd"), null, new Object[0]);
                            }
                            throw th3;
                        }
                    }
                } else {
                    r7 = 0;
                    line = null;
                }
                v.a((Closeable[]) new Closeable[]{r7, inputStream});
                if (objC != null) {
                    ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007!edAg2gj3jWekelfd"), null, new Object[0]);
                }
                return line;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                bufferedReader = inputStream;
                MobLog.getInstance().d(th);
                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objC != null) {
                    return null;
                }
                ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007!edAg2gj3jWekelfd"), null, new Object[0]);
                return null;
            }
        } catch (Throwable th5) {
            th = th5;
            objC = null;
            inputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.BufferedReader] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String ac() {
        Object objC;
        InputStream inputStream;
        ?? bufferedReader;
        try {
            objC = v.c(l.a("017dej*jgKmk9ekel]dmdk?ehej7fZfgel"));
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("014Zfk2gj6ff1fk;ehXj[fmKj!ekHge1eg"), null, new Object[0]);
                if (inputStream == null) {
                    v.a(null, inputStream);
                    if (objC == null) {
                        return "";
                    }
                    ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BedDg(gj]j,ekelfd"), null, new Object[0]);
                    return "";
                }
                try {
                    StringBuffer stringBuffer = new StringBuffer();
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                MobLog.getInstance().d(th);
                                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                if (objC != null) {
                                }
                            } catch (Throwable th2) {
                                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                                if (objC != null) {
                                    ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BedDg(gj]j,ekelfd"), null, new Object[0]);
                                }
                                throw th2;
                            }
                        }
                    }
                    bufferedReader.close();
                    String lowerCase = stringBuffer.toString().toLowerCase();
                    v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                    if (objC != null) {
                        ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BedDg(gj]j,ekelfd"), null, new Object[0]);
                    }
                    return lowerCase;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = 0;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                bufferedReader = inputStream;
                MobLog.getInstance().d(th);
                v.a((Closeable[]) new Closeable[]{bufferedReader, inputStream});
                if (objC != null) {
                    return "";
                }
                ReflectHelper.invokeInstanceMethodNoThrow(objC, l.a("007BedDg(gj]j,ekelfd"), null, new Object[0]);
                return "";
            }
        } catch (Throwable th5) {
            th = th5;
            objC = null;
            inputStream = null;
        }
    }

    public String ad() {
        return com.mob.commons.b.d.b(this.f13785a);
    }

    public HashMap<String, Object> ae() {
        return com.mob.commons.b.d.a(this.f13785a);
    }

    public long af() {
        return Build.TIME;
    }

    public double ag() {
        return ResHelper.getScreenInch(this.f13785a);
    }

    public int ah() {
        return ResHelper.getScreenPpi(this.f13785a);
    }

    public boolean ai() {
        return l.a("0076glQe_ekegelZf?fd").equalsIgnoreCase((String) ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(l.a("025d<elegem(i;ehNeKghCg ejemgjfdgj]jgCegemgkehej%hPedhjfj"), null), l.a("010Ifk^gj;higjgkek+ef7ed"), null, new Object[0]));
    }

    public String aj() {
        return c.a(this.f13785a).d().a(l.a("028i=gheigjTd>emggehejNh)edem<khej=fgelekegemeeGgLekgjejel8f"));
    }

    public String ak() {
        String strGroup = null;
        try {
            String strAq = c.a(this.f13785a).d().aq();
            String strA = c.a(this.f13785a).d().a("ro.build.ver.physical");
            if (!TextUtils.isEmpty(strA) && strA.contains(strAq)) {
                Matcher matcher = Pattern.compile(strAq + "(\\.\\d+)?").matcher(strA);
                while (matcher.find()) {
                    strGroup = matcher.group();
                }
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        return strGroup;
    }

    public int al() {
        try {
            return Settings.Secure.getInt(this.f13785a.getContentResolver(), l.a("015k[ehekWgBeiegeledRgDeigjQjejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public int am() {
        try {
            return Settings.Secure.getInt(this.f13785a.getContentResolver(), l.a("024k=ehekFgNei8gfiefdg7edeiegeled5g;eigj=jejg"));
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    public Object an() {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int i;
        int iIntValue4;
        int iIntValue5;
        int i2;
        Object systemServiceSafe;
        HashMap map = null;
        if (com.mob.commons.d.h()) {
            Object objInvokeInstanceMethodNoThrow = CSCenter.getInstance().isCellLocationDataEnable() ? (!DH.SyncMtd.checkPermission(l.a("041efLedekelejedemKkgBekegejgjgjejel7fLemgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("005kiWelMfg"))) == null) ? null : ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("015(fk^gjPfeSghh:gfelQdej,ejelLf"), null, new Object[0]) : CSCenter.getInstance().getCellLocation();
            if (objInvokeInstanceMethodNoThrow != null) {
                map = new HashMap();
                int i3 = -1;
                if (l.a("016LfeedegYe%fe,ghh9gfelSdejRejelPf").equals(objInvokeInstanceMethodNoThrow.getClass().getSimpleName())) {
                    map.put(l.a("016XfeedegQeJfeZghh7gfel*dej9ejelWf"), 1);
                    int iIntValue6 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("022CfkTgjUgk eTgj6gUfmWjej!ejelJf>gf<ej*ej j%ehed)g"), -1, new Object[0]), -1)).intValue();
                    int iIntValue7 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("023Ffk:gjTgkGe9gjQg!fmSjej ejel,f$gfel!f1fkej+j;ehed5g"), -1, new Object[0]), -1)).intValue();
                    iIntValue4 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("016=fk1gjUgk7e$gj1gTfm9jejVejel1f3ffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue5 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("0115fkHgjHfmfdgjUjg$egffed"), -1, new Object[0]), -1)).intValue();
                    iIntValue3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("012KfkBgj6fh^gjJghelekfiffed"), -1, new Object[0]), -1)).intValue();
                    i2 = iIntValue7;
                    iIntValue2 = -1;
                    i = iIntValue6;
                    iIntValue = -1;
                } else {
                    map.put(l.a("016$feedeg8eSfe2ghh2gfelCdej!ejelOf"), -1);
                    iIntValue = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("006 fkYgj[hmgj;d"), -1, new Object[0]), -1)).intValue();
                    int iIntValue8 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("006$fk(gj[gfGed"), -1, new Object[0]), -1)).intValue();
                    iIntValue2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethodNoThrow(objInvokeInstanceMethodNoThrow, l.a("0068fkOgj'feejed"), -1, new Object[0]), -1)).intValue();
                    i3 = iIntValue8;
                    iIntValue3 = -1;
                    i = -1;
                    iIntValue4 = -1;
                    iIntValue5 = -1;
                    i2 = -1;
                }
                map.put(l.a("003hed"), Integer.valueOf(i3));
                map.put(l.a("004dghh"), Integer.valueOf(iIntValue2));
                map.put(l.a("003k[gj6d"), Integer.valueOf(iIntValue));
                map.put(l.a("0033ggejed"), Integer.valueOf(iIntValue4));
                map.put(l.a("003)gjejed"), Integer.valueOf(iIntValue5));
                map.put(l.a("003f<ejed"), Integer.valueOf(iIntValue3));
                map.put(l.a("003hej"), Integer.valueOf(i));
                map.put(l.a("003hLel=f"), Integer.valueOf(i2));
            }
        }
        return map;
    }

    public String ao() {
        LocaleList localeList;
        Locale locale;
        if (Build.VERSION.SDK_INT < 33 || (localeList = (LocaleList) ReflectHelper.invokeInstanceMethodNoThrow(DH.SyncMtd.getSystemServiceSafe("locale"), "getApplicationLocales", null, new Object[0])) == null || localeList.isEmpty() || (locale = localeList.get(0)) == null) {
            return null;
        }
        return locale.getLanguage();
    }

    public int ap() {
        if (Build.VERSION.SDK_INT < 34) {
            return 0;
        }
        try {
            return ((Integer) ReflectHelper.invokeInstanceMethod(this.f13785a.getSystemService(Class.forName("android.app.GrammaticalInflectionManager")), "getApplicationGrammaticalGender", new Object[0])).intValue();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public boolean aq() {
        String strSubstring;
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(l.a("006mk-ekelGdm") + Process.myPid() + l.a("007m.gj*jej%ehgj"), "r");
            strSubstring = "0";
            while (true) {
                try {
                    String line = randomAccessFile2.readLine();
                    if (line == null) {
                        break;
                    }
                    String strReplace = line.trim().replace("\t", "").trim().replace(" ", "");
                    if (strReplace.contains(l.a("010Ogdek*edgCekhmejed4l"))) {
                        strSubstring = strReplace.substring(10);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    try {
                        MobLog.getInstance().d(th);
                        v.a(randomAccessFile);
                    } catch (Throwable th2) {
                        v.a(randomAccessFile);
                        throw th2;
                    }
                }
            }
            v.a(randomAccessFile2);
        } catch (Throwable th3) {
            th = th3;
            strSubstring = "0";
        }
        if (TextUtils.isEmpty(strSubstring) || TextUtils.equals("0", strSubstring)) {
            return false;
        }
        return g(strSubstring);
    }

    public ArrayList<HashMap<String, Object>> ar() {
        List<CellInfo> allCellInfo;
        Object systemServiceSafe;
        int i = Build.VERSION.SDK_INT;
        ArrayList<HashMap<String, Object>> arrayList = null;
        if (com.mob.commons.d.h()) {
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                MobLog.getInstance().d("gtci: direct", new Object[0]);
                allCellInfo = (((i >= 29 || !DH.SyncMtd.checkPermission(l.a("041efMedekelejedemIkg2ekegejgjgjejelUf!emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh"))) && (i < 29 || !DH.SyncMtd.checkPermission(l.a("039ef0edekelejedemAkg@ekegejgjgjejelOfEemgefefehjfmfmeihdfffhhjeigfhifegegdffhifh")))) || (systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("005ki2el4fg"))) == null) ? null : (List) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, "getAllCellInfo", null, new Object[0]);
            } else {
                MobLog.getInstance().d("gtci: mcc", new Object[0]);
                allCellInfo = CSCenter.getInstance().getAllCellInfo();
            }
            if (allCellInfo != null && !allCellInfo.isEmpty()) {
                arrayList = new ArrayList<>();
                for (CellInfo cellInfo : allCellInfo) {
                    if (b.a.a(cellInfo)) {
                        arrayList.add(a(cellInfo));
                    }
                }
                if (arrayList.isEmpty()) {
                    arrayList.add(a(allCellInfo.get(0)));
                }
            }
        }
        return arrayList;
    }

    public boolean as() {
        return aB() || aq();
    }

    public String b() {
        String str = Build.MODEL;
        return !TextUtils.isEmpty(str) ? str.trim() : str;
    }

    public String c() {
        return Build.MANUFACTURER;
    }

    public String d() {
        try {
            String str = c.a(this.f13785a).d().l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + f() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + c() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + k();
            String strA = a(false);
            if (strA == null) {
                strA = "";
            } else if (strA.length() > 16) {
                strA = strA.substring(0, 16);
            }
            return Data.Base64AES(str, strA);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return "";
        }
    }

    public String e() {
        return c.a(this.f13785a).d().l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + f() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + c() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + l() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + k();
    }

    public int f() {
        return Build.VERSION.SDK_INT;
    }

    public String g() {
        return Build.VERSION.RELEASE;
    }

    public String h() {
        return Locale.getDefault().getLanguage();
    }

    public String i() {
        return this.f13785a.getResources().getConfiguration().locale.getLanguage();
    }

    public String j() {
        return Locale.getDefault().getCountry();
    }

    public String k() {
        int[] screenSize = ResHelper.getScreenSize(this.f13785a);
        if (this.f13785a.getResources().getConfiguration().orientation == 1) {
            return screenSize[0] + "x" + screenSize[1];
        }
        return screenSize[1] + "x" + screenSize[0];
    }

    public String l() {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("005kiLel=fg"));
        if (systemServiceSafe == null || !com.mob.commons.d.i()) {
            return "-1";
        }
        String simOperator = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("014EfkNgjEfmejeghi'kgPek@ej3elek"), null, new Object[0]) : CSCenter.getInstance().getSimOperator();
        return TextUtils.isEmpty(simOperator) ? "-1" : simOperator;
    }

    public String m() {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("005kiLel6fg"));
        if (systemServiceSafe == null || !com.mob.commons.d.i()) {
            return null;
        }
        String simOperatorName = CSCenter.getInstance().isPhoneStateDataEnable() ? (String) ReflectHelper.invokeInstanceMethodNoThrow(systemServiceSafe, l.a("018@fkUgjTfmejeghi<kgCek-ejLelekfh e6egVg"), null, new Object[0]) : CSCenter.getInstance().getSimOperatorName();
        if (TextUtils.isEmpty(simOperatorName)) {
            return null;
        }
        return simOperatorName;
    }

    public String n() {
        return NtFetcher.getInstance(this.f13785a).getNtType();
    }

    public String o() {
        return this.f13785a.getPackageName();
    }

    public String p() {
        try {
            ApplicationInfo applicationInfoAk = c.a(this.f13785a).d().ak();
            String packageName = DH.SyncMtd.getPackageName();
            String strB = com.mob.tools.c.b(applicationInfoAk, packageName);
            if (strB != null) {
                if (Build.VERSION.SDK_INT < 25 || strB.endsWith(SentryOptions.DEFAULT_PROPAGATION_TARGETS)) {
                    return strB;
                }
                ReflectHelper.importClassNoThrow(strB, null);
            }
            int iC = com.mob.tools.c.c(applicationInfoAk, packageName);
            return iC > 0 ? this.f13785a.getString(iC) : String.valueOf(com.mob.tools.c.d(applicationInfoAk, packageName));
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return "";
        }
    }

    public int q() {
        try {
            int iIntValue = ((Integer) MobMeta.get(null, l.a("011-eeEgPekgjejelIfJfeeled@g"), Integer.class, 0)).intValue();
            if (iIntValue > 0) {
                return iIntValue;
            }
            Object objB = c.a(this.f13785a).d().b(false, 0, o(), 0);
            return Build.VERSION.SDK_INT >= 28 ? (int) com.mob.tools.c.g(objB, DH.SyncMtd.getPackageName()) : com.mob.tools.c.f(objB, DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return 0;
        }
    }

    public String r() {
        try {
            String str = (String) MobMeta.get(null, l.a("011:ee?gEekgjejelTfBfhUeUeg.g"), String.class, null);
            return !TextUtils.isEmpty(str) ? str : com.mob.tools.c.c(c.a(this.f13785a).d().b(false, 0, o(), 0), DH.SyncMtd.getPackageName());
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return "1.0";
        }
    }

    public ArrayList<HashMap<String, String>> s() {
        if (!CSCenter.getInstance().isAppListDataEnable()) {
            List<PackageInfo> packageInfos = CSCenter.getInstance().getPackageInfos();
            if (packageInfos == null || packageInfos.isEmpty()) {
                return new ArrayList<>();
            }
            HashMap<String, Object> map = new HashMap<>();
            for (PackageInfo packageInfo : packageInfos) {
                map.put(packageInfo.packageName, packageInfo);
            }
            return a(map);
        }
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (Build.VERSION.SDK_INT <= 25) {
                return a(ay());
            }
            ArrayList arrayList2 = (ArrayList) com.mob.commons.b.a(l.a("004ehQel4h"), (Object) null);
            if (arrayList2 == null || arrayList2.size() == 0) {
                arrayList2 = new ArrayList(Arrays.asList("1", "2"));
            }
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList = b(Integer.parseInt(String.valueOf(arrayList2.get(i))));
                if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 1) {
                    return arrayList;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return new ArrayList<>();
        }
    }

    public String t() {
        return (Build.VERSION.SDK_INT < 29 || c.a(this.f13785a).d().ak().targetSdkVersion < 29 || !"mounted".equals(Environment.getExternalStorageState())) ? this.f13785a.getFilesDir().getAbsolutePath() : this.f13785a.getExternalFilesDir(null).getAbsolutePath();
    }

    public String u() throws Throwable {
        return null;
    }

    public ArrayList<HashMap<String, Object>> v() {
        if (!com.mob.commons.d.h()) {
            return null;
        }
        try {
            if (!d(l.a("041efQedekelejedemCkgMekegejgjgjejelMf%emgefefehjfmfmeifehigehkfmhjeigfhifegegdffhifh")) || P()) {
                return null;
            }
            List arrayList = new ArrayList();
            if (CSCenter.getInstance().isCellLocationDataEnable()) {
                Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("005kiZel9fg"));
                if (systemServiceSafe != null) {
                    arrayList = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, l.a("022;fkWgjJfhUg3ejfkAi-ggelekej,f$fkfeAghhNff_f9fgel"), new Object[0]);
                }
            } else {
                List<NeighboringCellInfo> neighboringCellInfo = CSCenter.getInstance().getNeighboringCellInfo();
                if (neighboringCellInfo != null && !neighboringCellInfo.isEmpty()) {
                    arrayList.addAll(neighboringCellInfo);
                }
            }
            if (arrayList == null || arrayList.size() <= 0) {
                return null;
            }
            ArrayList<HashMap<String, Object>> arrayList2 = new ArrayList<>();
            for (Object obj : arrayList) {
                int iIntValue = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, l.a("006SfkJgj%feejed"), new Object[0]), -1)).intValue();
                int iIntValue2 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, l.a("0062fkAgjNgf ed"), new Object[0]), -1)).intValue();
                int iIntValue3 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, l.a("0076fk:gj(hkgjgjej"), new Object[0]), -1)).intValue();
                int iIntValue4 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, l.a("006,fk7gjRhmgjSd"), new Object[0]), -1)).intValue();
                int iIntValue5 = ((Integer) ResHelper.forceCast(ReflectHelper.invokeInstanceMethod(obj, l.a("0142fk*gj2fh$gj'ghelekfigdfd!kg"), new Object[0]), -1)).intValue();
                if (iIntValue != -1 && iIntValue2 != -1) {
                    HashMap<String, Object> map = new HashMap<>();
                    map.put(l.a("004dghh"), Integer.valueOf(iIntValue));
                    map.put(l.a("003hed"), Integer.valueOf(iIntValue2));
                    map.put(l.a("004Aekgjgjej"), Integer.valueOf(iIntValue3));
                    map.put(l.a("003kYgj3d"), Integer.valueOf(iIntValue4));
                    map.put(l.a("011fgjOghelekfigdfdTkg"), Integer.valueOf(iIntValue5));
                    arrayList2.add(map);
                }
            }
            if (arrayList2.size() > 0) {
                return arrayList2;
            }
            return null;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public String w() {
        String strA = l.a("009^flfhgmhjhdfffhhjgm");
        UiModeManager uiModeManager = (UiModeManager) DH.SyncMtd.getSystemServiceSafe("uimode");
        if (uiModeManager == null) {
            return strA;
        }
        switch (uiModeManager.getCurrentModeType()) {
            case 1:
                return l.a("005Vfhhieiflff");
            case 2:
                return l.a("004Zgmhjfmjd");
            case 3:
                return l.a("0037fegehk");
            case 4:
                return l.a("010]gdhjgfhjhlfffmffhifh");
            case 5:
                return l.a("009Fgehmhmgfffgefhfehj");
            case 6:
                return l.a("005=hggegdfegl");
            case 7:
                return l.a("009Bhlhkglhjgegmfmhjgd");
            default:
                return l.a("0093flfhgmhjhdfffhhjgm");
        }
    }

    public HashMap<String, Object> y() {
        Object connectionInfo;
        if (com.mob.commons.d.c()) {
            try {
                if (d(l.a("036ef%edekelejedemPkg2ekegejgjgjejelVfTemgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("004Cghejfgej"));
                        connectionInfo = systemServiceSafe != null ? ReflectHelper.invokeInstanceMethod(systemServiceSafe, l.a("017$fk7gjKfeel-ffgdj^ejel3fKff;f1fgel"), new Object[0]) : null;
                    } else {
                        connectionInfo = CSCenter.getInstance().getConnectionInfo();
                    }
                    if (connectionInfo != null) {
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("bsmt", (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, l.a("0085fk9gjJgkfmfmffgm"), null, new Object[0]));
                        String str = (String) ReflectHelper.invokeInstanceMethodNoThrow(connectionInfo, l.a("007;fk6gj9fmfmffgm"), null, new Object[0]);
                        map.put("ssmt", str == null ? null : str.replace("\"", ""));
                        try {
                            map.put(l.a("006i1ejededSgf"), Boolean.valueOf(((Boolean) ReflectHelper.invokeInstanceMethod(connectionInfo, l.a("013Zfk:gj3glejeded3gf%fmfmffgm"), new Object[0])).booleanValue()));
                        } catch (Throwable unused) {
                        }
                        try {
                            map.put("spmt", Integer.valueOf(((Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, l.a("012:fk8gjMgfej%f_fifm*kgg7ed"), new Object[0])).intValue()));
                        } catch (Throwable unused2) {
                        }
                        try {
                            map.put(l.a("009fgjIghelekfiffed"), Integer.valueOf(((Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, l.a("012!fkZgj]fh5gjUghelekfiffed"), new Object[0])).intValue()));
                        } catch (Throwable unused3) {
                        }
                        try {
                            map.put(l.a("005hgAee]gh"), Integer.valueOf(((Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, l.a("007(fk1gj$hkgjgjej"), new Object[0])).intValue()));
                        } catch (Throwable unused4) {
                        }
                        try {
                            map.put(l.a("009;fgekQg*efehNgfd%fd"), Integer.valueOf(((Integer) ReflectHelper.invokeInstanceMethod(connectionInfo, l.a("012;fkDgjPhdek9g-efeh,gfdCfd"), new Object[0])).intValue()));
                        } catch (Throwable unused5) {
                        }
                        return map;
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return null;
    }

    public ArrayList<HashMap<String, Object>> z() {
        List list;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (com.mob.commons.d.d()) {
            try {
                if (d(l.a("036ef@edekelejedem(kg(ekegejgjgjejel.fKemgefefehjfmfmeihgffhdffeifmgdgegdhj"))) {
                    if (CSCenter.getInstance().isWifiDataEnable()) {
                        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe(l.a("004Sghejfgej"));
                        if (systemServiceSafe == null) {
                            return null;
                        }
                        list = (List) ReflectHelper.invokeInstanceMethod(systemServiceSafe, l.a("0145fkTgjIfm7def;hkEg)gjehThjBgj"), new Object[0]);
                    } else {
                        List<ScanResult> wifiScanResults = CSCenter.getInstance().getWifiScanResults();
                        if (wifiScanResults != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(wifiScanResults);
                            list = arrayList;
                        } else {
                            list = null;
                        }
                    }
                    if (list == null) {
                        return null;
                    }
                    if (Build.VERSION.SDK_INT > 27) {
                        strArrSplit = l.a("086*fmfmffgmkigkfmfmffgmkiWdeke^ggejHhHej%j6ejDgHgjkiThg>ee+ghRkifgek)gPefehYgfdVfdki9dieffghJhgejed-jiAki%dgfjgVekhdekSgXefgikiXdgfjg'ekhdekBg5efigkiIj^ejeg7gHgj,jeSegMk").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        strArrSplit2 = l.a("031;ee0gf?eh g0fh.e;eg[g7kijgelKkgYek3ej@elekhdekej@gfBedUhUfdfhReFeg[g").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    } else {
                        strArrSplit = "SSID,BSSID,hessid,anqpDomainId,capabilities,level,frequency,channelWidth,centerFreq0,centerFreq1,timestamp,seen,isAutoJoinCandidate,numIpConfigFailures,blackListTimestamp,untrusted,numConnection,numUsage,distanceCm,distanceSdCm,flags".split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        strArrSplit2 = l.a("0396ghejfgejfmgjejedkieeRgf eh9gTfh9e%eg_gZkielEkg?ek0ej7elekhdekej9gf;edJhOfdfh(ePegFg").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    ArrayList<HashMap<String, Object>> arrayList2 = new ArrayList<>();
                    for (Object obj : list) {
                        HashMap<String, Object> map = new HashMap<>();
                        int length = strArrSplit.length;
                        String str = null;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            String strTrim = strArrSplit[i].trim();
                            if (l.a("004^fmfmffgm").equals(strTrim)) {
                                str = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                if (TextUtils.isEmpty(str)) {
                                    break;
                                }
                                map.put(strTrim, str);
                                i++;
                            } else {
                                if (l.a("012deke]ggejOh,ej:j1ej>g^gj").equals(strTrim)) {
                                    String str2 = (String) ReflectHelper.getInstanceField(obj, strTrim, null);
                                    if (str2 != null && str2.contains("[IBSS]")) {
                                        str = null;
                                        break;
                                    }
                                    map.put(strTrim, str2);
                                } else {
                                    map.put(strTrim, ReflectHelper.getInstanceField(obj, strTrim, null));
                                }
                                i++;
                            }
                        }
                        if (!TextUtils.isEmpty(str)) {
                            for (String str3 : strArrSplit2) {
                                try {
                                    String strTrim2 = str3.trim();
                                    Object instanceField = ReflectHelper.getInstanceField(obj, strTrim2);
                                    map.put(strTrim2, instanceField == null ? null : instanceField.toString());
                                } catch (Throwable unused) {
                                }
                            }
                            try {
                                map.put(l.a("021Qejgjiegiifigigid d]hkgdgdhkQgZgjEkRel8f^edXg3ek"), ReflectHelper.invokeInstanceMethod(obj, l.a("018:ejgjiegiifigigegKd)hkJg1gj[k:el5fMed2gVek"), new Object[0]));
                            } catch (Throwable unused2) {
                            }
                            try {
                                if (Build.VERSION.SDK_INT < 28) {
                                    List list2 = (List) ReflectHelper.getInstanceField(obj, l.a("009ef7ef1k<gfej6fgBgj"));
                                    map.put(l.a("009ef=efNk<gfej<fgMgj"), list2 == null ? null : new ArrayList(list2));
                                }
                            } catch (Throwable unused3) {
                            }
                            arrayList2.add(map);
                        }
                    }
                    return arrayList2;
                }
            } catch (Throwable th) {
                MobLog.getInstance().w(th);
            }
        }
        return null;
    }

    private void f(String str) {
        FileOutputStream fileOutputStream;
        File cacheRootFile = ResHelper.getCacheRootFile(this.f13785a, l.a("003;emedfi"));
        if (cacheRootFile != null && cacheRootFile.exists()) {
            cacheRootFile.delete();
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(cacheRootFile);
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(fileOutputStream);
                try {
                    objectOutputStream2.writeObject(str.toCharArray());
                    objectOutputStream2.flush();
                    v.a(objectOutputStream2, fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream = objectOutputStream2;
                    try {
                        MobLog.getInstance().d(th);
                        v.a(objectOutputStream, fileOutputStream);
                    } catch (Throwable th2) {
                        v.a(objectOutputStream, fileOutputStream);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00af A[Catch: all -> 0x00b8, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x00b8, blocks: (B:28:0x0085, B:40:0x00af), top: B:50:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(String str) {
        Object objC;
        InputStream inputStream;
        Closeable closeable;
        boolean z;
        Closeable closeable2;
        BufferedReader bufferedReader = null;
        try {
            try {
                objC = v.c(l.a("002k8gj"));
            } catch (Throwable unused) {
            }
            try {
                inputStream = (InputStream) ReflectHelper.invokeInstanceMethod(objC, l.a("014Jfk^gj-ffBfk2ehJj(fm-jVek5ge^eg"), new Object[0]);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "utf-8");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                        try {
                            Pattern patternCompile = Pattern.compile("^\\s*(\\S+)\\s+(\\d+)\\s+(\\d+)\\s+\\S+\\s+\\S+\\s+\\S+\\s+(\\d+)\\s+(\\w)\\s+(.+)$");
                            z = true;
                            while (true) {
                                try {
                                    String line = bufferedReader2.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    Matcher matcher = patternCompile.matcher(line);
                                    if (matcher.matches()) {
                                        String strGroup = matcher.group(2);
                                        String strGroup2 = matcher.group(3);
                                        String strGroup3 = matcher.group(6);
                                        String packageName = DH.SyncMtd.getPackageName();
                                        if ((TextUtils.equals(packageName, strGroup3) && (TextUtils.equals(strGroup, str) || TextUtils.equals(strGroup2, str))) || (strGroup3 != null && strGroup3.contains(packageName) && TextUtils.equals(str, strGroup))) {
                                            z = false;
                                        }
                                    }
                                } catch (Throwable unused2) {
                                    bufferedReader = bufferedReader2;
                                    closeable2 = inputStreamReader;
                                    v.a(bufferedReader, closeable2, inputStream);
                                    if (objC != null) {
                                    }
                                    return z;
                                }
                            }
                            v.a(bufferedReader2, inputStreamReader, inputStream);
                        } catch (Throwable unused3) {
                            bufferedReader = bufferedReader2;
                            closeable = inputStreamReader;
                            z = true;
                            closeable2 = closeable;
                            v.a(bufferedReader, closeable2, inputStream);
                            if (objC != null) {
                                ReflectHelper.invokeInstanceMethod(objC, l.a("007Ved+gYgj j8ekelfd"), new Object[0]);
                            }
                            return z;
                        }
                    } catch (Throwable unused4) {
                        closeable = inputStreamReader;
                    }
                } catch (Throwable unused5) {
                    closeable = null;
                }
            } catch (Throwable unused6) {
                inputStream = null;
                closeable = inputStream;
                z = true;
                closeable2 = closeable;
                v.a(bufferedReader, closeable2, inputStream);
                if (objC != null) {
                }
                return z;
            }
        } catch (Throwable unused7) {
            objC = null;
            inputStream = null;
        }
        if (objC != null) {
            ReflectHelper.invokeInstanceMethod(objC, l.a("007Ved+gYgj j8ekelfd"), new Object[0]);
        }
        return z;
    }

    public String c(String str) {
        ApplicationInfo applicationInfoA;
        CharSequence charSequenceG;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (TextUtils.isEmpty(str) || (applicationInfoA = c.a(this.f13785a).d().a(str, 1)) == null || (charSequenceG = com.mob.tools.c.g(applicationInfoA, str)) == null) {
                return null;
            }
            return charSequenceG.toString();
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }

    public boolean e(String str) {
        return c.a(this.f13785a).d().a(true, str, 0) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean a() {
        boolean z;
        String strD = v.d();
        if (strD == null || strD.length() != 5) {
            z = false;
        } else {
            if (strD.charAt(3) != '1') {
                if (strD.charAt(4) == '1') {
                }
            }
            z = true;
        }
        return z;
    }

    public String b(String str) {
        Object objA;
        Signature[] signatureArrB;
        try {
            if (str.equals(DH.SyncMtd.getPackageName())) {
                objA = c.a(this.f13785a).d().b(false, 0, str, 64);
            } else {
                objA = c.a(this.f13785a).d().a(false, 0, str, 64);
            }
            if (objA == null || (signatureArrB = com.mob.tools.c.b(objA, str)) == null || signatureArrB.length <= 0) {
                return null;
            }
            return Data.MD5(signatureArrB[0].toByteArray());
        } catch (Exception e) {
            MobLog.getInstance().w(e);
            return null;
        }
    }

    public String a(String str) {
        return e.a(this.f13785a).a(str);
    }

    public String a(boolean z) {
        String strAu = au();
        if (!z && (TextUtils.isEmpty(strAu) || strAu.length() < 40)) {
            strAu = at();
        }
        if (!TextUtils.isEmpty(strAu) && strAu.length() >= 40) {
            return strAu.trim();
        }
        String strAw = aw();
        if (!TextUtils.isEmpty(strAw) && strAw.length() >= 40) {
            return strAw.trim();
        }
        if (TextUtils.isEmpty(strAw) || strAw.length() < 40) {
            strAw = a(40);
        }
        if (strAw == null) {
            return strAw;
        }
        String strTrim = strAw.trim();
        f(strTrim);
        return strTrim;
    }

    public boolean d(String str) throws Throwable {
        int iCheckPermission;
        if (Build.VERSION.SDK_INT >= 23) {
            ReflectHelper.importClassNoThrow(l.a("023ef=edekelejedem>d6el3fjgfj.emfeelGfjg[fj(j"), null);
            iCheckPermission = -1;
            Integer num = (Integer) ReflectHelper.invokeInstanceMethodNoThrow(this.f13785a, l.a("019digdIfifm,ghEfghm5g!ekegejgjgjejel,f"), -1, str);
            if (num != null) {
                iCheckPermission = num.intValue();
            }
        } else {
            iCheckPermission = this.f13785a.getPackageManager().checkPermission(str, o());
        }
        return iCheckPermission == 0;
    }

    private void b(HashMap<String, String> map) {
        if (map != null) {
            ResHelper.saveObjectToFile(ResHelper.getDataCacheFile(this.f13785a, l.a("004[em@efVgj")).getAbsolutePath(), map);
        }
    }

    private ArrayList<HashMap<String, String>> b(int i) {
        Set<String> setA;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        try {
            if (i == 1) {
                setA = j.a(this.f13785a, 1);
            } else if (i == 2) {
                setA = az();
            } else if (i == 3) {
                setA = ay();
            } else if (i != 4) {
                setA = i != 5 ? null : aA();
            } else {
                setA = j.a(this.f13785a, 4);
            }
            if (setA != null && !setA.isEmpty()) {
                arrayList = a(setA);
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
        MobLog.getInstance().d("DH PD: ap " + arrayList.size() + " tpe " + i, new Object[0]);
        return arrayList;
    }

    public String a(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis() ^ SystemClock.elapsedRealtime();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(jCurrentTimeMillis);
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < i; i2++) {
            if (l.a("004diePek").equalsIgnoreCase(l.a(secureRandom.nextInt(2) % 2 == 0 ? "004die%ek" : "003fPeheg"))) {
                stringBuffer.insert(i2 + 1, (char) (secureRandom.nextInt(26) + 97));
            } else {
                stringBuffer.insert(stringBuffer.length(), secureRandom.nextInt(10));
            }
        }
        return stringBuffer.toString().substring(0, 40);
    }

    private int b(Context context) {
        String strY = Y();
        if (TextUtils.isEmpty(strY)) {
            return -1;
        }
        return strY.equals(com.mob.tools.c.f(c.a(context).d().a(o(), 0), o())) ? 1 : 0;
    }

    private HashMap<String, Object> a(File file) {
        return a(c.a(this.f13785a).d().l(), ResHelper.readFromFileNoCompress(file));
    }

    private HashMap<String, Object> a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return new HashMap<>();
        }
    }

    public ArrayList<HashMap<String, String>> a(ArrayList<HashMap<String, String>> arrayList, int i) {
        try {
            MobLog.getInstance().d("DH PD: fabt " + i, new Object[0]);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            ArrayList<HashMap<String, String>> arrayList2 = new ArrayList<>();
            for (HashMap<String, String> map : arrayList) {
                boolean zEquals = TextUtils.equals("1", map.get(l.a("005Mejgjgjfdgj")));
                if (i != 1 || !zEquals) {
                    if (i != 2 || zEquals) {
                        HashMap<String, String> map2 = new HashMap<>(map);
                        map2.remove(l.a("0057ejgjgjfdgj"));
                        arrayList2.add(map2);
                    }
                }
            }
            return arrayList2;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return null;
        }
    }

    private ArrayList<HashMap<String, String>> a(Set<String> set) {
        if (com.mob.commons.d.b() && set != null && !set.isEmpty()) {
            HashMap<String, Object> map = new HashMap<>();
            for (String str : set) {
                map.put(str, c.a(this.f13785a).d().b(true, 0, str, 0));
            }
            if (!map.isEmpty()) {
                return a(map);
            }
        }
        return new ArrayList<>();
    }

    public ArrayList<HashMap<String, String>> a(HashMap<String, Object> map) {
        String string;
        ArrayList<HashMap<String, String>> arrayList = new ArrayList<>();
        if (com.mob.commons.d.b()) {
            try {
                PackageManager packageManager = this.f13785a.getPackageManager();
                HashMap<String, String> mapAx = ax();
                if (map != null && !map.isEmpty()) {
                    boolean z = false;
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            HashMap<String, String> map2 = new HashMap<>();
                            ApplicationInfo applicationInfoA = com.mob.tools.c.a(value, key);
                            if (applicationInfoA != null) {
                                String str = "1";
                                if (a(applicationInfoA)) {
                                    map2.put(l.a("005_ejgjgjfdgj"), "1");
                                } else {
                                    map2.put(l.a("005>ejgjgjfdgj"), "0");
                                }
                                map2.put(l.a("003kYfifk"), key);
                                CharSequence text = null;
                                if (mapAx != null) {
                                    string = mapAx.get(Data.MD5(key));
                                } else {
                                    mapAx = new HashMap<>();
                                    string = null;
                                }
                                if (TextUtils.isEmpty(string)) {
                                    try {
                                        try {
                                            text = com.mob.tools.c.g(applicationInfoA, key);
                                        } catch (Throwable unused) {
                                        }
                                    } catch (Throwable unused2) {
                                        int iC = com.mob.tools.c.c(applicationInfoA, key);
                                        if (iC > 0) {
                                            text = packageManager.getText(key, iC, applicationInfoA);
                                        }
                                    }
                                    string = text == null ? key : text.toString();
                                    mapAx.put(Data.MD5(key), string);
                                    z = true;
                                }
                                map2.put(l.a("004feWeg;g"), string);
                                map2.put(l.a("0074ee@g+ekgjejel-f"), com.mob.tools.c.c(value, key));
                                String strA = l.a("006gfe9gg_hg");
                                if (!com.mob.tools.c.e(applicationInfoA, key)) {
                                    str = "0";
                                }
                                map2.put(strA, str);
                                map2.put(l.a("016(fgejekgjRjLff^f^gjZjehh_gdejeg:g"), String.valueOf(com.mob.tools.c.d(value, key)));
                                map2.put(l.a("014heKgj(j;flZk<ed)ejgRgdejeg_g"), String.valueOf(com.mob.tools.c.e(value, key)));
                                arrayList.add(map2);
                            }
                        }
                    }
                    if (z) {
                        b(mapAx);
                    }
                }
            } catch (Throwable th) {
                MobLog.getInstance().d(th);
            }
        }
        return arrayList;
    }

    private boolean a(ApplicationInfo applicationInfo) {
        int i = applicationInfo.flags;
        return ((i & 1) == 1) || ((i & 128) != 0);
    }

    public List a(int i, int i2, boolean z, boolean z2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return com.mob.tools.utils.f.a().a(this.f13785a, i, i2, z, z2);
        }
        MobLog.getInstance().d("glctn can not be called from Main Thread", new Object[0]);
        return null;
    }

    public void a(final BlockingQueue<Boolean> blockingQueue) {
        if (com.mob.commons.d.d() && CSCenter.getInstance().isWifiDataEnable()) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.mob.tools.b.b.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    try {
                        v.a(this);
                        if (l.a("029efBedekelejedemHfgjKemghejfgejemfmfegefheihkhjfmflgfgdfm").equals(intent.getAction())) {
                            blockingQueue.put(Boolean.TRUE);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(l.a("029efNedekelejedem5fgjZemghejfgejemfmfegefheihkhjfmflgfgdfm"));
            v.a(broadcastReceiver, intentFilter);
        }
    }

    private HashMap<String, Object> a(Object obj) {
        long jX;
        String strV;
        String strW;
        int iR;
        int iT;
        int i;
        int iL;
        int i2;
        int i3;
        int i4;
        int iP;
        int i5;
        int iY;
        String str;
        StringBuilder sb;
        StringBuilder sb2;
        int i6 = Build.VERSION.SDK_INT;
        Object objG = b.a.g(obj);
        HashMap<String, Object> map = new HashMap<>();
        int i7 = -1;
        if (b.a.b(obj)) {
            strV = String.valueOf(b.a.h(objG));
            int i8 = b.a.i(objG);
            if (i8 < 10) {
                sb2 = new StringBuilder();
                sb2.append("0");
            } else {
                sb2 = new StringBuilder();
                sb2.append("");
            }
            sb2.append(i8);
            strW = sb2.toString();
            int iJ = b.a.j(objG);
            jX = b.a.k(objG);
            iL = b.a.l(objG);
            i7 = iJ;
            i2 = -1;
            i3 = -1;
            i4 = -1;
            iP = -1;
            i5 = 1;
        } else {
            if (b.a.c(obj)) {
                int iM = b.a.m(objG);
                int iN = b.a.n(objG);
                int iO = b.a.o(objG);
                iP = b.a.p(objG);
                jX = b.a.q(objG);
                iL = -1;
                i5 = 2;
                i = -1;
                iY = -1;
                i3 = iN;
                strW = null;
                i4 = iO;
                i2 = iM;
                strV = null;
            } else if (b.a.d(obj)) {
                strV = String.valueOf(b.a.h(objG));
                int i9 = b.a.i(objG);
                if (i9 < 10) {
                    sb = new StringBuilder();
                    sb.append("0");
                } else {
                    sb = new StringBuilder();
                    sb.append("");
                }
                sb.append(i9);
                strW = sb.toString();
                int iJ2 = b.a.j(objG);
                jX = b.a.k(objG);
                iL = b.a.l(objG);
                i7 = iJ2;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                iP = -1;
                i5 = 3;
            } else if (b.a.e(obj)) {
                strV = String.valueOf(b.a.h(objG));
                int i10 = b.a.i(objG);
                if (i10 < 10) {
                    str = "0" + i10;
                } else {
                    str = "" + i10;
                }
                int iR2 = b.a.r(objG);
                long jS = b.a.s(objG);
                int iT2 = b.a.t(objG);
                iY = i6 >= 24 ? b.a.u(objG) : -1;
                strW = str;
                i7 = iR2;
                jX = jS;
                i = iT2;
                iL = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                iP = -1;
                i5 = 4;
            } else {
                jX = -1;
                if (b.a.f(obj)) {
                    try {
                        strV = b.a.v(objG);
                        try {
                            strW = b.a.w(objG);
                            try {
                                iR = b.a.r(objG);
                                try {
                                    jX = b.a.x(objG);
                                    iT = b.a.t(objG);
                                } catch (Throwable th) {
                                    th = th;
                                    iT = -1;
                                    MobLog.getInstance().d(th);
                                    i7 = iR;
                                    i = iT;
                                    iL = -1;
                                    i2 = -1;
                                    i3 = -1;
                                    i4 = -1;
                                    iP = -1;
                                    i5 = -1;
                                    iY = -1;
                                    map.put(l.a("003hed"), Integer.valueOf(i7));
                                    map.put(l.a("004dghh"), Long.valueOf(jX));
                                    map.put(l.a("003kOgj6d"), Integer.valueOf(iL));
                                    map.put(l.a("003Agjejed"), Integer.valueOf(i2));
                                    map.put(l.a("003f8ejed"), Integer.valueOf(i3));
                                    map.put(l.a("003hej"), Integer.valueOf(i4));
                                    map.put(l.a("003hSelFf"), Integer.valueOf(iP));
                                    map.put("mcc", strV);
                                    map.put(DispatchConstants.MNC, strW);
                                    map.put(l.a("004j!fd>kg"), Integer.valueOf(i5));
                                    map.put("pci", Integer.valueOf(i));
                                    map.put("xarfcn", Integer.valueOf(iY));
                                    return map;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                iR = -1;
                                iT = -1;
                                MobLog.getInstance().d(th);
                                i7 = iR;
                                i = iT;
                                iL = -1;
                                i2 = -1;
                                i3 = -1;
                                i4 = -1;
                                iP = -1;
                                i5 = -1;
                                iY = -1;
                                map.put(l.a("003hed"), Integer.valueOf(i7));
                                map.put(l.a("004dghh"), Long.valueOf(jX));
                                map.put(l.a("003kOgj6d"), Integer.valueOf(iL));
                                map.put(l.a("003Agjejed"), Integer.valueOf(i2));
                                map.put(l.a("003f8ejed"), Integer.valueOf(i3));
                                map.put(l.a("003hej"), Integer.valueOf(i4));
                                map.put(l.a("003hSelFf"), Integer.valueOf(iP));
                                map.put("mcc", strV);
                                map.put(DispatchConstants.MNC, strW);
                                map.put(l.a("004j!fd>kg"), Integer.valueOf(i5));
                                map.put("pci", Integer.valueOf(i));
                                map.put("xarfcn", Integer.valueOf(iY));
                                return map;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            strW = null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        strV = null;
                        strW = null;
                    }
                    try {
                        iY = b.a.y(objG);
                        i7 = iR;
                        i = iT;
                        iL = -1;
                        i2 = -1;
                        i3 = -1;
                        i4 = -1;
                        iP = -1;
                        i5 = 5;
                    } catch (Throwable th5) {
                        th = th5;
                        MobLog.getInstance().d(th);
                        i7 = iR;
                        i = iT;
                        iL = -1;
                        i2 = -1;
                        i3 = -1;
                        i4 = -1;
                        iP = -1;
                        i5 = -1;
                        iY = -1;
                    }
                } else {
                    strV = null;
                    strW = null;
                    iL = -1;
                    i2 = -1;
                    i3 = -1;
                    i4 = -1;
                    iP = -1;
                    i5 = -1;
                }
            }
            map.put(l.a("003hed"), Integer.valueOf(i7));
            map.put(l.a("004dghh"), Long.valueOf(jX));
            map.put(l.a("003kOgj6d"), Integer.valueOf(iL));
            map.put(l.a("003Agjejed"), Integer.valueOf(i2));
            map.put(l.a("003f8ejed"), Integer.valueOf(i3));
            map.put(l.a("003hej"), Integer.valueOf(i4));
            map.put(l.a("003hSelFf"), Integer.valueOf(iP));
            map.put("mcc", strV);
            map.put(DispatchConstants.MNC, strW);
            map.put(l.a("004j!fd>kg"), Integer.valueOf(i5));
            map.put("pci", Integer.valueOf(i));
            map.put("xarfcn", Integer.valueOf(iY));
            return map;
        }
        i = -1;
        iY = -1;
        map.put(l.a("003hed"), Integer.valueOf(i7));
        map.put(l.a("004dghh"), Long.valueOf(jX));
        map.put(l.a("003kOgj6d"), Integer.valueOf(iL));
        map.put(l.a("003Agjejed"), Integer.valueOf(i2));
        map.put(l.a("003f8ejed"), Integer.valueOf(i3));
        map.put(l.a("003hej"), Integer.valueOf(i4));
        map.put(l.a("003hSelFf"), Integer.valueOf(iP));
        map.put("mcc", strV);
        map.put(DispatchConstants.MNC, strW);
        map.put(l.a("004j!fd>kg"), Integer.valueOf(i5));
        map.put("pci", Integer.valueOf(i));
        map.put("xarfcn", Integer.valueOf(iY));
        return map;
    }
}
