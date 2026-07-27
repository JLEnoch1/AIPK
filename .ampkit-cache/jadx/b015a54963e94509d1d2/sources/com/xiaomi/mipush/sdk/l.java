package com.xiaomi.mipush.sdk;

import com.xiaomi.push.hk;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashMap<e, a> f19246a = new HashMap<>();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f19248b;

        public a(String str, String str2) {
            this.f19247a = str;
            this.f19248b = str2;
        }
    }

    static {
        a(e.ASSEMBLE_PUSH_HUAWEI, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        a(e.ASSEMBLE_PUSH_FCM, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        a(e.ASSEMBLE_PUSH_COS, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        a(e.ASSEMBLE_PUSH_FTOS, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    public static at a(e eVar) {
        int i = m.f19249a[eVar.ordinal()];
        if (i == 1) {
            return at.UPLOAD_HUAWEI_TOKEN;
        }
        if (i == 2) {
            return at.UPLOAD_FCM_TOKEN;
        }
        if (i == 3) {
            return at.UPLOAD_COS_TOKEN;
        }
        if (i != 4) {
            return null;
        }
        return at.UPLOAD_FTOS_TOKEN;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m212a(e eVar) {
        return f19246a.get(eVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static hk m213a(e eVar) {
        return hk.AggregatePushSwitch;
    }

    private static void a(e eVar, a aVar) {
        if (aVar != null) {
            f19246a.put(eVar, aVar);
        }
    }
}
