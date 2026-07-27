package com.baidu.platform.comapi.util;

import com.baidu.mapsdkplatform.comjni.util.AppMD5;
import com.baidu.platform.comjni.base.sdkauth.NASDKAuth;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile h f6033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NASDKAuth f6034b = new NASDKAuth();

    private h() {
    }

    public static void a() {
        if (f6033a != null) {
            synchronized (h.class) {
                if (f6033a != null) {
                    f6033a.c();
                    f6033a = null;
                }
            }
        }
    }

    public static h b() {
        if (f6033a == null) {
            synchronized (h.class) {
                if (f6033a == null) {
                    f6033a = new h();
                }
            }
        }
        return f6033a;
    }

    private void c() {
        this.f6034b.dispose();
    }

    public boolean a(String str, int i) {
        if (str == null) {
            return false;
        }
        com.baidu.platform.comjni.base.sdkauth.a aVar = com.baidu.platform.comjni.base.sdkauth.a.ParkingSpace;
        if ((aVar.a() & i) != 0) {
            this.f6034b.a(str, aVar.a());
        }
        com.baidu.platform.comjni.base.sdkauth.a aVar2 = com.baidu.platform.comjni.base.sdkauth.a.WaterMark;
        if ((i & aVar2.a()) == 0) {
            return true;
        }
        String str2 = "token=" + AppMD5.encodeUrlParamsValue(str);
        this.f6034b.a("https://api.map.baidu.com/sdkproxy/lbs_androidsdk/api_watermark/sdk_get_auth?" + (str2 + "&sign=" + AppMD5.getSignMD5String(str2)), aVar2.a());
        return true;
    }
}
