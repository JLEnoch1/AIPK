package com.mob.commons;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.FileLocker;
import com.mob.tools.utils.ResHelper;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f13477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f13479c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final Object i;
    public static final Object j;
    private static final String k;

    static {
        String strA = m.a("011a>bibdbdWjeFbi@a*cfdgBj");
        k = strA;
        f13477a = strA + ".mrlock";
        f13478b = strA + m.a("007Jbjba2fe$biWa!cf");
        f13479c = strA + m.a("0118bjchOe7biddJbe>dcbi8a;cf");
        d = strA + m.a("008TbjbacabfUe%biUa1cf");
        e = strA + m.a("008XbjbadgbfQeVbi:a7cf");
        f = strA + ".cl_lock";
        g = strA + ".gcf_lock";
        h = strA + ".mp_lock";
        i = new Object();
        j = new Object();
    }

    public static synchronized File a(String str) {
        return ResHelper.getDataCacheFile(MobSDK.getContext(), str, true);
    }

    private static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = f13479c;
            if (str.endsWith(str2)) {
                return str2;
            }
            String str3 = f13478b;
            if (str.endsWith(str3)) {
                return str3;
            }
            String str4 = d;
            if (str.endsWith(str4)) {
                return str4;
            }
            String str5 = e;
            if (str.endsWith(str5)) {
                return str5;
            }
            String str6 = f;
            if (str.endsWith(str6)) {
                return str6;
            }
            String str7 = g;
            if (str.endsWith(str7)) {
                return str7;
            }
        }
        return str;
    }

    public static boolean a(File file, o oVar) {
        return a(file, true, oVar);
    }

    public static boolean a(File file, boolean z, o oVar) {
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            String absolutePath = file.getAbsolutePath();
            synchronized (b(absolutePath)) {
                FileLocker fileLocker = new FileLocker();
                fileLocker.setLockFile(absolutePath);
                if (!fileLocker.lock(z)) {
                    return false;
                }
                try {
                    if (!oVar.a(fileLocker)) {
                        fileLocker.release();
                    }
                } catch (Throwable unused) {
                    fileLocker.release();
                }
                return true;
            }
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            return true;
        }
    }

    public static boolean a(String str, boolean z, long j2, long j3, o oVar) {
        FileLocker fileLocker = new FileLocker();
        try {
            fileLocker.setLockFile(str);
            if (!fileLocker.lock(z, j2, j3)) {
                return false;
            }
            try {
                if (!oVar.a(fileLocker)) {
                    fileLocker.release();
                }
            } catch (Throwable unused) {
                fileLocker.release();
            }
            return true;
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
            fileLocker.release();
            return true;
        }
    }
}
