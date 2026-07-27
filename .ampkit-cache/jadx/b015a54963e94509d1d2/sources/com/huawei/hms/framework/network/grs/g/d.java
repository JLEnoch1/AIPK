package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.h.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.huawei.hms.framework.network.grs.g.a {
    private static final String m = "d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GrsBaseInfo f12263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f12264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.huawei.hms.framework.network.grs.e.a f12265c;
    private e d;
    private com.huawei.hms.framework.network.grs.g.l.d j;
    private com.huawei.hms.framework.network.grs.g.l.c k;
    private ArrayList<Future<e>> e = new ArrayList<>();
    private ArrayList<e> f = new ArrayList<>();
    private JSONArray g = new JSONArray();
    private ArrayList<String> h = new ArrayList<>();
    private ArrayList<String> i = new ArrayList<>();
    private long l = 1;

    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ExecutorService f12266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c f12268c;

        a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
            this.f12266a = executorService;
            this.f12267b = str;
            this.f12268c = cVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public e call() {
            return d.this.b(this.f12266a, this.f12267b, this.f12268c);
        }
    }

    public d(com.huawei.hms.framework.network.grs.g.l.c cVar, com.huawei.hms.framework.network.grs.e.a aVar) {
        this.k = cVar;
        this.f12263a = cVar.b();
        this.f12264b = cVar.a();
        this.f12265c = aVar;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f A[LOOP:0: B:3:0x0005->B:31:0x008f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private e a(ExecutorService executorService, ArrayList<String> arrayList, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        boolean z;
        e eVar;
        e eVar2 = null;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                break;
            }
            String str2 = arrayList.get(i);
            if (!TextUtils.isEmpty(str2)) {
                Future<e> futureSubmit = executorService.submit(new b(str2, i, this, this.f12264b, str, this.f12263a, cVar).g());
                this.e.add(futureSubmit);
                z = true;
                try {
                    eVar = futureSubmit.get(this.l, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e = e;
                } catch (CancellationException unused) {
                } catch (ExecutionException e2) {
                    e = e2;
                } catch (TimeoutException unused2) {
                }
                if (eVar != null) {
                    try {
                    } catch (InterruptedException e3) {
                        e = e3;
                        eVar2 = eVar;
                        Logger.w(m, "the current thread was interrupted while waiting", e);
                    } catch (CancellationException unused3) {
                        eVar2 = eVar;
                        Logger.i(m, "{requestServer} the computation was cancelled");
                    } catch (ExecutionException e4) {
                        e = e4;
                        eVar2 = eVar;
                        Logger.w(m, "the computation threw an ExecutionException", e);
                    } catch (TimeoutException unused4) {
                        eVar2 = eVar;
                        Logger.w(m, "the wait timed out");
                    }
                    if (eVar.m()) {
                        Logger.i(m, "grs request return body is not null and is OK.");
                        eVar2 = eVar;
                        if (!z) {
                            Logger.v(m, "needBreak is true so need break current circulation");
                            break;
                        }
                        i++;
                    }
                }
                eVar2 = eVar;
            }
            z = false;
            if (!z) {
            }
        }
        return b(eVar2);
    }

    private e b(e eVar) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        String str2;
        int size = this.e.size();
        for (int i = 0; i < size && (eVar == null || !eVar.m()); i++) {
            try {
                eVar = this.e.get(i).get(40000L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                e = e;
                str = m;
                str2 = "{checkResponse} when check result, find InterruptedException, check others";
                Logger.w(str, str2, e);
            } catch (CancellationException unused) {
                Logger.i(m, "{checkResponse} when check result, find CancellationException, check others");
            } catch (ExecutionException e2) {
                e = e2;
                str = m;
                str2 = "{checkResponse} when check result, find ExecutionException, check others";
                Logger.w(str, str2, e);
            } catch (TimeoutException unused2) {
                Logger.w(m, "{checkResponse} when check result, find TimeoutException, cancel current request task");
                if (!this.e.get(i).isCancelled()) {
                    this.e.get(i).cancel(true);
                }
            }
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e b(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e eVarA = a(executorService, this.i, str, cVar);
        int iB = eVarA == null ? 0 : eVarA.b();
        String str2 = m;
        Logger.v(str2, "use 2.0 interface return http's code is：{%s}", Integer.valueOf(iB));
        if (iB == 404 || iB == 401) {
            if (TextUtils.isEmpty(c()) && TextUtils.isEmpty(this.f12263a.getAppName())) {
                Logger.i(str2, "request grs server use 1.0 API must set appName,please check.");
                return null;
            }
            this.e.clear();
            Logger.i(str2, "this env has not deploy new interface,so use old interface.");
            eVarA = a(executorService, this.h, str, cVar);
        }
        f.a(new ArrayList(this.f), SystemClock.elapsedRealtime() - jElapsedRealtime, this.g, this.f12264b);
        return eVarA;
    }

    private void b() {
        com.huawei.hms.framework.network.grs.g.l.d dVarA = com.huawei.hms.framework.network.grs.g.k.a.a(this.f12264b);
        if (dVarA == null) {
            Logger.w(m, "g*s***_se****er_conf*** maybe has a big error");
            return;
        }
        a(dVarA);
        List<String> listA = dVarA.a();
        if (listA == null || listA.size() <= 0) {
            Logger.v(m, "maybe grs_base_url config with [],please check.");
            return;
        }
        if (listA.size() > 10) {
            throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
        }
        String strC = dVarA.c();
        String strB = dVarA.b();
        if (listA.size() > 0) {
            for (String str : listA) {
                if (str.startsWith("https://")) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    Locale locale = Locale.ROOT;
                    Object[] objArr = new Object[1];
                    objArr[0] = TextUtils.isEmpty(c()) ? this.f12263a.getAppName() : c();
                    sb.append(String.format(locale, strC, objArr));
                    String grsReqParamJoint = this.f12263a.getGrsReqParamJoint(false, false, "1.0", this.f12264b);
                    if (!TextUtils.isEmpty(grsReqParamJoint)) {
                        sb.append("?");
                        sb.append(grsReqParamJoint);
                    }
                    this.h.add(sb.toString());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(strB);
                    String grsReqParamJoint2 = this.f12263a.getGrsReqParamJoint(false, false, c(), this.f12264b);
                    if (!TextUtils.isEmpty(grsReqParamJoint2)) {
                        sb2.append("?");
                        sb2.append(grsReqParamJoint2);
                    }
                    this.i.add(sb2.toString());
                } else {
                    Logger.w(m, "grs server just support https scheme url,please check.");
                }
            }
        }
        Logger.v(m, "request to GRS server url is{%s} and {%s}", this.h, this.i);
    }

    private String c() {
        com.huawei.hms.framework.network.grs.f.b bVarA = com.huawei.hms.framework.network.grs.f.b.a(this.f12264b.getPackageName(), this.f12263a);
        com.huawei.hms.framework.network.grs.local.model.a aVarA = bVarA != null ? bVarA.a() : null;
        if (aVarA == null) {
            return "";
        }
        String strB = aVarA.b();
        Logger.v(m, "get appName from local assets is{%s}", strB);
        return strB;
    }

    public e a(ExecutorService executorService, String str, com.huawei.hms.framework.network.grs.e.c cVar) {
        String str2;
        String str3;
        if (this.h == null || this.i == null) {
            return null;
        }
        try {
            return (e) executorService.submit(new a(executorService, str, cVar)).get(a() != null ? r0.d() : 10, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            str2 = m;
            str3 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
            Logger.w(str2, str3, e);
            return null;
        } catch (CancellationException unused) {
            Logger.i(m, "{submitExcutorTaskWithTimeout} the computation was cancelled");
            return null;
        } catch (ExecutionException e2) {
            e = e2;
            str2 = m;
            str3 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
            Logger.w(str2, str3, e);
            return null;
        } catch (TimeoutException unused2) {
            Logger.w(m, "{submitExcutorTaskWithTimeout} the wait timed out");
            return null;
        } catch (Exception e3) {
            e = e3;
            str2 = m;
            str3 = "{submitExcutorTaskWithTimeout} catch Exception";
            Logger.w(str2, str3, e);
            return null;
        }
    }

    public com.huawei.hms.framework.network.grs.g.l.d a() {
        return this.j;
    }

    @Override // com.huawei.hms.framework.network.grs.g.a
    public synchronized void a(e eVar) {
        this.f.add(eVar);
        e eVar2 = this.d;
        if (eVar2 != null && eVar2.m()) {
            Logger.v(m, "grsResponseResult is ok");
            return;
        }
        if (eVar.l()) {
            Logger.i(m, "GRS server open 503 limiting strategy.");
            com.huawei.hms.framework.network.grs.h.d.a(this.f12263a.getGrsParasKey(false, true, this.f12264b), new d.a(eVar.j(), SystemClock.elapsedRealtime()));
            return;
        }
        if (!eVar.m()) {
            Logger.v(m, "grsResponseResult has exception so need return");
            return;
        }
        this.d = eVar;
        this.f12265c.a(this.f12263a, eVar, this.f12264b, this.k);
        for (int i = 0; i < this.e.size(); i++) {
            if (!this.h.get(i).equals(eVar.k()) && !this.i.get(i).equals(eVar.k()) && !this.e.get(i).isCancelled()) {
                Logger.i(m, "future cancel");
                this.e.get(i).cancel(true);
            }
        }
    }

    public void a(com.huawei.hms.framework.network.grs.g.l.d dVar) {
        this.j = dVar;
    }
}
