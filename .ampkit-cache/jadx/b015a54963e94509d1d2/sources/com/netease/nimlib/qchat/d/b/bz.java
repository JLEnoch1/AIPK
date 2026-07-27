package com.netease.nimlib.qchat.d.b;

import android.util.Pair;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bz extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Pair<Long, QChatSystemNotificationType>> f16296b;

    public bz(List<Pair<Long, QChatSystemNotificationType>> list) {
        this.f16296b = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        List<Pair<Long, QChatSystemNotificationType>> list = this.f16296b;
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList(this.f16296b.size());
            for (Pair<Long, QChatSystemNotificationType> pair : this.f16296b) {
                com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
                try {
                    cVar.a(13, ((Long) pair.first).longValue());
                    cVar.a(11, ((QChatSystemNotificationType) pair.second).getValue());
                    arrayList.add(cVar);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) arrayList);
        }
        com.netease.nimlib.log.b.J("************ QChatMarkSystemNotificationsReadRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "pairList", this.f16296b);
        com.netease.nimlib.log.b.J("************ QChatMarkSystemNotificationsReadRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 28;
    }
}
