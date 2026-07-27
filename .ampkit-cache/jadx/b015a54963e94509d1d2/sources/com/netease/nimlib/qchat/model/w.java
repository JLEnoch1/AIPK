package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.enums.QChatMemberType;
import com.netease.nimlib.sdk.qchat.model.QChatRTCChannelOnlineMember;

/* JADX INFO: loaded from: classes4.dex */
public class w extends y implements QChatRTCChannelOnlineMember {
    public static w a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        w wVar = new w();
        wVar.f16608a = cVar.e(1);
        wVar.f16609b = cVar.c(3);
        wVar.f16610c = cVar.c(4);
        wVar.d = cVar.c(5);
        wVar.e = cVar.c(6);
        wVar.f = QChatMemberType.typeOfValue(cVar.d(7));
        wVar.g = cVar.e(8);
        wVar.h = cVar.c(9);
        if (cVar.g(10)) {
            wVar.i = cVar.d(10) != 0;
        } else {
            wVar.i = true;
        }
        wVar.j = cVar.e(11);
        wVar.k = cVar.e(12);
        return wVar;
    }
}
