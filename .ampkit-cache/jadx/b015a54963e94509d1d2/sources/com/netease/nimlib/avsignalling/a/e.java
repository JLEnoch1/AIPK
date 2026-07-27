package com.netease.nimlib.avsignalling.a;

import com.netease.nimlib.avsignalling.plugin.SignallingInteract;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayListA;
        if (!aVar.n() || (arrayListA = ((com.netease.nimlib.avsignalling.f.c) aVar).a()) == null || arrayListA.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<ChannelCommonEvent> arrayList2 = new ArrayList<>();
        for (com.netease.nimlib.push.packet.b.c cVar : arrayListA) {
            SignallingEventType signallingEventTypeA = com.netease.nimlib.avsignalling.b.b.a(cVar);
            if (signallingEventTypeA == SignallingEventType.UN_KNOW) {
                com.netease.nimlib.log.c.b.a.f("SignallingSyncUnreadHandler", "event type is nu know , attach = " + cVar.c(19));
            } else {
                ChannelCommonEvent channelCommonEventA = com.netease.nimlib.avsignalling.b.b.a(cVar, signallingEventTypeA);
                if (channelCommonEventA == null) {
                    com.netease.nimlib.log.c.b.a.f("SignallingSyncUnreadHandler", "event = null  , eventType = " + signallingEventTypeA);
                } else {
                    arrayList2.add(channelCommonEventA);
                    long jE = cVar.e(22);
                    if (jE > 0) {
                        arrayList.add(Long.valueOf(jE));
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            a((List<Long>) arrayList);
        }
        if (arrayList2.size() > 0) {
            a(arrayList2);
            SignallingInteract.b(arrayList2);
            com.netease.nimlib.avsignalling.g.a.a(arrayList2);
        }
    }

    private void a(ArrayList<ChannelCommonEvent> arrayList) {
        Collections.sort(arrayList, new Comparator<ChannelCommonEvent>() { // from class: com.netease.nimlib.avsignalling.a.e.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(ChannelCommonEvent channelCommonEvent, ChannelCommonEvent channelCommonEvent2) {
                return (int) (channelCommonEvent.getTime() - channelCommonEvent2.getTime());
            }
        });
    }

    private void a(List<Long> list) {
        com.netease.nimlib.biz.d.e.a aVar = new com.netease.nimlib.biz.d.e.a();
        aVar.a(ei.m);
        aVar.b((byte) 11);
        aVar.a(list);
        com.netease.nimlib.biz.i.a().a(aVar, com.netease.nimlib.biz.g.a.d);
    }
}
