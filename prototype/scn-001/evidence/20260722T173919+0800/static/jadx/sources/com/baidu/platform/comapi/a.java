package com.baidu.platform.comapi;

import android.content.Context;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.b;
import com.baidu.platform.comjni.engine.MessageProxy;
import com.baidu.platform.comjni.engine.NAEngine;

/* JADX INFO: loaded from: classes2.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f5734a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private NAEngine f5735b;

    public boolean a(Context context) {
        f5734a = false;
        this.f5735b = new NAEngine();
        boolean zA = NAEngine.a(context, null);
        if (OpenLogUtil.isMapLogEnable()) {
            b.a().a("initEngine isEngineSuccess = " + zA);
        }
        if (zA) {
            return zA;
        }
        com.baidu.platform.comapi.c.a.a().a("engine_init_failed");
        return false;
    }

    public boolean b(Context context) {
        boolean zInitLongLinkClient = NAEngine.initLongLinkClient();
        if (zInitLongLinkClient) {
            return zInitLongLinkClient;
        }
        return false;
    }

    public boolean b() {
        f5734a = false;
        return true;
    }

    public void a() {
        if (f5734a) {
            b();
        }
        MessageProxy.destroy();
        NAEngine.c();
        if (this.f5735b != null) {
            this.f5735b = null;
        }
    }
}
