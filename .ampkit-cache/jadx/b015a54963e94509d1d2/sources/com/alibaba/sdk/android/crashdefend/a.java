package com.alibaba.sdk.android.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.a.b;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f3321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3322b;
    private b d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.alibaba.sdk.android.crashdefend.a.a f3323c = new com.alibaba.sdk.android.crashdefend.a.a();
    private final Map<String, String> f = new HashMap();
    private final int[] g = new int[5];
    private final List<b> h = new ArrayList();
    private final ExecutorService e = new com.alibaba.sdk.android.crashdefend.b.a().a();

    /* JADX INFO: renamed from: com.alibaba.sdk.android.crashdefend.a$a, reason: collision with other inner class name */
    private class RunnableC0040a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f3325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f3326c;

        RunnableC0040a(b bVar, int i) {
            this.f3325b = bVar;
            this.f3326c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            do {
                try {
                    Thread.sleep(1000L);
                    i = this.f3326c - 1;
                    this.f3326c = i;
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    Log.d("CrashDefend", e.getMessage(), e);
                }
            } while (i > 0);
            if (i <= 0) {
                a.this.c(this.f3325b);
                com.alibaba.sdk.android.crashdefend.c.a.a(a.this.f3322b, a.this.f3323c, a.this.h);
                return;
            }
            return;
        }
    }

    private a(Context context) {
        this.f3322b = context.getApplicationContext();
        for (int i = 0; i < 5; i++) {
            this.g[i] = (i * 5) + 5;
        }
        this.f.put("sdkId", "crashdefend");
        this.f.put(Constants.KEY_SDK_VERSION, "0.0.6");
        try {
            a();
            b();
        } catch (Exception e) {
            Log.d("CrashDefend", e.getMessage(), e);
        }
    }

    public static a a(Context context) {
        if (f3321a == null) {
            synchronized (a.class) {
                if (f3321a == null) {
                    f3321a = new a(context);
                }
            }
        }
        return f3321a;
    }

    private void a() {
        if (!com.alibaba.sdk.android.crashdefend.c.a.b(this.f3322b, this.f3323c, this.h)) {
            this.f3323c.f3327a = 1L;
        } else {
            this.f3323c.f3327a++;
        }
    }

    private boolean a(b bVar) {
        if (bVar.d >= bVar.f3330c) {
            b bVar2 = this.d;
            if (bVar2 == null || !bVar2.f3328a.equals(bVar.f3328a)) {
                return false;
            }
            bVar.d = bVar.f3330c - 1;
        }
        bVar.g = bVar.f;
        return true;
    }

    private boolean a(b bVar, CrashDefendCallback crashDefendCallback) {
        b bVarB;
        String str;
        if (bVar != null && crashDefendCallback != null) {
            try {
                if (TextUtils.isEmpty(bVar.f3329b) || TextUtils.isEmpty(bVar.f3328a) || (bVarB = b(bVar, crashDefendCallback)) == null) {
                    return false;
                }
                boolean zA = a(bVarB);
                bVarB.d++;
                com.alibaba.sdk.android.crashdefend.c.a.a(this.f3322b, this.f3323c, this.h);
                if (zA) {
                    b(bVarB);
                    str = "START:" + bVarB.f3328a + " --- limit:" + bVarB.f3330c + "  count:" + (bVarB.d - 1) + "  restore:" + bVarB.h + "  startSerialNumber:" + bVarB.g + "  registerSerialNumber:" + bVarB.f;
                } else {
                    int i = bVarB.h;
                    if (i >= 5) {
                        crashDefendCallback.onSdkClosed(i);
                        str = "CLOSED: " + bVarB.f3328a + " --- restored " + bVarB.h + ", has more than retry limit, so closed it";
                    } else {
                        crashDefendCallback.onSdkStop(bVarB.f3330c, bVarB.d - 1, i, bVarB.i);
                        str = "STOP:" + bVarB.f3328a + " --- limit:" + bVarB.f3330c + "  count:" + (bVarB.d - 1) + "  restore:" + bVarB.h + "  startSerialNumber:" + bVarB.g + "  registerSerialNumber:" + bVarB.f;
                    }
                }
                com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", str);
                return true;
            } catch (Exception e) {
                Log.d("CrashDefend", e.getMessage(), e);
            }
        }
        return false;
    }

    private synchronized b b(b bVar, CrashDefendCallback crashDefendCallback) {
        b bVar2 = null;
        if (this.h.size() > 0) {
            Iterator<b> it = this.h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b next = it.next();
                if (next != null && next.f3328a.equals(bVar.f3328a)) {
                    if (!next.f3329b.equals(bVar.f3329b)) {
                        next.f3329b = bVar.f3329b;
                        next.f3330c = bVar.f3330c;
                        next.e = bVar.e;
                        next.d = 0;
                        next.h = 0;
                        next.i = 0L;
                    }
                    if (next.j) {
                        com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", "SDK " + bVar.f3328a + " has been registered");
                        return null;
                    }
                    next.j = true;
                    next.k = crashDefendCallback;
                    next.f = this.f3323c.f3327a;
                    bVar2 = next;
                }
            }
        }
        if (bVar2 == null) {
            bVar2 = (b) bVar.clone();
            bVar2.j = true;
            bVar2.k = crashDefendCallback;
            bVar2.d = 0;
            bVar2.f = this.f3323c.f3327a;
            this.h.add(bVar2);
        }
        return bVar2;
    }

    private void b() {
        String str;
        String str2;
        this.d = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.h) {
            for (b bVar : this.h) {
                if (bVar.d >= bVar.f3330c) {
                    arrayList.add(bVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b bVar2 = (b) it.next();
                int i = bVar2.h;
                if (i < 5) {
                    long j = this.f3323c.f3327a - ((long) this.g[i]);
                    long j2 = (bVar2.g - j) + 1;
                    com.alibaba.sdk.android.crashdefend.c.b.a("CrashDefend", "after restart " + j2 + " times, sdk will be restore");
                    bVar2.i = j2;
                    if (bVar2.g < j) {
                        this.d = bVar2;
                        break;
                    }
                } else {
                    com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", "SDK " + bVar2.f3328a + " has been closed");
                }
            }
            b bVar3 = this.d;
            if (bVar3 == null) {
                str = "CrashDefend";
                str2 = "NO SDK restore";
            } else {
                bVar3.h++;
                str = "CrashDefend";
                str2 = this.d.f3328a + " will restore --- startSerialNumber:" + this.d.g + "   crashCount:" + this.d.d;
            }
            com.alibaba.sdk.android.crashdefend.c.b.b(str, str2);
        }
    }

    private void b(b bVar) {
        if (bVar == null) {
            return;
        }
        d(bVar);
        CrashDefendCallback crashDefendCallback = bVar.k;
        if (crashDefendCallback != null) {
            crashDefendCallback.onSdkStart(bVar.f3330c, bVar.d - 1, bVar.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(b bVar) {
        if (bVar == null) {
            return;
        }
        bVar.d = 0;
        bVar.h = 0;
    }

    private void d(b bVar) {
        if (bVar == null) {
            return;
        }
        this.e.execute(new RunnableC0040a(bVar, bVar.e));
    }

    public boolean a(String str, String str2, int i, int i2, CrashDefendCallback crashDefendCallback) {
        b bVar = new b();
        bVar.f3328a = str;
        bVar.f3329b = str2;
        bVar.f3330c = i;
        bVar.e = i2;
        return a(bVar, crashDefendCallback);
    }
}
