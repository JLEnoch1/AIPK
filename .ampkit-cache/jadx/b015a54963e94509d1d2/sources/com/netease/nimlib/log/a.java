package com.netease.nimlib.log;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.mapapi.http.HttpClient;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.n.b.i;
import com.netease.nimlib.n.e;
import com.netease.nimlib.o.ab;
import com.netease.nimlib.o.b.c;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.w;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.util.NIMUtil;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f15373a = false;

    public static String a(boolean z) {
        String str;
        if (f15373a) {
            return null;
        }
        f15373a = true;
        ArrayList arrayList = new ArrayList();
        String strB = b(z);
        if (TextUtils.isEmpty(strB)) {
            strB = c(z);
        }
        if (!TextUtils.isEmpty(strB) && new File(strB).exists()) {
            arrayList.add(strB);
        }
        com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_LOG;
        String strA = a(z, c.b("rts_net.log", bVar));
        if (!TextUtils.isEmpty(strA) && new File(strA).exists()) {
            arrayList.add(strA);
        }
        String strA2 = a(z, c.b("nrtc_engine.log", bVar));
        if (!TextUtils.isEmpty(strA2) && new File(strA2).exists()) {
            arrayList.add(strA2);
        }
        String strA3 = a(z, c.b("nrtc_detect.log", bVar));
        if (!TextUtils.isEmpty(strA3) && new File(strA3).exists()) {
            arrayList.add(strA3);
        }
        String strA4 = a(z, c.b("nrtc_sdk.log", bVar));
        if (!TextUtils.isEmpty(strA4) && new File(strA4).exists()) {
            arrayList.add(strA4);
        }
        a(c.b(bVar) + "high_available", arrayList);
        String str2 = "";
        String str3 = com.netease.nimlib.c.f() != null ? com.netease.nimlib.c.f().sdkStorageRootPath : "";
        String nimDefaultCacheDir = com.netease.nimlib.c.b() != null ? NIMUtil.getNimDefaultCacheDir(com.netease.nimlib.c.b()) : "";
        if (!TextUtils.isEmpty(str3)) {
            str2 = str3;
        } else if (!TextUtils.isEmpty(nimDefaultCacheDir)) {
            str2 = nimDefaultCacheDir;
        }
        if (!w.a((CharSequence) str2)) {
            if (str2.endsWith(HXBridgeUtil.SPLIT_MARK)) {
                str = str2 + "extra_log";
            } else {
                str = str2 + HXBridgeUtil.SPLIT_MARK + "extra_log";
            }
            a(str, arrayList);
        }
        String strB2 = b(str2, arrayList);
        if (z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                new File((String) it.next()).delete();
            }
        }
        f15373a = false;
        return strB2;
    }

    private static String b(String str, List<String> list) {
        String strA = c.a(w.b(), com.netease.nimlib.o.b.b.TYPE_LOG);
        try {
            ab.a(str, list, strA);
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("LogHelper", "zip or upload error", e);
        }
        return strA;
    }

    @Nullable
    private static String c(boolean z) {
        com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_LOG;
        String strB = c.b("nim_sdk.log", bVar);
        if (!z) {
            return strB;
        }
        if (TextUtils.isEmpty(strB)) {
            com.netease.nimlib.log.c.b.a.d("LogHelper", "get sdk log path error");
            return null;
        }
        return a(strB, c.a("sdk_" + System.currentTimeMillis() + "_nim.log", bVar), true);
    }

    private static String d() {
        long[] jArrE = e();
        long j = jArrE[0];
        long j2 = jArrE[1];
        if (j <= 0) {
            return HttpClient.ENDFLAG;
        }
        return String.format(Locale.US, "%.01f%% [%s]", Float.valueOf((j2 * 100.0f) / j), a(j));
    }

    @SuppressLint({"NewApi"})
    private static long[] e() {
        long[] jArr = new long[2];
        if ("mounted".equals(Environment.getExternalStorageState())) {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            long blockSizeLong = statFs.getBlockSizeLong();
            long blockCountLong = statFs.getBlockCountLong();
            long availableBlocksLong = statFs.getAvailableBlocksLong();
            jArr[0] = blockCountLong * blockSizeLong;
            jArr[1] = blockSizeLong * availableBlocksLong;
        }
        return jArr;
    }

    @Nullable
    private static String b(boolean z) throws Throwable {
        String strA = a();
        if (!z) {
            return strA;
        }
        if (TextUtils.isEmpty(strA)) {
            com.netease.nimlib.log.c.b.a.d("LogHelper", "get sdk mlog path error");
            return null;
        }
        return a(strA, c.a("sdk_" + System.currentTimeMillis() + "_nim.mlog", com.netease.nimlib.o.b.b.TYPE_LOG), true);
    }

    private static long c() {
        ActivityManager activityManager = (ActivityManager) com.netease.nimlib.c.b().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    private static String b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("   time: ", y.b());
        linkedHashMap.put(" device: ", com.netease.nimlib.p.a.a() + " " + com.netease.nimlib.p.a.b());
        linkedHashMap.put("android: ", Build.VERSION.RELEASE);
        linkedHashMap.put(" system: ", Build.DISPLAY);
        linkedHashMap.put("    ram: ", String.valueOf(c()));
        linkedHashMap.put("   disk: ", d());
        linkedHashMap.put("network: ", p.g(com.netease.nimlib.c.b()));
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (entry != null) {
                sb.append((String) entry.getKey());
                sb.append((String) entry.getValue());
                sb.append(System.getProperty("line.separator"));
            }
        }
        sb.append(System.getProperty("line.separator"));
        sb.append("========================");
        sb.append(System.getProperty("line.separator"));
        sb.append(System.getProperty("line.separator"));
        return sb.toString();
    }

    private static void a(String str, List<String> list) {
        File[] fileArrListFiles;
        if (w.a((CharSequence) str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || file.listFiles() == null || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            try {
                list.add(file2.getCanonicalPath());
                com.netease.nimlib.log.c.b.a.d("LogHelper", String.format("extra log: %s", file2.getName()));
            } catch (IOException e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("LogHelper", String.format("extra log: %s", file2.getName()), e);
            }
        }
    }

    private static String a(boolean z, String str) {
        if (!z) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.d("LogHelper", "get sdk log path error");
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            com.netease.nimlib.log.c.b.a.d("LogHelper", "sdk log not found , path : " + str);
            return null;
        }
        return a(str, c.a("sdk_" + System.currentTimeMillis() + HXBridgeUtil.UNDERLINE_STR + file.getName(), com.netease.nimlib.o.b.b.TYPE_LOG), false);
    }

    private static String a() throws Throwable {
        if (b.a()) {
            com.netease.nimlib.o.b.b bVar = com.netease.nimlib.o.b.b.TYPE_LOG;
            String strB = c.b("nim_sdk_ui.mlog", bVar);
            String strB2 = c.b("nim_sdk_push.mlog", bVar);
            String strA = c.a("nim_sdk.mlog", bVar);
            if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strA)) {
                if (TextUtils.isEmpty(strB2)) {
                    return strB;
                }
                com.netease.nimlib.log.d.a.a(strB, strB2, strA);
                return strA;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0089 A[Catch: IOException -> 0x008d, TRY_ENTER, TRY_LEAVE, TryCatch #9 {IOException -> 0x008d, blocks: (B:21:0x004b, B:44:0x0089), top: B:72:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x008e -> B:71:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String a(String str, String str2, boolean z) throws Throwable {
        FileReader fileReader;
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(str2);
                if (z) {
                    try {
                        fileWriter.write(b());
                    } catch (IOException e) {
                        e = e;
                        fileReader = null;
                        fileWriter2 = fileWriter;
                        try {
                            com.netease.nimlib.log.c.b.a.d("LogHelper", "prepare file to upload error");
                            e.a(i.kRead, str2, "LogHelper#tempLog exception = " + e);
                            if (fileWriter2 != null) {
                                try {
                                    fileWriter2.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (fileReader != null) {
                                fileReader.close();
                            }
                            return str2;
                        } catch (Throwable th) {
                            th = th;
                            if (fileWriter2 != null) {
                                try {
                                    fileWriter2.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                    throw th;
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                    throw th;
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = null;
                        fileWriter2 = fileWriter;
                        if (fileWriter2 != null) {
                        }
                        if (fileReader != null) {
                        }
                    }
                }
                fileReader = new FileReader(str);
            } catch (IOException e5) {
                e5.printStackTrace();
            }
            try {
                long length = new File(str).length();
                if (p.a(com.netease.nimlib.c.b()) != 1 && length > 8388608) {
                    fileReader.skip(length - 8388608);
                }
                char[] cArr = new char[4096];
                while (true) {
                    int i = fileReader.read(cArr);
                    if (i != -1) {
                        fileWriter.write(cArr, 0, i);
                    } else {
                        try {
                            break;
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                }
                fileWriter.close();
                fileReader.close();
            } catch (IOException e7) {
                e = e7;
                fileWriter2 = fileWriter;
                com.netease.nimlib.log.c.b.a.d("LogHelper", "prepare file to upload error");
                e.a(i.kRead, str2, "LogHelper#tempLog exception = " + e);
                if (fileWriter2 != null) {
                }
                if (fileReader != null) {
                }
                return str2;
            } catch (Throwable th3) {
                th = th3;
                fileWriter2 = fileWriter;
                if (fileWriter2 != null) {
                }
                if (fileReader != null) {
                }
            }
        } catch (IOException e8) {
            e = e8;
            fileReader = null;
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
        }
        return str2;
    }

    private static String a(long j) {
        return j >= 1073741824 ? String.format(Locale.US, "%.02f GB", Float.valueOf(j / 1.0737418E9f)) : j >= 1048576 ? String.format(Locale.US, "%.02f MB", Float.valueOf(j / 1048576.0f)) : String.format(Locale.US, "%.02f KB", Float.valueOf(j / 1024.0f));
    }
}
