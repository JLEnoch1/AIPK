package com.baidu.location.c;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationConst;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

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
        */
        public void a(boolean z) {
            JSONObject jSONObject;
            boolean zHas;
            String str;
            String str2;
            String str3;
            String str4;
            JSONObject jSONObject2;
            String str5;
            String str6;
            String[] strArr;
            Double dValueOf;
            String str7;
            String str8 = Constants.COLON_SEPARATOR;
            String str9 = "info";
            if (z && this.dA != null) {
                a.f.lock();
                try {
                    jSONObject = new JSONObject(this.dA);
                    zHas = jSONObject.has(MediaFormat.KEY_HEIGHT);
                    str = ExifInterface.LONGITUDE_EAST;
                    str2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                } catch (Exception unused) {
                }
                if (zHas) {
                    String string = jSONObject.getString(MediaFormat.KEY_HEIGHT);
                    if (string.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        String[] strArrSplit = string.trim().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        int length = strArrSplit.length;
                        jSONObject2 = jSONObject;
                        int iSqrt = (int) Math.sqrt(length);
                        if (iSqrt * iSqrt == length) {
                            int i = iSqrt - 1;
                            int i2 = this.f4180c - (i / 2);
                            str3 = "locStateData";
                            int i3 = this.d - (i / 2);
                            for (int i4 = 0; i4 < iSqrt; i4++) {
                                int i5 = 0;
                                while (i5 < iSqrt) {
                                    String str10 = str2;
                                    ContentValues contentValues = new ContentValues();
                                    int i6 = (i4 * iSqrt) + i5;
                                    int i7 = iSqrt;
                                    String str11 = str;
                                    String str12 = str9;
                                    if (strArrSplit[i6].contains(str)) {
                                        contentValues.put("aldata", Double.valueOf(10000.0d));
                                        dValueOf = Double.valueOf(10000.0d);
                                    } else if (strArrSplit[i6].contains(str8)) {
                                        String[] strArrSplit2 = strArrSplit[i6].split(str8);
                                        str6 = str8;
                                        strArr = strArrSplit;
                                        if (strArrSplit2.length == 2) {
                                            contentValues.put("aldata", Double.valueOf(strArrSplit2[0]));
                                            contentValues.put("sigma", strArrSplit2[1]);
                                        } else {
                                            contentValues.put("aldata", Double.valueOf(10000.0d));
                                            contentValues.put("sigma", Double.valueOf(10000.0d));
                                        }
                                        contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                        str7 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i2 + i5), Integer.valueOf(i3 + i4));
                                        if (a.this.e.update("galdata_new", contentValues, "id = \"" + str7 + "\"", null) > 0) {
                                            contentValues.put("id", str7);
                                            a.this.e.insert("galdata_new", null, contentValues);
                                        }
                                        i5++;
                                        str2 = str10;
                                        str8 = str6;
                                        iSqrt = i7;
                                        str = str11;
                                        str9 = str12;
                                        strArrSplit = strArr;
                                    } else {
                                        contentValues.put("aldata", Double.valueOf(strArrSplit[i6]));
                                        dValueOf = Double.valueOf(10000.0d);
                                    }
                                    contentValues.put("sigma", dValueOf);
                                    str6 = str8;
                                    strArr = strArrSplit;
                                    contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                    str7 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i2 + i5), Integer.valueOf(i3 + i4));
                                    if (a.this.e.update("galdata_new", contentValues, "id = \"" + str7 + "\"", null) > 0) {
                                    }
                                    i5++;
                                    str2 = str10;
                                    str8 = str6;
                                    iSqrt = i7;
                                    str = str11;
                                    str9 = str12;
                                    strArrSplit = strArr;
                                }
                            }
                        } else {
                            str3 = "locStateData";
                        }
                        str4 = str9;
                    } else {
                        str3 = "locStateData";
                        str4 = "info";
                        jSONObject2 = jSONObject;
                    }
                    String str13 = str;
                    String str14 = str2;
                    JSONObject jSONObject3 = jSONObject2;
                    String str15 = str4;
                    if (jSONObject3.has(str15)) {
                        String string2 = jSONObject3.getString(str15);
                        if (string2.contains(str14)) {
                            String[] strArrSplit3 = string2.trim().split(str14);
                            int length2 = strArrSplit3.length;
                            int iSqrt2 = (int) Math.sqrt(length2);
                            if (iSqrt2 * iSqrt2 == length2) {
                                int i8 = iSqrt2 - 1;
                                int i9 = this.f4180c - (i8 / 2);
                                int i10 = this.d - (i8 / 2);
                                int i11 = 0;
                                while (i11 < iSqrt2) {
                                    int i12 = 0;
                                    while (i12 < iSqrt2) {
                                        ContentValues contentValues2 = new ContentValues();
                                        int i13 = (i11 * iSqrt2) + i12;
                                        String str16 = str13;
                                        contentValues2.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, strArrSplit3[i13].contains(str16) ? -1 : Integer.valueOf(Integer.valueOf(strArrSplit3[i13]).intValue()));
                                        String[] strArr2 = strArrSplit3;
                                        int i14 = i9;
                                        String str17 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf(i9 + i12), Integer.valueOf(i10 + i11));
                                        try {
                                            str5 = str3;
                                            try {
                                                if (a.this.e.update(str5, contentValues2, "id = \"" + str17 + "\"", null) <= 0) {
                                                    contentValues2.put("id", str17);
                                                    a.this.e.insert(str5, null, contentValues2);
                                                }
                                            } catch (Exception unused2) {
                                            }
                                        } catch (Exception unused3) {
                                            str5 = str3;
                                        }
                                        i12++;
                                        str13 = str16;
                                        str3 = str5;
                                        strArrSplit3 = strArr2;
                                        i9 = i14;
                                    }
                                    i11++;
                                    strArrSplit3 = strArrSplit3;
                                }
                            }
                        }
                    }
                    a.f.unlock();
                }
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            a.this.g = false;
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
    */
    public double[] a(double d2, double d3) throws Throwable {
        double d4;
        double d5;
        double d6;
        Cursor cursorRawQuery;
        Cursor cursor;
        double d7;
        String str;
        double[] dArr = new double[2];
        if (this.e != null && d2 > 0.1d && d3 > 0.1d) {
            String str2 = String.format(Locale.CHINESE, "%d,%d", Integer.valueOf((int) Math.floor(d2 * 100.0d)), Integer.valueOf((int) Math.floor(100.0d * d3)));
            String str3 = this.k;
            if (str3 != null && str3.equals(str2)) {
                d = this.l;
                d4 = this.m;
                d5 = 10000.0d;
                if (d > d5) {
                }
                if (d4 > d5) {
                }
                return dArr;
            }
            f.lock();
            Cursor cursor2 = null;
            try {
                cursorRawQuery = this.e.rawQuery("select * from galdata_new where id = \"" + str2 + "\";", null);
                try {
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception unused) {
                d6 = Double.MAX_VALUE;
            } catch (Throwable th2) {
                th = th2;
            }
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            double d8 = cursorRawQuery.getDouble(1);
                            try {
                                d6 = cursorRawQuery.getDouble(2);
                                try {
                                    int i = cursorRawQuery.getInt(3);
                                    if (d8 == 10000.0d) {
                                        d8 = Double.MAX_VALUE;
                                    }
                                    d = d6 > 0.0d ? d6 : Double.MAX_VALUE;
                                    try {
                                        long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - ((long) i);
                                        if (this.g || jCurrentTimeMillis <= 604800) {
                                            d7 = d8;
                                            str = str2;
                                            cursor = cursorRawQuery;
                                        } else {
                                            d7 = d8;
                                            str = str2;
                                            cursor = cursorRawQuery;
                                            try {
                                                a(d2, d3, 9.520999908447266d);
                                            } catch (Exception unused2) {
                                                d6 = d;
                                                cursor2 = cursor;
                                                d = d7;
                                                if (cursor2 != null) {
                                                }
                                                d4 = d6;
                                            }
                                        }
                                        this.k = str;
                                        this.l = d7;
                                        this.m = d;
                                        d4 = d;
                                        d = d7;
                                    } catch (Exception unused3) {
                                        d7 = d8;
                                        cursor = cursorRawQuery;
                                    }
                                } catch (Exception unused4) {
                                    cursor = cursorRawQuery;
                                    d = d8;
                                    cursor2 = cursor;
                                    if (cursor2 != null) {
                                    }
                                    d4 = d6;
                                    f.unlock();
                                    d5 = 10000.0d;
                                    if (d > d5) {
                                    }
                                    if (d4 > d5) {
                                    }
                                    return dArr;
                                }
                            } catch (Exception unused5) {
                                cursor = cursorRawQuery;
                                d6 = Double.MAX_VALUE;
                            }
                        } else {
                            cursor = cursorRawQuery;
                            try {
                                if (!this.g) {
                                    a(d2, d3, 9.520999908447266d);
                                }
                                d4 = Double.MAX_VALUE;
                            } catch (Exception unused6) {
                                d6 = Double.MAX_VALUE;
                                cursor2 = cursor;
                                if (cursor2 != null) {
                                    try {
                                        cursor2.close();
                                    } catch (Exception unused7) {
                                    }
                                }
                                d4 = d6;
                            }
                        }
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused8) {
                            }
                        }
                    } catch (Exception unused9) {
                        cursor = cursorRawQuery;
                        d6 = Double.MAX_VALUE;
                        cursor2 = cursor;
                        if (cursor2 != null) {
                        }
                        d4 = d6;
                        f.unlock();
                        d5 = 10000.0d;
                        if (d > d5) {
                        }
                        if (d4 > d5) {
                        }
                        return dArr;
                    }
                    f.unlock();
                } catch (Throwable th3) {
                    th = th3;
                    cursor2 = cursorRawQuery;
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Exception unused10) {
                        }
                    }
                    throw th;
                }
            }
            if (d > d5) {
                dArr[0] = d5;
            } else {
                dArr[0] = d;
            }
            if (d4 > d5) {
                dArr[1] = d5;
            } else {
                dArr[1] = d4;
            }
            return dArr;
        }
        d4 = Double.MAX_VALUE;
        d5 = 10000.0d;
        if (d > d5) {
        }
        if (d4 > d5) {
        }
        return dArr;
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
