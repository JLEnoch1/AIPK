package com.netease.nimlib.database.encrypt;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.auth.LoginInfo;
import java.io.File;
import java.io.IOException;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static boolean a(Context context, String str, String str2) {
        if (!com.netease.nimlib.c.f().rollbackSQLCipher) {
            return false;
        }
        boolean z = c(context, str, str2) || d(context, str, str2);
        if (com.netease.nimlib.c.m()) {
            return z || com.netease.nimlib.v2.b.a.a.a(context, str, str2);
        }
        return z;
    }

    public static boolean b(Context context, String str, String str2) {
        if (!new File(com.netease.nimlib.database.a.a.a(context, str)).exists()) {
            com.netease.nimlib.log.b.v("--------- need not rollback：encrypted database not exists ---------");
            return false;
        }
        String strA = com.netease.nimlib.database.a.a.a(context, str2);
        File file = new File(strA);
        if (!file.exists()) {
            com.netease.nimlib.log.b.v("--------- need rollback ---------");
            return true;
        }
        File file2 = new File(strA + ".rollback");
        if (!file2.exists() && file.renameTo(file2)) {
            return true;
        }
        if (file.renameTo(new File(strA + ".rollback" + HXBridgeUtil.UNDERLINE_STR + y.c()))) {
            return true;
        }
        com.netease.nimlib.log.b.v("--------- need not rollback：plain database exists ---------");
        return false;
    }

    private static boolean c(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.v("--------- need rollback - Msg --------- Key is not empty");
            return b(context, com.netease.nimlib.database.d.a(str, true), com.netease.nimlib.database.d.a(str, false));
        }
        com.netease.nimlib.log.b.v("--------- need not rollback - Msg --------- Key:" + TextUtils.isEmpty(str2) + " Uid:" + str);
        return false;
    }

    private static boolean d(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.v("--------- need rollback - Main --------- Key is not empty");
            return b(context, com.netease.nimlib.database.b.a(str, true), com.netease.nimlib.database.b.a(str, false));
        }
        com.netease.nimlib.log.b.v("--------- need not rollback - Main --------- Key:" + TextUtils.isEmpty(str2) + " Uid:" + str);
        return false;
    }

    public static boolean a(Context context, String str, String str2, String str3) throws IOException {
        try {
            SQLiteDatabase.loadLibs(com.netease.nimlib.c.b());
            String strA = com.netease.nimlib.database.a.a.a(context, str3);
            File file = new File(strA);
            if (!file.exists()) {
                com.netease.nimlib.log.b.v("--------- rollback encDbFile not exists ---------");
                return false;
            }
            String strA2 = com.netease.nimlib.database.a.a.a(context, str2);
            File file2 = new File(strA2);
            if (file2.exists()) {
                com.netease.nimlib.log.b.v("--------- rollback plainDbFile exists ---------");
                File file3 = new File(strA2 + ".rollback");
                if (!file3.exists()) {
                    if (!file2.renameTo(file3)) {
                        com.netease.nimlib.log.b.v("--------- rollback renameTo fail rollbackFile exists ---------");
                        return false;
                    }
                } else {
                    if (!file2.renameTo(new File(strA2 + ".rollback" + HXBridgeUtil.UNDERLINE_STR + y.c()))) {
                        com.netease.nimlib.log.b.v("--------- rollback renameTo fail ---------");
                        return false;
                    }
                }
            }
            if (!file2.createNewFile()) {
                com.netease.nimlib.log.b.v("--------- rollback plainDbFile createNewFile fail ---------");
                return false;
            }
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(strA, str, (SQLiteDatabase.CursorFactory) null, 0);
            sQLiteDatabaseOpenDatabase.rawExecSQL(String.format("PRAGMA key = '%s'", str));
            sQLiteDatabaseOpenDatabase.rawExecSQL(String.format("ATTACH DATABASE '%s' AS plaintext KEY '%s';", strA2, ""));
            sQLiteDatabaseOpenDatabase.rawExecSQL("SELECT sqlcipher_export('plaintext')");
            sQLiteDatabaseOpenDatabase.rawExecSQL("DETACH DATABASE plaintext;");
            sQLiteDatabaseOpenDatabase.close();
            File file4 = new File(strA + ".rollback");
            if (!file4.exists() && file.renameTo(file4)) {
                return true;
            }
            com.netease.nimlib.log.b.v("--------- rollback encDbFile renameTo ---------");
            boolean zRenameTo = file.renameTo(new File(strA + ".rollback" + HXBridgeUtil.UNDERLINE_STR + y.c()));
            com.netease.nimlib.log.b.v(String.format("--------- rollback encDbFile %s ---------", Boolean.valueOf(zRenameTo)));
            return zRenameTo;
        } catch (Exception e) {
            e.printStackTrace();
            com.netease.nimlib.log.b.d("--------- rollback Exception ---------", e);
            return false;
        }
    }

    public static void a(LoginInfo loginInfo) {
        boolean z;
        boolean z2;
        if (com.netease.nimlib.c.f().rollbackSQLCipher) {
            if (c(com.netease.nimlib.c.b(), loginInfo.getAccount(), com.netease.nimlib.c.f().databaseEncryptKey)) {
                com.netease.nimlib.log.b.v("--------- rollback... Msg ---------");
                long jD = y.d();
                try {
                    if (a(com.netease.nimlib.c.b(), com.netease.nimlib.c.f().databaseEncryptKey, com.netease.nimlib.database.d.a(loginInfo.getAccount(), false), com.netease.nimlib.database.d.a(loginInfo.getAccount(), true))) {
                        l.g(loginInfo.getAccount());
                    }
                    z2 = true;
                } catch (Exception e) {
                    e.printStackTrace();
                    z2 = false;
                }
                com.netease.nimlib.log.b.v(String.format("--------- rollback duration %sms success %s Msg ---------", Long.valueOf(y.d() - jD), Boolean.valueOf(z2)));
            }
            if (d(com.netease.nimlib.c.b(), loginInfo.getAccount(), com.netease.nimlib.c.f().databaseEncryptKey)) {
                com.netease.nimlib.log.b.v("--------- rollback... Main ---------");
                long jD2 = y.d();
                try {
                    if (a(com.netease.nimlib.c.b(), com.netease.nimlib.c.f().databaseEncryptKey, com.netease.nimlib.database.b.a(loginInfo.getAccount(), false), com.netease.nimlib.database.b.a(loginInfo.getAccount(), true))) {
                        l.f(loginInfo.getAccount());
                    }
                    z = true;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    z = false;
                }
                com.netease.nimlib.log.b.v(String.format("--------- rollback duration %sms success %s Main ---------", Long.valueOf(y.d() - jD2), Boolean.valueOf(z)));
            }
            com.netease.nimlib.v2.b.a.a.a(loginInfo);
        }
    }
}
