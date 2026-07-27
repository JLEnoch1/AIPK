package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.g.i;
import com.huawei.hms.framework.network.grs.g.j;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String k = "c";
    private static ExecutorService l = ExecutorsUtils.newCachedThreadPool("GRS_GrsClient-Init");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private GrsBaseInfo f12233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12235c;
    private Context d;
    private i e;
    private com.huawei.hms.framework.network.grs.e.a f;
    private com.huawei.hms.framework.network.grs.e.c g;
    private com.huawei.hms.framework.network.grs.e.c h;
    private com.huawei.hms.framework.network.grs.a i;
    private Future<Boolean> j;

    class a implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f12236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GrsBaseInfo f12237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f12238c;

        a(Context context, GrsBaseInfo grsBaseInfo, Context context2) {
            this.f12236a = context;
            this.f12237b = grsBaseInfo;
            this.f12238c = context2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            c.this.e = new i();
            c.this.g = new com.huawei.hms.framework.network.grs.e.c(this.f12236a, GrsApp.getInstance().getBrand(HXBridgeUtil.UNDERLINE_STR) + "share_pre_grs_conf_");
            c.this.h = new com.huawei.hms.framework.network.grs.e.c(this.f12236a, GrsApp.getInstance().getBrand(HXBridgeUtil.UNDERLINE_STR) + "share_pre_grs_services_");
            c cVar = c.this;
            cVar.f = new com.huawei.hms.framework.network.grs.e.a(cVar.g, c.this.h, c.this.e);
            c cVar2 = c.this;
            cVar2.i = new com.huawei.hms.framework.network.grs.a(cVar2.f12233a, c.this.f, c.this.e, c.this.h);
            new com.huawei.hms.framework.network.grs.f.b(this.f12236a, this.f12237b, true).a(this.f12237b);
            String strC = new com.huawei.hms.framework.network.grs.g.l.c(this.f12237b, this.f12236a).c();
            Logger.v(c.k, "scan serviceSet is:" + strC);
            String strA = c.this.h.a("services", "");
            String strA2 = j.a(strA, strC);
            if (!TextUtils.isEmpty(strA2)) {
                c.this.h.b("services", strA2);
                Logger.v(c.k, "postList is:" + strA2 + " currentServices:" + strA);
                if (!strA2.equals(strA)) {
                    c.this.e.a(c.this.f12233a.getGrsParasKey(false, true, this.f12236a));
                    c.this.e.a(new com.huawei.hms.framework.network.grs.g.l.c(this.f12237b, this.f12238c), null, null, c.this.h);
                }
            }
            c cVar3 = c.this;
            cVar3.a(cVar3.g.a());
            c.this.f.b(this.f12237b, this.f12236a);
            return Boolean.valueOf(c.this.f12234b = true);
        }
    }

    c(Context context, GrsBaseInfo grsBaseInfo) {
        this.f12234b = false;
        Object obj = new Object();
        this.f12235c = obj;
        this.d = context.getApplicationContext() == null ? context : context.getApplicationContext();
        a(grsBaseInfo);
        if (this.f12234b) {
            return;
        }
        synchronized (obj) {
            if (!this.f12234b) {
                this.j = l.submit(new a(this.d, this.f12233a, context));
            }
        }
    }

    c(GrsBaseInfo grsBaseInfo) {
        this.f12234b = false;
        this.f12235c = new Object();
        a(grsBaseInfo);
    }

    private void a(GrsBaseInfo grsBaseInfo) {
        try {
            this.f12233a = grsBaseInfo.m129clone();
        } catch (CloneNotSupportedException e) {
            Logger.w(k, "GrsClient catch CloneNotSupportedException", e);
            this.f12233a = grsBaseInfo.copy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            Logger.v(k, "sp's content is empty.");
            return;
        }
        for (String str : map.keySet()) {
            if (str.endsWith("time")) {
                String strA = this.g.a(str, "");
                long j = 0;
                if (!TextUtils.isEmpty(strA) && strA.matches("\\d+")) {
                    try {
                        j = Long.parseLong(strA);
                    } catch (NumberFormatException e) {
                        Logger.w(k, "convert expire time from String to Long catch NumberFormatException.", e);
                    }
                }
                if (!a(j)) {
                    Logger.i(k, "init interface auto clear some invalid sp's data.");
                    this.g.a(str.substring(0, str.length() - 4));
                    this.g.a(str);
                }
            }
        }
    }

    private boolean a(long j) {
        return System.currentTimeMillis() - j <= 604800000;
    }

    private boolean d() {
        try {
            Future<Boolean> future = this.j;
            if (future != null) {
                return future.get(10L, TimeUnit.SECONDS).booleanValue();
            }
            return false;
        } catch (InterruptedException e) {
            Logger.w(k, "init compute task interrupted.", e);
            return false;
        } catch (CancellationException unused) {
            Logger.i(k, "init compute task canceled.");
            return false;
        } catch (ExecutionException e2) {
            Logger.w(k, "init compute task failed.", e2);
            return false;
        } catch (TimeoutException unused2) {
            Logger.w(k, "init compute task timed out");
            return false;
        } catch (Exception e3) {
            Logger.w(k, "init compute task occur unknown Exception", e3);
            return false;
        }
    }

    String a(String str, String str2) {
        if (this.f12233a == null || str == null || str2 == null) {
            Logger.w(k, "invalid para!");
            return null;
        }
        if (d()) {
            return this.i.a(str, str2, this.d);
        }
        return null;
    }

    Map<String, String> a(String str) {
        if (this.f12233a != null && str != null) {
            return d() ? this.i.a(str, this.d) : new HashMap();
        }
        Logger.w(k, "invalid para!");
        return new HashMap();
    }

    void a() {
        if (d()) {
            String grsParasKey = this.f12233a.getGrsParasKey(false, true, this.d);
            this.g.a(grsParasKey);
            this.g.a(grsParasKey + "time");
            this.e.a(grsParasKey);
        }
    }

    void a(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        if (iQueryUrlsCallBack == null) {
            Logger.w(k, "IQueryUrlsCallBack is must not null for process continue.");
            return;
        }
        if (this.f12233a == null || str == null) {
            iQueryUrlsCallBack.onCallBackFail(-6);
        } else if (d()) {
            this.i.a(str, iQueryUrlsCallBack, this.d);
        } else {
            Logger.i(k, "grs init task has not completed.");
            iQueryUrlsCallBack.onCallBackFail(-7);
        }
    }

    void a(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        if (iQueryUrlCallBack == null) {
            Logger.w(k, "IQueryUrlCallBack is must not null for process continue.");
            return;
        }
        if (this.f12233a == null || str == null || str2 == null) {
            iQueryUrlCallBack.onCallBackFail(-6);
        } else if (d()) {
            this.i.a(str, str2, iQueryUrlCallBack, this.d);
        } else {
            Logger.i(k, "grs init task has not completed.");
            iQueryUrlCallBack.onCallBackFail(-7);
        }
    }

    boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass() && (obj instanceof c)) {
            return this.f12233a.compare(((c) obj).f12233a);
        }
        return false;
    }

    boolean b() {
        GrsBaseInfo grsBaseInfo;
        Context context;
        if (!d() || (grsBaseInfo = this.f12233a) == null || (context = this.d) == null) {
            return false;
        }
        this.f.a(grsBaseInfo, context);
        return true;
    }
}
