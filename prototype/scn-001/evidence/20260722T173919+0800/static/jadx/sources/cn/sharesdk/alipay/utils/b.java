package cn.sharesdk.alipay.utils;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Platform f2590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Platform.ShareParams f2591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlatformActionListener f2592c;

    public b(Platform platform) {
        this.f2590a = platform;
    }

    public void a(Platform.ShareParams shareParams, PlatformActionListener platformActionListener) {
        this.f2591b = shareParams;
        this.f2592c = platformActionListener;
    }

    public Platform b() {
        return this.f2590a;
    }

    public Platform.ShareParams a() {
        return this.f2591b;
    }

    public void a(c cVar) {
        int i = cVar.f2593a;
        if (i == -3) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(cVar.f2593a));
            map.put("errStr", cVar.f2594b);
            map.put("transaction", cVar.f2595c);
            Throwable th = new Throwable(new Hashon().fromHashMap(map));
            PlatformActionListener platformActionListener = this.f2592c;
            if (platformActionListener != null) {
                platformActionListener.onError(this.f2590a, 9, th);
                return;
            }
            return;
        }
        if (i == -2) {
            PlatformActionListener platformActionListener2 = this.f2592c;
            if (platformActionListener2 != null) {
                platformActionListener2.onCancel(this.f2590a, 9);
                return;
            }
            return;
        }
        if (i != 0) {
            HashMap map2 = new HashMap();
            map2.put(HiAnalyticsConstant.Direction.REQUEST, cVar.getClass().getSimpleName());
            map2.put("errCode", Integer.valueOf(cVar.f2593a));
            map2.put("errStr", cVar.f2594b);
            map2.put("transaction", cVar.f2595c);
            new Throwable(new Hashon().fromHashMap(map2)).printStackTrace();
            return;
        }
        if (this.f2592c != null) {
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put("ShareParams", this.f2591b);
            this.f2592c.onComplete(this.f2590a, 9, map3);
        }
    }
}
