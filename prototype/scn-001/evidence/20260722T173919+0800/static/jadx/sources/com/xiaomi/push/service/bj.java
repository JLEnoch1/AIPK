package com.xiaomi.push.service;

import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.al;
import com.xiaomi.push.cw;
import com.xiaomi.push.dt;
import com.xiaomi.push.service.bi;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class bj extends al.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ bi f19787a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f1076a = false;

    bj(bi biVar) {
        this.f19787a = biVar;
    }

    @Override // com.xiaomi.push.al.b
    public void b() {
        try {
            String strA = a.a(com.xiaomi.push.t.m774a()).a();
            dt.a aVarA = dt.a.a(Base64.decode(cw.a(com.xiaomi.push.t.m774a(), (TextUtils.isEmpty(strA) || com.xiaomi.push.o.China.name().equals(strA)) ? "https://resolver.msg.xiaomi.net/psc/?t=a" : "https://resolver.msg.global.xiaomi.net/psc/?t=a", (List<com.xiaomi.push.bf>) null), 10));
            if (aVarA != null) {
                this.f19787a.f1074a = aVarA;
                this.f1076a = true;
                this.f19787a.e();
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.m148a("fetch config failure: " + e.getMessage());
        }
    }

    @Override // com.xiaomi.push.al.b
    /* JADX INFO: renamed from: c */
    public void mo322c() {
        bi.a[] aVarArr;
        this.f19787a.f1073a = null;
        if (this.f1076a) {
            synchronized (this.f19787a) {
                aVarArr = (bi.a[]) this.f19787a.f1075a.toArray(new bi.a[this.f19787a.f1075a.size()]);
            }
            for (bi.a aVar : aVarArr) {
                aVar.a(this.f19787a.f1074a);
            }
        }
    }
}
