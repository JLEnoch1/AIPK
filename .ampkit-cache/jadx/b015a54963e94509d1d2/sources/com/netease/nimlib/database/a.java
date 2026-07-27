package com.netease.nimlib.database;

import android.content.Context;
import com.netease.nimlib.database.a;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static boolean a(final Context context, final String str, final g gVar) {
        com.netease.nimlib.c.b.a.c().a("TAG").post(new Runnable() { // from class: wl4
            @Override // java.lang.Runnable
            public final void run() {
                a.b(context, str, gVar);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Context context, String str, g gVar) {
        try {
            com.netease.nimlib.log.c.b.a.d("db", String.format("backup database %s succeed: %s", str, Boolean.valueOf(c(context, str))));
            if (gVar.d()) {
                gVar.c();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("DatabaseBackupUtils", "doBackup Exception:" + th, th);
        }
    }

    private static boolean c(Context context, String str) throws Exception {
        String strA = com.netease.nimlib.database.a.a.a(context, str);
        String strA2 = com.netease.nimlib.database.a.a.a(context, str + ".bak");
        String strA3 = com.netease.nimlib.database.a.a.a(context, str + ".bak.tmp");
        File file = new File(strA);
        File file2 = new File(strA2);
        File file3 = new File(strA3);
        if (!file.exists()) {
            return false;
        }
        if (file2.exists()) {
            if (file3.exists()) {
                file3.delete();
            }
            com.netease.nimlib.net.a.c.a.b(strA2, strA3);
            file3 = new File(strA3);
        }
        long jA = com.netease.nimlib.net.a.c.a.a(strA, strA2, 60000L);
        if (jA > 0) {
            com.netease.nimlib.net.a.c.a.b(strA3);
        } else {
            if (jA == -100) {
                com.netease.nimlib.log.c.b.a.e("DatabaseBackupUtils", String.format("doBackup timeout: %s", str));
            }
            com.netease.nimlib.net.a.c.a.b(strA2);
            if (file3.exists()) {
                com.netease.nimlib.net.a.c.a.b(strA3, strA2);
            }
        }
        return jA > 0;
    }

    public static boolean a(Context context, String str) {
        String strA = com.netease.nimlib.database.a.a.a(context, str);
        String strA2 = com.netease.nimlib.database.a.a.a(context, str + ".bak");
        String strA3 = com.netease.nimlib.database.a.a.a(context, str + ".bak.tmp");
        new File(strA);
        File file = new File(strA2);
        File file2 = new File(strA3);
        if (!file.exists() && !file2.exists()) {
            com.netease.nimlib.log.c.b.a.d("DatabaseBackupUtils", "restore false: dbBackupFile or dbTempFile not exist");
            return false;
        }
        if (file.exists()) {
            boolean zA = a(strA, strA2);
            com.netease.nimlib.log.c.b.a.d("DatabaseBackupUtils", String.format("restore dbBackupFile: %s", Boolean.valueOf(zA)));
            if (zA) {
                return true;
            }
        }
        if (file2.exists()) {
            boolean zA2 = a(strA, strA3);
            com.netease.nimlib.log.c.b.a.d("DatabaseBackupUtils", String.format("restore dbTempFile: %s", Boolean.valueOf(zA2)));
            if (zA2) {
                return true;
            }
        }
        return false;
    }

    public static void b(Context context, String str) {
        com.netease.nimlib.database.a.a.a(context, str);
        String strA = com.netease.nimlib.database.a.a.a(context, str + ".bak");
        String strA2 = com.netease.nimlib.database.a.a.a(context, str + ".bak.tmp");
        com.netease.nimlib.net.a.c.a.b(strA);
        com.netease.nimlib.net.a.c.a.b(strA2);
    }

    private static boolean a(String str, String str2) {
        com.netease.nimlib.net.a.c.a.b(str);
        return com.netease.nimlib.net.a.c.a.b(str2, str);
    }
}
