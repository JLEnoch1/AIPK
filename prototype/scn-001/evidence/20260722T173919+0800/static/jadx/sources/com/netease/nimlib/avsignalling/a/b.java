package com.netease.nimlib.avsignalling.a;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.ChannelCommonEvent;
import com.netease.nimlib.sdk.avsignalling.event.InviteAckEvent;

/* JADX INFO: loaded from: classes4.dex */
public class b extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.push.packet.b.c cVarA = ((com.netease.nimlib.avsignalling.f.b) aVar).a();
            SignallingEventType signallingEventTypeA = com.netease.nimlib.avsignalling.b.b.a(cVarA);
            if (signallingEventTypeA == SignallingEventType.UN_KNOW) {
                com.netease.nimlib.log.c.b.a.f("MultiClientNotifySyncResponseHandler", "event type is nu know , attach = " + cVarA.c(19));
                return;
            }
            ChannelCommonEvent channelCommonEventA = com.netease.nimlib.avsignalling.b.b.a(cVarA, signallingEventTypeA);
            if (channelCommonEventA instanceof InviteAckEvent) {
                com.netease.nimlib.avsignalling.g.a.a((InviteAckEvent) channelCommonEventA);
                return;
            }
            com.netease.nimlib.log.c.b.a.f("MultiClientNotifySyncResponseHandler", "event type is not invite ack event  , attach = " + cVarA.c(19));
        }
    }
}
