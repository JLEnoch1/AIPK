package com.netease.nimlib.qchat.d.b;

import android.util.Pair;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bi extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Pair<Long, String>> f16277b;

    public bi(List<Pair<Long, String>> list) {
        this.f16277b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        ArrayList arrayList = new ArrayList();
        List<Pair<Long, String>> list = this.f16277b;
        if (list != null) {
            for (Pair<Long, String> pair : list) {
                arrayList.add(pair.first + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + ((String) pair.second));
            }
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.J("************ QChatGetServerMembersRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverIdAccIdPairList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetServerMembersRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 46;
    }
}
