package anetwork.channel.unified;

import android.text.TextUtils;
import anet.channel.request.Cancelable;
import anet.channel.request.Request;
import anet.channel.util.StringUtils;
import anetwork.channel.cookie.CookieManager;

/* JADX INFO: loaded from: classes.dex */
public class b implements IUnifiedTask {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j f1847c;
    private Request f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f1846b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile Cancelable f1845a = null;
    private int d = 0;
    private int e = 0;

    public b(j jVar) {
        this.f1847c = jVar;
        this.f = jVar.f1867a.a();
    }

    static /* synthetic */ int b(b bVar) {
        int i = bVar.e;
        bVar.e = i + 1;
        return i;
    }

    @Override // anet.channel.request.Cancelable
    public void cancel() {
        this.f1846b = true;
        if (this.f1845a != null) {
            this.f1845a.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f1846b) {
            return;
        }
        if (this.f1847c.f1867a.i()) {
            String cookie = CookieManager.getCookie(this.f1847c.f1867a.g());
            if (!TextUtils.isEmpty(cookie)) {
                Request.Builder builderNewBuilder = this.f.newBuilder();
                String str = this.f.getHeaders().get("Cookie");
                if (!TextUtils.isEmpty(str)) {
                    cookie = StringUtils.concatString(str, "; ", cookie);
                }
                builderNewBuilder.addHeader("Cookie", cookie);
                this.f = builderNewBuilder.build();
            }
        }
        this.f.f1624a.degraded = 2;
        this.f.f1624a.sendBeforeTime = System.currentTimeMillis() - this.f.f1624a.reqStart;
        anet.channel.session.b.a(this.f, new c(this));
    }
}
