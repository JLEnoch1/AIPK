package com.netease.nimlib;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import anetwork.channel.util.RequestConstant;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.aop.annotation.CostTime;
import com.netease.nimlib.app.AppForegroundWatcherCompat;
import com.netease.nimlib.o.p;
import com.netease.nimlib.plugin.interact.IChatRoomInteract;
import com.netease.nimlib.sdk.FcsDownloadAuthStrategy;
import com.netease.nimlib.sdk.NimStrings;
import com.netease.nimlib.sdk.NosTokenSceneConfig;
import com.netease.nimlib.sdk.NotificationFoldStyle;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.misc.model.NosConfig;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import com.netease.nimlib.sdk.uinfo.UserInfoProvider;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.user.UserInfoDBHelper;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.bd;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.netease.nimlib.network.a f15062c;
    private static e s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CountDownLatch f15063a;
    private com.netease.nimlib.i.j d;
    private LoginInfo f;
    private NimStrings g;
    private NosConfig k;
    private String m;
    private UserInfoProvider n;
    private LoginInfo o;
    private String p;
    private Integer q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15064b = false;
    private boolean e = false;
    private boolean h = true;
    private boolean i = true;
    private boolean j = false;
    private boolean l = true;
    private Set<a> r = new HashSet();

    public interface a {
        void a(boolean z);
    }

    public static boolean c() {
        return y().f15064b;
    }

    public static String d() {
        e eVar = s;
        if (eVar == null) {
            return null;
        }
        LoginInfo loginInfo = eVar.f;
        return loginInfo != null ? loginInfo.getAccount() : b();
    }

    public static NimStrings e() {
        return y().g == null ? NimStrings.DEFAULT : y().g;
    }

    public static boolean f() {
        e eVar = s;
        return eVar != null && eVar.h;
    }

    public static boolean g() {
        e eVar = s;
        return eVar != null && eVar.i;
    }

    public static boolean h() {
        return y().j;
    }

    public static void i() {
        y().j = UserInfoDBHelper.queryUserInfo(b()) != null;
    }

    public static UserInfoProvider j() {
        return y().n;
    }

    public static NosConfig k() {
        return y().k;
    }

    public static boolean l() {
        return y().l;
    }

    public static boolean m() {
        return y().e;
    }

    public static Integer n() {
        return y().q;
    }

    public static String o() {
        if (TextUtils.isEmpty(y().p)) {
            y().p = UUID.randomUUID().toString();
        }
        return y().p;
    }

    public static String p() {
        return y().m;
    }

    public static NosTokenSceneConfig q() {
        NosTokenSceneConfig nosTokenSceneConfig = c.f().mNosTokenSceneConfig;
        return nosTokenSceneConfig != null ? nosTokenSceneConfig : NosTokenSceneConfig.defaultConfig();
    }

    public static boolean r() {
        return c.f().enableFcs;
    }

    public static FcsDownloadAuthStrategy s() {
        return c.f().fcsDownloadAuthStrategy;
    }

    @CostTime
    public static void u() {
        if (y().f15064b) {
            return;
        }
        try {
            com.netease.nimlib.log.b.a("await SDK init ready...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            y().f15063a.await(200L, TimeUnit.MILLISECONDS);
            com.netease.nimlib.log.b.a("release waiting! SDK ready! wait time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.b.a("await SDK ready error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x() {
        if (c.f().preLoadServers) {
            com.netease.nimlib.net.a.b.a.c.a().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e y() {
        e eVar = s;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("SDK not initialized, call NimClient.init() first!");
    }

    public void t() {
        synchronized (y()) {
            Iterator it = new ArrayList(this.r).iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(c());
            }
        }
    }

    public static void a(LoginInfo loginInfo) {
        e eVar = new e();
        s = eVar;
        eVar.o = loginInfo;
    }

    public static void b(LoginInfo loginInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("set login info, ");
        sb.append(loginInfo == null ? "null" : String.format("account=%s, appKey=%s", loginInfo.getAccount(), loginInfo.getAppKey()));
        com.netease.nimlib.log.c.b.a.d("SDKCacheUI", sb.toString());
        e eVar = s;
        if (eVar != null) {
            eVar.o = loginInfo;
        }
        c.a(loginInfo);
    }

    public static void c(boolean z) {
        y().i = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CostTime
    public static void e(Context context) {
        com.netease.nimlib.biz.i.a().e();
        com.netease.nimlib.plugin.c.a().a(context, false);
        com.netease.nimlib.c.b.a.c().a().postDelayed(new Runnable() { // from class: com.netease.nimlib.e.3
            @Override // java.lang.Runnable
            public void run() {
                e.x();
            }
        }, 500L);
        y().f15064b = true;
        y().t();
        com.netease.nimlib.i.c.d(true);
        com.netease.nimlib.log.c.b.a.N("main process init done!");
        if (c.f().checkManifestConfig) {
            g.a(context);
        }
        g.a(context, c.f().checkManifestConfig);
    }

    private static void f(Context context) {
        try {
            if (NIMUtil.isMainProcess(context)) {
                com.netease.nimlib.apm.a.a(context);
                HashMap map = new HashMap();
                map.put("Content-Type", "application/json");
                map.put("sdktype", "IM");
                map.put("Content-Encoding", "gzip");
                HashMap map2 = new HashMap();
                map2.put("app_key", c.d());
                map2.put(HiAnalyticsConstant.BI_KEY_SDK_VER, "10.2.6-beta");
                map2.put(bd.f18270a, com.netease.nimlib.d.e.a() ? RequestConstant.ENV_TEST : RequestConstant.ENV_ONLINE);
                map2.put("bundle_id", context.getPackageName());
                map2.put(DispatchConstants.PLATFORM, "AOS");
                map2.put("dev_id", com.netease.nimlib.push.c.c());
                map2.put(Constants.KEY_MODEL, com.netease.nimlib.p.a.b());
                map2.put("os_name", AnalyticsConstants.SDK_TYPE);
                map2.put("os_ver", Integer.valueOf(Build.VERSION.SDK_INT));
                map2.put("manufactor", com.netease.nimlib.p.a.a());
                map2.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, p.i(context));
                map2.put("net_carrier", p.l(context));
                com.netease.nimlib.log.b.G("initNimEventReporter ,commonData = " + map2);
                com.netease.nimlib.apm.a.a(map, map2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            com.netease.nimlib.log.b.G("initNimEventReporter Exception = " + th);
        }
    }

    public static String c(String str) {
        IChatRoomInteract iChatRoomInteract;
        if (TextUtils.isEmpty(str) || (iChatRoomInteract = (IChatRoomInteract) com.netease.nimlib.plugin.interact.b.a().a(IChatRoomInteract.class)) == null) {
            return null;
        }
        return iChatRoomInteract.getAppKeyByRoomId(str);
    }

    public static LoginInfo a() {
        e eVar = s;
        if (eVar == null) {
            return null;
        }
        return eVar.o;
    }

    public static void a(NimStrings nimStrings) {
        y().g = nimStrings;
    }

    public static void d(boolean z) {
        y().e = z;
    }

    static void a(boolean z) {
        y().h = z;
    }

    @CostTime
    private static void c(Context context) {
        com.netease.nimlib.plugin.c.a().a(context);
        com.netease.nimlib.i.b.a(context);
        com.netease.nimlib.v2.g.b.a();
        s.d = new com.netease.nimlib.i.j();
        AppForegroundWatcherCompat.a(context);
        d(context);
    }

    private static void d(Context context) {
        com.netease.nimlib.network.h.a().a(context);
        if (f15062c == null) {
            f15062c = new com.netease.nimlib.network.a() { // from class: com.netease.nimlib.e.2
                @Override // com.netease.nimlib.network.a
                public void onNetworkChanged(boolean z, com.netease.nimlib.network.a.a aVar) {
                    com.netease.nimlib.log.b.G("initNetworkListener onNetworkChanged,isConnected = " + z + ",networkStatus = " + aVar.a());
                    HashMap map = new HashMap();
                    map.put(HiAnalyticsConstant.BI_KEY_NET_TYPE, p.i(c.b()));
                    map.put("net_carrier", p.l(c.b()));
                    com.netease.nimlib.log.b.G("initNetworkListener onNetworkChanged,commonData = " + map);
                    com.netease.nimlib.apm.a.a(map);
                }
            };
        }
        com.netease.nimlib.network.h.a().a(f15062c);
    }

    public static void a(UserInfoProvider userInfoProvider) {
        y().n = userInfoProvider;
    }

    public static void a(NosConfig nosConfig) {
        y().k = nosConfig.isValid() ? nosConfig : null;
        com.netease.nimlib.log.c.b.a.d("SDKCache", "update nos download config: " + nosConfig);
    }

    public static String b() {
        LoginInfo loginInfoA = a();
        if (loginInfoA == null) {
            return null;
        }
        return loginInfoA.getAccount();
    }

    public static void a(Integer num) {
        y().q = num;
    }

    public static void b(boolean z) {
        a(z);
    }

    public static void a(String str) {
        y().p = str;
        com.netease.nimlib.log.c.b.a.N("UI save sessionId from Push, sessionId=" + str);
    }

    public static void b(String str) {
        y().m = str;
    }

    public static void b(a aVar) {
        synchronized (y()) {
            y().r.remove(aVar);
        }
    }

    public static void c(LoginInfo loginInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("set independent login info, ");
        sb.append(loginInfo == null ? "null" : String.format("account=%s, appKey=%s", loginInfo.getAccount(), loginInfo.getAppKey()));
        com.netease.nimlib.log.c.b.a.d("SDKCacheUI", sb.toString());
        y().f = loginInfo;
    }

    public static void a(StatusBarNotificationConfig statusBarNotificationConfig) {
        if (statusBarNotificationConfig == null) {
            return;
        }
        NotificationFoldStyle notificationFoldStyle = statusBarNotificationConfig.notificationFoldStyle;
        if (notificationFoldStyle == null) {
            notificationFoldStyle = NotificationFoldStyle.ALL;
        }
        statusBarNotificationConfig.notificationFoldStyle = notificationFoldStyle;
        c.f().statusBarNotificationConfig = statusBarNotificationConfig;
        com.netease.nimlib.l.d.a(statusBarNotificationConfig.downTimeBegin, statusBarNotificationConfig.downTimeEnd);
        com.netease.nimlib.l.d.a(statusBarNotificationConfig.notificationFoldStyle);
    }

    public static void a(NosTokenSceneConfig nosTokenSceneConfig) {
        if (nosTokenSceneConfig == null) {
            return;
        }
        c.f().mNosTokenSceneConfig = nosTokenSceneConfig;
        com.netease.nimlib.net.a.b.a.a().e();
    }

    public static void a(CaptureDeviceInfoConfig captureDeviceInfoConfig) {
        if (captureDeviceInfoConfig == null) {
            return;
        }
        c.f().captureDeviceInfoConfig = captureDeviceInfoConfig;
        com.netease.nimlib.biz.i.a().a(captureDeviceInfoConfig);
    }

    public static void a(a aVar) {
        synchronized (y()) {
            y().r.add(aVar);
        }
    }

    @CostTime
    static void a(final Context context) {
        com.netease.nimlib.log.c.b.a.N("********** SDK UI Process Start **** Version: 10.2.6-beta/100206/1/79ffc7c881 **** APPKEY: " + c.d() + HXBridgeUtil.SPLIT_MARK + b() + " **** BUILD Version:" + Build.VERSION.SDK_INT + HXBridgeUtil.SPLIT_MARK + context.getApplicationInfo().targetSdkVersion + HXBridgeUtil.SPLIT_MARK + com.netease.nimlib.p.a.a() + HXBridgeUtil.SPLIT_MARK + com.netease.nimlib.p.a.b() + " **** reduced IM:" + c.j() + " **********");
        f(context);
        c(context);
        if (c.f().asyncInitSDK) {
            com.netease.nimlib.log.c.b.a.N("async init SDK...");
            y().f15063a = new CountDownLatch(1);
            com.netease.nimlib.c.b.a.c().b().post(new Runnable() { // from class: com.netease.nimlib.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.e(context);
                    e.y().f15063a.countDown();
                    com.netease.nimlib.log.c.b.a.N("async init SDK done!");
                }
            });
            return;
        }
        e(context);
    }

    public static <T> T a(Class<T> cls) {
        com.netease.nimlib.i.j jVar;
        e eVar = s;
        if (eVar != null && (jVar = eVar.d) != null) {
            return (T) jVar.a(cls);
        }
        throw new IllegalStateException("SDK not initialized or invoked in wrong process!");
    }
}
