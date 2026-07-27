package anetwork.channel.cookie;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.CookieMonitorStat;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import com.huawei.hms.framework.common.ContainerUtils;
import java.net.HttpCookie;

/* JADX INFO: loaded from: classes.dex */
final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1813b;

    c(String str, String str2) {
        this.f1812a = str;
        this.f1813b = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (CookieManager.d == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(CookieManager.d.f1808a) || !HttpCookie.domainMatches(CookieManager.d.d, HttpUrl.parse(this.f1812a).host()) || TextUtils.isEmpty(this.f1813b)) {
                return;
            }
            if (this.f1813b.contains(CookieManager.d.f1808a + ContainerUtils.KEY_VALUE_DELIMITER)) {
                return;
            }
            CookieMonitorStat cookieMonitorStat = new CookieMonitorStat(this.f1812a);
            cookieMonitorStat.cookieName = CookieManager.d.f1808a;
            cookieMonitorStat.cookieText = CookieManager.d.f1809b;
            cookieMonitorStat.setCookie = CookieManager.d.f1810c;
            cookieMonitorStat.missType = 1;
            AppMonitor.getInstance().commitStat(cookieMonitorStat);
        } catch (Exception e) {
            ALog.e(CookieManager.TAG, "cookieMonitorReport error.", null, e, new Object[0]);
        }
    }
}
