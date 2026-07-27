package com.baidu.mshield.x0.d;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f5616a = "";

    public static String b(Context context) {
        if (TextUtils.isEmpty(f5616a)) {
            f5616a = new g().f(context);
        }
        return f5616a;
    }

    public String a(Context context) {
        String strA = e.a(context);
        if (TextUtils.isEmpty("") && TextUtils.isEmpty(strA)) {
            return "1|" + com.baidu.mshield.b.f.e.a(UUID.randomUUID().toString());
        }
        return "0|" + com.baidu.mshield.b.f.e.a("" + strA);
    }

    public String c(Context context) {
        try {
            com.baidu.mshield.x0.l.c cVar = new com.baidu.mshield.x0.l.c(context);
            String strC = cVar.c();
            if (!TextUtils.isEmpty(strC)) {
                return strC;
            }
            String strB = cVar.b();
            if (TextUtils.isEmpty(strB)) {
                return "";
            }
            cVar.b(strB);
            return strB;
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public String d(Context context) {
        try {
        } catch (Throwable th) {
            d.a(th);
        }
        if (!a(context, "android.permission.READ_EXTERNAL_STORAGE")) {
            return "";
        }
        if (!com.baidu.sec.privacy.f.c.d(context)) {
            com.baidu.mshield.b.c.a.a("getNewUidBySdCard isCanRequestNetBackground=false");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.getExternalStorageDirectory());
        String str = File.separator;
        sb.append(str);
        sb.append(".zp");
        sb.append(str);
        sb.append(".icosc");
        File fileA = com.baidu.mshield.b.e.a.a(context, sb.toString());
        if (fileA.exists()) {
            return a(fileA);
        }
        return "";
    }

    public String e(Context context) {
        try {
            return b(context, "com.q.zi.i");
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String f(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = r4.c(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            if (r1 == 0) goto L2c
            java.lang.String r0 = r4.e(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r3 = 1
            if (r1 == 0) goto L29
            java.lang.String r0 = r4.d(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L26
            java.lang.String r0 = r4.a(r5)
            r1 = 1
            goto L27
        L26:
            r1 = 0
        L27:
            r2 = 1
            goto L2e
        L29:
            r1 = 0
            r2 = 1
            goto L2d
        L2c:
            r1 = 0
        L2d:
            r3 = 0
        L2e:
            if (r2 != 0) goto L3a
            java.lang.String r2 = r4.c(r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L42
        L3a:
            com.baidu.mshield.x0.l.c r2 = new com.baidu.mshield.x0.l.c
            r2.<init>(r5)
            r2.a(r0)
        L42:
            if (r3 != 0) goto L4e
            java.lang.String r2 = r4.e(r5)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L53
        L4e:
            java.lang.String r2 = "com.q.zi.i"
            r4.a(r5, r2, r0)
        L53:
            java.lang.String r2 = "android.permission.WRITE_EXTERNAL_STORAGE"
            boolean r2 = r4.a(r5, r2)
            if (r2 == 0) goto L6a
            if (r1 != 0) goto L67
            java.lang.String r1 = r4.d(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L6a
        L67:
            r4.c(r5, r0)
        L6a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.d.g.f(android.content.Context):java.lang.String");
    }

    public final String a(File file) {
        FileReader fileReader;
        try {
            fileReader = new FileReader(file);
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
                } catch (Throwable th) {
                    d.a(th);
                }
                return string;
            } catch (Throwable th2) {
                th = th2;
                try {
                    d.a(th);
                    return null;
                } finally {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable th3) {
                            d.a(th3);
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileReader = null;
        }
    }

    public final String b(Context context, String str) {
        try {
            return com.baidu.mshield.b.e.a.d(context, str);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public final void c(Context context, String str) {
        Throwable th;
        FileWriter fileWriter;
        try {
            try {
            } catch (Throwable th2) {
                th = th2;
                fileWriter = null;
            }
            if (Build.VERSION.SDK_INT > 28) {
                return;
            }
            if (!com.baidu.mshield.b.e.a.d(context)) {
                com.baidu.mshield.b.c.a.a("tryPutExternalStorageValue isCanRequestNetBackground=false");
                return;
            }
            File fileA = com.baidu.mshield.b.e.a.a(context, Environment.getExternalStorageDirectory() + File.separator + ".zp");
            File file = new File(fileA, ".icosc");
            if (fileA.exists()) {
                if (!fileA.isDirectory()) {
                    fileA.delete();
                    fileA.mkdirs();
                }
            } else {
                fileA.mkdirs();
            }
            fileWriter = new FileWriter(file, false);
            try {
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            } catch (Throwable th3) {
                th = th3;
                try {
                    d.a(th);
                    if (fileWriter == null) {
                    } else {
                        fileWriter.close();
                    }
                } catch (Throwable th4) {
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (Throwable th5) {
                            d.a(th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            d.a(th6);
        }
    }

    public final boolean a(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public final boolean a(Context context, String str, String str2) {
        try {
            com.baidu.mshield.b.e.a.a(context, str, str2);
            return true;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }
}
