package com.baidu.location.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.wifi.WifiInfo;
import android.os.Bundle;
import com.baidu.location.Jni;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class k {
    private static k d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Object f4094c = new Object();
    private static final String e = com.baidu.location.h.i.g() + "/hst.db";
    private SQLiteDatabase f = null;
    private boolean g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f4095a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f4096b = null;
    private String h = null;
    private int i = -2;

    class a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4098b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4099c = null;
        private boolean d = true;
        private boolean e = false;

        a() {
            this.dB = new HashMap();
        }

        public void a(String str, String str2) {
            if (k.this.g) {
                return;
            }
            k.this.g = true;
            this.f4098b = str;
            if (m.a().b()) {
                this.f4099c = str2 + "&enc=2";
            } else {
                this.f4099c = str2;
            }
            ExecutorService executorServiceC = w.a().c();
            if (executorServiceC != null) {
                a(executorServiceC, com.baidu.location.h.d.f4373c);
            } else {
                e(com.baidu.location.h.d.f4373c);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            r11 = r10.dA;
         */
        @Override // com.baidu.location.h.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r11) {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.k.a.a(boolean):void");
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dz = 1;
            String strT = com.baidu.location.f.f.a().t();
            if (strT != null) {
                this.dH = Jni.encodeTp4(strT);
            }
            String strEncodeTp4 = Jni.encodeTp4(this.f4099c);
            this.f4099c = null;
            this.dB.put("bloc", strEncodeTp4);
        }
    }

    public static k a() {
        k kVar;
        synchronized (f4094c) {
            if (d == null) {
                d = new k();
            }
            kVar = d;
        }
        return kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(boolean r8) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.k.a(boolean):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Bundle bundle) {
        b.a().a(bundle, 406);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Bundle bundle = new Bundle();
        bundle.putInt("hotspot", -1);
        a(bundle);
    }

    public void a(String str) {
        if (this.g) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.has("content") ? jSONObject.getJSONObject("content") : null;
            if (jSONObject2 == null || !jSONObject2.has("imo")) {
                return;
            }
            Long lValueOf = Long.valueOf(jSONObject2.getJSONObject("imo").getString("mac"));
            int i = jSONObject2.getJSONObject("imo").getInt("mv");
            ContentValues contentValues = new ContentValues();
            contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
            contentValues.put("hst", Integer.valueOf(i));
            if (this.f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                contentValues.put("id", lValueOf);
                this.f.insert("hstdata", null, contentValues);
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        try {
            File file = new File(e);
            if (!file.exists()) {
                file.createNewFile();
            }
            if (file.exists()) {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file, (SQLiteDatabase.CursorFactory) null);
                this.f = sQLiteDatabaseOpenOrCreateDatabase;
                sQLiteDatabaseOpenOrCreateDatabase.execSQL("CREATE TABLE IF NOT EXISTS hstdata(id Long PRIMARY KEY,hst INT,tt INT);");
                this.f.setVersion(1);
            }
        } catch (Exception unused) {
            this.f = null;
        }
    }

    public void c() {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f = null;
                throw th;
            }
            this.f = null;
        }
    }

    public synchronized int d() {
        int i;
        int i2 = -3;
        if (this.g) {
            return -3;
        }
        try {
            if (com.baidu.location.f.f.a().m() && this.f != null) {
                WifiInfo wifiInfoR = com.baidu.location.f.f.a().r();
                Cursor cursorRawQuery = null;
                String strA = com.baidu.location.f.f.a().a(wifiInfoR, (String) null);
                if (wifiInfoR != null && strA != null) {
                    String strReplace = strA.replace(Constants.COLON_SEPARATOR, "");
                    Long lEncode3 = Jni.encode3(strReplace);
                    String str = this.h;
                    if (str == null || !strReplace.equals(str) || (i = this.i) <= -2) {
                        try {
                            cursorRawQuery = this.f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(lEncode3)});
                            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                                i2 = -2;
                            } else {
                                i2 = cursorRawQuery.getInt(1);
                                this.h = strReplace;
                                this.i = i2;
                            }
                        } catch (Exception unused) {
                            if (cursorRawQuery != null) {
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
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } else {
                        i2 = i;
                    }
                }
            }
        } catch (Exception unused3) {
        }
        this.i = i2;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0082 A[EXC_TOP_SPLITTER, PHI: r2 r4
      0x0082: PHI (r2v2 boolean) = (r2v1 boolean), (r2v6 boolean) binds: [B:35:0x0092, B:25:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r4v3 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v4 android.database.Cursor) binds: [B:35:0x0092, B:25:0x0080] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e() {
        /*
            r10 = this;
            boolean r0 = r10.g
            if (r0 == 0) goto L5
            return
        L5:
            com.baidu.location.f.f r0 = com.baidu.location.f.f.a()     // Catch: java.lang.Exception -> Laf
            boolean r0 = r0.m()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lac
            android.database.sqlite.SQLiteDatabase r0 = r10.f     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lac
            com.baidu.location.f.f r0 = com.baidu.location.f.f.a()     // Catch: java.lang.Exception -> Laf
            android.net.wifi.WifiInfo r0 = r0.r()     // Catch: java.lang.Exception -> Laf
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.getBSSID()     // Catch: java.lang.Exception -> Laf
            if (r1 == 0) goto Lac
            java.lang.String r0 = r0.getBSSID()     // Catch: java.lang.Exception -> Laf
            java.lang.String r1 = ":"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.replace(r1, r2)     // Catch: java.lang.Exception -> Laf
            java.lang.Long r1 = com.baidu.location.Jni.encode3(r0)     // Catch: java.lang.Exception -> Laf
            r2 = 0
            r3 = 1
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = r10.f     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            java.lang.String r6 = "select * from hstdata where id = ?"
            java.lang.String[] r7 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r7[r2] = r1     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            android.database.Cursor r4 = r5.rawQuery(r6, r7)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            if (r4 == 0) goto L7f
            boolean r1 = r4.moveToFirst()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            if (r1 == 0) goto L7f
            int r1 = r4.getInt(r3)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r5 = 2
            int r5 = r4.getInt(r5)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r8 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 / r8
            long r8 = (long) r5     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            long r6 = r6 - r8
            r8 = 259200(0x3f480, double:1.28062E-318)
            int r5 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r5 <= 0) goto L68
            goto L7f
        L68:
            android.os.Bundle r5 = new android.os.Bundle     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r5.<init>()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            java.lang.String r6 = "mac"
            byte[] r7 = r0.getBytes()     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r5.putByteArray(r6, r7)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            java.lang.String r6 = "hotspot"
            r5.putInt(r6, r1)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            r10.a(r5)     // Catch: java.lang.Throwable -> L88 java.lang.Exception -> L8f
            goto L80
        L7f:
            r2 = 1
        L80:
            if (r4 == 0) goto L93
        L82:
            r4.close()     // Catch: java.lang.Exception -> L86
            goto L93
        L86:
            goto L93
        L88:
            r0 = move-exception
            if (r4 == 0) goto L8e
            r4.close()     // Catch: java.lang.Exception -> L8e
        L8e:
            throw r0     // Catch: java.lang.Exception -> Laf
        L8f:
            if (r4 == 0) goto L93
            goto L82
        L93:
            if (r2 == 0) goto Laf
            com.baidu.location.b.k$a r1 = r10.f4095a     // Catch: java.lang.Exception -> Laf
            if (r1 != 0) goto La0
            com.baidu.location.b.k$a r1 = new com.baidu.location.b.k$a     // Catch: java.lang.Exception -> Laf
            r1.<init>()     // Catch: java.lang.Exception -> Laf
            r10.f4095a = r1     // Catch: java.lang.Exception -> Laf
        La0:
            com.baidu.location.b.k$a r1 = r10.f4095a     // Catch: java.lang.Exception -> Laf
            if (r1 == 0) goto Laf
            java.lang.String r2 = r10.a(r3)     // Catch: java.lang.Exception -> Laf
            r1.a(r0, r2)     // Catch: java.lang.Exception -> Laf
            goto Laf
        Lac:
            r10.f()     // Catch: java.lang.Exception -> Laf
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.b.k.e():void");
    }
}
