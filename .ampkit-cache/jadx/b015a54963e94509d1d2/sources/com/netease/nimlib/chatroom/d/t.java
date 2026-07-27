package com.netease.nimlib.chatroom.d;

import com.netease.nimlib.sdk.util.Entry;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {AgooConstants.REPORT_ENCRYPT_FAIL})
public class t extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<Entry<String, String>> f14973c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f14973c = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            int iG2 = fVar.g();
            for (int i2 = 0; i2 < iG2; i2++) {
                this.f14973c.add(new Entry<>(fVar.e(), fVar.e()));
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ ListQueueResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "queue", this.f14973c);
        com.netease.nimlib.log.b.J("************ ListQueueResponse end ****************");
        return null;
    }

    public ArrayList<Entry<String, String>> a() {
        return this.f14973c;
    }
}
