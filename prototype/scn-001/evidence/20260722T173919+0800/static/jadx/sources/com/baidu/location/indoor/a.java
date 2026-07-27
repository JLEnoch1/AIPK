package com.baidu.location.indoor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.Base64;
import com.baidu.location.b.w;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.baidu.location.h.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<String, Long> f4411a = new HashMap<>();
    private static Object l = new Object();
    private static a m = null;
    private Context d;
    private String f;
    private InterfaceC0077a h;
    private Handler j;
    private Runnable k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4412b = "https://loc.map.baidu.com/indoorlocbuildinginfo.php";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SimpleDateFormat f4413c = new SimpleDateFormat("yyyyMM");
    private String i = null;
    private HashSet<String> g = new HashSet<>();
    private boolean e = false;

    /* JADX INFO: renamed from: com.baidu.location.indoor.a$a, reason: collision with other inner class name */
    public interface InterfaceC0077a {
        void a(boolean z);
    }

    public a(Context context) {
        this.d = context;
        this.dB = new HashMap();
        this.j = new Handler();
        this.k = new Runnable() { // from class: com.baidu.location.indoor.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.i != null) {
                    a aVar = a.this;
                    aVar.f = aVar.i;
                    ExecutorService executorServiceC = w.a().c();
                    if (executorServiceC != null) {
                        a aVar2 = a.this;
                        aVar2.a(executorServiceC, aVar2.f4412b);
                    } else {
                        a aVar3 = a.this;
                        aVar3.e(aVar3.f4412b);
                    }
                }
            }
        };
    }

    private String a(Date date) {
        BufferedReader bufferedReader;
        String str;
        File file = new File(this.d.getCacheDir(), com.baidu.location.h.i.a((this.f + this.f4413c.format(date)).getBytes(), false));
        if (!file.isFile()) {
            return null;
        }
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            str = "";
        } catch (Exception unused) {
        }
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                break;
            }
            str = str + line + "\n";
            return null;
        }
        bufferedReader.close();
        if (!str.equals("")) {
            return new String(Base64.decode(str.getBytes(), 0));
        }
        return null;
    }

    private void c(String str) {
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            this.g.add(str2.toLowerCase());
        }
    }

    private Date d() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        return calendar.getTime();
    }

    private void d(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.d.getCacheDir(), com.baidu.location.h.i.a((this.f + this.f4413c.format(new Date())).getBytes(), false)));
            fileWriter.write(new String(Base64.encode(str.getBytes(), 0), "UTF-8"));
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException unused) {
        }
    }

    private void e() {
        try {
            File file = new File(this.d.getCacheDir(), com.baidu.location.h.i.a((this.f + this.f4413c.format(d())).getBytes(), false));
            if (file.isFile()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    private void f(String str) {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.d.getCacheDir(), "buildings"), true);
            fileWriter.write(str + "\n");
            fileWriter.flush();
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    @Override // com.baidu.location.h.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = "anchorinfo"
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L43
            java.lang.String r6 = r5.dA
            if (r6 == 0) goto L43
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L42
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Exception -> L42
            byte[] r6 = android.util.Base64.decode(r6, r2)     // Catch: java.lang.Exception -> L42
            r3.<init>(r6)     // Catch: java.lang.Exception -> L42
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> L42
            r6.<init>(r3)     // Catch: java.lang.Exception -> L42
            boolean r3 = r6.has(r0)     // Catch: java.lang.Exception -> L42
            if (r3 == 0) goto L43
            java.lang.String r6 = r6.optString(r0)     // Catch: java.lang.Exception -> L42
            if (r6 == 0) goto L43
            java.lang.String r0 = ""
            boolean r0 = r6.equals(r0)     // Catch: java.lang.Exception -> L42
            if (r0 != 0) goto L43
            java.util.HashSet<java.lang.String> r0 = r5.g     // Catch: java.lang.Exception -> L42
            r0.clear()     // Catch: java.lang.Exception -> L42
            r5.c(r6)     // Catch: java.lang.Exception -> L42
            r5.d(r6)     // Catch: java.lang.Exception -> L42
            r5.e()     // Catch: java.lang.Exception -> L40
        L3e:
            r6 = 1
            goto L44
        L40:
            goto L3e
        L42:
        L43:
            r6 = 0
        L44:
            if (r6 != 0) goto L59
            java.lang.String r0 = r5.i
            if (r0 != 0) goto L59
            java.lang.String r0 = r5.f
            r5.i = r0
            android.os.Handler r0 = r5.j
            java.lang.Runnable r1 = r5.k
            r3 = 60000(0xea60, double:2.9644E-319)
            r0.postDelayed(r1, r3)
            goto L7a
        L59:
            r0 = 0
            if (r6 == 0) goto L5f
            r5.i = r0
            goto L7a
        L5f:
            java.lang.String r3 = r5.i
            r5.f(r3)
            r5.i = r0
            java.util.Date r0 = r5.d()
            java.lang.String r0 = r5.a(r0)
            if (r0 == 0) goto L7a
            r5.c(r0)
            com.baidu.location.indoor.a$a r0 = r5.h
            if (r0 == 0) goto L7a
            r0.a(r1)
        L7a:
            r5.e = r2
            com.baidu.location.indoor.a$a r0 = r5.h
            if (r0 == 0) goto L83
            r0.a(r6)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.indoor.a.a(boolean):void");
    }

    public boolean a() {
        HashSet<String> hashSet = this.g;
        return (hashSet == null || hashSet.isEmpty()) ? false : true;
    }

    public boolean a(String str) {
        String str2 = this.f;
        return (str2 == null || !str2.equalsIgnoreCase(str) || this.g.isEmpty()) ? false : true;
    }

    public boolean a(String str, InterfaceC0077a interfaceC0077a) {
        if (!this.e) {
            this.h = interfaceC0077a;
            this.e = true;
            this.f = str;
            try {
                String strA = a(new Date());
                if (strA == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (f4411a.get(str) == null || jCurrentTimeMillis - f4411a.get(str).longValue() > 86400000) {
                        f4411a.put(str, Long.valueOf(jCurrentTimeMillis));
                        ExecutorService executorServiceC = w.a().c();
                        if (executorServiceC != null) {
                            a(executorServiceC, this.f4412b);
                        } else {
                            e(this.f4412b);
                        }
                    }
                } else {
                    c(strA);
                    InterfaceC0077a interfaceC0077a2 = this.h;
                    if (interfaceC0077a2 != null) {
                        interfaceC0077a2.a(true);
                    }
                    this.e = false;
                }
            } catch (Exception unused) {
                this.e = false;
            }
        }
        return false;
    }

    @Override // com.baidu.location.h.g
    public void b() {
        this.dy = this.f4412b;
        this.dB.clear();
        this.dB.put(MapBundleKey.MapObjKey.OBJ_BID, "none");
        this.dB.put("bldg", this.f);
        this.dB.put("mb", Build.MODEL);
        this.dB.put("msdk", "2.0");
        this.dB.put(EngineImpl.KEY_CUID, com.baidu.location.h.b.a().f4369c);
        this.dB.put("anchors", "v1");
    }

    public boolean b(String str) {
        HashSet<String> hashSet;
        return (this.f == null || (hashSet = this.g) == null || hashSet.isEmpty() || !this.g.contains(str)) ? false : true;
    }

    public void c() {
        this.f = null;
        this.g.clear();
    }
}
