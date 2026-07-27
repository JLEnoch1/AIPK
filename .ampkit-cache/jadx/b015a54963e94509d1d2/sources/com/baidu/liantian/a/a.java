package com.baidu.liantian.a;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.baidu.liantian.b;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.core.f;
import com.baidu.liantian.g.e;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f3870a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f3871b = "create table tbchliantian(k INTEGER PRIMARY KEY ON CONFLICT ABORT,p TEXT UNIQUE ON CONFLICT ABORT,v TEXT,n INTEGER,s INTEGER,i INTEGER,u INTEGER,la INTEGER,o INTEGER,r INTEGER,ap INTEGER,apk TEXT,cl TEXT,b TEXT,t TEXT,ac BLOB,st INTEGER,du INTEGER,th INTEGER,m5 TEXT,rs INTEGER,l TEXT,pr INTEGER DEFAULT -1,pdld INTEGER DEFAULT 0,a TEXT)";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SQLiteDatabase f3872c;
    private C0061a e;
    private Context f;

    /* JADX INFO: renamed from: com.baidu.liantian.a.a$a, reason: collision with other inner class name */
    private class C0061a extends SQLiteOpenHelper {
        public C0061a(Context context) {
            super(context, "bliantianh.db", (SQLiteDatabase.CursorFactory) null, a.this.f3870a);
            b.a();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL(a.this.f3871b);
            } catch (Throwable unused) {
                e.a();
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            try {
                b.a();
                if (i < 3 && i2 >= 3) {
                    sQLiteDatabase.beginTransaction();
                    try {
                        try {
                            sQLiteDatabase.execSQL("ALTER TABLE tbchliantian ADD COLUMN pr INTEGER  DEFAULT -1");
                            sQLiteDatabase.setTransactionSuccessful();
                        } catch (Throwable unused) {
                            e.a();
                        }
                    } finally {
                    }
                }
                if (i < 5 && i2 >= 5) {
                    sQLiteDatabase.beginTransaction();
                    try {
                        try {
                            sQLiteDatabase.execSQL("ALTER TABLE tbchliantian ADD COLUMN pdld INTEGER  DEFAULT -1");
                            sQLiteDatabase.setTransactionSuccessful();
                        } catch (Throwable unused2) {
                            e.a();
                        }
                    } finally {
                    }
                }
                if (i >= 4 || i2 < 4) {
                    return;
                }
                try {
                    sQLiteDatabase.execSQL("drop table if exists pgnliantian");
                } catch (Throwable unused3) {
                    e.a();
                }
            } catch (Throwable unused4) {
                e.a();
            }
        }
    }

    private a(Context context) {
        b.a();
        this.f = context.getApplicationContext();
        C0061a c0061a = new C0061a(context.getApplicationContext());
        this.e = c0061a;
        try {
            this.f3872c = c0061a.getWritableDatabase();
        } catch (Throwable unused) {
            e.a();
        }
    }

    public static synchronized a a(Context context) {
        Objects.toString(d);
        b.a();
        if (d == null) {
            d = new a(context);
        }
        return d;
    }

    public final Map<Integer, String> b() {
        Cursor cursorQuery;
        HashMap map = new HashMap();
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", null, "n=1", null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            map.put(Integer.valueOf(i), "'" + string + "'");
                        } catch (Throwable unused) {
                            try {
                                e.a();
                                if (cursorQuery != null && !cursorQuery.isClosed()) {
                                }
                                return map;
                            } catch (Throwable th) {
                                if (cursorQuery != null) {
                                    try {
                                        if (!cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                    } catch (Throwable unused2) {
                                        e.a();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return map;
    }

    public final Map<Integer, String> c() {
        Cursor cursorQuery;
        HashMap map = new HashMap();
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", null, "n=1", null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            int i = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            map.put(Integer.valueOf(i), cursorQuery.getString(cursorQuery.getColumnIndex("p")));
                        } catch (Throwable unused) {
                            try {
                                e.a();
                                if (cursorQuery != null && !cursorQuery.isClosed()) {
                                }
                                return map;
                            } catch (Throwable th) {
                                if (cursorQuery != null) {
                                    try {
                                        if (!cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                    } catch (Throwable unused2) {
                                        e.a();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return map;
    }

    public final void d() {
        List<Integer> list;
        try {
            ArrayList<ApkInfo> arrayList = new ArrayList();
            for (ApkInfo apkInfo : a()) {
                if (!e.c(apkInfo.pkgPath) && (list = f.f3917b) != null && !list.contains(Integer.valueOf(apkInfo.key))) {
                    arrayList.add(apkInfo);
                }
            }
            f fVarA = f.a();
            for (ApkInfo apkInfo2 : arrayList) {
                if (fVarA != null) {
                    fVarA.b(apkInfo2.packageName);
                }
                this.f3872c.delete("tbchliantian", "k=" + apkInfo2.key, null);
                b.a();
                e.d(this.f.getFilesDir().getCanonicalPath() + "/.liantian_" + apkInfo2.key);
                Context context = this.f;
                if (context != null) {
                    e.d(context.getFileStreamPath(apkInfo2.packageName).getAbsolutePath());
                }
            }
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final boolean e(int i) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", new String[]{"s"}, "k=" + i, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex("s")) == 1) {
                                z = true;
                            }
                        }
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return z;
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable unused2) {
                                    e.a();
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public final void f(int i) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("n", (Integer) (-1));
            this.f3872c.update("tbchliantian", contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final int g(int i) {
        Cursor cursorQuery;
        int i2 = 0;
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", new String[]{"pdld"}, "k=" + i, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("pdld"));
                        }
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return i2;
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable unused2) {
                                    e.a();
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused3) {
                cursorQuery = null;
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Throwable unused4) {
            e.a();
        }
        return i2;
    }

    public final void h(int i) {
        b.a();
        if (i <= 0) {
            return;
        }
        try {
            this.f3872c.delete("tbchliantian", "k=" + i, null);
            b.a();
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final long a(ApkInfo apkInfo) {
        long jInsert = 0;
        if (apkInfo == null) {
            return 0L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("n", Integer.valueOf(apkInfo.initStatus));
        contentValues.put("p", apkInfo.packageName);
        contentValues.put(bt.at, apkInfo.pkgPath);
        contentValues.put("l", apkInfo.libPath);
        contentValues.put("v", apkInfo.versionName);
        contentValues.put("apk", apkInfo.dexPath);
        contentValues.put("ap", Integer.valueOf(apkInfo.apkParseSuc));
        contentValues.put("cl", apkInfo.className);
        contentValues.put("st", Long.valueOf(apkInfo.startTime));
        contentValues.put(com.umeng.analytics.pro.f.ac, Integer.valueOf(apkInfo.duration));
        contentValues.put("m5", apkInfo.apkMD5);
        contentValues.put("th", Integer.valueOf(apkInfo.applicationTheme));
        contentValues.put("pr", Integer.valueOf(apkInfo.priority));
        ActivityInfo[] activityInfoArr = apkInfo.activities;
        if (activityInfoArr != null) {
            contentValues.put("ac", new com.baidu.liantian.core.a(activityInfoArr).a());
        }
        try {
            if (b(apkInfo.key)) {
                jInsert = this.f3872c.update("tbchliantian", contentValues, "k=" + apkInfo.key, null);
            } else {
                contentValues.put("k", Integer.valueOf(apkInfo.key));
                jInsert = this.f3872c.insert("tbchliantian", null, contentValues);
            }
        } catch (Throwable unused) {
        }
        return jInsert;
    }

    public final boolean b(int i) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", new String[]{"p"}, "k=" + i, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.getCount() > 0) {
                            z = true;
                        }
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return z;
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable unused2) {
                                    e.a();
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public final int c(int i) {
        Cursor cursorQuery;
        int i2 = 0;
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", new String[]{"n"}, "k=" + i, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            i2 = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                        }
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return i2;
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable unused2) {
                                    e.a();
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused3) {
                cursorQuery = null;
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Throwable unused4) {
            e.a();
        }
        return i2;
    }

    public final boolean d(int i) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", new String[]{bt.aF}, "k=" + i, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            if (cursorQuery.getInt(cursorQuery.getColumnIndex(bt.aF)) == 1) {
                                z = true;
                            }
                        }
                    } catch (Throwable unused) {
                        try {
                            e.a();
                            if (cursorQuery != null && !cursorQuery.isClosed()) {
                            }
                            return z;
                        } catch (Throwable th) {
                            if (cursorQuery != null) {
                                try {
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } catch (Throwable unused2) {
                                    e.a();
                                }
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return z;
    }

    public final List<ApkInfo> a() {
        Cursor cursorQuery;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursorQuery = this.f3872c.query("tbchliantian", null, null, null, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            ApkInfo apkInfo = new ApkInfo();
                            apkInfo.key = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            apkInfo.packageName = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            apkInfo.pkgPath = cursorQuery.getString(cursorQuery.getColumnIndex(bt.at));
                            apkInfo.libPath = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            apkInfo.versionName = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            apkInfo.startTime = cursorQuery.getLong(cursorQuery.getColumnIndex("st"));
                            apkInfo.duration = cursorQuery.getInt(cursorQuery.getColumnIndex(com.umeng.analytics.pro.f.ac));
                            apkInfo.priority = cursorQuery.getInt(cursorQuery.getColumnIndex("pr"));
                            arrayList.add(apkInfo);
                        } catch (Throwable unused) {
                            try {
                                e.a();
                                if (cursorQuery != null && !cursorQuery.isClosed()) {
                                }
                                return arrayList;
                            } catch (Throwable th) {
                                if (cursorQuery != null) {
                                    try {
                                        if (!cursorQuery.isClosed()) {
                                            cursorQuery.close();
                                        }
                                    } catch (Throwable unused2) {
                                        e.a();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
                e.a();
            }
        } catch (Throwable unused4) {
            cursorQuery = null;
        }
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        return arrayList;
    }

    public final void b(int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("pdld", Integer.valueOf(i2));
        try {
            this.f3872c.update("tbchliantian", contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final void c(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("pr", Integer.valueOf(i2));
            this.f3872c.update("tbchliantian", contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final ApkInfo b(String str) {
        ApkInfo apkInfo;
        ArrayList<com.baidu.liantian.core.b> arrayListA;
        int size;
        Cursor cursor = null;
        apkInfo = null;
        ApkInfo apkInfo2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Cursor cursorQuery = this.f3872c.query("tbchliantian", null, "p=?", new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        apkInfo = new ApkInfo();
                        try {
                            apkInfo.key = cursorQuery.getInt(cursorQuery.getColumnIndex("k"));
                            apkInfo.initStatus = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            apkInfo.packageName = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            apkInfo.pkgPath = cursorQuery.getString(cursorQuery.getColumnIndex(bt.at));
                            apkInfo.libPath = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            apkInfo.versionName = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            apkInfo.dexPath = cursorQuery.getString(cursorQuery.getColumnIndex("apk"));
                            apkInfo.apkParseSuc = cursorQuery.getInt(cursorQuery.getColumnIndex("ap"));
                            apkInfo.className = cursorQuery.getString(cursorQuery.getColumnIndex("cl"));
                            apkInfo.applicationTheme = cursorQuery.getInt(cursorQuery.getColumnIndex("th"));
                            apkInfo.startTime = cursorQuery.getLong(cursorQuery.getColumnIndex("st"));
                            apkInfo.duration = cursorQuery.getInt(cursorQuery.getColumnIndex(com.umeng.analytics.pro.f.ac));
                            apkInfo.apkMD5 = cursorQuery.getString(cursorQuery.getColumnIndex("m5"));
                            apkInfo.priority = cursorQuery.getInt(cursorQuery.getColumnIndex("pr"));
                            byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndex("ac"));
                            if (blob != null && (arrayListA = com.baidu.liantian.core.a.a(blob)) != null && (size = arrayListA.size()) > 0) {
                                apkInfo.activities = new ActivityInfo[size];
                                for (int i = 0; i < size; i++) {
                                    ActivityInfo activityInfo = new ActivityInfo();
                                    activityInfo.theme = arrayListA.get(i).f3889a;
                                    activityInfo.name = arrayListA.get(i).j;
                                    activityInfo.configChanges = arrayListA.get(i).h;
                                    activityInfo.flags = arrayListA.get(i).f;
                                    activityInfo.labelRes = arrayListA.get(i).l;
                                    activityInfo.launchMode = arrayListA.get(i).f3890b;
                                    activityInfo.nonLocalizedLabel = arrayListA.get(i).m;
                                    activityInfo.packageName = arrayListA.get(i).k;
                                    activityInfo.permission = arrayListA.get(i).f3891c;
                                    activityInfo.screenOrientation = arrayListA.get(i).g;
                                    activityInfo.softInputMode = arrayListA.get(i).i;
                                    activityInfo.targetActivity = arrayListA.get(i).e;
                                    activityInfo.taskAffinity = arrayListA.get(i).d;
                                    apkInfo.activities[i] = activityInfo;
                                }
                            }
                            apkInfo2 = apkInfo;
                        } catch (Throwable unused) {
                            cursor = cursorQuery;
                            try {
                                e.a();
                                return apkInfo;
                            } finally {
                                if (cursor != null) {
                                    try {
                                        if (!cursor.isClosed()) {
                                            cursor.close();
                                        }
                                    } catch (Throwable unused2) {
                                        e.a();
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    apkInfo = null;
                }
            }
            if (cursorQuery == null) {
                return apkInfo2;
            }
            try {
                if (cursorQuery.isClosed()) {
                    return apkInfo2;
                }
                cursorQuery.close();
                return apkInfo2;
            } catch (Throwable unused4) {
                e.a();
                return apkInfo2;
            }
        } catch (Throwable unused5) {
            apkInfo = null;
        }
    }

    public final ApkInfo a(int i) {
        ApkInfo apkInfo;
        ArrayList<com.baidu.liantian.core.b> arrayListA;
        int size;
        Cursor cursor = null;
        apkInfo = null;
        ApkInfo apkInfo2 = null;
        try {
            Cursor cursorQuery = this.f3872c.query("tbchliantian", null, "k=" + i, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        apkInfo = new ApkInfo();
                        try {
                            apkInfo.key = i;
                            apkInfo.initStatus = cursorQuery.getInt(cursorQuery.getColumnIndex("n"));
                            apkInfo.packageName = cursorQuery.getString(cursorQuery.getColumnIndex("p"));
                            apkInfo.pkgPath = cursorQuery.getString(cursorQuery.getColumnIndex(bt.at));
                            apkInfo.libPath = cursorQuery.getString(cursorQuery.getColumnIndex("l"));
                            apkInfo.versionName = cursorQuery.getString(cursorQuery.getColumnIndex("v"));
                            apkInfo.dexPath = cursorQuery.getString(cursorQuery.getColumnIndex("apk"));
                            apkInfo.apkParseSuc = cursorQuery.getInt(cursorQuery.getColumnIndex("ap"));
                            apkInfo.className = cursorQuery.getString(cursorQuery.getColumnIndex("cl"));
                            apkInfo.applicationTheme = cursorQuery.getInt(cursorQuery.getColumnIndex("th"));
                            apkInfo.startTime = cursorQuery.getLong(cursorQuery.getColumnIndex("st"));
                            apkInfo.duration = cursorQuery.getInt(cursorQuery.getColumnIndex(com.umeng.analytics.pro.f.ac));
                            apkInfo.apkMD5 = cursorQuery.getString(cursorQuery.getColumnIndex("m5"));
                            apkInfo.priority = cursorQuery.getInt(cursorQuery.getColumnIndex("pr"));
                            byte[] blob = cursorQuery.getBlob(cursorQuery.getColumnIndex("ac"));
                            if (blob != null && (arrayListA = com.baidu.liantian.core.a.a(blob)) != null && (size = arrayListA.size()) > 0) {
                                apkInfo.activities = new ActivityInfo[size];
                                for (int i2 = 0; i2 < size; i2++) {
                                    ActivityInfo activityInfo = new ActivityInfo();
                                    activityInfo.theme = arrayListA.get(i2).f3889a;
                                    activityInfo.name = arrayListA.get(i2).j;
                                    activityInfo.configChanges = arrayListA.get(i2).h;
                                    activityInfo.flags = arrayListA.get(i2).f;
                                    activityInfo.labelRes = arrayListA.get(i2).l;
                                    activityInfo.launchMode = arrayListA.get(i2).f3890b;
                                    activityInfo.nonLocalizedLabel = arrayListA.get(i2).m;
                                    activityInfo.packageName = arrayListA.get(i2).k;
                                    activityInfo.permission = arrayListA.get(i2).f3891c;
                                    activityInfo.screenOrientation = arrayListA.get(i2).g;
                                    activityInfo.softInputMode = arrayListA.get(i2).i;
                                    activityInfo.targetActivity = arrayListA.get(i2).e;
                                    activityInfo.taskAffinity = arrayListA.get(i2).d;
                                    apkInfo.activities[i2] = activityInfo;
                                }
                            }
                            apkInfo2 = apkInfo;
                        } catch (Throwable unused) {
                            cursor = cursorQuery;
                            try {
                                e.a();
                                return apkInfo;
                            } finally {
                                if (cursor != null) {
                                    try {
                                        if (!cursor.isClosed()) {
                                            cursor.close();
                                        }
                                    } catch (Throwable unused2) {
                                        e.a();
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable unused3) {
                    apkInfo = null;
                }
            }
            if (cursorQuery == null) {
                return apkInfo2;
            }
            try {
                if (cursorQuery.isClosed()) {
                    return apkInfo2;
                }
                cursorQuery.close();
                return apkInfo2;
            } catch (Throwable unused4) {
                e.a();
                return apkInfo2;
            }
        } catch (Throwable unused5) {
            apkInfo = null;
        }
    }

    public final void a(String str) {
        b.a();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f3872c.delete("tbchliantian", "p=?", new String[]{str});
        } catch (Throwable unused) {
            e.a();
        }
    }

    public final int a(int i, int i2) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(bt.aF, Integer.valueOf(i2));
            return this.f3872c.update("tbchliantian", contentValues, "k=" + i, null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final void a(int i, String str) {
        b.a();
        if (i <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.f3872c.delete("tbchliantian", "k=" + i + " and v=?", new String[]{str});
            b.a();
        } catch (Throwable unused) {
            e.a();
        }
    }
}
