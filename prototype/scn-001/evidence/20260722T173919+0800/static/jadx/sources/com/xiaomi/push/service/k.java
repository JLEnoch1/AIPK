package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.hf;
import com.xiaomi.push.hs;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class k extends XMPushService.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f19825a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f1103a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ List f1104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f19826b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    k(j jVar, int i, String str, List list, String str2) {
        super(i);
        this.f19825a = jVar;
        this.f1103a = str;
        this.f1104a = list;
        this.f19826b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    public String a() {
        return "Send tiny data.";
    }

    @Override // com.xiaomi.push.service.XMPushService.i
    /* JADX INFO: renamed from: a */
    public void mo469a() {
        String strA = this.f19825a.a(this.f1103a);
        ArrayList<ie> arrayListA = bm.a(this.f1104a, this.f1103a, strA, 32768);
        if (arrayListA == null) {
            com.xiaomi.channel.commonutils.logger.b.d("TinyData LongConnUploader.upload Get a null XmPushActionNotification list when TinyDataHelper.pack() in XMPushService.");
            return;
        }
        for (ie ieVar : arrayListA) {
            ieVar.a("uploadWay", "longXMPushService");
            ib ibVarA = y.a(this.f1103a, strA, ieVar, hf.Notification);
            if (!TextUtils.isEmpty(this.f19826b) && !TextUtils.equals(this.f1103a, this.f19826b)) {
                if (ibVarA.m588a() == null) {
                    hs hsVar = new hs();
                    hsVar.a("-1");
                    ibVarA.a(hsVar);
                }
                ibVarA.m588a().b("ext_traffic_source_pkg", this.f19826b);
            }
            this.f19825a.f19824a.a(this.f1103a, ip.a(ibVarA), true);
        }
    }
}
