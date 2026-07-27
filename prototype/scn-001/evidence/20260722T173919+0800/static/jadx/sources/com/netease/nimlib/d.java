package com.netease.nimlib;

import android.content.Context;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.aop.annotation.CostTime;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static d f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<String> f15023a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f15024b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LoginInfo f15025c;
    private String d;
    private Integer e;

    public static boolean a(int i, String str, LoginInfo loginInfo) {
        if (loginInfo == null || !loginInfo.valid()) {
            return false;
        }
        return a(i, str, loginInfo.getAccount());
    }

    public static void b(int i, String str, String str2) {
        if (w.a((CharSequence) str) || w.a((CharSequence) str2)) {
            return;
        }
        g().f15023a.remove(d(i, str, str2));
    }

    public static boolean c(int i, String str, String str2) {
        return g().f15023a.contains(d(i, str, str2));
    }

    private static String d(int i, String str, String str2) {
        return i + HXBridgeUtil.UNDERLINE_STR + str + HXBridgeUtil.UNDERLINE_STR + str2;
    }

    public static LoginInfo e() {
        d dVar = f;
        if (dVar == null) {
            return null;
        }
        return dVar.f15025c;
    }

    public static String f() {
        LoginInfo loginInfoE = e();
        if (loginInfoE == null) {
            return null;
        }
        return loginInfoE.getAccount();
    }

    private static d g() {
        d dVar = f;
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalStateException("SDK not initialized, call NimClient.init() first!");
    }

    public static Integer c() {
        return g().e;
    }

    public static String d() {
        if (TextUtils.isEmpty(g().d)) {
            g().d = UUID.randomUUID().toString();
        }
        return g().d;
    }

    public static boolean a(int i, String str, String str2) {
        if (w.a((CharSequence) str) || w.a((CharSequence) str2)) {
            return false;
        }
        return g().f15023a.add(d(i, str, str2));
    }

    public static boolean b() {
        return g().f15024b.get();
    }

    public static void b(LoginInfo loginInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("set login info, ");
        sb.append(loginInfo == null ? "null" : String.format("account=%s, appKey=%s", loginInfo.getAccount(), loginInfo.getAppKey()));
        com.netease.nimlib.log.c.b.a.d("SDKCachePush", sb.toString());
        d dVar = f;
        if (dVar != null) {
            dVar.f15025c = loginInfo;
        }
        c.a(loginInfo);
    }

    public static void a() {
        g().f15023a.clear();
    }

    public static void a(boolean z) {
        g().f15024b.set(z);
    }

    public static void a(CaptureDeviceInfoConfig captureDeviceInfoConfig) {
        if (captureDeviceInfoConfig == null) {
            return;
        }
        c.f().captureDeviceInfoConfig = captureDeviceInfoConfig;
    }

    @CostTime
    static void a(Context context, String str) {
        g().d = UUID.randomUUID().toString();
        com.netease.nimlib.log.c.b.a.O("********** SDK Push Process Start **** sessionId:" + d() + " **** reduced IM:" + c.j() + " **** from:" + str + " ************");
        com.netease.nimlib.plugin.c.a().b(context);
        com.netease.nimlib.plugin.c.a().a(context, true);
        LoginInfo loginInfoE = e();
        if ((loginInfoE == null || !loginInfoE.valid()) && c.f().preLoadServers) {
            com.netease.nimlib.log.c.b.a.O("fetch LBS on SDK init...");
            com.netease.nimlib.push.net.lbs.c.a().g();
        }
        com.netease.nimlib.network.g.a().a(context);
        com.netease.nimlib.push.h.k().a(context);
    }

    public static void a(LoginInfo loginInfo) {
        d dVar = new d();
        f = dVar;
        dVar.f15025c = loginInfo;
    }
}
