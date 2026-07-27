package com.huawei.updatesdk.b.h;

import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.idl.main.facesdk.BuildConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, String> f12837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f12838c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12839a;

    static {
        HashMap map = new HashMap();
        f12837b = map;
        f12838c = new a();
        map.put(1, "1.0");
        map.put(2, "1.5");
        map.put(3, "1.6");
        map.put(4, "2.0");
        map.put(5, "2.0");
        map.put(6, "2.3");
        map.put(7, "3.0");
        map.put(8, "3.0.5");
        map.put(8, "3.1");
        map.put(9, "4.0");
        map.put(10, BuildConfig.VERSION_NAME);
        map.put(11, DispatchConstants.VER_CODE);
        map.put(12, "5.1");
    }

    private a() {
        this.f12839a = 0;
        int iC = c();
        this.f12839a = iC;
        if (iC == 0) {
            this.f12839a = b();
        }
        com.huawei.updatesdk.a.a.c.a.a.a.a("EMUISupportUtil", "emuiVersion:" + this.f12839a);
    }

    private String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(HXBridgeUtil.UNDERLINE_STR);
            if (strArrSplit.length == 2) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    private int b() {
        String strA = a(com.huawei.updatesdk.a.a.d.h.c.a("ro.build.version.emui", ""));
        if (TextUtils.isEmpty(strA)) {
            return 0;
        }
        for (Map.Entry<Integer, String> entry : f12837b.entrySet()) {
            if (strA.equals(entry.getValue())) {
                return entry.getKey().intValue();
            }
        }
        return 0;
    }

    private int c() {
        return com.huawei.updatesdk.a.a.d.h.c.a("ro.build.hw_emui_api_level", 0);
    }

    public static a d() {
        return f12838c;
    }

    public int a() {
        return this.f12839a;
    }
}
