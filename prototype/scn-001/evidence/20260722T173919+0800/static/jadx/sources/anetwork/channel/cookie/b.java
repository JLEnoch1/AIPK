package anetwork.channel.cookie;

import anet.channel.util.ALog;
import java.net.HttpCookie;

/* JADX INFO: loaded from: classes.dex */
final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1811a;

    b(String str) {
        this.f1811a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (CookieManager.d == null) {
            return;
        }
        try {
            for (HttpCookie httpCookie : HttpCookie.parse(this.f1811a)) {
                if (httpCookie.getName().equals(CookieManager.d.f1808a)) {
                    CookieManager.d.f1809b = httpCookie.toString();
                    CookieManager.d.d = httpCookie.getDomain();
                    CookieManager.d.f1810c = this.f1811a;
                    CookieManager.d.a();
                    return;
                }
            }
        } catch (Exception e) {
            ALog.e(CookieManager.TAG, "cookieMonitorSave error.", null, e, new Object[0]);
        }
    }
}
