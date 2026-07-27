package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.mob.tools.utils.Hashon;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Platform f3112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Platform.ShareParams f3113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PlatformActionListener f3114c;
    private AuthorizeListener d;
    private h e;

    public k(Platform platform) {
        this.f3112a = platform;
    }

    public void a(AuthorizeListener authorizeListener) {
        this.d = authorizeListener;
    }

    public Platform b() {
        return this.f3112a;
    }

    public PlatformActionListener c() {
        return this.f3114c;
    }

    public void a(Platform.ShareParams shareParams, PlatformActionListener platformActionListener) {
        this.f3113b = shareParams;
        this.f3114c = platformActionListener;
    }

    public void a(h hVar) {
        this.e = hVar;
    }

    public void a(WechatResp wechatResp) {
        AuthorizeListener authorizeListener;
        PlatformActionListener platformActionListener;
        PlatformActionListener platformActionListener2;
        int i = wechatResp.g;
        if (i == -4) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(wechatResp.g));
            map.put("errStr", wechatResp.h);
            map.put("transaction", wechatResp.i);
            Throwable th = new Throwable(new Hashon().fromHashMap(map));
            if (wechatResp.a() == 1 && (authorizeListener = this.d) != null) {
                authorizeListener.onError(th);
                return;
            }
            return;
        }
        if (i == -3) {
            HashMap map2 = new HashMap();
            map2.put("errCode", Integer.valueOf(wechatResp.g));
            map2.put("errStr", wechatResp.h);
            map2.put("transaction", wechatResp.i);
            Throwable th2 = new Throwable(new Hashon().fromHashMap(map2));
            int iA = wechatResp.a();
            if (iA != 1) {
                if (iA == 2 && (platformActionListener = this.f3114c) != null) {
                    platformActionListener.onError(this.f3112a, 9, th2);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener2 = this.d;
            if (authorizeListener2 != null) {
                authorizeListener2.onError(th2);
                return;
            }
            return;
        }
        if (i == -2) {
            int iA2 = wechatResp.a();
            if (iA2 != 1) {
                if (iA2 == 2 && (platformActionListener2 = this.f3114c) != null) {
                    platformActionListener2.onCancel(this.f3112a, 9);
                    return;
                }
                return;
            }
            AuthorizeListener authorizeListener3 = this.d;
            if (authorizeListener3 != null) {
                authorizeListener3.onCancel();
                return;
            }
            return;
        }
        if (i != 0) {
            HashMap map3 = new HashMap();
            map3.put(HiAnalyticsConstant.Direction.REQUEST, wechatResp.getClass().getSimpleName());
            map3.put("errCode", Integer.valueOf(wechatResp.g));
            map3.put("errStr", wechatResp.h);
            map3.put("transaction", wechatResp.i);
            Throwable th3 = new Throwable(new Hashon().fromHashMap(map3));
            PlatformActionListener platformActionListener3 = this.f3114c;
            if (platformActionListener3 != null) {
                platformActionListener3.onError(this.f3112a, 9, th3);
            }
            AuthorizeListener authorizeListener4 = this.d;
            if (authorizeListener4 != null) {
                authorizeListener4.onError(th3);
                return;
            }
            return;
        }
        int iA3 = wechatResp.a();
        if (iA3 != 1) {
            if (iA3 == 2 && this.f3114c != null) {
                HashMap<String, Object> map4 = new HashMap<>();
                map4.put("ShareParams", this.f3113b);
                this.f3114c.onComplete(this.f3112a, 9, map4);
                return;
            }
            return;
        }
        if (this.d != null) {
            Bundle bundle = new Bundle();
            wechatResp.b(bundle);
            this.e.a(bundle, this.d);
        }
    }

    public Platform.ShareParams a() {
        return this.f3113b;
    }
}
