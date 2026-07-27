package com.xiaomi.mipush.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
class ao extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ an f19224a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ao(an anVar, Looper looper) {
        super(looper);
        this.f19224a = anVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        an anVar;
        HashMap<String, String> mapA;
        an anVar2;
        if (message.what != 19) {
            return;
        }
        String str = (String) message.obj;
        int i = message.arg1;
        synchronized (ae.class) {
            if (ae.a(this.f19224a.f210a).m169a(str)) {
                if (ae.a(this.f19224a.f210a).a(str) < 10) {
                    at atVar = at.DISABLE_PUSH;
                    if (atVar.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar))) {
                        anVar2 = this.f19224a;
                    } else {
                        atVar = at.ENABLE_PUSH;
                        if (atVar.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar))) {
                            anVar2 = this.f19224a;
                        } else {
                            at atVar2 = at.UPLOAD_HUAWEI_TOKEN;
                            if (atVar2.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar2))) {
                                anVar = this.f19224a;
                                mapA = i.a(anVar.f210a, e.ASSEMBLE_PUSH_HUAWEI);
                            } else {
                                atVar2 = at.UPLOAD_FCM_TOKEN;
                                if (atVar2.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar2))) {
                                    anVar = this.f19224a;
                                    mapA = i.a(anVar.f210a, e.ASSEMBLE_PUSH_FCM);
                                } else {
                                    atVar2 = at.UPLOAD_COS_TOKEN;
                                    if (atVar2.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar2))) {
                                        anVar = this.f19224a;
                                        mapA = i.a(anVar.f210a, e.ASSEMBLE_PUSH_COS);
                                    } else {
                                        atVar2 = at.UPLOAD_FTOS_TOKEN;
                                        if (atVar2.ordinal() == i && "syncing".equals(ae.a(this.f19224a.f210a).a(atVar2))) {
                                            anVar = this.f19224a;
                                            mapA = i.a(anVar.f210a, e.ASSEMBLE_PUSH_FTOS);
                                        }
                                        ae.a(this.f19224a.f210a).b(str);
                                    }
                                }
                            }
                            anVar.a(str, atVar2, false, (HashMap<String, String>) mapA);
                            ae.a(this.f19224a.f210a).b(str);
                        }
                    }
                    anVar2.a(str, atVar, true, (HashMap<String, String>) null);
                    ae.a(this.f19224a.f210a).b(str);
                } else {
                    ae.a(this.f19224a.f210a).c(str);
                }
            }
        }
    }
}
