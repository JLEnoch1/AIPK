package com.baidu.location.e;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.Poi;
import com.baidu.location.b.w;
import com.baidu.location.e.e;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f4220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f4222c;
    private double d;
    private Long e;
    private final SQLiteDatabase h;
    private final SQLiteDatabase i;
    private boolean p = false;
    private final c f = new c(this, true);
    private final c g = new c(this, false);
    private StringBuffer o = new StringBuffer();
    private StringBuffer j = null;
    private StringBuffer k = null;
    private HashSet<Long> l = new HashSet<>();
    private ConcurrentMap<Long, Integer> m = new ConcurrentHashMap();
    private ConcurrentMap<Long, String> n = new ConcurrentHashMap();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f4224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f4225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f4226c;

        private a(double d, double d2, double d3) {
            this.f4224a = d;
            this.f4225b = d2;
            this.f4226c = d3;
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.e.b$b, reason: collision with other inner class name */
    private class C0070b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4227a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f4229c;
        private BDLocation d;
        private BDLocation e;
        private BDLocation f;
        private String g;
        private LinkedHashMap<String, Integer> h;

        private C0070b(String str, Long l, BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str2, LinkedHashMap<String, Integer> linkedHashMap) {
            this.f4227a = str;
            this.f4229c = l;
            this.d = bDLocation;
            this.e = bDLocation2;
            this.f = bDLocation3;
            this.g = str2;
            this.h = linkedHashMap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                b.this.a(this.f4227a, this.f4229c, this.d);
                b.this.j = null;
                b.this.k = null;
                b.this.a(this.h);
                b.this.a(this.f, this.d, this.e, this.f4227a, this.f4229c);
                if (this.g != null) {
                    b.this.f4220a.j().a(this.g);
                }
            } catch (Exception unused) {
            }
            this.h = null;
            this.f4227a = null;
            this.g = null;
            this.f4229c = null;
            this.d = null;
            this.e = null;
            this.f = null;
        }
    }

    private final class c extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f4232c;
        private String d;
        private b e;
        private boolean f = false;
        private int g = 0;
        private long h = -1;
        private long i = -1;
        private long j = -1;
        private long k = -1;

        c(b bVar, boolean z) {
            this.e = bVar;
            this.f4232c = z ? "load" : "update";
            this.dB = new HashMap();
            this.f4231b = d.f4241a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(String str, String str2, String str3) {
            this.d = str3;
            this.f4231b = String.format("http://%s/%s", str, str2);
            a(false, "ofloc.map.baidu.com");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            this.g++;
            this.h = System.currentTimeMillis();
        }

        private boolean d() {
            if (this.g < 2) {
                return true;
            }
            if (this.h + 43200000 >= System.currentTimeMillis()) {
                return false;
            }
            this.g = 0;
            this.h = -1L;
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void e() throws Throwable {
            String strG;
            this.d = null;
            if (j()) {
                long j = this.i;
                if (j == -1 || j + 86400000 <= System.currentTimeMillis()) {
                    strG = f();
                }
                if (this.d == null) {
                    long j2 = this.j;
                    if (j2 == -1 || j2 + 86400000 <= System.currentTimeMillis()) {
                        this.d = b.this.f4220a.k().a() ? h() : i();
                    }
                }
                if (this.d == null) {
                    ExecutorService executorServiceC = w.a().c();
                    if (executorServiceC != null) {
                        a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
                        return;
                    } else {
                        e("https://ofloc.map.baidu.com/offline_loc");
                        return;
                    }
                }
                return;
            }
            strG = g();
            this.d = strG;
            if (this.d == null) {
            }
            if (this.d == null) {
            }
        }

        private String f() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                jSONObject.put("type", "0");
                jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.h.b.a().f4369c);
                jSONObject.put("ver", "1");
                jSONObject.put("prod", com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:108:? A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:110:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x015f  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x00f8 A[EXC_TOP_SPLITTER, PHI: r6 r7 r8
          0x00f8: PHI (r6v2 org.json.JSONObject) = (r6v1 org.json.JSONObject), (r6v4 org.json.JSONObject) binds: [B:66:0x012e, B:37:0x00f6] A[DONT_GENERATE, DONT_INLINE]
          0x00f8: PHI (r7v4 android.database.Cursor) = (r7v3 android.database.Cursor), (r7v9 android.database.Cursor) binds: [B:66:0x012e, B:37:0x00f6] A[DONT_GENERATE, DONT_INLINE]
          0x00f8: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v13 android.database.Cursor) binds: [B:66:0x012e, B:37:0x00f6] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:96:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String g() throws Throwable {
            Cursor cursor;
            Cursor cursorRawQuery;
            JSONObject jSONObject;
            Cursor cursorRawQuery2;
            String str;
            JSONObject jSONObject2;
            int count;
            int count2;
            Cursor cursor2 = null;
            try {
                try {
                    jSONObject2 = new JSONObject();
                    jSONObject = new JSONObject();
                    try {
                        count = 0;
                        cursorRawQuery2 = b.this.i.rawQuery(String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "CL", 5, 50), null);
                    } catch (Exception unused) {
                        cursor = null;
                        cursorRawQuery = null;
                        cursorRawQuery2 = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursorRawQuery2 = null;
                }
            } catch (Exception unused2) {
                cursor = null;
                cursorRawQuery = null;
                jSONObject = null;
                cursorRawQuery2 = null;
            }
            if (cursorRawQuery2 != null) {
                try {
                    if (cursorRawQuery2.moveToFirst()) {
                        count2 = cursorRawQuery2.getCount();
                        JSONArray jSONArray = new JSONArray();
                        while (!cursorRawQuery2.isAfterLast()) {
                            jSONArray.put(cursorRawQuery2.getString(1));
                            cursorRawQuery2.moveToNext();
                        }
                        jSONObject2.put("cell", jSONArray);
                    } else {
                        count2 = 0;
                    }
                    try {
                        cursor = null;
                        try {
                            cursorRawQuery = b.this.i.rawQuery(String.format("SELECT * FROM %s WHERE frequency>%d ORDER BY frequency DESC LIMIT %d;", "AP", 5, 50), null);
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        count = cursorRawQuery.getCount();
                                        JSONArray jSONArray2 = new JSONArray();
                                        while (!cursorRawQuery.isAfterLast()) {
                                            jSONArray2.put(cursorRawQuery.getString(1));
                                            cursorRawQuery.moveToNext();
                                        }
                                        jSONObject2.put("ap", jSONArray2);
                                    }
                                } catch (Exception unused3) {
                                    if (cursorRawQuery != null) {
                                    }
                                    if (cursorRawQuery2 != null) {
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursorRawQuery;
                                    if (cursor2 != null) {
                                    }
                                    if (cursorRawQuery2 == null) {
                                    }
                                }
                            }
                            jSONObject.put("type", "1");
                            jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.h.b.a().f4369c);
                            jSONObject.put("ver", "1");
                            jSONObject.put("prod", com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e);
                            if (count2 != 0 || count != 0) {
                                jSONObject.put(com.taobao.accs.common.Constants.KEY_MODEL, jSONObject2);
                            }
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused4) {
                                }
                            }
                        } catch (Exception unused5) {
                            cursorRawQuery = cursor;
                            if (cursorRawQuery != null) {
                                try {
                                    cursorRawQuery.close();
                                } catch (Exception unused6) {
                                }
                            }
                            if (cursorRawQuery2 != null) {
                            }
                            if (jSONObject == null) {
                                str = cursor;
                            }
                            return jSONObject != null ? str : str;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                try {
                                    cursor2.close();
                                } catch (Exception unused7) {
                                }
                            }
                            if (cursorRawQuery2 == null) {
                                throw th;
                            }
                            try {
                                cursorRawQuery2.close();
                                throw th;
                            } catch (Exception unused8) {
                                throw th;
                            }
                        }
                    } catch (Exception unused9) {
                        cursor = null;
                    } catch (Throwable th4) {
                        th = th4;
                        cursor = null;
                    }
                } catch (Exception unused10) {
                    cursorRawQuery = null;
                    cursor = null;
                    if (cursorRawQuery != null) {
                    }
                    if (cursorRawQuery2 != null) {
                    }
                    if (jSONObject == null) {
                    }
                    if (jSONObject != null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cursor2 = null;
                    if (cursor2 != null) {
                    }
                    if (cursorRawQuery2 == null) {
                    }
                }
                if (cursorRawQuery2 != null) {
                    try {
                        cursorRawQuery2.close();
                    } catch (Exception unused11) {
                    }
                }
            }
            if (jSONObject == null || jSONObject.has(com.taobao.accs.common.Constants.KEY_MODEL)) {
                str = cursor;
            } else {
                long j = this.k;
                if (j == -1 || j + 86400000 < System.currentTimeMillis()) {
                    String strEncodeOfflineLocationUpdateRequest = Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
                    this.k = System.currentTimeMillis();
                    str = strEncodeOfflineLocationUpdateRequest;
                }
            }
            if (jSONObject != null && jSONObject.has(com.taobao.accs.common.Constants.KEY_MODEL)) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
        }

        private String h() {
            JSONObject jSONObject;
            try {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "2");
                    jSONObject.put("ver", "1");
                    jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.h.b.a().f4369c);
                    jSONObject.put("prod", com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e);
                    this.j = System.currentTimeMillis();
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        private String i() {
            JSONObject jSONObject;
            JSONObject jSONObjectB;
            try {
                jSONObjectB = b.this.f4220a.k().b();
            } catch (Exception unused) {
            }
            if (jSONObjectB != null) {
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", "3");
                    jSONObject.put("ver", "1");
                    jSONObject.put(EngineImpl.KEY_CUID, com.baidu.location.h.b.a().f4369c);
                    jSONObject.put("prod", com.baidu.location.h.b.f + Constants.COLON_SEPARATOR + com.baidu.location.h.b.e);
                    jSONObject.put("rgc", jSONObjectB);
                    this.j = System.currentTimeMillis();
                } catch (Exception unused2) {
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                return Jni.encodeOfflineLocationUpdateRequest(jSONObject.toString());
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean j() throws Throwable {
            Throwable th;
            Cursor cursor;
            Cursor cursor2;
            Cursor cursorRawQuery;
            Cursor cursorRawQuery2 = null;
            boolean z = true;
            try {
                try {
                    cursorRawQuery = b.this.h.rawQuery("SELECT COUNT(*) FROM AP;", null);
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                cursor2 = null;
            } catch (Throwable th2) {
                th = th2;
                cursor = null;
            }
            try {
                cursorRawQuery2 = b.this.h.rawQuery("SELECT COUNT(*) FROM CL", null);
            } catch (Exception unused3) {
                cursor2 = cursorRawQuery2;
                cursorRawQuery2 = cursorRawQuery;
                if (cursorRawQuery2 != null) {
                    try {
                        cursorRawQuery2.close();
                    } catch (Exception unused4) {
                    }
                }
                if (cursor2 != null) {
                    cursor2.close();
                }
                return z;
            } catch (Throwable th3) {
                cursor = cursorRawQuery2;
                cursorRawQuery2 = cursorRawQuery;
                th = th3;
                if (cursorRawQuery2 != null) {
                    try {
                        cursorRawQuery2.close();
                    } catch (Exception unused5) {
                    }
                }
                if (cursor == null) {
                    throw th;
                }
                try {
                    cursor.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
            if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery2 != null && cursorRawQuery2.moveToFirst()) {
                if (cursorRawQuery.getInt(0) == 0) {
                    if (cursorRawQuery2.getInt(0) != 0) {
                        z = false;
                    }
                }
                return z;
            }
            if (cursorRawQuery != null) {
                try {
                    cursorRawQuery.close();
                } catch (Exception unused7) {
                }
            }
            if (cursorRawQuery2 != null) {
                cursorRawQuery2.close();
            }
            return z;
        }

        void a() throws Throwable {
            if (!d() || this.f) {
                return;
            }
            b.this.g.e();
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            if (z && this.dA != null) {
                new Thread() { // from class: com.baidu.location.e.b.c.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        JSONObject jSONObject3;
                        SQLiteDatabase sQLiteDatabase;
                        String str;
                        String str2;
                        String str3;
                        String str4;
                        JSONObject jSONObject4;
                        JSONObject jSONObject5;
                        int i;
                        String str5;
                        JSONObject jSONObject6;
                        String str6;
                        Iterator<String> it;
                        String str7;
                        String str8;
                        String str9;
                        int i2;
                        String str10;
                        String str11 = "CL";
                        String str12 = "AP";
                        super.run();
                        if (b.this.h == null || b.this.i == null || !b.this.h.isOpen() || !b.this.i.isOpen()) {
                            c.this.f = false;
                            return;
                        }
                        try {
                            str10 = c.this.dA;
                        } catch (Exception e) {
                            e = e;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        if (str10 != null) {
                            jSONObject2 = new JSONObject(str10);
                            try {
                                jSONObject = jSONObject2.has(com.taobao.accs.common.Constants.KEY_MODEL) ? jSONObject2.getJSONObject(com.taobao.accs.common.Constants.KEY_MODEL) : null;
                            } catch (Exception e2) {
                                e = e2;
                                jSONObject = null;
                            }
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                e.printStackTrace();
                            }
                            jSONObject3 = jSONObject2.has("rgc") ? jSONObject2.getJSONObject("rgc") : null;
                        } else {
                            jSONObject3 = null;
                            jSONObject = null;
                            jSONObject2 = null;
                        }
                        try {
                            b.this.h.beginTransaction();
                            b.this.i.beginTransaction();
                        } catch (Exception unused) {
                        }
                        try {
                            try {
                                if (jSONObject3 != null) {
                                    try {
                                        b.this.f4220a.k().a(jSONObject3);
                                    } catch (Exception unused2) {
                                        c.this.c();
                                        if (b.this.h != null && b.this.h.isOpen()) {
                                            b.this.h.endTransaction();
                                        }
                                        if (b.this.i != null && b.this.i.isOpen()) {
                                            sQLiteDatabase = b.this.i;
                                        }
                                        c cVar = c.this;
                                        cVar.dA = null;
                                        cVar.f = false;
                                    }
                                }
                                if (jSONObject2 != null && jSONObject2.has("type") && jSONObject2.getString("type").equals("0")) {
                                    c.this.i = System.currentTimeMillis();
                                }
                                if (jSONObject2 != null && jSONObject2.has("bdlist")) {
                                    c.this.e.a(jSONObject2.getString("bdlist").split(";"));
                                }
                                if (jSONObject2 != null && jSONObject2.has("loadurl")) {
                                    c.this.e.a(jSONObject2.getJSONObject("loadurl").getString(com.taobao.accs.common.Constants.KEY_HOST), jSONObject2.getJSONObject("loadurl").getString(bt.e), jSONObject2.getJSONObject("loadurl").getString(HiAnalyticsConstant.Direction.REQUEST));
                                }
                                String str13 = "cell";
                                String str14 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                                if (jSONObject == null || !jSONObject.has("cell")) {
                                    str = "cell";
                                    str2 = "CL";
                                    str3 = "AP";
                                } else {
                                    JSONObject jSONObject7 = jSONObject.getJSONObject("cell");
                                    Iterator<String> itKeys = jSONObject7.keys();
                                    StringBuffer stringBuffer = new StringBuffer();
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    StringBuffer stringBuffer3 = new StringBuffer();
                                    int i3 = 0;
                                    boolean z2 = true;
                                    int i4 = 0;
                                    int i5 = 0;
                                    boolean z3 = true;
                                    boolean z4 = true;
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        String string = jSONObject7.getString(next);
                                        Double dValueOf = Double.valueOf(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP)[3]);
                                        if (z2) {
                                            jSONObject6 = jSONObject7;
                                            z2 = false;
                                        } else {
                                            jSONObject6 = jSONObject7;
                                            stringBuffer2.append(',');
                                        }
                                        stringBuffer2.append(next);
                                        int i6 = i3 + 1;
                                        if (dValueOf.doubleValue() > 0.0d) {
                                            if (z4) {
                                                it = itKeys;
                                                z4 = false;
                                            } else {
                                                it = itKeys;
                                                stringBuffer3.append(',');
                                            }
                                            stringBuffer3.append('(');
                                            stringBuffer3.append(next);
                                            stringBuffer3.append(',');
                                            stringBuffer3.append(string);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            str7 = str11;
                                            str6 = str12;
                                            sb.append(System.currentTimeMillis() / 1000);
                                            stringBuffer3.append(sb.toString());
                                            stringBuffer3.append(')');
                                            i4++;
                                        } else {
                                            str6 = str12;
                                            it = itKeys;
                                            str7 = str11;
                                            if (z3) {
                                                z3 = false;
                                            } else {
                                                stringBuffer.append(',');
                                            }
                                            stringBuffer.append(next);
                                            i5++;
                                        }
                                        int i7 = i4;
                                        int i8 = i5;
                                        if (i6 >= 100) {
                                            str8 = str13;
                                            str9 = str7;
                                            b.this.i.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString()));
                                            stringBuffer2.setLength(0);
                                            i3 = i6 - 100;
                                            i2 = 100;
                                            z2 = true;
                                        } else {
                                            str8 = str13;
                                            str9 = str7;
                                            i3 = i6;
                                            i2 = 100;
                                        }
                                        if (i7 >= i2) {
                                            b.this.h.execSQL(String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString()));
                                            stringBuffer3.setLength(0);
                                            i4 = i7 - 100;
                                            i2 = 100;
                                            z4 = true;
                                        } else {
                                            i4 = i7;
                                        }
                                        if (i8 >= i2) {
                                            b.this.h.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString()));
                                            stringBuffer.setLength(0);
                                            i5 = i8 - 100;
                                            z3 = true;
                                        } else {
                                            i5 = i8;
                                        }
                                        itKeys = it;
                                        jSONObject7 = jSONObject6;
                                        str13 = str8;
                                        str11 = str9;
                                        str12 = str6;
                                    }
                                    str = str13;
                                    str2 = str11;
                                    str3 = str12;
                                    if (i3 > 0) {
                                        b.this.i.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer2.toString()));
                                    }
                                    if (i4 > 0) {
                                        b.this.h.execSQL(String.format("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer3.toString()));
                                    }
                                    if (i5 > 0) {
                                        b.this.h.execSQL(String.format("DELETE FROM CL WHERE id IN (%s);", stringBuffer.toString()));
                                    }
                                }
                                String str15 = "ap";
                                if (jSONObject == null || !jSONObject.has("ap")) {
                                    str4 = "ap";
                                    jSONObject4 = jSONObject;
                                } else {
                                    JSONObject jSONObject8 = jSONObject.getJSONObject("ap");
                                    Iterator<String> itKeys2 = jSONObject8.keys();
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    StringBuffer stringBuffer5 = new StringBuffer();
                                    StringBuffer stringBuffer6 = new StringBuffer();
                                    int i9 = 0;
                                    boolean z5 = true;
                                    int i10 = 0;
                                    int i11 = 0;
                                    boolean z6 = true;
                                    boolean z7 = true;
                                    while (true) {
                                        str4 = str15;
                                        if (!itKeys2.hasNext()) {
                                            break;
                                        }
                                        Iterator<String> it2 = itKeys2;
                                        String next2 = itKeys2.next();
                                        JSONObject jSONObject9 = jSONObject;
                                        String string2 = jSONObject8.getString(next2);
                                        Double dValueOf2 = Double.valueOf(string2.split(str14)[3]);
                                        if (z5) {
                                            jSONObject5 = jSONObject8;
                                            z5 = false;
                                        } else {
                                            jSONObject5 = jSONObject8;
                                            stringBuffer5.append(',');
                                        }
                                        stringBuffer5.append(next2);
                                        i9++;
                                        if (dValueOf2.doubleValue() > 0.0d) {
                                            if (z7) {
                                                z7 = false;
                                            } else {
                                                stringBuffer6.append(',');
                                            }
                                            stringBuffer6.append('(');
                                            stringBuffer6.append(next2);
                                            stringBuffer6.append(',');
                                            stringBuffer6.append(string2);
                                            stringBuffer6.append(str14 + (System.currentTimeMillis() / 1000));
                                            stringBuffer6.append(')');
                                            i10++;
                                        } else {
                                            if (z6) {
                                                z6 = false;
                                            } else {
                                                stringBuffer4.append(',');
                                            }
                                            stringBuffer4.append(next2);
                                            i11++;
                                        }
                                        if (i9 >= 100) {
                                            b.this.i.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString()));
                                            stringBuffer5.setLength(0);
                                            i9 -= 100;
                                            i = 100;
                                            z5 = true;
                                        } else {
                                            i = 100;
                                        }
                                        if (i10 >= i) {
                                            str5 = str14;
                                            b.this.h.execSQL(String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString()));
                                            stringBuffer6.setLength(0);
                                            i10 -= 100;
                                            z7 = true;
                                        } else {
                                            str5 = str14;
                                        }
                                        if (i11 > 0) {
                                            b.this.h.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString()));
                                        }
                                        jSONObject = jSONObject9;
                                        str15 = str4;
                                        itKeys2 = it2;
                                        str14 = str5;
                                        jSONObject8 = jSONObject5;
                                    }
                                    jSONObject4 = jSONObject;
                                    if (i9 > 0) {
                                        b.this.i.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer5.toString()));
                                    }
                                    if (i10 > 0) {
                                        b.this.h.execSQL(String.format("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES %s;", stringBuffer6.toString()));
                                    }
                                    if (i11 > 0) {
                                        b.this.h.execSQL(String.format("DELETE FROM AP WHERE id IN (%s);", stringBuffer4.toString()));
                                    }
                                }
                                b.this.h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str3, str3, 200000));
                                b.this.h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str2, str2, 200000));
                                b.this.i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str3, str3, 10000));
                                b.this.i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str2, str2, 10000));
                                if (jSONObject4 != null) {
                                    JSONObject jSONObject10 = jSONObject4;
                                    if (!jSONObject10.has(str4) && !jSONObject10.has(str)) {
                                        c.this.c();
                                    }
                                }
                                b.this.h.setTransactionSuccessful();
                                b.this.i.setTransactionSuccessful();
                                if (b.this.h != null && b.this.h.isOpen()) {
                                    b.this.h.endTransaction();
                                }
                                if (b.this.i != null && b.this.i.isOpen()) {
                                    sQLiteDatabase = b.this.i;
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Exception unused3) {
                            }
                            c cVar2 = c.this;
                            cVar2.dA = null;
                            cVar2.f = false;
                        } catch (Throwable th) {
                            try {
                                if (b.this.h != null && b.this.h.isOpen()) {
                                    b.this.h.endTransaction();
                                }
                                if (b.this.i != null && b.this.i.isOpen()) {
                                    b.this.i.endTransaction();
                                }
                            } catch (Exception unused4) {
                            }
                            c cVar3 = c.this;
                            cVar3.dA = null;
                            cVar3.f = false;
                            throw th;
                        }
                    }
                }.start();
            } else {
                this.f = false;
                c();
            }
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.f = true;
            this.dy = this.f4231b;
            this.dB.clear();
            this.dB.put("qt", this.f4232c);
            this.dB.put(HiAnalyticsConstant.Direction.REQUEST, this.d);
        }
    }

    b(d dVar) {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        this.f4220a = dVar;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase2 = null;
        try {
            File file = new File(dVar.c(), "ofl_location.db");
            if (!file.exists()) {
                file.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused) {
            sQLiteDatabaseOpenOrCreateDatabase = null;
        }
        this.h = sQLiteDatabaseOpenOrCreateDatabase;
        if (sQLiteDatabaseOpenOrCreateDatabase != null) {
            try {
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY,x DOUBLE,y DOUBLE,r INTEGER,cl DOUBLE,timestamp INTEGER, frequency INTEGER DEFAULT 0);");
            } catch (Exception unused2) {
            }
        }
        try {
            File file2 = new File(this.f4220a.c(), "ofl_statistics.db");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            sQLiteDatabaseOpenOrCreateDatabase2 = SQLiteDatabase.openOrCreateDatabase(file2, (SQLiteDatabase.CursorFactory) null);
        } catch (Exception unused3) {
        }
        this.i = sQLiteDatabaseOpenOrCreateDatabase2;
        if (sQLiteDatabaseOpenOrCreateDatabase2 != null) {
            try {
                sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS AP (id LONG PRIMARY KEY, originid VARCHAR(15), frequency INTEGER DEFAULT 0);");
                sQLiteDatabaseOpenOrCreateDatabase2.execSQL("CREATE TABLE IF NOT EXISTS CL (id LONG PRIMARY KEY, originid VARCHAR(40), frequency INTEGER DEFAULT 0);");
            } catch (Exception unused4) {
            }
        }
    }

    private double a(double d, double d2, double d3, double d4) {
        double d5 = d4 - d2;
        double d6 = d3 - d;
        double radians = Math.toRadians(d);
        Math.toRadians(d2);
        double radians2 = Math.toRadians(d3);
        Math.toRadians(d4);
        double radians3 = Math.toRadians(d5);
        double radians4 = Math.toRadians(d6) / 2.0d;
        double d7 = radians3 / 2.0d;
        double dSin = (Math.sin(radians4) * Math.sin(radians4)) + (Math.cos(radians) * Math.cos(radians2) * Math.sin(d7) * Math.sin(d7));
        return Math.atan2(Math.sqrt(dSin), Math.sqrt(1.0d - dSin)) * 2.0d * 6378137.0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int a(ArrayList<a> arrayList, double d) {
        boolean z;
        if (arrayList.size() == 0) {
            return 0;
        }
        int i = 0;
        do {
            if (arrayList.size() >= 3) {
                double d2 = 0.0d;
                double d3 = 0.0d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    d2 += arrayList.get(i2).f4224a;
                    d3 += arrayList.get(i2).f4225b;
                }
                double size = d2 / ((double) arrayList.size());
                double size2 = d3 / ((double) arrayList.size());
                double d4 = -1.0d;
                int i3 = 0;
                int i4 = -1;
                while (i3 < arrayList.size()) {
                    double d5 = size;
                    int i5 = i3;
                    int i6 = i4;
                    double dA = a(size2, d5, arrayList.get(i3).f4225b, arrayList.get(i3).f4224a);
                    if (dA > d4) {
                        d4 = dA;
                        i4 = i5;
                    } else {
                        i4 = i6;
                    }
                    i3 = i5 + 1;
                    size = d5;
                }
                int i7 = i4;
                if (d4 <= d || i7 < 0 || i7 >= arrayList.size()) {
                    z = false;
                } else {
                    i++;
                    arrayList.remove(i7);
                    z = true;
                }
            }
        } while (z);
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDLocation a(Long l) throws Throwable {
        double d;
        Cursor cursorRawQuery;
        double d2;
        int i;
        double d3;
        double d4;
        int i2 = 0;
        this.p = false;
        Long l2 = this.e;
        Cursor cursor = null;
        boolean z = true;
        if (l2 == null || !l2.equals(l)) {
            d = 0.0d;
            try {
                cursorRawQuery = this.h.rawQuery(String.format(Locale.US, "SELECT * FROM CL WHERE id = %d AND timestamp + %d > %d;", l, 15552000, Long.valueOf(System.currentTimeMillis() / 1000)), null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.moveToFirst()) {
                                if (cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("cl")) > 0.0d) {
                                    try {
                                        d2 = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("x"));
                                        try {
                                            d = cursorRawQuery.getDouble(cursorRawQuery.getColumnIndex("y"));
                                            i2 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("r"));
                                            if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("timestamp")) + 604800 < System.currentTimeMillis() / 1000) {
                                                this.p = true;
                                            }
                                            if (i2 < 300) {
                                                i2 = 300;
                                            } else if (2000 < i2) {
                                                i2 = 2000;
                                            }
                                            this.f4222c = d2;
                                            this.d = d;
                                            this.f4221b = i2;
                                            this.e = l;
                                            d4 = d;
                                            d = d2;
                                        } catch (Exception unused) {
                                            if (cursorRawQuery != null) {
                                                try {
                                                    cursorRawQuery.close();
                                                } catch (Exception unused2) {
                                                }
                                            }
                                            i = i2;
                                            d3 = d2;
                                        }
                                    } catch (Exception unused3) {
                                        d2 = 0.0d;
                                    }
                                } else {
                                    d4 = 0.0d;
                                    z = false;
                                }
                                if (cursorRawQuery != null) {
                                    try {
                                        cursorRawQuery.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                i = i2;
                                d3 = d;
                                d = d4;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursorRawQuery;
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Exception unused5) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception unused6) {
                        d2 = 0.0d;
                        z = false;
                        if (cursorRawQuery != null) {
                        }
                        i = i2;
                        d3 = d2;
                        if (z) {
                        }
                    }
                }
            } catch (Exception unused7) {
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            d3 = this.f4222c;
            d = this.d;
            i = this.f4221b;
        }
        if (z) {
            return null;
        }
        BDLocation bDLocation = new BDLocation();
        bDLocation.setRadius(i);
        bDLocation.setLatitude(d);
        bDLocation.setLongitude(d3);
        bDLocation.setNetworkLocationType("cl");
        bDLocation.setLocType(66);
        return bDLocation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x034b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x035c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x014b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private BDLocation a(LinkedHashMap<String, Integer> linkedHashMap, BDLocation bDLocation, int i) throws Throwable {
        int i2;
        double latitude;
        double longitude;
        Cursor cursor;
        double d;
        double d2;
        boolean z;
        double d3;
        Cursor cursor2;
        double d4;
        int i3;
        boolean z2;
        Long lValueOf;
        double d5;
        double d6;
        int i4;
        double d7;
        int i5;
        Cursor cursor3;
        ArrayList<a> arrayList;
        int i6;
        Long l;
        int i7;
        int i8 = 0;
        this.o.setLength(0);
        int i9 = 1;
        if (bDLocation != null) {
            latitude = bDLocation.getLatitude();
            longitude = bDLocation.getLongitude();
            i2 = 1;
        } else {
            i2 = 0;
            latitude = 0.0d;
            longitude = 0.0d;
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Map.Entry<String, Integer>> it = linkedHashMap.entrySet().iterator();
        boolean z3 = true;
        for (int i10 = 0; i10 < Math.min(linkedHashMap.size(), 30); i10++) {
            Map.Entry<String, Integer> next = it.next();
            String key = next.getKey();
            Integer value = next.getValue();
            if (value.intValue() < 0) {
                value = Integer.valueOf(-value.intValue());
            }
            Long lEncode3 = Jni.encode3(key);
            if (lEncode3 != null) {
                this.n.put(lEncode3, key);
                if (z3) {
                    z3 = false;
                } else {
                    stringBuffer.append(',');
                }
                this.m.put(lEncode3, value);
                stringBuffer.append(lEncode3);
            }
        }
        int i11 = 3;
        int i12 = 2;
        Cursor cursor4 = null;
        try {
            Cursor cursorRawQuery = this.h.rawQuery(String.format(Locale.US, "SELECT * FROM AP WHERE id IN (%s) AND timestamp+%d>%d;", stringBuffer, 7776000, Long.valueOf(System.currentTimeMillis() / 1000)), null);
            if (cursorRawQuery != null) {
                try {
                    try {
                        if (cursorRawQuery.moveToFirst()) {
                            ArrayList<a> arrayList2 = new ArrayList<>();
                            while (!cursorRawQuery.isAfterLast()) {
                                try {
                                    lValueOf = Long.valueOf(cursorRawQuery.getLong(i8));
                                    d5 = cursorRawQuery.getDouble(i9);
                                    d6 = cursorRawQuery.getDouble(i12);
                                    i4 = cursorRawQuery.getInt(i11);
                                    d7 = cursorRawQuery.getDouble(4);
                                    i5 = cursorRawQuery.getInt(5);
                                    this.l.add(lValueOf);
                                    cursor3 = cursorRawQuery;
                                } catch (Exception unused) {
                                    cursor = cursor4;
                                    cursor2 = cursorRawQuery;
                                }
                                try {
                                    if (i5 + 604800 < System.currentTimeMillis() / 1000) {
                                        try {
                                            try {
                                                if (this.o.length() > 0) {
                                                    this.o.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                }
                                                StringBuffer stringBuffer2 = this.o;
                                                Locale locale = Locale.US;
                                                Object[] objArr = new Object[i11];
                                                objArr[i8] = lValueOf;
                                                objArr[i9] = this.n.get(lValueOf);
                                                objArr[i12] = Integer.valueOf(ComplexPt.TEN_THOUSAND);
                                                stringBuffer2.append(String.format(locale, "(%d,\"%s\",%d)", objArr));
                                                if (d7 > 0.0d) {
                                                    try {
                                                        cursor3.moveToNext();
                                                        cursorRawQuery = cursor3;
                                                        cursor4 = null;
                                                        i11 = 3;
                                                    } catch (Exception unused2) {
                                                        d = 0.0d;
                                                        d2 = 0.0d;
                                                        cursor4 = cursor3;
                                                        cursor = null;
                                                        z = false;
                                                        if (cursor4 != null) {
                                                        }
                                                        d3 = d2;
                                                        if (z) {
                                                        }
                                                    }
                                                } else {
                                                    if (d5 <= 0.0d || d6 <= 0.0d || i4 <= 0 || i4 >= 1000) {
                                                        arrayList = arrayList2;
                                                        i6 = i2;
                                                        cursor2 = cursor3;
                                                        cursor = null;
                                                    } else {
                                                        if (i2 == i9) {
                                                            l = lValueOf;
                                                            cursor2 = cursor3;
                                                            cursor = null;
                                                            arrayList = arrayList2;
                                                            i6 = i2;
                                                            i7 = 30;
                                                            try {
                                                                try {
                                                                    if (a(latitude, longitude, d6, d5) > 10000.0d) {
                                                                    }
                                                                } catch (Exception unused3) {
                                                                    cursor4 = cursor2;
                                                                    i8 = 0;
                                                                    d = 0.0d;
                                                                    d2 = 0.0d;
                                                                    z = false;
                                                                    if (cursor4 != null) {
                                                                        try {
                                                                            cursor4.close();
                                                                        } catch (Exception unused4) {
                                                                        }
                                                                    }
                                                                    d3 = d2;
                                                                    if (z) {
                                                                    }
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                cursor4 = cursor2;
                                                                if (cursor4 != null) {
                                                                }
                                                                throw th;
                                                            }
                                                        } else {
                                                            l = lValueOf;
                                                            arrayList = arrayList2;
                                                            i6 = i2;
                                                            cursor2 = cursor3;
                                                            i7 = 30;
                                                            cursor = null;
                                                        }
                                                        int iMin = Math.min(100, Math.max(i7, this.m.get(l).intValue()));
                                                        arrayList.add(new a(d5, d6, Math.exp(Math.pow(Math.max(50.0d, i4), 0.6d) * (-0.065d) * ((iMin > 70 ? ((double) (iMin - 70)) / 30.0d : ((double) (iMin - 70)) / 50.0d) + 1.0d))));
                                                    }
                                                    cursor2.moveToNext();
                                                    arrayList2 = arrayList;
                                                    cursor4 = cursor;
                                                    cursorRawQuery = cursor2;
                                                    i2 = i6;
                                                    i9 = 1;
                                                    i11 = 3;
                                                    i12 = 2;
                                                    i8 = 0;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                cursor4 = cursor3;
                                                if (cursor4 != null) {
                                                    try {
                                                        cursor4.close();
                                                    } catch (Exception unused5) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (Exception unused6) {
                                            cursor4 = cursor3;
                                            d = 0.0d;
                                            d2 = 0.0d;
                                            cursor = null;
                                            z = false;
                                            if (cursor4 != null) {
                                            }
                                            d3 = d2;
                                            if (z) {
                                            }
                                        }
                                    } else if (d7 > 0.0d) {
                                    }
                                } catch (Exception unused7) {
                                    cursor2 = cursor3;
                                    cursor = null;
                                    cursor4 = cursor2;
                                    i8 = 0;
                                    d = 0.0d;
                                    d2 = 0.0d;
                                    z = false;
                                    if (cursor4 != null) {
                                    }
                                    d3 = d2;
                                    if (z) {
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    cursor4 = cursor2;
                                    if (cursor4 != null) {
                                    }
                                    throw th;
                                }
                            }
                            ArrayList<a> arrayList3 = arrayList2;
                            cursor = cursor4;
                            cursor2 = cursorRawQuery;
                            int i13 = i2;
                            try {
                                a(arrayList3, 1000.0d);
                                double d8 = 0.0d;
                                double d9 = 0.0d;
                                double d10 = 0.0d;
                                for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                                    a aVar = arrayList3.get(i14);
                                    double d11 = aVar.f4226c;
                                    if (d11 > 0.0d) {
                                        d8 += aVar.f4224a * d11;
                                        d10 += aVar.f4225b * d11;
                                        d9 += d11;
                                    }
                                }
                                if (d9 <= 0.0d || d8 <= 0.0d || d10 <= 0.0d) {
                                    d = 0.0d;
                                    d4 = 0.0d;
                                    i3 = i13;
                                    z2 = false;
                                    i8 = 0;
                                } else {
                                    d = d8 / d9;
                                    d4 = d10 / d9;
                                    float fA = 0.0f;
                                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                                        try {
                                            fA = (float) (((double) fA) + a(d, d4, arrayList3.get(i15).f4224a, arrayList3.get(i15).f4225b));
                                        } catch (Exception unused8) {
                                            d2 = d4;
                                            cursor4 = cursor2;
                                            i8 = 0;
                                            z = true;
                                            if (cursor4 != null) {
                                            }
                                            d3 = d2;
                                            if (z) {
                                            }
                                        }
                                    }
                                    int iRound = Math.round(fA / arrayList3.size());
                                    if (iRound < 30) {
                                        i3 = i13;
                                        z2 = true;
                                        i8 = 30;
                                    } else if (100 < iRound) {
                                        i3 = i13;
                                        z2 = true;
                                        i8 = 100;
                                    } else {
                                        i8 = iRound;
                                        i3 = i13;
                                        z2 = true;
                                    }
                                }
                                if (i3 == 0) {
                                    try {
                                        if (arrayList3.size() <= 1) {
                                            z2 = false;
                                        }
                                    } catch (Exception unused9) {
                                        z = z2;
                                        d2 = d4;
                                        cursor4 = cursor2;
                                        if (cursor4 != null) {
                                        }
                                        d3 = d2;
                                        if (z) {
                                        }
                                    }
                                }
                                if (arrayList3.size() < i) {
                                    boolean z4 = (((double) arrayList3.size()) * 1.0d) / ((double) linkedHashMap.size()) < 0.5d ? false : z2;
                                    if (i3 == 1 && z4) {
                                        try {
                                            if (a(latitude, longitude, d4, d) > 10000.0d) {
                                            }
                                            if (cursor2 != null) {
                                                try {
                                                    cursor2.close();
                                                } catch (Exception unused10) {
                                                }
                                            }
                                            d3 = d4;
                                        } catch (Exception unused11) {
                                            z = z4;
                                            d2 = d4;
                                            cursor4 = cursor2;
                                            if (cursor4 != null) {
                                            }
                                            d3 = d2;
                                        }
                                    }
                                    z = z4;
                                    if (cursor2 != null) {
                                    }
                                    d3 = d4;
                                }
                            } catch (Exception unused12) {
                                d = 0.0d;
                                d2 = 0.0d;
                                cursor4 = cursor2;
                                i8 = 0;
                                z = false;
                                if (cursor4 != null) {
                                }
                                d3 = d2;
                                if (z) {
                                }
                            }
                        } else {
                            cursor = null;
                            cursor2 = cursorRawQuery;
                            d = 0.0d;
                            d4 = 0.0d;
                            i8 = 0;
                        }
                        z = false;
                        if (cursor2 != null) {
                        }
                        d3 = d4;
                    } catch (Exception unused13) {
                        cursor = cursor4;
                        cursor2 = cursorRawQuery;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    cursor2 = cursorRawQuery;
                }
            }
        } catch (Exception unused14) {
            cursor = null;
            d = 0.0d;
            d2 = 0.0d;
        } catch (Throwable th5) {
            th = th5;
        }
        if (z) {
            return cursor;
        }
        BDLocation bDLocation2 = new BDLocation();
        bDLocation2.setRadius(i8);
        bDLocation2.setLatitude(d3);
        bDLocation2.setLongitude(d);
        bDLocation2.setNetworkLocationType("wf");
        bDLocation2.setLocType(66);
        return bDLocation2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(BDLocation bDLocation, BDLocation bDLocation2, BDLocation bDLocation3, String str, Long l) {
        if (bDLocation == null || bDLocation.getLocType() != 161) {
            return;
        }
        if (bDLocation2 != null && bDLocation.getNetworkLocationType() != null && bDLocation.getNetworkLocationType().equals("cl") && a(bDLocation2.getLatitude(), bDLocation2.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) > 300.0d) {
            Locale locale = Locale.US;
            String str2 = String.format(locale, "UPDATE CL SET cl = 0 WHERE id = %d;", l);
            String str3 = String.format(locale, "INSERT OR REPLACE INTO CL VALUES (%d,\"%s\",%d);", l, str, Integer.valueOf(ComplexPt.TEN_THOUSAND));
            try {
                this.h.execSQL(str2);
                this.i.execSQL(str3);
            } catch (Exception unused) {
            }
        }
        if (bDLocation3 == null || bDLocation.getNetworkLocationType() == null || !bDLocation.getNetworkLocationType().equals("wf") || a(bDLocation3.getLatitude(), bDLocation3.getLongitude(), bDLocation.getLatitude(), bDLocation.getLongitude()) <= 100.0d) {
            return;
        }
        try {
            String str4 = String.format("UPDATE AP SET cl = 0 WHERE id In (%s);", this.j.toString());
            String str5 = String.format("INSERT OR REPLACE INTO AP VALUES %s;", this.k.toString());
            this.h.execSQL(str4);
            this.i.execSQL(str5);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Long l, BDLocation bDLocation) {
        String str2;
        SQLiteDatabase sQLiteDatabase;
        if (str != null) {
            try {
                if (bDLocation != null) {
                    str2 = String.format(Locale.US, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l);
                    sQLiteDatabase = this.h;
                } else {
                    Locale locale = Locale.US;
                    String str3 = String.format(locale, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",0);", l, str);
                    str2 = String.format(locale, "UPDATE CL SET frequency=frequency+1 WHERE id = %d;", l);
                    this.i.execSQL(str3);
                    sQLiteDatabase = this.i;
                }
                sQLiteDatabase.execSQL(str2);
            } catch (Exception unused) {
            }
            if (this.p) {
                try {
                    this.i.execSQL(String.format(Locale.US, "INSERT OR IGNORE INTO CL VALUES (%d,\"%s\",%d);", l, str, Integer.valueOf(ComplexPt.TEN_THOUSAND)));
                } catch (Exception unused2) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, String str3) {
        this.f.a(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(LinkedHashMap<String, Integer> linkedHashMap) {
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            return;
        }
        this.j = new StringBuffer();
        this.k = new StringBuffer();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        ConcurrentMap<Long, Integer> concurrentMap = this.m;
        if (concurrentMap != null && concurrentMap.keySet() != null) {
            boolean z = true;
            boolean z2 = true;
            for (Long l : this.m.keySet()) {
                try {
                    if (this.l.contains(l)) {
                        if (z) {
                            z = false;
                        } else {
                            this.j.append(',');
                            this.k.append(',');
                        }
                        this.j.append(l);
                        String str = this.n.get(l);
                        StringBuffer stringBuffer3 = this.k;
                        stringBuffer3.append('(');
                        stringBuffer3.append(l);
                        stringBuffer3.append(',');
                        stringBuffer3.append('\"');
                        stringBuffer3.append(str);
                        stringBuffer3.append('\"');
                        stringBuffer3.append(',');
                        stringBuffer3.append(ComplexPt.TEN_THOUSAND);
                        stringBuffer3.append(')');
                    } else {
                        String str2 = this.n.get(l);
                        if (z2) {
                            z2 = false;
                        } else {
                            stringBuffer.append(',');
                            stringBuffer2.append(',');
                        }
                        stringBuffer.append(l);
                        stringBuffer2.append('(');
                        stringBuffer2.append(l);
                        stringBuffer2.append(',');
                        stringBuffer2.append('\"');
                        stringBuffer2.append(str2);
                        stringBuffer2.append('\"');
                        stringBuffer2.append(",0)");
                    }
                } catch (Exception unused) {
                }
            }
        }
        try {
            this.h.execSQL(String.format(Locale.US, "UPDATE AP SET frequency=frequency+1 WHERE id IN(%s)", this.j.toString()));
        } catch (Exception unused2) {
        }
        StringBuffer stringBuffer4 = this.o;
        if (stringBuffer4 != null && stringBuffer4.length() > 0) {
            if (stringBuffer2.length() > 0) {
                stringBuffer2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer2.append(this.o);
        }
        try {
            String str3 = String.format("INSERT OR IGNORE INTO AP VALUES %s;", stringBuffer2.toString());
            String str4 = String.format("UPDATE AP SET frequency=frequency+1 WHERE id in (%s);", stringBuffer.toString());
            if (stringBuffer2.length() > 0) {
                this.i.execSQL(str3);
            }
            if (stringBuffer.length() > 0) {
                this.i.execSQL(str4);
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String[] strArr) {
        this.f4220a.l().a(strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    Cursor a(e.a aVar) throws Throwable {
        BDLocation bDLocationA;
        BDLocation bDLocation;
        Double d;
        Double dValueOf;
        Double d2;
        Double d3;
        BDLocation bDLocation2;
        int i;
        Long l;
        int i2;
        List<Poi> listB;
        int i3;
        String str;
        BDLocation bDLocation3;
        String string;
        BDLocation bDLocation4 = new BDLocation();
        bDLocation4.setLocType(67);
        if (aVar.f4258c) {
            String str2 = aVar.f4257b;
            LinkedHashMap<String, Integer> linkedHashMap = aVar.i;
            int i4 = aVar.f;
            BDLocation bDLocation5 = aVar.g;
            long jEncode3 = Long.MIN_VALUE;
            BDLocation bDLocationA2 = (str2 == null || this.h == null || (jEncode3 = Jni.encode3(str2)) == null) ? null : a(jEncode3);
            if (linkedHashMap == null || linkedHashMap.size() <= 0 || this.h == null) {
                bDLocationA = null;
            } else {
                this.m.clear();
                this.l.clear();
                this.n.clear();
                bDLocationA = a(linkedHashMap, bDLocationA2, i4);
            }
            if (bDLocationA2 != null) {
                Double dValueOf2 = Double.valueOf(bDLocationA2.getLongitude());
                dValueOf = Double.valueOf(bDLocationA2.getLatitude());
                bDLocation = bDLocation5;
                double[] dArrCoorEncrypt = Jni.coorEncrypt(bDLocationA2.getLongitude(), bDLocationA2.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationA2.setCoorType("gcj02");
                bDLocationA2.setLatitude(dArrCoorEncrypt[1]);
                bDLocationA2.setLongitude(dArrCoorEncrypt[0]);
                bDLocationA2.setNetworkLocationType("cl");
                d = dValueOf2;
            } else {
                bDLocation = bDLocation5;
                d = null;
                dValueOf = null;
            }
            if (bDLocationA != null) {
                Double dValueOf3 = Double.valueOf(bDLocationA.getLongitude());
                Double dValueOf4 = Double.valueOf(bDLocationA.getLatitude());
                double[] dArrCoorEncrypt2 = Jni.coorEncrypt(bDLocationA.getLongitude(), bDLocationA.getLatitude(), BDLocation.BDLOCATION_BD09LL_TO_GCJ02);
                bDLocationA.setCoorType("gcj02");
                bDLocationA.setLatitude(dArrCoorEncrypt2[1]);
                bDLocationA.setLongitude(dArrCoorEncrypt2[0]);
                bDLocationA.setNetworkLocationType("wf");
                d2 = dValueOf3;
                d3 = dValueOf4;
            } else {
                d2 = null;
                d3 = null;
            }
            int i5 = (bDLocationA2 == null || bDLocationA != null) ? (bDLocationA2 != null || bDLocationA == null) ? (bDLocationA2 == null || bDLocationA == null) ? 0 : 4 : 2 : 1;
            boolean z = aVar.f > 0;
            boolean z2 = linkedHashMap == null || linkedHashMap.size() <= 0;
            if (z) {
                if (bDLocationA == null) {
                    if (!z2 || bDLocationA2 == null) {
                        bDLocation2 = bDLocation4;
                        d = null;
                        dValueOf = null;
                    } else {
                        bDLocation2 = bDLocationA2;
                    }
                }
                d = d2;
                dValueOf = d3;
                bDLocation2 = bDLocationA;
            } else {
                if (bDLocationA == null) {
                    if (bDLocationA2 != null) {
                    }
                }
                d = d2;
                dValueOf = d3;
                bDLocation2 = bDLocationA;
            }
            if (!aVar.e || !this.f4220a.l().l() || dValueOf == null || d == null) {
                i = i5;
                l = jEncode3;
            } else {
                i = i5;
                l = jEncode3;
                bDLocation2.setAddr(this.f4220a.k().a(d.doubleValue(), dValueOf.doubleValue()));
            }
            if (z && aVar.e && bDLocation2.getAddrStr() == null) {
                bDLocation2 = bDLocation4;
                i2 = 0;
                d = null;
                dValueOf = null;
            } else {
                i2 = i;
            }
            if ((!aVar.d && !aVar.h) || dValueOf == null || d == null) {
                listB = null;
            } else {
                listB = this.f4220a.k().b(d.doubleValue(), dValueOf.doubleValue());
                if (aVar.d) {
                    bDLocation2.setPoiList(listB);
                }
            }
            if (z && aVar.d && (listB == null || listB.size() <= 0)) {
                bDLocation2 = bDLocation4;
                i2 = 0;
            }
            if (!aVar.h || listB == null || listB.size() <= 0) {
                i3 = 0;
                str = null;
            } else {
                i3 = 0;
                str = String.format(Locale.CHINA, "在%s附近", listB.get(0).getName());
                bDLocation2.setLocationDescribe(str);
            }
            if (z && aVar.h && str == null) {
                bDLocation3 = bDLocation4;
            } else {
                bDLocation3 = bDLocation2;
                i3 = i2;
            }
            StringBuffer stringBuffer = new StringBuffer();
            String str3 = aVar.f4256a;
            if (str3 != null) {
                stringBuffer.append(str3);
                stringBuffer.append(e.a(bDLocationA, bDLocationA2, aVar));
                stringBuffer.append(e.a(bDLocation3, i3));
                string = stringBuffer.toString();
            } else {
                string = null;
            }
            new C0070b(str2, l, bDLocationA2, bDLocationA, bDLocation, string, linkedHashMap) { // from class: com.baidu.location.e.b.1
            }.start();
            bDLocation4 = bDLocation3;
        }
        return e.a(bDLocation4);
    }

    SQLiteDatabase a() {
        return this.i;
    }

    void b() throws Throwable {
        this.g.a();
    }
}
