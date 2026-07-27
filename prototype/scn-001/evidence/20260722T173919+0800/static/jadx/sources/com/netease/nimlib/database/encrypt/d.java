package com.netease.nimlib.database.encrypt;

import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.auth.LoginInfo;
import java.io.File;
import java.io.IOException;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static boolean a(Context context, String str, String str2) {
        boolean z = c(context, str, str2) || d(context, str, str2);
        if (com.netease.nimlib.c.m()) {
            return z || com.netease.nimlib.v2.b.a.a(context, str, str2);
        }
        return z;
    }

    public static boolean b(Context context, String str, String str2) {
        if (new File(com.netease.nimlib.database.a.a.a(context, str)).exists()) {
            com.netease.nimlib.log.b.v("--------- need not migrate：encrypted database exists ---------");
            return false;
        }
        if (new File(com.netease.nimlib.database.a.a.a(context, str2)).exists()) {
            com.netease.nimlib.log.b.v("--------- need migrate ---------");
            return true;
        }
        com.netease.nimlib.log.b.v("--------- need not migrate：plain database not exists ---------");
        return false;
    }

    private static boolean c(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.v("--------- need not encrypt - Msg --------- Key:" + str2);
            return false;
        }
        com.netease.nimlib.log.b.v("--------- need encrypt - Msg --------- Key:" + str2);
        return b(context, com.netease.nimlib.database.d.a(str, true), com.netease.nimlib.database.d.a(str, false));
    }

    private static boolean d(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.v("--------- need not encrypt - Main --------- Key:" + str2);
            return false;
        }
        com.netease.nimlib.log.b.v("--------- need encrypt - Main --------- Key:" + str2);
        return b(context, com.netease.nimlib.database.b.a(str, true), com.netease.nimlib.database.b.a(str, false));
    }

    public static void a(Context context, String str, String str2, String str3) throws IOException {
        SQLiteDatabase.loadLibs(com.netease.nimlib.c.b());
        File file = new File(com.netease.nimlib.database.a.a.a(context, str2));
        if (file.exists()) {
            File fileCreateTempFile = File.createTempFile("sqlcipherutils", "tmp", context.getCacheDir());
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), "", (SQLiteDatabase.CursorFactory) null, 0);
            int version = sQLiteDatabaseOpenDatabase.getVersion();
            sQLiteDatabaseOpenDatabase.rawExecSQL(String.format("ATTACH DATABASE '%s' AS encrypted KEY '%s';", fileCreateTempFile.getAbsolutePath(), str));
            sQLiteDatabaseOpenDatabase.rawExecSQL("SELECT sqlcipher_export('encrypted')");
            sQLiteDatabaseOpenDatabase.rawExecSQL("DETACH DATABASE encrypted;");
            sQLiteDatabaseOpenDatabase.close();
            SQLiteDatabase sQLiteDatabaseOpenDatabase2 = SQLiteDatabase.openDatabase(fileCreateTempFile.getAbsolutePath(), str, (SQLiteDatabase.CursorFactory) null, 0);
            sQLiteDatabaseOpenDatabase2.setVersion(version);
            sQLiteDatabaseOpenDatabase2.close();
            if (fileCreateTempFile.renameTo(new File(com.netease.nimlib.database.a.a.a(context, str3)))) {
                file.delete();
            }
        }
    }

    public static boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str3)) {
            return com.netease.nimlib.c.f().rollbackSQLCipher ? !new File(com.netease.nimlib.database.a.a.a(com.netease.nimlib.c.b(), str)).exists() && new File(com.netease.nimlib.database.a.a.a(com.netease.nimlib.c.b(), str2)).exists() : new File(com.netease.nimlib.database.a.a.a(com.netease.nimlib.c.b(), str2)).exists() || !new File(com.netease.nimlib.database.a.a.a(com.netease.nimlib.c.b(), str)).exists();
        }
        return false;
    }

    public static void a(LoginInfo loginInfo) {
        boolean z;
        boolean z2;
        if (c(com.netease.nimlib.c.b(), loginInfo.getAccount(), com.netease.nimlib.c.f().databaseEncryptKey)) {
            com.netease.nimlib.log.b.v("--------- migrating... Msg ---------");
            long jD = y.d();
            try {
                a(com.netease.nimlib.c.b(), com.netease.nimlib.c.f().databaseEncryptKey, com.netease.nimlib.database.d.a(loginInfo.getAccount(), false), com.netease.nimlib.database.d.a(loginInfo.getAccount(), true));
                z2 = true;
            } catch (IOException e) {
                e.printStackTrace();
                z2 = false;
            }
            com.netease.nimlib.log.b.v(String.format("--------- migrate duration %sms success %s Msg ---------", Long.valueOf(y.d() - jD), Boolean.valueOf(z2)));
        }
        if (d(com.netease.nimlib.c.b(), loginInfo.getAccount(), com.netease.nimlib.c.f().databaseEncryptKey)) {
            com.netease.nimlib.log.b.v("--------- migrating... Main ---------");
            long jD2 = y.d();
            try {
                a(com.netease.nimlib.c.b(), com.netease.nimlib.c.f().databaseEncryptKey, com.netease.nimlib.database.b.a(loginInfo.getAccount(), false), com.netease.nimlib.database.b.a(loginInfo.getAccount(), true));
                z = true;
            } catch (IOException e2) {
                e2.printStackTrace();
                z = false;
            }
            com.netease.nimlib.log.b.v(String.format("--------- migrate duration %sms success %s Msg ---------", Long.valueOf(y.d() - jD2), Boolean.valueOf(z)));
        }
        com.netease.nimlib.v2.b.a.a(loginInfo);
    }
}
