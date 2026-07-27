package com.efs.sdk.base.core.d;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.d.f;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.efs.sdk.base.core.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentHashMap<String, a> f8276b = new ConcurrentHashMap<>(10);

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f8278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f8279c;
        AtomicInteger d = new AtomicInteger(0);

        a(String str, String str2, String str3) {
            this.f8277a = str;
            this.f8278b = str2;
            this.f8279c = str3;
        }
    }

    final void a(String str, String str2, String str3) {
        String str4 = str + HXBridgeUtil.UNDERLINE_STR + str2 + HXBridgeUtil.UNDERLINE_STR + str3.trim();
        if (!this.f8276b.containsKey(str4) || this.f8276b.get(str4) == null) {
            this.f8276b.putIfAbsent(str4, new a(str, str2, str3));
        }
        this.f8276b.get(str4).d.incrementAndGet();
    }

    @Override // com.efs.sdk.base.core.d.a
    public final void a() {
        try {
            if (this.f8263a != null && ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                Iterator<Map.Entry<String, a>> it = this.f8276b.entrySet().iterator();
                while (it.hasNext()) {
                    a value = it.next().getValue();
                    int i = value.d.get();
                    if (i > 0) {
                        ControllerCenter controllerCenter = this.f8263a;
                        String str = value.f8277a;
                        String str2 = value.f8278b;
                        String str3 = value.f8279c;
                        b bVar = new b("efs_core", "req_succ_rate", f.a.f8275a.f8272a.f8269c);
                        bVar.put("rep_code", str);
                        bVar.put("px_code", str2);
                        bVar.put(FileAttachment.KEY_PATH, str3);
                        bVar.put("cnt", Integer.valueOf(i));
                        controllerCenter.send(bVar);
                        value.d.addAndGet(i * (-1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }
}
