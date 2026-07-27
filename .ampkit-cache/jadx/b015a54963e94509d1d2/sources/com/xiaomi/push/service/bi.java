package com.xiaomi.push.service;

import android.content.SharedPreferences;
import com.xiaomi.push.al;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.go;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class bi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static bi f19786a = new bi();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f1072a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private al.b f1073a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private dt.a f1074a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<a> f1075a = new ArrayList();

    public static abstract class a {
        public void a(dt.a aVar) {
        }

        public void a(du.b bVar) {
        }
    }

    private bi() {
    }

    public static bi a() {
        return f19786a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized String m750a() {
        if (f1072a == null) {
            SharedPreferences sharedPreferences = com.xiaomi.push.t.m774a().getSharedPreferences("XMPushServiceConfig", 0);
            String string = sharedPreferences.getString("DeviceUUID", null);
            f1072a = string;
            if (string == null) {
                String strA = com.xiaomi.push.i.a(com.xiaomi.push.t.m774a(), false);
                f1072a = strA;
                if (strA != null) {
                    sharedPreferences.edit().putString("DeviceUUID", f1072a).commit();
                }
            }
        }
        return f1072a;
    }

    private void b() throws Throwable {
        if (this.f1074a == null) {
            d();
        }
    }

    private void c() {
        if (this.f1073a != null) {
            return;
        }
        bj bjVar = new bj(this);
        this.f1073a = bjVar;
        go.a(bjVar);
    }

    private void d() throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Exception e;
        try {
            try {
                bufferedInputStream = new BufferedInputStream(com.xiaomi.push.t.m774a().openFileInput("XMCloudCfg"));
                try {
                    this.f1074a = dt.a.b(com.xiaomi.push.b.a(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Exception e2) {
                    e = e2;
                    com.xiaomi.channel.commonutils.logger.b.m148a("load config failure: " + e.getMessage());
                }
            } catch (Throwable th2) {
                th = th2;
                com.xiaomi.push.y.a(bufferedInputStream);
                throw th;
            }
        } catch (Exception e3) {
            bufferedInputStream = null;
            e = e3;
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
            com.xiaomi.push.y.a(bufferedInputStream);
            throw th;
        }
        com.xiaomi.push.y.a(bufferedInputStream);
        if (this.f1074a == null) {
            this.f1074a = new dt.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        try {
            if (this.f1074a != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(com.xiaomi.push.t.m774a().openFileOutput("XMCloudCfg", 0));
                com.xiaomi.push.c cVarA = com.xiaomi.push.c.a(bufferedOutputStream);
                this.f1074a.a(cVarA);
                cVarA.m272a();
                bufferedOutputStream.close();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("save config failure: " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    int m753a() throws Throwable {
        b();
        dt.a aVar = this.f1074a;
        if (aVar != null) {
            return aVar.c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public dt.a m754a() throws Throwable {
        b();
        return this.f1074a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized void m755a() {
        this.f1075a.clear();
    }

    void a(du.b bVar) {
        a[] aVarArr;
        if (bVar.m355d() && bVar.d() > m753a()) {
            c();
        }
        synchronized (this) {
            List<a> list = this.f1075a;
            aVarArr = (a[]) list.toArray(new a[list.size()]);
        }
        for (a aVar : aVarArr) {
            aVar.a(bVar);
        }
    }

    public synchronized void a(a aVar) {
        this.f1075a.add(aVar);
    }
}
