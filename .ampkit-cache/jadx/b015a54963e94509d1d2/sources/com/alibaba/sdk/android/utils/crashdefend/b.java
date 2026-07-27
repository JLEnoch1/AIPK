package com.alibaba.sdk.android.utils.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f3619b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f3620a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.utils.c f133a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private c f135a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private ExecutorService f138b;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.alibaba.sdk.android.utils.crashdefend.a f134a = new com.alibaba.sdk.android.utils.crashdefend.a();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final List<c> f136a = new ArrayList();
    private Map<String, String> e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int[] f137a = new int[5];

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private d f3621a;

        a(d dVar) {
            this.f3621a = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar;
            int i;
            do {
                try {
                    Thread.sleep(1000L);
                    dVar = this.f3621a;
                    i = dVar.d - 1;
                    dVar.d = i;
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    Log.d("UtilsSDK", e.getMessage(), e);
                }
            } while (i > 0);
            if (i <= 0) {
                b.this.b(dVar.f3626b);
                e.a(b.this.f3620a, b.this.f134a, (List<c>) b.this.f136a);
                return;
            }
            return;
        }
    }

    private b(Context context, com.alibaba.sdk.android.utils.c cVar) {
        this.f138b = null;
        this.f3620a = context;
        this.f133a = cVar;
        this.f138b = new f().a();
        for (int i = 0; i < 5; i++) {
            this.f137a[i] = (i * 5) + 5;
        }
        this.e.put("sdkId", "utils");
        this.e.put(Constants.KEY_SDK_VERSION, "1.1.4");
        try {
            a();
            b();
        } catch (Exception e) {
            Log.d("UtilsSDK", e.getMessage(), e);
        }
    }

    private void b() {
        this.f135a = null;
        ArrayList arrayList = new ArrayList();
        synchronized (this.f136a) {
            for (c cVar : this.f136a) {
                if (cVar.crashCount >= cVar.f3623a) {
                    arrayList.add(cVar);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c cVar2 = (c) it.next();
                int i = cVar2.f3625c;
                if (i < 5) {
                    if (cVar2.f139a < this.f134a.f3618a - ((long) this.f137a[i])) {
                        this.f135a = cVar2;
                        break;
                    }
                } else {
                    Log.i("UtilsSDK", "SDK " + cVar2.f141a + " has been closed");
                }
            }
            c cVar3 = this.f135a;
            if (cVar3 == null) {
                Log.i("UtilsSDK", "NO SDK restore");
            } else {
                cVar3.f3625c++;
                Log.i("UtilsSDK", this.f135a.f141a + " will restore --- startSerialNumber:" + this.f135a.f139a + "   crashCount:" + this.f135a.crashCount);
            }
        }
    }

    public void d(String str, String str2) {
    }

    public static synchronized b a(Context context, com.alibaba.sdk.android.utils.c cVar) {
        if (f3619b == null) {
            f3619b = new b(context, cVar);
        }
        return f3619b;
    }

    private void a() {
        if (e.m72a(this.f3620a, this.f134a, this.f136a)) {
            this.f134a.f3618a++;
        } else {
            this.f134a.f3618a = 1L;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m70a(c cVar, SDKMessageCallback sDKMessageCallback) {
        c cVarA;
        if (cVar != null && sDKMessageCallback != null) {
            try {
                if (TextUtils.isEmpty(cVar.f143b) || TextUtils.isEmpty(cVar.f141a) || (cVarA = a(cVar, sDKMessageCallback)) == null) {
                    return false;
                }
                boolean zM69a = m69a(cVarA);
                int i = cVarA.crashCount;
                int i2 = cVarA.f3623a;
                if (i == i2) {
                    a(cVarA.f141a, cVarA.f143b, i, i2);
                }
                cVarA.crashCount++;
                e.a(this.f3620a, this.f134a, this.f136a);
                if (zM69a) {
                    a(cVarA);
                    Log.i("UtilsSDK", "START:" + cVarA.f141a + " --- limit:" + cVarA.f3623a + "  count:" + (cVarA.crashCount - 1) + "  restore:" + cVarA.f3625c + "  startSerialNumber:" + cVarA.f139a + "  registerSerialNumber:" + cVarA.f142b);
                } else {
                    sDKMessageCallback.crashDefendMessage(cVarA.f3623a, cVarA.crashCount - 1);
                    Log.i("UtilsSDK", "STOP:" + cVarA.f141a + " --- limit:" + cVarA.f3623a + "  count:" + (cVarA.crashCount - 1) + "  restore:" + cVarA.f3625c + "  startSerialNumber:" + cVarA.f139a + "  registerSerialNumber:" + cVarA.f142b);
                }
                return true;
            } catch (Exception e) {
                Log.d("UtilsSDK", e.getMessage(), e);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c cVar) {
        if (cVar == null) {
            return;
        }
        int i = cVar.f3625c;
        if (i > 0) {
            b(cVar.f141a, cVar.f143b, i, 5);
        }
        cVar.crashCount = 0;
        cVar.f3625c = 0;
    }

    private void b(String str, String str2, int i, int i2) {
        if (this.f133a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.e);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("recoverCount", String.valueOf(i));
        map.put("recoverThreshold", String.valueOf(i2));
        this.f133a.sendCustomHit("utils_biz_recover", 0L, map);
    }

    private c a(c cVar, SDKMessageCallback sDKMessageCallback) {
        synchronized (this.f136a) {
            List<c> list = this.f136a;
            c cVar2 = null;
            if (list != null && list.size() > 0) {
                Iterator<c> it = this.f136a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    c next = it.next();
                    if (next != null && next.f141a.equals(cVar.f141a)) {
                        if (!next.f143b.equals(cVar.f143b)) {
                            next.f143b = cVar.f143b;
                            next.f3623a = cVar.f3623a;
                            next.f3624b = cVar.f3624b;
                            next.crashCount = 0;
                            next.f3625c = 0;
                        }
                        if (next.d) {
                            Log.i("UtilsSDK", "SDK " + cVar.f141a + " has been registered");
                            return null;
                        }
                        next.d = true;
                        next.f140a = sDKMessageCallback;
                        next.f142b = this.f134a.f3618a;
                        cVar2 = next;
                    }
                }
            }
            if (cVar2 == null) {
                cVar2 = (c) cVar.clone();
                cVar2.d = true;
                cVar2.f140a = sDKMessageCallback;
                cVar2.crashCount = 0;
                cVar2.f142b = this.f134a.f3618a;
                this.f136a.add(cVar2);
            }
            return cVar2;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m69a(c cVar) {
        if (cVar.crashCount < cVar.f3623a) {
            cVar.f139a = cVar.f142b;
            return true;
        }
        c cVar2 = this.f135a;
        if (cVar2 == null || !cVar2.f141a.equals(cVar.f141a)) {
            return false;
        }
        cVar.crashCount = cVar.f3623a - 1;
        cVar.f139a = cVar.f142b;
        return true;
    }

    private void a(c cVar) {
        if (cVar == null) {
            return;
        }
        d dVar = new d();
        dVar.f3626b = cVar;
        dVar.d = cVar.f3624b;
        a(dVar);
        SDKMessageCallback sDKMessageCallback = cVar.f140a;
        if (sDKMessageCallback != null) {
            sDKMessageCallback.crashDefendMessage(cVar.f3623a, cVar.crashCount - 1);
        }
    }

    private void a(d dVar) {
        if (dVar == null || dVar.f3626b == null) {
            return;
        }
        this.f138b.execute(new a(dVar));
    }

    private void a(String str, String str2, int i, int i2) {
        if (this.f133a == null) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.e);
        map.put("crashSdkId", str);
        map.put("crashSdkVer", str2);
        map.put("curCrashCount", String.valueOf(i));
        map.put("crashThreshold", String.valueOf(i2));
        this.f133a.sendCustomHit("utils_biz_crash", 0L, map);
    }
}
