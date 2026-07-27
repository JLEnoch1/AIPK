package com.mob.tools.a;

import android.content.Context;
import android.os.Build;
import com.mob.MobSDK;
import com.mob.commons.C0759r;
import com.mob.commons.CSCenter;
import com.mob.tools.MobLog;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f13779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13780b;

    private d(Context context) {
        try {
            boolean zA = a();
            boolean zB = b();
            boolean zC = c();
            boolean zIsDREnable = CSCenter.getInstance().isDREnable();
            int i = com.mob.tools.b.c.a(context).d().ak().targetSdkVersion;
            int i2 = Build.VERSION.SDK_INT;
            b("3xu: " + zB + ", 3xd: " + zA + ", dre: " + zIsDREnable + ", obf: " + zC + ", tar: " + i + ", api: " + i2);
            if (i < 30 || i2 < 30) {
                b("2x");
                this.f13780b = new e();
                return;
            }
            if (zB && !zC) {
                c cVar = new c();
                if (cVar.a(context)) {
                    b("3xu");
                    this.f13780b = cVar;
                }
            }
            if (this.f13780b == null && zIsDREnable && zA) {
                b bVar = new b();
                if (bVar.a(context)) {
                    b("3xd");
                    this.f13780b = bVar;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static synchronized d a(Context context) {
        if (f13779a == null && context != null) {
            f13779a = new d(context);
        }
        return f13779a;
    }

    private boolean c() {
        return d();
    }

    private boolean d() {
        boolean z = true;
        try {
            if (C0759r.b("014bIcjceckcecjeeckgbcjeedkekhb").equals(MobSDK.class.getName())) {
                if (C0759r.b("024bBcjceckcecjeeck*bJcjcececj.d4ehckdcdkdcLedheDci").equals(CSCenter.class.getName())) {
                    z = false;
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        b("ck-cn: " + z);
        return z;
    }

    public boolean b(Context context) {
        return b.b(context);
    }

    public static void b(String str) {
        MobLog.getInstance().d("[HH] " + str, new Object[0]);
    }

    private boolean b() {
        return ((Integer) com.mob.commons.b.a(C0759r.b("0024cfeh"), 1)).intValue() == 1;
    }

    public <T> T a(Class cls, Object obj, String str, Class[] clsArr, Object[] objArr, T t) throws Throwable {
        a aVar = this.f13780b;
        return aVar != null ? (T) aVar.a(cls, obj, str, clsArr, objArr) : t;
    }

    public <T> T a(String str, Object obj, String str2, Class[] clsArr, Object[] objArr, T t) throws Throwable {
        a aVar = this.f13780b;
        return aVar != null ? (T) aVar.a(str, obj, str2, clsArr, objArr) : t;
    }

    public <T> T a(String str) throws Throwable {
        a aVar = this.f13780b;
        if (aVar != null) {
            return (T) aVar.a(str);
        }
        return null;
    }

    public <T> T a(String str, String str2, Object obj, T t) throws Throwable {
        a aVar = this.f13780b;
        return aVar != null ? (T) aVar.a(str, str2, obj) : t;
    }

    public <T> T a(String str, Class[] clsArr, Object[] objArr) throws Throwable {
        a aVar = this.f13780b;
        if (aVar != null) {
            return (T) aVar.a(str, clsArr, objArr);
        }
        return null;
    }

    public static void a(Throwable th) {
        MobLog.getInstance().d(th, "[HH] ", new Object[0]);
    }

    private boolean a() {
        return ((Integer) com.mob.commons.b.a(C0759r.b("0024cbde"), 0)).intValue() == 1;
    }
}
