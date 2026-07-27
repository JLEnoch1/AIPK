package com.baidu.location.e;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.wifi.ScanResult;
import android.os.AsyncTask;
import android.os.Handler;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.b.o;
import com.baidu.location.f.k;
import com.baidu.location.h.h;
import com.baidu.location.h.i;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.netease.nimlib.sdk.SDKOptions;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f4214b;
    private static final String l = h.f4406a;
    private static final String m = h.f4406a + "/ls.db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f4216c = null;
    private boolean d = false;
    private boolean e = false;
    private double f = 0.0d;
    private double g = 0.0d;
    private double h = 0.0d;
    private double i = 0.0d;
    private double j = 0.0d;
    private volatile boolean k = false;
    private Handler n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4215a = false;

    /* JADX INFO: renamed from: com.baidu.location.e.a$a, reason: collision with other inner class name */
    private class AsyncTaskC0069a extends AsyncTask<Boolean, Void, Boolean> {
        private AsyncTaskC0069a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Boolean... boolArr) {
            if (boolArr.length != 4) {
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(a.m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                return Boolean.FALSE;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                if (boolArr[0].booleanValue()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("delete from wof where ac < ");
                    sb.append(iCurrentTimeMillis - 35);
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb.toString());
                    } catch (Exception unused2) {
                    }
                }
                if (boolArr[1].booleanValue()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("delete from bdcltb09 where ac is NULL or ac < ");
                    sb2.append(iCurrentTimeMillis - 130);
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
                    } catch (Exception unused3) {
                    }
                }
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused4) {
            }
            return Boolean.TRUE;
        }
    }

    private class b extends AsyncTask<Object, Void, Boolean> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean doInBackground(Object... objArr) {
            if (objArr.length != 4) {
                a.this.k = false;
                return Boolean.FALSE;
            }
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
            try {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(a.m, (SQLiteDatabase.CursorFactory) null);
            } catch (Exception unused) {
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null) {
                a.this.k = false;
                return Boolean.FALSE;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                a.this.a((String) objArr[0], (com.baidu.location.f.a) objArr[1], sQLiteDatabaseOpenOrCreateDatabase);
                a.this.a((k) objArr[2], (BDLocation) objArr[3], sQLiteDatabaseOpenOrCreateDatabase);
                sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                sQLiteDatabaseOpenOrCreateDatabase.close();
            } catch (Exception unused2) {
            }
            a.this.k = false;
            return Boolean.TRUE;
        }
    }

    private a() {
        b();
    }

    public static synchronized a a() {
        if (f4214b == null) {
            f4214b = new a();
        }
        return f4214b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.baidu.location.f.k r30, com.baidu.location.BDLocation r31, android.database.sqlite.SQLiteDatabase r32) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.a(com.baidu.location.f.k, com.baidu.location.BDLocation, android.database.sqlite.SQLiteDatabase):void");
    }

    private void a(String str, SQLiteDatabase sQLiteDatabase) {
        if (str == null || str.equals(this.f4216c)) {
            return;
        }
        this.d = false;
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from bdcltb09 where id = ?", new String[]{str});
            this.f4216c = str;
            if (cursorRawQuery.moveToFirst()) {
                this.g = cursorRawQuery.getDouble(1) - 1235.4323d;
                this.f = cursorRawQuery.getDouble(2) - 4326.0d;
                this.h = cursorRawQuery.getDouble(3) - 2367.3217d;
                this.d = true;
            }
        } catch (Exception unused) {
            if (cursorRawQuery == null) {
                return;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        try {
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r17, com.baidu.location.f.a r18, android.database.sqlite.SQLiteDatabase r19) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.a(java.lang.String, com.baidu.location.f.a, android.database.sqlite.SQLiteDatabase):void");
    }

    private void a(String str, List<ScanResult> list) {
        this.d = false;
        this.e = false;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(m, (SQLiteDatabase.CursorFactory) null);
        } catch (Throwable unused) {
        }
        if (str != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            a(str, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (list != null && sQLiteDatabaseOpenOrCreateDatabase != null) {
            a(list, sQLiteDatabaseOpenOrCreateDatabase);
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
            return;
        }
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    private void a(List<ScanResult> list, SQLiteDatabase sQLiteDatabase) {
        double[] dArr;
        int i;
        System.currentTimeMillis();
        this.e = false;
        if (list == null || list.size() == 0 || sQLiteDatabase == null) {
            return;
        }
        int i2 = 8;
        double[] dArr2 = new double[8];
        StringBuffer stringBuffer = new StringBuffer();
        int i3 = 0;
        for (ScanResult scanResult : list) {
            if (i3 > 10) {
                break;
            }
            if (i3 > 0) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i3++;
            String strEncode2 = Jni.encode2(scanResult.BSSID.replace(Constants.COLON_SEPARATOR, ""));
            stringBuffer.append("\"");
            stringBuffer.append(strEncode2);
            stringBuffer.append("\"");
        }
        Cursor cursorRawQuery = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from wof where id in (" + stringBuffer.toString() + ");", null);
            if (cursorRawQuery.moveToFirst()) {
                double d = 0.0d;
                double d2 = 0.0d;
                boolean z = false;
                boolean z2 = false;
                int i4 = 0;
                int i5 = 0;
                while (!cursorRawQuery.isAfterLast()) {
                    double d3 = cursorRawQuery.getDouble(1) - 113.2349d;
                    double d4 = cursorRawQuery.getDouble(2) - 432.1238d;
                    int i6 = cursorRawQuery.getInt(4);
                    int i7 = cursorRawQuery.getInt(5);
                    if (i7 <= i2 || i7 <= i6) {
                        if (this.d) {
                            dArr = dArr2;
                            Location.distanceBetween(d4, d3, this.h, this.g, new float[1]);
                            if (r2[0] <= this.f + 2000.0d) {
                                d2 += d3;
                                d += d4;
                                i5++;
                                z = true;
                                i = 4;
                            }
                            cursorRawQuery.moveToNext();
                        } else {
                            dArr = dArr2;
                            if (z) {
                                float[] fArr = new float[1];
                                double d5 = i5;
                                Location.distanceBetween(d4, d3, d / d5, d2 / d5, fArr);
                                if (fArr[0] > 1000.0f) {
                                    cursorRawQuery.moveToNext();
                                }
                                i = 4;
                            } else if (z2) {
                                for (int i8 = 0; i8 < i4; i8 += 2) {
                                    float[] fArr2 = new float[1];
                                    int i9 = i8 + 1;
                                    Location.distanceBetween(d4, d3, dArr[i9], dArr[i8], fArr2);
                                    if (fArr2[0] < 1000.0f) {
                                        d2 += dArr[i8];
                                        d += dArr[i9];
                                        i5++;
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    if (i4 >= 8) {
                                        break;
                                    }
                                    int i10 = i4 + 1;
                                    dArr[i4] = d3;
                                    i4 = i10 + 1;
                                    dArr[i10] = d4;
                                } else {
                                    d2 += d3;
                                    d += d4;
                                    i5++;
                                }
                                i = 4;
                            } else {
                                int i11 = i4 + 1;
                                dArr[i4] = d3;
                                i4 = i11 + 1;
                                dArr[i11] = d4;
                                i = 4;
                                z2 = true;
                            }
                        }
                        if (i5 > i) {
                            break;
                        }
                        cursorRawQuery.moveToNext();
                    } else {
                        cursorRawQuery.moveToNext();
                        dArr = dArr2;
                    }
                    dArr2 = dArr;
                    i2 = 8;
                }
                if (i5 > 0) {
                    this.e = true;
                    double d6 = i5;
                    this.i = d2 / d6;
                    this.j = d / d6;
                }
            }
        } catch (Exception unused) {
            if (cursorRawQuery == null) {
                return;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        try {
            cursorRawQuery.close();
        } catch (Exception unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b(boolean r15) {
        /*
            r14 = this;
            boolean r0 = r14.e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            double r3 = r14.i
            double r5 = r14.j
            r7 = 4642873445846928589(0x406ecccccccccccd, double:246.4)
        Lf:
            r0 = 1
            r9 = 1
            goto L23
        L12:
            boolean r0 = r14.d
            if (r0 == 0) goto L1d
            double r3 = r14.g
            double r5 = r14.h
            double r7 = r14.f
            goto Lf
        L1d:
            r3 = 0
            r5 = r3
            r7 = r5
            r0 = 0
            r9 = 0
        L23:
            java.lang.String r10 = "{\"result\":{\"time\":\""
            if (r0 == 0) goto L9b
            r0 = 3
            r11 = 2
            r12 = 4
            java.lang.String r13 = "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}"
            if (r15 == 0) goto L64
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r10)
            java.lang.String r9 = com.baidu.location.h.i.a()
            r15.append(r9)
            r15.append(r13)
            java.lang.String r15 = r15.toString()
            java.util.Locale r9 = java.util.Locale.CHINA
            java.lang.Object[] r10 = new java.lang.Object[r12]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r10[r2] = r3
            java.lang.Double r2 = java.lang.Double.valueOf(r5)
            r10[r1] = r2
            java.lang.Double r1 = java.lang.Double.valueOf(r7)
            r10[r11] = r1
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r10[r0] = r1
            java.lang.String r15 = java.lang.String.format(r9, r15, r10)
            goto Lc7
        L64:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r10)
            java.lang.String r10 = com.baidu.location.h.i.a()
            r15.append(r10)
            r15.append(r13)
            java.lang.String r15 = r15.toString()
            java.util.Locale r10 = java.util.Locale.CHINA
            java.lang.Object[] r12 = new java.lang.Object[r12]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r12[r2] = r3
            java.lang.Double r2 = java.lang.Double.valueOf(r5)
            r12[r1] = r2
            java.lang.Double r1 = java.lang.Double.valueOf(r7)
            r12[r11] = r1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r9)
            r12[r0] = r1
            java.lang.String r15 = java.lang.String.format(r10, r15, r12)
            goto Lc7
        L9b:
            if (r15 == 0) goto Laf
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r10)
            java.lang.String r0 = com.baidu.location.h.i.a()
            r15.append(r0)
            java.lang.String r0 = "\",\"error\":\"67\"}}"
            goto Lc0
        Laf:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r10)
            java.lang.String r0 = com.baidu.location.h.i.a()
            r15.append(r0)
            java.lang.String r0 = "\",\"error\":\"63\"}}"
        Lc0:
            r15.append(r0)
            java.lang.String r15 = r15.toString()
        Lc7:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.a.b(boolean):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(m, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        if (sQLiteDatabaseOpenOrCreateDatabase == null) {
            return;
        }
        try {
            long jQueryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "wof");
            long jQueryNumEntries2 = DatabaseUtils.queryNumEntries(sQLiteDatabaseOpenOrCreateDatabase, "bdcltb09");
            boolean z = jQueryNumEntries > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            boolean z2 = jQueryNumEntries2 > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            sQLiteDatabaseOpenOrCreateDatabase.close();
            if (z || z2) {
                new AsyncTaskC0069a().execute(Boolean.valueOf(z), Boolean.valueOf(z2));
            }
        } catch (Exception unused2) {
        }
    }

    public BDLocation a(String str, List<ScanResult> list, boolean z) {
        if (!this.f4215a) {
            return new BDLocation("{\"result\":{\"time\":\"" + i.a() + "\",\"error\":\"67\"}}");
        }
        String str2 = "{\"result\":{\"time\":\"" + i.a() + "\",\"error\":\"67\"}}";
        try {
            a(str, list);
            String strB = b(true);
            if (strB != null) {
                str2 = strB;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new BDLocation(str2);
    }

    public BDLocation a(boolean z) {
        if (!this.f4215a) {
            return new BDLocation("{\"result\":{\"time\":\"" + i.a() + "\",\"error\":\"67\"}}");
        }
        com.baidu.location.f.a aVarF = com.baidu.location.f.f.a().f();
        String strD = (aVarF == null || !aVarF.e()) ? null : com.baidu.location.f.f.a().d(aVarF);
        k kVarU = com.baidu.location.f.f.a().u();
        BDLocation bDLocationA = kVarU != null ? a(strD, kVarU.f4335a, true) : null;
        if (bDLocationA != null && bDLocationA.getLocType() == 66) {
            StringBuffer stringBuffer = new StringBuffer(1024);
            stringBuffer.append(String.format(Locale.CHINA, "&ofl=%f|%f|%f", Double.valueOf(bDLocationA.getLatitude()), Double.valueOf(bDLocationA.getLongitude()), Float.valueOf(bDLocationA.getRadius())));
            if (kVarU != null && kVarU.a() > 0) {
                stringBuffer.append("&wf=");
                stringBuffer.append(com.baidu.location.f.f.a().a(15, kVarU));
            }
            if (aVarF != null) {
                stringBuffer.append(com.baidu.location.f.f.a().b(aVarF));
            }
            stringBuffer.append("&uptype=oldoff");
            stringBuffer.append(i.f(com.baidu.location.f.getServiceContext()));
            stringBuffer.append(com.baidu.location.h.b.a().a(false));
            stringBuffer.append(com.baidu.location.b.b.a().d());
        }
        return bDLocationA;
    }

    public void a(String str, com.baidu.location.f.a aVar, k kVar, BDLocation bDLocation) {
        if (this.f4215a) {
            boolean z = (aVar.b() && o.c().i()) ? false : true;
            boolean z2 = bDLocation == null || bDLocation.getLocType() != 161 || (!"wf".equals(bDLocation.getNetworkLocationType()) && bDLocation.getRadius() >= 300.0f);
            if (kVar.f4335a == null) {
                z2 = true;
            }
            if ((z && z2) || this.k) {
                return;
            }
            this.k = true;
            new b().execute(str, aVar, kVar, bDLocation);
        }
    }

    public void b() {
        try {
            File file = new File(l);
            File file2 = new File(m);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            if (file2.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS bdcltb09(id CHAR(40) PRIMARY KEY,time DOUBLE,tag DOUBLE, type DOUBLE , ac INT);");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS wof(id CHAR(15) PRIMARY KEY,mktime DOUBLE,time DOUBLE, ac INT, bc INT, cc INT);");
                sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
            this.f4215a = true;
        } catch (Throwable unused) {
            this.f4215a = false;
        }
    }

    public void c() {
        if (this.n == null) {
            this.n = new Handler();
        }
        this.n.postDelayed(new Runnable() { // from class: com.baidu.location.e.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.baidu.location.f.isServing) {
                    a.this.e();
                }
            }
        }, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
    }
}
