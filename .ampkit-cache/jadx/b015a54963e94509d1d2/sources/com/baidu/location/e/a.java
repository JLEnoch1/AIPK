package com.baidu.location.e;

import android.content.ContentValues;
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
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.SDKOptions;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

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
    */
    public void a(k kVar, BDLocation bDLocation, SQLiteDatabase sQLiteDatabase) {
        Iterator<ScanResult> it;
        SQLiteDatabase sQLiteDatabase2;
        int i;
        Cursor cursorRawQuery;
        double d;
        double d2;
        int i2;
        int i3;
        boolean z;
        String str;
        String str2;
        SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase;
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (("wf".equals(bDLocation.getNetworkLocationType()) || bDLocation.getRadius() < 300.0f) && kVar.f4335a != null) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
            System.currentTimeMillis();
            Iterator<ScanResult> it2 = kVar.f4335a.iterator();
            char c2 = 0;
            int i4 = 0;
            while (it2.hasNext()) {
                ScanResult next = it2.next();
                if (next.level != 0) {
                    int i5 = i4 + 1;
                    if (i5 > 6) {
                        return;
                    }
                    ContentValues contentValues = new ContentValues();
                    String strEncode2 = Jni.encode2(next.BSSID.replace(Constants.COLON_SEPARATOR, ""));
                    try {
                        String[] strArr = new String[1];
                        strArr[c2] = strEncode2;
                        cursorRawQuery = sQLiteDatabase3.rawQuery("select * from wof where id = ?", strArr);
                    } catch (Exception unused) {
                        it = it2;
                        sQLiteDatabase2 = sQLiteDatabase3;
                        i = i5;
                    }
                    if (cursorRawQuery != null) {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                d = cursorRawQuery.getDouble(1) - 113.2349d;
                                d2 = cursorRawQuery.getDouble(2) - 432.1238d;
                                i2 = cursorRawQuery.getInt(4);
                                i3 = cursorRawQuery.getInt(5);
                                z = true;
                            } else {
                                d = 0.0d;
                                d2 = 0.0d;
                                i2 = 0;
                                i3 = 0;
                                z = false;
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            it = it2;
                        } catch (Exception unused2) {
                            it = it2;
                        }
                        if (z) {
                            if (i3 != 0) {
                                i = i5;
                                try {
                                    float[] fArr = new float[1];
                                    Location.distanceBetween(d2, d, bDLocation.getLatitude(), bDLocation.getLongitude(), fArr);
                                    if (fArr[0] > 1500.0f) {
                                        int i6 = i3 + 1;
                                        if (i6 <= 10 || i6 <= i2 * 3) {
                                            contentValues.put("cc", Integer.valueOf(i6));
                                        } else {
                                            try {
                                                contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                                                contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + 432.1238d));
                                                contentValues.put("bc", (Integer) 1);
                                                contentValues.put("cc", (Integer) 1);
                                                contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                            } catch (Exception unused3) {
                                                sQLiteDatabase2 = sQLiteDatabase;
                                            }
                                        }
                                        str = strEncode2;
                                        str2 = "wof";
                                    } else {
                                        str = strEncode2;
                                        double d3 = i2;
                                        int i7 = i2 + 1;
                                        str2 = "wof";
                                        double d4 = i7;
                                        double longitude = ((d * d3) + bDLocation.getLongitude()) / d4;
                                        double latitude = ((d2 * d3) + bDLocation.getLatitude()) / d4;
                                        contentValues.put("mktime", Double.valueOf(longitude + 113.2349d));
                                        contentValues.put("time", Double.valueOf(latitude + 432.1238d));
                                        contentValues.put("bc", Integer.valueOf(i7));
                                        contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                    }
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    try {
                                        sQLiteDatabase2.update(str2, contentValues, "id = \"" + str + "\"", null);
                                    } catch (Exception unused4) {
                                    }
                                } catch (Exception unused5) {
                                    sQLiteDatabase2 = sQLiteDatabase;
                                }
                            }
                            sQLiteDatabase3 = sQLiteDatabase2;
                            it2 = it;
                            i4 = i;
                            c2 = 0;
                        } else {
                            try {
                                contentValues.put("mktime", Double.valueOf(bDLocation.getLongitude() + 113.2349d));
                                contentValues.put("time", Double.valueOf(bDLocation.getLatitude() + 432.1238d));
                                contentValues.put("bc", (Integer) 1);
                                contentValues.put("cc", (Integer) 1);
                                contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                                contentValues.put("id", strEncode2);
                                sQLiteDatabase3.insert("wof", null, contentValues);
                            } catch (Exception unused6) {
                            }
                        }
                        sQLiteDatabase2 = sQLiteDatabase3;
                        i = i5;
                        sQLiteDatabase3 = sQLiteDatabase2;
                        it2 = it;
                        i4 = i;
                        c2 = 0;
                    }
                }
            }
        }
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
    */
    public void a(String str, com.baidu.location.f.a aVar, SQLiteDatabase sQLiteDatabase) {
        double d;
        float f;
        if (!aVar.b() || !o.c().i()) {
            return;
        }
        System.currentTimeMillis();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() >> 28);
        String strD = com.baidu.location.f.f.a().d(aVar);
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = Integer.parseInt(jSONObject.getJSONObject("result").getString("error"));
            boolean z = true;
            double d2 = 0.0d;
            if (i == 161) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                if (jSONObject2.has("clf")) {
                    String string = jSONObject2.getString("clf");
                    if (string.equals("0")) {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("point");
                        double d3 = Double.parseDouble(jSONObject3.getString("x"));
                        d = Double.parseDouble(jSONObject3.getString("y"));
                        f = Float.parseFloat(jSONObject2.getString("radius"));
                        d2 = d3;
                        z = false;
                    } else {
                        String[] strArrSplit = string.split("\\|");
                        double d4 = Double.parseDouble(strArrSplit[0]);
                        double d5 = Double.parseDouble(strArrSplit[1]);
                        f = Float.parseFloat(strArrSplit[2]);
                        d = d5;
                        z = false;
                        d2 = d4;
                    }
                }
                if (z) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("time", Double.valueOf(d2 + 1235.4323d));
                    contentValues.put(RemoteMessageConst.Notification.TAG, Float.valueOf(f + 4326.0f));
                    contentValues.put("type", Double.valueOf(d + 2367.3217d));
                    contentValues.put("ac", Integer.valueOf(iCurrentTimeMillis));
                    if (sQLiteDatabase.update("bdcltb09", contentValues, "id = \"" + strD + "\"", null) <= 0) {
                        contentValues.put("id", strD);
                        sQLiteDatabase.insert("bdcltb09", null, contentValues);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 167) {
                sQLiteDatabase.delete("bdcltb09", "id = \"" + strD + "\"", null);
                return;
            }
            d = 0.0d;
            f = 0.0f;
            if (z) {
            }
        } catch (Exception unused) {
        }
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
    */
    private String b(boolean z) {
        double d;
        double d2;
        double d3;
        boolean z2;
        boolean z3;
        StringBuilder sb;
        String str;
        if (this.e) {
            d = this.i;
            d2 = this.j;
            d3 = 246.4d;
        } else {
            if (!this.d) {
                d = 0.0d;
                d2 = 0.0d;
                d3 = 0.0d;
                z2 = false;
                z3 = false;
                if (z2) {
                    if (z) {
                        sb = new StringBuilder();
                        sb.append("{\"result\":{\"time\":\"");
                        sb.append(i.a());
                        str = "\",\"error\":\"67\"}}";
                    } else {
                        sb = new StringBuilder();
                        sb.append("{\"result\":{\"time\":\"");
                        sb.append(i.a());
                        str = "\",\"error\":\"63\"}}";
                    }
                    sb.append(str);
                    return sb.toString();
                }
                if (z) {
                    return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + i.a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), Boolean.TRUE);
                }
                return String.format(Locale.CHINA, "{\"result\":{\"time\":\"" + i.a() + "\",\"error\":\"66\"},\"content\":{\"point\":{\"x\":\"%f\",\"y\":\"%f\"},\"radius\":\"%f\",\"isCellChanged\":\"%b\"}}", Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), Boolean.valueOf(z3));
            }
            d = this.g;
            d2 = this.h;
            d3 = this.f;
        }
        z2 = true;
        z3 = true;
        if (z2) {
        }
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
