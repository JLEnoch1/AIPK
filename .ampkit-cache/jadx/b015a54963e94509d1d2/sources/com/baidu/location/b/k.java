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
import java.util.Map;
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
        */
        public void a(boolean z) {
            String strB;
            if (z && strB != null) {
                try {
                    if (strB.contains("enc") && m.a().b()) {
                        try {
                            JSONObject jSONObject = new JSONObject(strB);
                            if (jSONObject.has("enc")) {
                                strB = m.a().b(jSONObject.getString("enc"));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    if (this.d) {
                        JSONObject jSONObject2 = new JSONObject(strB);
                        JSONObject jSONObject3 = jSONObject2.has("content") ? jSONObject2.getJSONObject("content") : null;
                        if (jSONObject3 != null && jSONObject3.has("imo")) {
                            Long lValueOf = Long.valueOf(jSONObject3.getJSONObject("imo").getString("mac"));
                            int i = jSONObject3.getJSONObject("imo").getInt("mv");
                            if (Jni.encode3(this.f4098b).longValue() == lValueOf.longValue()) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("tt", Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
                                contentValues.put("hst", Integer.valueOf(i));
                                try {
                                    if (k.this.f.update("hstdata", contentValues, "id = \"" + lValueOf + "\"", null) <= 0) {
                                        contentValues.put("id", lValueOf);
                                        k.this.f.insert("hstdata", null, contentValues);
                                    }
                                } catch (Exception unused) {
                                }
                                Bundle bundle = new Bundle();
                                bundle.putByteArray("mac", this.f4098b.getBytes());
                                bundle.putInt("hotspot", i);
                                k.this.a(bundle);
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            } else if (this.d) {
                k.this.f();
            }
            Map<String, Object> map = this.dB;
            if (map != null) {
                map.clear();
            }
            k.this.g = false;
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
    */
    private String a(boolean z) {
        String strQ;
        int iC;
        String string;
        com.baidu.location.f.a aVarF = com.baidu.location.f.f.a().f();
        com.baidu.location.f.k kVarU = com.baidu.location.f.f.a().u();
        StringBuffer stringBuffer = new StringBuffer(1024);
        if (aVarF != null && aVarF.b()) {
            stringBuffer.append(com.baidu.location.f.f.a().b(aVarF));
        }
        if (kVarU == null || kVarU.a() <= 1) {
            strQ = com.baidu.location.f.f.a().q();
            if (strQ != null) {
            }
            if (z) {
                stringBuffer.append("&imo=1");
            }
            stringBuffer.append(com.baidu.location.f.d.a().n());
            stringBuffer.append(com.baidu.location.h.b.a().a(false));
            stringBuffer.append(b.a().d());
            stringBuffer.append(e.a().c());
            stringBuffer.append(com.baidu.location.h.i.e(com.baidu.location.f.getServiceContext()));
            iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
            if (iC >= 0) {
                stringBuffer.append("&lmd=");
                stringBuffer.append(iC);
            }
            string = stringBuffer.toString();
            if (string.length() > com.baidu.location.h.i.aN) {
                return string;
            }
            String[] strArrSplit = string.split("&cl_list=");
            if (strArrSplit.length != 2) {
                return string;
            }
            String[] strArrSplit2 = strArrSplit[1].split("&", 2);
            if (strArrSplit2.length != 2) {
                return strArrSplit[0] + "&cl_list=null";
            }
            return strArrSplit[0] + "&cl_list=null&" + strArrSplit2[1];
        }
        strQ = com.baidu.location.f.f.a().a(15, false, kVarU, com.baidu.location.h.i.ay);
        stringBuffer.append(strQ);
        if (z) {
        }
        stringBuffer.append(com.baidu.location.f.d.a().n());
        stringBuffer.append(com.baidu.location.h.b.a().a(false));
        stringBuffer.append(b.a().d());
        stringBuffer.append(e.a().c());
        stringBuffer.append(com.baidu.location.h.i.e(com.baidu.location.f.getServiceContext()));
        iC = com.baidu.location.h.i.c(com.baidu.location.f.getServiceContext());
        if (iC >= 0) {
        }
        string = stringBuffer.toString();
        if (string.length() > com.baidu.location.h.i.aN) {
        }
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
    */
    public void e() {
        WifiInfo wifiInfoR;
        if (this.g) {
            return;
        }
        try {
            if (!com.baidu.location.f.f.a().m() || this.f == null || (wifiInfoR = com.baidu.location.f.f.a().r()) == null || wifiInfoR.getBSSID() == null) {
                f();
                return;
            }
            String strReplace = wifiInfoR.getBSSID().replace(Constants.COLON_SEPARATOR, "");
            boolean z = false;
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = this.f.rawQuery("select * from hstdata where id = ?", new String[]{String.valueOf(Jni.encode3(strReplace))});
            } catch (Exception unused) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            if (cursorRawQuery == null || !cursorRawQuery.moveToFirst()) {
                z = true;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } else {
                int i = cursorRawQuery.getInt(1);
                if ((System.currentTimeMillis() / 1000) - ((long) cursorRawQuery.getInt(2)) > 259200) {
                    z = true;
                    if (cursorRawQuery != null) {
                    }
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("mac", strReplace.getBytes());
                    bundle.putInt("hotspot", i);
                    a(bundle);
                    if (cursorRawQuery != null) {
                    }
                }
            }
            if (z) {
                if (this.f4095a == null) {
                    this.f4095a = new a();
                }
                a aVar = this.f4095a;
                if (aVar != null) {
                    aVar.a(strReplace, a(true));
                }
            }
        } catch (Exception unused4) {
        }
    }
}
