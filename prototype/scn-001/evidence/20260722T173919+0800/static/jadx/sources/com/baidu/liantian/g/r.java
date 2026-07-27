package com.baidu.liantian.g;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3972a = "";

    public static String a(Context context) {
        if (TextUtils.isEmpty(f3972a)) {
            new r();
            f3972a = b(context);
        }
        return f3972a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:35|(2:37|(1:39))(1:40)|41|(2:66|42)|60|47) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba A[Catch: all -> 0x00ee, TryCatch #3 {all -> 0x00ee, blocks: (B:32:0x00b3, B:35:0x00ba, B:37:0x00d2, B:39:0x00d8, B:41:0x00e2, B:40:0x00df), top: B:64:0x00b3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4 A[EXC_TOP_SPLITTER, PHI: r6
      0x00f4: PHI (r6v3 java.io.FileWriter) = (r6v2 java.io.FileWriter), (r6v6 java.io.FileWriter) binds: [B:46:0x00f2, B:42:0x00e7] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String b(android.content.Context r6) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.g.r.b(android.content.Context):java.lang.String");
    }

    private static String c(Context context) {
        try {
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            String strP = eVar.p();
            if (!TextUtils.isEmpty(strP)) {
                return strP;
            }
            String string = eVar.f3935b.getString("rpnewuid", "");
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            eVar.c(string);
            return string;
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    private static String d(Context context) {
        try {
            return a(context, "com.q.zi.i");
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    private static String e(Context context) {
        try {
            if (!b(context, "android.permission.READ_EXTERNAL_STORAGE")) {
                return "";
            }
            File file = new File(Environment.getExternalStorageDirectory(), ".zp/.icosc");
            if (file.exists()) {
                return a(file);
            }
        } catch (Throwable unused) {
            e.a();
        }
        return "";
    }

    private static String a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Throwable unused) {
            e.a();
            return null;
        }
    }

    private static String a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
        } catch (Throwable unused) {
            fileReader = null;
        }
        try {
            char[] cArr = new char[8192];
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                int i = fileReader.read(cArr);
                if (i <= 0) {
                    break;
                }
                charArrayWriter.write(cArr, 0, i);
            }
            String string = charArrayWriter.toString();
            try {
                fileReader.close();
            } catch (Throwable unused2) {
                e.a();
            }
            return string;
        } catch (Throwable unused3) {
            try {
                e.a();
                return null;
            } finally {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (Throwable unused4) {
                        e.a();
                    }
                }
            }
        }
    }

    private static boolean a(Context context, String str, String str2) {
        try {
            return Settings.System.putString(context.getContentResolver(), str, str2);
        } catch (Throwable unused) {
            e.a();
            return false;
        }
    }

    private static boolean b(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable unused) {
            e.a();
            return false;
        }
    }
}
