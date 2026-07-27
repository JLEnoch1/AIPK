package com.netease.nimlib.avsignalling.a;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.UserJoinEvent;
import com.netease.nimlib.sdk.avsignalling.event.UserLeaveEvent;

/* JADX INFO: loaded from: classes4.dex */
public class d extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.push.packet.b.c cVarA = ((com.netease.nimlib.avsignalling.f.d) aVar).a();
            SignallingEventType signallingEventTypeA = com.netease.nimlib.avsignalling.b.b.a(cVarA);
            if (signallingEventTypeA == SignallingEventType.UN_KNOW) {
                com.netease.nimlib.log.c.b.a.f("SignallingNotifyHandler", "event type is nu know , attach = " + cVarA.c(19));
                return;
            }
            ChannelCommonEvent channelCommonEventA = com.netease.nimlib.avsignalling.b.b.a(cVarA, signallingEventTypeA);
            if (channelCommonEventA == null) {
                com.netease.nimlib.log.c.b.a.f("SignallingNotifyHandler", "event = null  , eventType = " + signallingEventTypeA);
                return;
            }
            if (signallingEventTypeA == SignallingEventType.JOIN) {
                com.netease.nimlib.avsignalling.c.a.a().a((UserJoinEvent) channelCommonEventA);
            } else if (signallingEventTypeA == SignallingEventType.LEAVE) {
                com.netease.nimlib.avsignalling.c.a.a().a((UserLeaveEvent) channelCommonEventA);
            }
            com.netease.nimlib.avsignalling.g.a.a(channelCommonEventA);
        }
    }
}
