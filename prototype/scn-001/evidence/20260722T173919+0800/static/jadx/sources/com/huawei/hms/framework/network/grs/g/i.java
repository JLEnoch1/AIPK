package com.huawei.hms.framework.network.grs.g;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.network.grs.h.d;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f12275a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, com.huawei.hms.framework.network.grs.g.l.b> f12276b = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12277c = new Object();
    private com.huawei.hms.framework.network.grs.e.a d;

    class a implements Callable<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.g.l.c f12278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c f12280c;

        a(com.huawei.hms.framework.network.grs.g.l.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
            this.f12278a = cVar;
            this.f12279b = str;
            this.f12280c = cVar2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public e call() {
            return new d(this.f12278a, i.this.d).a(i.this.f12275a, this.f12279b, this.f12280c);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.g.l.c f12281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f12282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c f12283c;
        final /* synthetic */ com.huawei.hms.framework.network.grs.b d;

        b(com.huawei.hms.framework.network.grs.g.l.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2, com.huawei.hms.framework.network.grs.b bVar) {
            this.f12281a = cVar;
            this.f12282b = str;
            this.f12283c = cVar2;
            this.d = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.a(iVar.a(this.f12281a, this.f12282b, this.f12283c), this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(e eVar, com.huawei.hms.framework.network.grs.b bVar) {
        if (bVar != null) {
            if (eVar == null) {
                Logger.v("RequestController", "GrsResponse is null");
                bVar.a();
            } else {
                Logger.v("RequestController", "GrsResponse is not null");
                bVar.a(eVar);
            }
        }
    }

    public e a(com.huawei.hms.framework.network.grs.g.l.c cVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
        Future<e> futureSubmit;
        String str2;
        String str3;
        Logger.d("RequestController", "request to server with service name is: " + str);
        String grsParasTag = cVar.b().getGrsParasTag(false, true, cVar.a());
        Logger.v("RequestController", "request spUrlKey: " + grsParasTag);
        synchronized (this.f12277c) {
            if (!NetworkUtil.isNetworkAvailable(cVar.a())) {
                return null;
            }
            d.a aVarA = com.huawei.hms.framework.network.grs.h.d.a(grsParasTag);
            com.huawei.hms.framework.network.grs.g.l.b bVar = this.f12276b.get(grsParasTag);
            if (bVar == null || !bVar.b()) {
                if (aVarA != null && aVarA.a()) {
                    return null;
                }
                Logger.d("RequestController", "hitGrsRequestBean == null or request block is released.");
                futureSubmit = this.f12275a.submit(new a(cVar, str, cVar2));
                this.f12276b.put(grsParasTag, new com.huawei.hms.framework.network.grs.g.l.b(futureSubmit));
            } else {
                futureSubmit = bVar.a();
            }
            try {
                return futureSubmit.get();
            } catch (InterruptedException e) {
                e = e;
                str2 = "RequestController";
                str3 = "when check result, find InterruptedException, check others";
                Logger.w(str2, str3, e);
                return null;
            } catch (CancellationException e2) {
                e = e2;
                str2 = "RequestController";
                str3 = "when check result, find CancellationException, check others";
                Logger.w(str2, str3, e);
                return null;
            } catch (ExecutionException e3) {
                e = e3;
                str2 = "RequestController";
                str3 = "when check result, find ExecutionException, check others";
                Logger.w(str2, str3, e);
                return null;
            }
        }
    }

    public void a(com.huawei.hms.framework.network.grs.e.a aVar) {
        this.d = aVar;
    }

    public void a(com.huawei.hms.framework.network.grs.g.l.c cVar, com.huawei.hms.framework.network.grs.b bVar, String str, com.huawei.hms.framework.network.grs.e.c cVar2) {
        this.f12275a.execute(new b(cVar, str, cVar2, bVar));
    }

    public void a(String str) {
        synchronized (this.f12277c) {
            this.f12276b.remove(str);
        }
    }
}
