package com.baidu.location.e;

import android.database.sqlite.SQLiteDatabase;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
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
            To view partially-correct add '--show-bad-code' argument
        */
        private void e() throws java.lang.Throwable {
            /*
                r9 = this;
                r0 = 0
                r9.d = r0
                boolean r0 = r9.j()
                r1 = 86400000(0x5265c00, double:4.2687272E-316)
                r3 = -1
                if (r0 == 0) goto L22
                long r5 = r9.i
                int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r0 == 0) goto L1d
                long r5 = r5 + r1
                long r7 = java.lang.System.currentTimeMillis()
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r0 > 0) goto L28
            L1d:
                java.lang.String r0 = r9.f()
                goto L26
            L22:
                java.lang.String r0 = r9.g()
            L26:
                r9.d = r0
            L28:
                java.lang.String r0 = r9.d
                if (r0 != 0) goto L56
                long r5 = r9.j
                int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                if (r0 == 0) goto L3b
                long r5 = r5 + r1
                long r0 = java.lang.System.currentTimeMillis()
                int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r2 > 0) goto L56
            L3b:
                com.baidu.location.e.b r0 = com.baidu.location.e.b.this
                com.baidu.location.e.d r0 = com.baidu.location.e.b.a(r0)
                com.baidu.location.e.g r0 = r0.k()
                boolean r0 = r0.a()
                if (r0 == 0) goto L50
                java.lang.String r0 = r9.h()
                goto L54
            L50:
                java.lang.String r0 = r9.i()
            L54:
                r9.d = r0
            L56:
                java.lang.String r0 = r9.d
                if (r0 == 0) goto L6d
                com.baidu.location.b.w r0 = com.baidu.location.b.w.a()
                java.util.concurrent.ExecutorService r0 = r0.c()
                java.lang.String r1 = "https://ofloc.map.baidu.com/offline_loc"
                if (r0 == 0) goto L6a
                r9.a(r0, r1)
                goto L6d
            L6a:
                r9.e(r1)
            L6d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.c.e():void");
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
            To view partially-correct add '--show-bad-code' argument
        */
        private java.lang.String g() throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.c.g():java.lang.String");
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
            To view partially-correct add '--show-bad-code' argument
        */
        private boolean j() throws java.lang.Throwable {
            /*
                r6 = this;
                r0 = 0
                r1 = 1
                com.baidu.location.e.b r2 = com.baidu.location.e.b.this     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L60
                android.database.sqlite.SQLiteDatabase r2 = com.baidu.location.e.b.b(r2)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L60
                java.lang.String r3 = "SELECT COUNT(*) FROM AP;"
                android.database.Cursor r2 = r2.rawQuery(r3, r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L60
                com.baidu.location.e.b r3 = com.baidu.location.e.b.this     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                android.database.sqlite.SQLiteDatabase r3 = com.baidu.location.e.b.b(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                java.lang.String r4 = "SELECT COUNT(*) FROM CL"
                android.database.Cursor r0 = r3.rawQuery(r4, r0)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                if (r2 == 0) goto L38
                boolean r3 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                if (r3 == 0) goto L38
                if (r0 == 0) goto L38
                boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                if (r3 == 0) goto L38
                r3 = 0
                int r4 = r2.getInt(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                if (r4 != 0) goto L37
                int r4 = r0.getInt(r3)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L4b
                if (r4 == 0) goto L38
            L37:
                r1 = 0
            L38:
                if (r2 == 0) goto L3f
                r2.close()     // Catch: java.lang.Exception -> L3e
                goto L3f
            L3e:
            L3f:
                if (r0 == 0) goto L6e
                r0.close()     // Catch: java.lang.Exception -> L6e
                goto L6e
            L45:
                r1 = move-exception
                r5 = r1
                r1 = r0
                r0 = r2
                r2 = r5
                goto L53
            L4b:
                r5 = r2
                r2 = r0
                r0 = r5
                goto L62
            L50:
                r1 = move-exception
                r2 = r1
                r1 = r0
            L53:
                if (r0 == 0) goto L5a
                r0.close()     // Catch: java.lang.Exception -> L59
                goto L5a
            L59:
            L5a:
                if (r1 == 0) goto L5f
                r1.close()     // Catch: java.lang.Exception -> L5f
            L5f:
                throw r2
            L60:
                r2 = r0
            L62:
                if (r0 == 0) goto L69
                r0.close()     // Catch: java.lang.Exception -> L68
                goto L69
            L68:
            L69:
                if (r2 == 0) goto L6e
                r2.close()     // Catch: java.lang.Exception -> L6e
            L6e:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.c.j():boolean");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private int a(java.util.ArrayList<com.baidu.location.e.b.a> r22, double r23) {
        /*
            r21 = this;
            r0 = r22
            int r1 = r22.size()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = 0
        Lb:
            int r3 = r22.size()
            r4 = 3
            if (r3 < r4) goto L8d
            r3 = 0
            r6 = r3
            r8 = 0
        L16:
            int r9 = r22.size()
            if (r8 >= r9) goto L31
            java.lang.Object r9 = r0.get(r8)
            com.baidu.location.e.b$a r9 = (com.baidu.location.e.b.a) r9
            double r9 = r9.f4224a
            double r3 = r3 + r9
            java.lang.Object r9 = r0.get(r8)
            com.baidu.location.e.b$a r9 = (com.baidu.location.e.b.a) r9
            double r9 = r9.f4225b
            double r6 = r6 + r9
            int r8 = r8 + 1
            goto L16
        L31:
            int r8 = r22.size()
            double r8 = (double) r8
            double r3 = r3 / r8
            int r8 = r22.size()
            double r8 = (double) r8
            double r6 = r6 / r8
            r8 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r10 = -1
            r13 = 0
            r15 = -1
        L42:
            int r10 = r22.size()
            if (r13 >= r10) goto L79
            java.lang.Object r10 = r0.get(r13)
            com.baidu.location.e.b$a r10 = (com.baidu.location.e.b.a) r10
            double r11 = r10.f4225b
            java.lang.Object r10 = r0.get(r13)
            com.baidu.location.e.b$a r10 = (com.baidu.location.e.b.a) r10
            r19 = r3
            double r2 = r10.f4224a
            r10 = r21
            r16 = r11
            r11 = r6
            r4 = r13
            r13 = r19
            r5 = r15
            r15 = r16
            r17 = r2
            double r2 = r10.a(r11, r13, r15, r17)
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r10 <= 0) goto L72
            r8 = r2
            r15 = r4
            goto L73
        L72:
            r15 = r5
        L73:
            int r13 = r4 + 1
            r3 = r19
            r2 = 0
            goto L42
        L79:
            r5 = r15
            int r2 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
            if (r2 <= 0) goto L8d
            if (r5 < 0) goto L8d
            int r2 = r22.size()
            if (r5 >= r2) goto L8d
            int r1 = r1 + 1
            r0.remove(r5)
            r2 = 1
            goto L8e
        L8d:
            r2 = 0
        L8e:
            r3 = 1
            if (r2 == r3) goto L92
            return r1
        L92:
            r2 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.a(java.util.ArrayList, double):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.baidu.location.BDLocation a(java.lang.Long r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.a(java.lang.Long):com.baidu.location.BDLocation");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private com.baidu.location.BDLocation a(java.util.LinkedHashMap<java.lang.String, java.lang.Integer> r41, com.baidu.location.BDLocation r42, int r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 899
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.a(java.util.LinkedHashMap, com.baidu.location.BDLocation, int):com.baidu.location.BDLocation");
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
        To view partially-correct add '--show-bad-code' argument
    */
    android.database.Cursor a(com.baidu.location.e.e.a r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.b.a(com.baidu.location.e.e$a):android.database.Cursor");
    }

    SQLiteDatabase a() {
        return this.i;
    }

    void b() throws Throwable {
        this.g.a();
    }
}
