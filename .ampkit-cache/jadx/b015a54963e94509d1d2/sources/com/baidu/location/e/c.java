package com.baidu.location.e;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.baidu.location.h.i;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f4234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SQLiteDatabase f4235b;
    private boolean u = true;
    private long v = 8000;
    private long w = PushUIConfig.dismissTime;
    private long x = PushUIConfig.dismissTime;
    private long y = PushUIConfig.dismissTime;
    private long z = PushUIConfig.dismissTime;
    private boolean d = false;
    private boolean e = false;
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;
    private boolean j = false;
    private boolean k = false;
    private int l = 6;
    private int m = 30;
    private int n = 30;
    private double o = 0.0d;
    private double p = 0.0d;
    private double q = 0.0d;
    private double r = 0.0d;
    private double s = 0.0d;
    private int t = 8;
    private String[] i = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4236c = new a();

    private final class a extends com.baidu.location.h.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f4239c;
        private long d;
        private boolean e;
        private final String f;

        private a() {
            this.f4238b = 0;
            this.e = false;
            this.f4239c = -1L;
            this.d = -1L;
            this.dB = new HashMap();
            this.f = Jni.encodeOfflineLocationUpdateRequest(String.format(Locale.US, "&ver=%s&cuid=%s&prod=%s:%s&sdk=%.2f&mb=%s&os=A%s", "1", com.baidu.location.h.b.a().f4369c, com.baidu.location.h.b.f, com.baidu.location.h.b.e, Float.valueOf(9.521f), Build.MODEL, Build.VERSION.SDK));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a() {
            boolean z;
            long j;
            if (this.e) {
                return;
            }
            try {
                File file = new File(c.this.f4234a.c(), "ofl.config");
                if (this.d == -1 && file.exists()) {
                    Scanner scanner = new Scanner(file);
                    String next = scanner.next();
                    scanner.close();
                    JSONObject jSONObject = new JSONObject(next);
                    c.this.d = jSONObject.getBoolean("ol");
                    c.this.e = jSONObject.getBoolean("fl");
                    c.this.f = jSONObject.getBoolean("on");
                    c.this.g = jSONObject.getBoolean("wn");
                    c.this.h = jSONObject.getBoolean("oc");
                    this.d = jSONObject.getLong("t");
                    if (jSONObject.has("ol")) {
                        c.this.k = jSONObject.getBoolean("olv2");
                    }
                    if (jSONObject.has("cplist")) {
                        c.this.i = jSONObject.getString("cplist").split(";");
                    }
                    if (jSONObject.has("rgcgp")) {
                        c.this.l = jSONObject.getInt("rgcgp");
                    }
                    if (jSONObject.has("rgcon")) {
                        c.this.j = jSONObject.getBoolean("rgcon");
                    }
                    if (jSONObject.has("addrup")) {
                        c.this.n = jSONObject.getInt("addrup");
                    }
                    if (jSONObject.has("poiup")) {
                        c.this.m = jSONObject.getInt("poiup");
                    }
                    if (jSONObject.has("oflp")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("oflp");
                        if (jSONObject2.has("0")) {
                            c.this.o = jSONObject2.getDouble("0");
                        }
                        if (jSONObject2.has("1")) {
                            c.this.p = jSONObject2.getDouble("1");
                        }
                        if (jSONObject2.has("2")) {
                            c.this.q = jSONObject2.getDouble("2");
                        }
                        if (jSONObject2.has("3")) {
                            c.this.r = jSONObject2.getDouble("3");
                        }
                        if (jSONObject2.has("4")) {
                            c.this.s = jSONObject2.getDouble("4");
                        }
                    }
                    if (jSONObject.has("onlt")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("onlt");
                        if (jSONObject3.has("0")) {
                            c.this.z = jSONObject3.getLong("0");
                        }
                        if (jSONObject3.has("1")) {
                            c.this.y = jSONObject3.getLong("1");
                        }
                        if (jSONObject3.has("2")) {
                            c.this.v = jSONObject3.getLong("2");
                        }
                        if (jSONObject3.has("3")) {
                            c.this.w = jSONObject3.getLong("3");
                        }
                        if (jSONObject3.has("4")) {
                            c.this.x = jSONObject3.getLong("4");
                        }
                    }
                    if (jSONObject.has("minapn")) {
                        c.this.t = jSONObject.getInt("minapn");
                    }
                }
                if (this.d == -1) {
                    file.exists();
                }
                j = this.d;
            } catch (Exception unused) {
            }
            if (j != -1) {
                z = j + 86400000 <= System.currentTimeMillis();
            }
            if ((this.d == -1 || z) && c() && i.a(c.this.f4234a.b())) {
                this.e = true;
                if (i.b()) {
                    return;
                }
                com.baidu.location.g.a.a().postDelayed(new Runnable() { // from class: com.baidu.location.e.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ExecutorService executorServiceC = w.a().c();
                        if (executorServiceC != null) {
                            a.this.a(executorServiceC, "https://ofloc.map.baidu.com/offline_loc");
                        } else {
                            a.this.e("https://ofloc.map.baidu.com/offline_loc");
                        }
                    }
                }, 1000L);
            }
        }

        private boolean c() {
            if (this.f4238b < 2) {
                return true;
            }
            if (this.f4239c + 86400000 >= System.currentTimeMillis()) {
                return false;
            }
            this.f4238b = 0;
            this.f4239c = -1L;
            return true;
        }

        @Override // com.baidu.location.h.g
        public void a(boolean z) {
            int i;
            int i2;
            String str;
            String str2;
            String str3;
            String str4;
            if (z && (str = this.dA) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    long j = jSONObject.has("ofl") ? jSONObject.getLong("ofl") : 0L;
                    String string = jSONObject.has("ver") ? jSONObject.getString("ver") : "1";
                    if ((j & 1) == 1) {
                        c.this.d = true;
                    }
                    if ((j & 2) == 2) {
                        c.this.e = true;
                    }
                    if ((j & 4) == 4) {
                        c.this.f = true;
                    }
                    if ((j & 8) == 8) {
                        c.this.g = true;
                    }
                    if ((j & 16) == 16) {
                        c.this.h = true;
                    }
                    if ((j & 32) == 32) {
                        c.this.j = true;
                    }
                    if ((j & 64) == 64) {
                        c.this.k = true;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    if (jSONObject.has("cplist")) {
                        c.this.i = jSONObject.getString("cplist").split(";");
                        jSONObject2.put("cplist", jSONObject.getString("cplist"));
                    }
                    if (jSONObject.has("bklist")) {
                        c.this.a(jSONObject.getString("bklist").split(";"));
                    }
                    String str5 = string;
                    if (jSONObject.has("para")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("para");
                        if (jSONObject3.has("rgcgp")) {
                            str2 = "ver";
                            c.this.l = jSONObject3.getInt("rgcgp");
                        } else {
                            str2 = "ver";
                        }
                        if (jSONObject3.has("addrup")) {
                            c.this.n = jSONObject3.getInt("addrup");
                        }
                        if (jSONObject3.has("poiup")) {
                            c.this.m = jSONObject3.getInt("poiup");
                        }
                        if (jSONObject3.has("oflp")) {
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("oflp");
                            if (jSONObject4.has("0")) {
                                str3 = "poiup";
                                str4 = "addrup";
                                c.this.o = jSONObject4.getDouble("0");
                            } else {
                                str3 = "poiup";
                                str4 = "addrup";
                            }
                            if (jSONObject4.has("1")) {
                                c.this.p = jSONObject4.getDouble("1");
                            }
                            if (jSONObject4.has("2")) {
                                c.this.q = jSONObject4.getDouble("2");
                            }
                            if (jSONObject4.has("3")) {
                                c.this.r = jSONObject4.getDouble("3");
                            }
                            if (jSONObject4.has("4")) {
                                c.this.s = jSONObject4.getDouble("4");
                            }
                        } else {
                            str3 = "poiup";
                            str4 = "addrup";
                        }
                        if (jSONObject3.has("onlt")) {
                            JSONObject jSONObject5 = jSONObject3.getJSONObject("onlt");
                            if (jSONObject5.has("0")) {
                                c.this.z = jSONObject5.getLong("0");
                            }
                            if (jSONObject5.has("1")) {
                                c.this.y = jSONObject5.getLong("1");
                            }
                            if (jSONObject5.has("2")) {
                                c.this.v = jSONObject5.getLong("2");
                            }
                            if (jSONObject5.has("3")) {
                                c.this.w = jSONObject5.getLong("3");
                            }
                            if (jSONObject5.has("4")) {
                                c.this.x = jSONObject5.getLong("4");
                            }
                        }
                        if (jSONObject3.has("minapn")) {
                            c.this.t = jSONObject3.getInt("minapn");
                        }
                    } else {
                        str2 = "ver";
                        str3 = "poiup";
                        str4 = "addrup";
                    }
                    jSONObject2.put("ol", c.this.d);
                    jSONObject2.put("olv2", c.this.k);
                    jSONObject2.put("fl", c.this.e);
                    jSONObject2.put("on", c.this.f);
                    jSONObject2.put("wn", c.this.g);
                    jSONObject2.put("oc", c.this.h);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    this.d = jCurrentTimeMillis;
                    jSONObject2.put("t", jCurrentTimeMillis);
                    jSONObject2.put(str2, str5);
                    jSONObject2.put("rgcon", c.this.j);
                    jSONObject2.put("rgcgp", c.this.l);
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("0", c.this.o);
                    jSONObject6.put("1", c.this.p);
                    jSONObject6.put("2", c.this.q);
                    jSONObject6.put("3", c.this.r);
                    jSONObject6.put("4", c.this.s);
                    jSONObject2.put("oflp", jSONObject6);
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("0", c.this.z);
                    jSONObject7.put("1", c.this.y);
                    jSONObject7.put("2", c.this.v);
                    jSONObject7.put("3", c.this.w);
                    jSONObject7.put("4", c.this.x);
                    jSONObject2.put("onlt", jSONObject7);
                    jSONObject2.put(str4, c.this.n);
                    jSONObject2.put(str3, c.this.m);
                    jSONObject2.put("minapn", c.this.t);
                    File file = new File(c.this.f4234a.c(), "ofl.config");
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file);
                    fileWriter.write(jSONObject2.toString());
                    fileWriter.close();
                } catch (Exception unused) {
                    i2 = this.f4238b;
                    i = 1;
                    this.f4238b = i2 + i;
                    this.f4239c = System.currentTimeMillis();
                }
                this.e = false;
            }
            i = 1;
            i2 = this.f4238b;
            this.f4238b = i2 + i;
            this.f4239c = System.currentTimeMillis();
            this.e = false;
        }

        @Override // com.baidu.location.h.g
        public void b() {
            this.dB.clear();
            this.dB.put("qt", "conf");
            this.dB.put(HiAnalyticsConstant.Direction.REQUEST, this.f);
            this.dy = d.f4241a;
        }
    }

    c(d dVar, SQLiteDatabase sQLiteDatabase) {
        this.f4234a = dVar;
        this.f4235b = sQLiteDatabase;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS BLACK (name VARCHAR(100) PRIMARY KEY);");
            } catch (Exception unused) {
            }
        }
        g();
    }

    int a() {
        return this.t;
    }

    long a(String str) {
        return str.equals("2G") ? this.v : str.equals("3G") ? this.w : str.equals("4G") ? this.x : str.equals("WIFI") ? this.y : str.equals("unknown") ? this.z : PushUIConfig.dismissTime;
    }

    void a(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strArr.length; i++) {
            if (i > 0) {
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            stringBuffer.append("(\"");
            stringBuffer.append(strArr[i]);
            stringBuffer.append("\")");
        }
        SQLiteDatabase sQLiteDatabase = this.f4235b;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || stringBuffer.length() <= 0) {
            return;
        }
        try {
            this.f4235b.execSQL(String.format(Locale.US, "INSERT OR IGNORE INTO BLACK VALUES %s;", stringBuffer.toString()));
        } catch (Exception unused) {
        }
    }

    double b() {
        return this.o;
    }

    double c() {
        return this.p;
    }

    double d() {
        return this.q;
    }

    double e() {
        return this.r;
    }

    double f() {
        return this.s;
    }

    void g() {
        a aVar = this.f4236c;
        if (aVar != null) {
            aVar.a();
        }
    }

    boolean h() {
        return this.d;
    }

    boolean i() {
        return this.f;
    }

    boolean j() {
        return this.g;
    }

    boolean k() {
        return this.e;
    }

    boolean l() {
        return this.j;
    }

    boolean m() {
        return this.u;
    }

    int n() {
        return this.l;
    }

    String[] o() {
        return this.i;
    }

    int p() {
        return this.n;
    }

    int q() {
        return this.m;
    }
}
