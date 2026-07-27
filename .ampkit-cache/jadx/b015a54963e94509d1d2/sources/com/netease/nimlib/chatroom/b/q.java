package com.netease.nimlib.chatroom.b;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.d.x;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class q extends e {
    private void b(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.e.a aVar2) {
        com.netease.nimlib.i.a aVar3;
        V2NIMMessageAttachment attachment;
        String roomId;
        x xVar = (x) aVar2;
        com.netease.nimlib.v2.chatroom.a aVarE = e(aVar2);
        AttachStatusEnum attachStatusEnum = AttachStatusEnum.def;
        int iR = aVar2.r();
        if (aVar.j() instanceof com.netease.nimlib.i.a) {
            aVar3 = (com.netease.nimlib.i.a) aVar.j();
            com.netease.nimlib.v2.chatroom.g.g gVar = (com.netease.nimlib.v2.chatroom.g.g) aVar3.h()[0];
            AttachStatusEnum attachStatusEnumC = gVar.c();
            attachment = gVar.getAttachment();
            roomId = gVar.getRoomId();
            if (!aVar2.n()) {
                V2NIMMessageSendingState v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                gVar.a(v2NIMMessageSendingState);
                if (aVarE != null) {
                    com.netease.nimlib.v2.chatroom.j.a.a(aVarE.a(), gVar, v2NIMMessageSendingState, null);
                }
                aVar3.a(iR).o();
                com.netease.nimlib.v2.chatroom.l.a.a().a(gVar, iR);
                return;
            }
            attachStatusEnum = attachStatusEnumC;
        } else {
            aVar3 = null;
            attachment = null;
            roomId = null;
        }
        String strD = d(aVar2);
        ChatRoomMessageImpl chatRoomMessageImplA = com.netease.nimlib.chatroom.g.a(xVar.a(), strD, false);
        com.netease.nimlib.v2.chatroom.g.g gVarA = com.netease.nimlib.v2.chatroom.d.a.a(strD, chatRoomMessageImplA);
        if (gVarA != null) {
            gVarA.a(MsgStatusEnum.statusOfValue((aVar2.n() ? MsgStatusEnum.success : MsgStatusEnum.fail).getValue()));
            V2NIMMessageSendingState v2NIMMessageSendingState2 = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED;
            gVarA.a(v2NIMMessageSendingState2);
            gVarA.a(1);
            gVarA.a(attachStatusEnum);
            if (roomId != null) {
                gVarA.c(roomId);
            }
            if (attachment != null) {
                gVarA.a(attachment);
            }
            if (aVar2.n()) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(gVarA.getMessageClientId());
                com.netease.nimlib.v2.chatroom.h.a aVarH = aVarE != null ? aVarE.h() : null;
                if (aVarH != null) {
                    aVarH.a(arrayList);
                }
                String yidunAntiSpamRes = chatRoomMessageImplA.getYidunAntiSpamRes();
                if (!TextUtils.isEmpty(yidunAntiSpamRes)) {
                    V2NIMMessageSendingState v2NIMMessageSendingState3 = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                    gVarA.a(v2NIMMessageSendingState3);
                    if (aVarE != null) {
                        com.netease.nimlib.v2.chatroom.j.a.a(aVarE.a(), gVarA, v2NIMMessageSendingState3, null);
                    }
                } else if (aVarE != null) {
                    com.netease.nimlib.v2.chatroom.j.a.a(aVarE.a(), gVarA, v2NIMMessageSendingState2, null);
                }
                if (aVar3 != null) {
                    com.netease.nimlib.v2.chatroom.h.a aVarH2 = aVarE != null ? aVarE.h() : null;
                    aVar3.a(iR).a(new com.netease.nimlib.v2.chatroom.g.h(gVarA, yidunAntiSpamRes, aVarH2 != null ? aVarH2.c(gVarA) : null)).o();
                }
            }
            com.netease.nimlib.v2.chatroom.l.a.a().c(gVarA);
            com.netease.nimlib.v2.chatroom.l.a.a().a(gVarA, iR);
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (aVarB == null) {
            return;
        }
        if (aVarB.m()) {
            b(aVarB, aVar);
        } else {
            a(aVarB, aVar);
        }
    }

    private void a(com.netease.nimlib.biz.d.a aVar, com.netease.nimlib.biz.e.a aVar2) {
        ChatRoomMessageImpl chatRoomMessageImpl;
        x xVar = (x) aVar2;
        int iR = aVar2.r();
        if (aVar == null || aVar.j() == null || !(aVar.j() instanceof com.netease.nimlib.i.l)) {
            chatRoomMessageImpl = null;
        } else {
            com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVar.j();
            chatRoomMessageImpl = (ChatRoomMessageImpl) lVar.h()[0];
            com.netease.nimlib.chatroom.e.a(chatRoomMessageImpl, iR);
            lVar.a(iR).o();
        }
        if (chatRoomMessageImpl != null) {
            chatRoomMessageImpl.setStatus(MsgStatusEnum.statusOfValue((aVar2.n() ? MsgStatusEnum.success : MsgStatusEnum.fail).getValue()));
            if (aVar2.n()) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(chatRoomMessageImpl);
                com.netease.nimlib.chatroom.f fVarU = com.netease.nimlib.chatroom.c.a().u(aVar2.j().p());
                if (fVarU != null) {
                    fVarU.a(arrayList);
                }
                com.netease.nimlib.push.packet.b.c cVarA = xVar.a();
                chatRoomMessageImpl.setTime(cVarA.e(20));
                chatRoomMessageImpl.setFromAccount(cVarA.c(21));
                chatRoomMessageImpl.setSessionId(cVarA.c(22));
                chatRoomMessageImpl.setCallbackExtension(cVarA.c(27));
                chatRoomMessageImpl.setYidunAntiSpamRes(cVarA.c(33));
            }
            com.netease.nimlib.n.g.a().c(chatRoomMessageImpl);
            com.netease.nimlib.chatroom.l.a(chatRoomMessageImpl);
            com.netease.nimlib.session.d.a().b(chatRoomMessageImpl.getUuid());
            com.netease.nimlib.n.g.a().a((com.netease.nimlib.v2.i.a.a) chatRoomMessageImpl, iR);
        }
    }
}
