package com.mob.tools.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mob.commons.s;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class SQLiteHelper implements PublicMemberKeeper {

    public static class SingleTableDB implements PublicMemberKeeper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f14048a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f14049b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SQLiteDatabase f14050c;
        private LinkedHashMap<String, String> d;
        private HashMap<String, Boolean> e;
        private String f;
        private boolean g;

        public void addField(String str, String str2, boolean z) {
            if (this.f14050c == null) {
                this.d.put(str, str2);
                this.e.put(str, Boolean.valueOf(z));
            }
        }

        private SingleTableDB(String str, String str2) {
            this.f14048a = str;
            this.f14049b = str2;
            this.d = new LinkedHashMap<>();
            this.e = new HashMap<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a() throws Throwable {
            boolean z;
            if (TextUtils.isEmpty(this.f14048a)) {
                throw new Throwable("path is null");
            }
            File file = new File(this.f14048a);
            Cursor cursorQuery = null;
            if (this.f14050c != null && !file.exists()) {
                this.f14050c.close();
                try {
                    File parentFile = file.getParentFile();
                    if (parentFile != null && (!parentFile.exists() || !parentFile.isDirectory())) {
                        parentFile.delete();
                        parentFile.mkdirs();
                    }
                } catch (Throwable unused) {
                }
                this.f14050c = null;
            }
            if (this.f14050c == null) {
                if (!file.exists()) {
                    try {
                        File parentFile2 = file.getParentFile();
                        if (parentFile2 != null && (!parentFile2.exists() || !parentFile2.isDirectory())) {
                            parentFile2.delete();
                            parentFile2.mkdirs();
                            file.createNewFile();
                        }
                    } catch (Throwable unused2) {
                    }
                }
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f14050c = sQLiteDatabaseOpenOrCreateDatabase;
                try {
                    cursorQuery = sQLiteDatabaseOpenOrCreateDatabase.query(s.a("013Dfide^g]diVifXdhdfEd-fi+if.dj"), null, s.a("017iRecRjf]iiihif6deHdcif$ed<df)f@iiih"), new String[]{s.a("005id-ffEgf"), this.f14049b}, null, null, null);
                    if (cursorQuery != null) {
                        z = cursorQuery.getCount() <= 0;
                    }
                    if (z) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("create table  ");
                        sb.append(this.f14049b);
                        sb.append("(");
                        for (Map.Entry<String, String> entry : this.d.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            boolean zBooleanValue = this.e.get(key).booleanValue();
                            boolean zEquals = key.equals(this.f);
                            boolean z2 = zEquals ? this.g : false;
                            sb.append(key);
                            sb.append(" ");
                            sb.append(value);
                            sb.append(zBooleanValue ? " not null" : "");
                            sb.append(zEquals ? " primary key" : "");
                            sb.append(z2 ? " autoincrement," : Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb.replace(sb.length() - 1, sb.length(), ");");
                        try {
                            SQLiteDatabase.class.getMethod(s.a("007f9ei0fcPeljjfe"), String.class).invoke(this.f14050c, sb.toString());
                        } catch (Throwable th) {
                            MobLog.getInstance().d(th);
                        }
                    }
                } finally {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            SQLiteDatabase sQLiteDatabase = this.f14050c;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
                this.f14050c = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String c() {
            return this.f14049b;
        }
    }

    public static void close(SingleTableDB singleTableDB) {
        singleTableDB.b();
    }

    public static int delete(SingleTableDB singleTableDB, String str, String[] strArr) throws Throwable {
        singleTableDB.a();
        return singleTableDB.f14050c.delete(singleTableDB.c(), str, strArr);
    }

    public static SingleTableDB getDatabase(Context context, String str) {
        return getDatabase(context != null ? context.getDatabasePath(str).getPath() : null, str);
    }

    public static long insert(SingleTableDB singleTableDB, ContentValues contentValues) throws Throwable {
        singleTableDB.a();
        return singleTableDB.f14050c.replace(singleTableDB.c(), null, contentValues);
    }

    public static Cursor query(SingleTableDB singleTableDB, String[] strArr, String str, String[] strArr2, String str2) throws Throwable {
        singleTableDB.a();
        return singleTableDB.f14050c.query(singleTableDB.c(), strArr, str, strArr2, null, null, str2);
    }

    public static int update(SingleTableDB singleTableDB, ContentValues contentValues, String str, String[] strArr) throws Throwable {
        singleTableDB.a();
        return singleTableDB.f14050c.update(singleTableDB.c(), contentValues, str, strArr);
    }

    public static SingleTableDB getDatabase(String str, String str2) {
        return new SingleTableDB(str, str2);
    }
}
