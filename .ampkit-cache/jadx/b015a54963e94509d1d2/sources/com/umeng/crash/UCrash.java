package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.crash.f;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class UCrash {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f18848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h f18849b = new h();

    static g a() {
        return f18849b;
    }

    public static void addHeader(String str, String str2) {
        c cVarA = c.a();
        synchronized (cVarA.q) {
            cVarA.q.put(str, str2);
        }
    }

    public static void generateCustomLog(final String str, final boolean z) {
        if (f18848a) {
            b.a(new Runnable() { // from class: com.umeng.crash.UCrash.3
                /* JADX WARN: Removed duplicated region for block: B:42:0x00f5 A[Catch: Exception -> 0x0146, all -> 0x0164, TRY_LEAVE, TryCatch #3 {all -> 0x0164, blocks: (B:3:0x000e, B:5:0x001a, B:10:0x0030, B:40:0x00d2, B:42:0x00f5, B:47:0x0107, B:49:0x011f, B:50:0x0120, B:44:0x00fb, B:46:0x0102, B:29:0x00bc, B:53:0x0148, B:54:0x014b, B:55:0x014c, B:38:0x00c8), top: B:67:0x000e, inners: #4 }] */
                /* JADX WARN: Removed duplicated region for block: B:49:0x011f A[Catch: Exception -> 0x0146, all -> 0x0164, TryCatch #3 {all -> 0x0164, blocks: (B:3:0x000e, B:5:0x001a, B:10:0x0030, B:40:0x00d2, B:42:0x00f5, B:47:0x0107, B:49:0x011f, B:50:0x0120, B:44:0x00fb, B:46:0x0102, B:29:0x00bc, B:53:0x0148, B:54:0x014b, B:55:0x014c, B:38:0x00c8), top: B:67:0x000e, inners: #4 }] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x00fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String str2;
                    BufferedOutputStream bufferedOutputStream;
                    String string;
                    JSONObject jSONObject;
                    f.b bVar;
                    try {
                        Application application = c.a().f18863a;
                        if (!j.a(application)) {
                            Log.e("UCrash", "generate custom log over limit. config:" + c.a().o);
                            return;
                        }
                        a aVarA = a.a();
                        String str3 = str;
                        boolean z2 = z;
                        try {
                            bVar = aVarA.f18859a;
                            try {
                            } catch (Throwable th) {
                                th = th;
                                str2 = "cnt";
                                bufferedOutputStream = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            str2 = "cnt";
                        }
                        try {
                            if (bVar == null) {
                                UCrash.a().d("UCrash.Custom", "config null.");
                            } else {
                                f.a aVar = bVar.f18874a;
                                if (aVar == null) {
                                    UCrash.a().d("UCrash.Custom", "callback null.");
                                } else {
                                    try {
                                        if (bVar.q) {
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            c cVarA = c.a();
                                            String strA = k.a(jCurrentTimeMillis, "_exception.log");
                                            File file = new File(cVarA.f18865c, strA);
                                            str2 = "cnt";
                                            try {
                                                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file, false));
                                                try {
                                                    k.a(bufferedOutputStream, m.a("exception", jCurrentTimeMillis, strA));
                                                    k.a((OutputStream) bufferedOutputStream);
                                                    k.a(bufferedOutputStream, m.i());
                                                    k.a((OutputStream) bufferedOutputStream);
                                                    k.a(bufferedOutputStream, str3 + "\n");
                                                    if (z2) {
                                                        k.a((OutputStream) bufferedOutputStream);
                                                        k.a(bufferedOutputStream, m.c());
                                                    }
                                                    aVar.a("exception", bufferedOutputStream);
                                                    bufferedOutputStream.flush();
                                                    aVar.a("exception", file.getPath());
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    UCrash.a().a("UCrash.Custom", "custom log failed", th);
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                bufferedOutputStream = null;
                                            }
                                            SharedPreferences sharedPreferences = application.getSharedPreferences("um_crash_cfg", 0);
                                            string = sharedPreferences.getString("k_generate", null);
                                            UCrash.a().a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                            if (TextUtils.isEmpty(string)) {
                                                jSONObject = new JSONObject();
                                            } else {
                                                try {
                                                    jSONObject = new JSONObject(string);
                                                } catch (Exception unused) {
                                                    jSONObject = new JSONObject();
                                                }
                                            }
                                            long jOptLong = jSONObject.optLong("ts", 0L);
                                            String str4 = str2;
                                            int iOptInt = jSONObject.optInt(str4, 0);
                                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                                            int i = j.a(jCurrentTimeMillis2, jOptLong) ? 1 + iOptInt : 1;
                                            jSONObject.put("ts", jCurrentTimeMillis2);
                                            jSONObject.put(str4, i);
                                            sharedPreferences.edit().putString("k_generate", jSONObject.toString()).apply();
                                            UCrash.a().a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                            return;
                                        }
                                        UCrash.a().d("UCrash.Custom", "custom disabled");
                                        UCrash.a().a("UCrash.Custom", "custom log failed", th);
                                        SharedPreferences sharedPreferences2 = application.getSharedPreferences("um_crash_cfg", 0);
                                        string = sharedPreferences2.getString("k_generate", null);
                                        UCrash.a().a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                                        if (TextUtils.isEmpty(string)) {
                                        }
                                        long jOptLong2 = jSONObject.optLong("ts", 0L);
                                        String str42 = str2;
                                        int iOptInt2 = jSONObject.optInt(str42, 0);
                                        long jCurrentTimeMillis22 = System.currentTimeMillis();
                                        if (j.a(jCurrentTimeMillis22, jOptLong2)) {
                                        }
                                        jSONObject.put("ts", jCurrentTimeMillis22);
                                        jSONObject.put(str42, i);
                                        sharedPreferences2.edit().putString("k_generate", jSONObject.toString()).apply();
                                        UCrash.a().a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                                        return;
                                    } finally {
                                        k.a((Closeable) bufferedOutputStream);
                                    }
                                    bufferedOutputStream = null;
                                }
                            }
                            SharedPreferences sharedPreferences22 = application.getSharedPreferences("um_crash_cfg", 0);
                            string = sharedPreferences22.getString("k_generate", null);
                            UCrash.a().a("UCrash", "get generate cfg: ".concat(String.valueOf(string)));
                            if (TextUtils.isEmpty(string)) {
                            }
                            long jOptLong22 = jSONObject.optLong("ts", 0L);
                            String str422 = str2;
                            int iOptInt22 = jSONObject.optInt(str422, 0);
                            long jCurrentTimeMillis222 = System.currentTimeMillis();
                            if (j.a(jCurrentTimeMillis222, jOptLong22)) {
                            }
                            jSONObject.put("ts", jCurrentTimeMillis222);
                            jSONObject.put(str422, i);
                            sharedPreferences22.edit().putString("k_generate", jSONObject.toString()).apply();
                            UCrash.a().a("UCrash", "save generate cfg: ".concat(String.valueOf(jSONObject)));
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                        k.a((Closeable) null);
                        str2 = "cnt";
                    } catch (Throwable th5) {
                        UCrash.a().a("UCrash", "generate custom log failed", th5);
                    }
                }
            });
        } else {
            Log.e("UCrash", "please call init first.");
        }
    }

    public static synchronized void init(final Context context, final UCrashConfig uCrashConfig) {
        if (f18848a) {
            f18849b.c("UCrash", "init: skipped. already initialized.");
            return;
        }
        if (context == null || uCrashConfig == null) {
            return;
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        f.a aVar = new f.a() { // from class: com.umeng.crash.UCrash.1
            @Override // com.umeng.crash.f.a
            public final void a(String str, OutputStream outputStream) throws IOException {
                Map<String, String> extras;
                UCrashCallback uCrashCallback = uCrashConfig.callback;
                if (uCrashCallback == null || (extras = uCrashCallback.getExtras(str)) == null || extras.isEmpty()) {
                    return;
                }
                for (String str2 : extras.keySet()) {
                    if (!TextUtils.isEmpty(str2)) {
                        String str3 = extras.get(str2);
                        if (!TextUtils.isEmpty(str3)) {
                            k.a(outputStream);
                            k.a(outputStream, str2 + "\n" + str3 + "\n");
                        }
                    }
                }
            }

            @Override // com.umeng.crash.f.a
            public final void a(String str, String str2) {
                UCrash.a().b("UCrash", "type: " + str + ", path: " + str2);
                File file = new File(str2);
                final File fileA = l.a(file);
                UCrashConfig uCrashConfig2 = uCrashConfig;
                if (uCrashConfig2.backupEnable && !TextUtils.isEmpty(uCrashConfig2.backupDir)) {
                    File file2 = new File(uCrashConfig.backupDir);
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                    file.renameTo(new File(file2, file.getName()));
                } else {
                    file.delete();
                }
                if ("exception".equals(str) && !uCrashConfig.customUploadImmediately) {
                    UCrash.a().b("UCrash", "custom log upload now: false");
                    return;
                }
                Runnable runnable = new Runnable() { // from class: com.umeng.crash.UCrash.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        l.a(context, uCrashConfig.url, fileA, true);
                    }
                };
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    try {
                        Thread thread = new Thread(runnable);
                        thread.start();
                        thread.join(2000L);
                        return;
                    } catch (Throwable th) {
                        UCrash.a().a("UCrash", "upload log failed", th);
                        return;
                    }
                }
                runnable.run();
            }
        };
        boolean z = false;
        h.f18877a = uCrashConfig.logEnable || m.d();
        f.b bVar = new f.b();
        bVar.f18874a = aVar;
        if (uCrashConfig.anrEnable && UMUtils.isMainProgress(context)) {
            z = true;
        }
        bVar.l = z;
        bVar.o = true;
        bVar.n = true;
        bVar.m = uCrashConfig.anrTraceHkEnable;
        bVar.g = uCrashConfig.nativeCrashEnable;
        bVar.j = uCrashConfig.nativeDumpAllThreads;
        bVar.h = uCrashConfig.nativeCrashRethrow;
        bVar.f18875b = uCrashConfig.javaCrashEnable;
        bVar.f18876c = uCrashConfig.javaCrashRethrow;
        bVar.d = true;
        bVar.e = uCrashConfig.javaDumpAllThreads;
        bVar.q = uCrashConfig.customEnable;
        c.a(context);
        c cVarA = c.a();
        cVarA.o = uCrashConfig.customFileSaveLimit;
        cVarA.p = uCrashConfig.customFileUploadLimit;
        int iA = f.a(context, bVar);
        b.b(new Runnable() { // from class: com.umeng.crash.UCrash.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Context context2 = context;
                    String str = uCrashConfig.url;
                    File[] fileArrA = k.a();
                    if (fileArrA.length != 0) {
                        int length = fileArrA.length - 15;
                        if (length > 0) {
                            for (int i = 0; i < length; i++) {
                                fileArrA[i].delete();
                                UCrash.a().b("UCrash.Upload", "file over limit. delete old file: " + fileArrA[i].getName());
                            }
                        } else {
                            length = 0;
                        }
                        while (length < fileArrA.length) {
                            if (fileArrA[length].getName().endsWith("_anr.log")) {
                                File file = fileArrA[length];
                                fileArrA[length] = l.a(file);
                                file.delete();
                            }
                            l.a(context2, str, fileArrA[length], false);
                            length++;
                        }
                    }
                    l.a(context, uCrashConfig.url);
                    k.c();
                } catch (Throwable th) {
                    UCrash.a().a("UCrash", "upload cache failed", th);
                }
            }
        });
        f18849b.b("UCrash", "init version: 1.1.0, code: ".concat(String.valueOf(iA)));
        f18848a = true;
    }

    public static void reRegisterAnrHandler() {
        if (f18848a) {
            try {
                f.b bVar = i.a().f18878a;
                if (bVar.l) {
                    UCrashJNI.registerAnr(bVar.m);
                }
            } catch (Throwable th) {
                f18849b.a("UCrash.Native", "register anr failed", th);
            }
        }
    }

    public static void updateCustomLogLimit(int i, int i2) {
        c.a().o = i;
        c.a().p = i2;
    }
}
