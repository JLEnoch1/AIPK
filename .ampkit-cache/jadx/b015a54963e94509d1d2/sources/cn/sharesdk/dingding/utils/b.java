package cn.sharesdk.dingding.utils;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Platform f2624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Platform.ShareParams f2625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlatformActionListener f2626c;

    public b(Platform platform) {
        this.f2624a = platform;
    }

    public void a(Platform.ShareParams shareParams, PlatformActionListener platformActionListener) {
        this.f2625b = shareParams;
        this.f2626c = platformActionListener;
    }

    public Platform b() {
        return this.f2624a;
    }

    public PlatformActionListener c() {
        return this.f2626c;
    }

    public Platform.ShareParams a() {
        return this.f2625b;
    }

    public void a(DingdingResp dingdingResp) {
        int i = dingdingResp.f2620a;
        if (i == -3) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(dingdingResp.f2620a));
            map.put("errStr", dingdingResp.f2621b);
            map.put("transaction", dingdingResp.f2622c);
            Throwable th = new Throwable(new Hashon().fromHashMap(map));
            PlatformActionListener platformActionListener = this.f2626c;
            if (platformActionListener != null) {
                platformActionListener.onError(this.f2624a, 9, th);
                return;
            }
            return;
        }
        if (i == -2) {
            PlatformActionListener platformActionListener2 = this.f2626c;
            if (platformActionListener2 != null) {
                platformActionListener2.onCancel(this.f2624a, 9);
                return;
            }
            return;
        }
        if (i != 0) {
            HashMap map2 = new HashMap();
            map2.put(HiAnalyticsConstant.Direction.REQUEST, dingdingResp.getClass().getSimpleName());
            map2.put("errCode", Integer.valueOf(dingdingResp.f2620a));
            map2.put("errStr", dingdingResp.f2621b);
            map2.put("transaction", dingdingResp.f2622c);
            new Throwable(new Hashon().fromHashMap(map2)).printStackTrace();
            return;
        }
        if (this.f2626c != null) {
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put("ShareParams", this.f2625b);
            this.f2626c.onComplete(this.f2624a, 9, map3);
        }
    }
}
