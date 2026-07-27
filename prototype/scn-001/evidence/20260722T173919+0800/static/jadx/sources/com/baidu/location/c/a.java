package com.baidu.location.c;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f4176c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f4175b = new Object();
    private static final String d = i.g() + "/gal.db";
    private static Lock f = new ReentrantLock();
    private SQLiteDatabase e = null;
    private boolean g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    C0067a f4177a = null;
    private Map<String, Integer> h = new HashMap();
    private String i = null;
    private int j = -1;
    private String k = null;
    private double l = Double.MAX_VALUE;
    private double m = Double.MAX_VALUE;

    /* JADX INFO: renamed from: com.baidu.location.c.a$a, reason: collision with other inner class name */
    class C0067a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f4178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4179b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f4180c;
        int d;
        double e;

        C0067a() {
            this.dB = new HashMap();
        }

        public void a(double d, double d2, double d3) {
            if (a.this.g) {
                return;
            }
            double[] dArrCoorEncrypt = Jni.coorEncrypt(d, d2, "gcj2wgs");
            this.f4178a = (int) Math.floor(dArrCoorEncrypt[0] * 100.0d);
            this.f4179b = (int) Math.floor(dArrCoorEncrypt[1] * 100.0d);
            this.f4180c = (int) Math.floor(d * 100.0d);
            this.d = (int) Math.floor(d2 * 100.0d);
            this.e = d3;
            a.this.g = true;
            if (i.b()) {
                return;
            }
            ExecutorService executorServiceC = w.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, "https://loc.map.baidu.com/gpsz");
            } else {
                e("https://loc.map.baidu.com/gpsz");
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:18|19|(1:21)(2:23|(1:25)(7:26|(1:28)(1:29)|30|82|31|(2:33|86)(1:87)|34))|22|30|82|31|(0)(0)|34) */
        /* JADX WARN: Removed duplicated region for block: B:33:0x012a A[Catch: Exception -> 0x0136, TRY_LEAVE, TryCatch #3 {Exception -> 0x0136, blocks: (B:31:0x010b, B:33:0x012a), top: B:82:0x010b }] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0136 A[SYNTHETIC] */
        @Override // com.baidu.location.h.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r30) {
            /*
                Method dump skipped, instruction units count: 589
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.a.C0067a.a(boolean):void");
        }

        @Override // com.baidu.location.h.g
        public void b() {
            Map<String, Object> map;
            String str;
            this.dy = "https://loc.map.baidu.com/gpsz";
            String str2 = String.format(Locale.CHINESE, "&is_vdr=1&x=%d&y=%d%s", Integer.valueOf(this.f4178a), Integer.valueOf(this.f4179b), com.baidu.location.h.b.a().d());
            String strEncode = Jni.encode(str2);
            if (strEncode.contains("err!")) {
                try {
                    strEncode = new String(Base64.encode(str2.getBytes(), 0), "UTF-8");
                } catch (Exception unused) {
                    strEncode = "err2!";
                }
                map = this.dB;
                str = "gpszb";
            } else {
                map = this.dB;
                str = "gpsz";
            }
            map.put(str, strEncode);
        }
    }

    public static a a() {
        a aVar;
        synchronized (f4175b) {
            if (f4176c == null) {
                f4176c = new a();
            }
            aVar = f4176c;
        }
        return aVar;
    }

    private void a(double d2, double d3, double d4) {
        if (this.f4177a == null) {
            this.f4177a = new C0067a();
        }
        this.f4177a.a(d2, d3, d4);
    }

    public int a(BDLocation bDLocation) {
        double altitude;
        float radius;
        if (bDLocation != null) {
            radius = bDLocation.getRadius();
            altitude = bDLocation.getAltitude();
        } else {
            altitude = 0.0d;
            radius = 0.0f;
        }
        if (this.e == null || radius <= 0.0f || altitude <= 0.0d || bDLocation == null) {
            return 0;
        }
        double d2 = a(bDLocation.getLongitude(), bDLocation.getLatitude())[0];
        if (d2 == Double.MAX_VALUE) {
            return 0;
        }
        double gpsSwiftRadius = Jni.getGpsSwiftRadius(radius, altitude, d2);
        if (gpsSwiftRadius > 50.0d) {
            return 3;
        }
        return gpsSwiftRadius > 20.0d ? 2 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double[] a(double r20, double r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.c.a.a(double, double):double[]");
    }

    public void b() {
        try {
            File file = new File(d);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.e = sQLiteDatabaseOpenOrCreateDatabase;
                Cursor cursorRawQuery = sQLiteDatabaseOpenOrCreateDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='galdata'", null);
                if (cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery.getInt(0) == 0) {
                        this.e.execSQL("CREATE TABLE IF NOT EXISTS galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    } else {
                        this.e.execSQL("DROP TABLE galdata");
                        this.e.execSQL("CREATE TABLE galdata_new(id CHAR(40) PRIMARY KEY,aldata DOUBLE, sigma DOUBLE,tt INT);");
                    }
                    this.e.execSQL("CREATE TABLE IF NOT EXISTS locStateData(id CHAR(40) PRIMARY KEY,state INT);");
                }
                this.e.setVersion(1);
                cursorRawQuery.close();
            }
        } catch (Exception unused) {
            this.e = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.e;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.e = null;
                throw th;
            }
            this.e = null;
        }
    }
}
