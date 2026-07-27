package com.netease.nimlib.chatroom;

import android.text.TextUtils;
import com.netease.nim.highavailable.enums.HAvailableFCSErrorCode;
import com.netease.nimlib.chatroom.c.r;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMessageExtension;
import com.netease.nimlib.sdk.chatroom.model.EnterChatRoomData;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.AttachStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.session.ac;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.session.h {
    /* JADX INFO: Access modifiers changed from: private */
    public static void b(ChatRoomMessageImpl chatRoomMessageImpl, boolean z, com.netease.nimlib.i.l lVar) {
        com.netease.nimlib.chatroom.c.q qVar = new com.netease.nimlib.chatroom.c.q(a(chatRoomMessageImpl, z));
        qVar.a(lVar);
        a(qVar, chatRoomMessageImpl.getSessionId());
    }

    private static boolean c(ChatRoomMessageImpl chatRoomMessageImpl, boolean z, com.netease.nimlib.i.l lVar) {
        MsgAttachment attachment = chatRoomMessageImpl.getAttachment();
        if (attachment == null || !(attachment instanceof FileAttachment)) {
            return false;
        }
        FileAttachment fileAttachment = (FileAttachment) attachment;
        if (!TextUtils.isEmpty(fileAttachment.getUrl())) {
            return false;
        }
        chatRoomMessageImpl.setAttachStatus(AttachStatusEnum.transferring);
        if (TextUtils.isEmpty(fileAttachment.getExtension())) {
            fileAttachment.setExtension(com.netease.nimlib.session.h.a(fileAttachment));
        }
        if (TextUtils.isEmpty(fileAttachment.getMd5())) {
            com.netease.nimlib.session.h.a(chatRoomMessageImpl);
        }
        d(chatRoomMessageImpl, z, lVar);
        return true;
    }

    private static void d(final ChatRoomMessageImpl chatRoomMessageImpl, final boolean z, final com.netease.nimlib.i.l lVar) {
        final FileAttachment fileAttachment = (FileAttachment) chatRoomMessageImpl.getAttachment();
        com.netease.nimlib.n.g.a().a(chatRoomMessageImpl);
        com.netease.nimlib.net.a.b.a.a().a(chatRoomMessageImpl.getSessionId(), fileAttachment, lVar, new com.netease.nimlib.net.a.b.c<com.netease.nimlib.i.l>() { // from class: com.netease.nimlib.chatroom.h.1
            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, long j, long j2) {
                l.a(chatRoomMessageImpl.getUuid(), j, j2);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, String str) {
                com.netease.nimlib.n.g.a().b(chatRoomMessageImpl);
                fileAttachment.setUrl(str);
                chatRoomMessageImpl.setAttachment(fileAttachment);
                chatRoomMessageImpl.setAttachStatus(AttachStatusEnum.transferred);
                chatRoomMessageImpl.setStatus(MsgStatusEnum.success);
                h.b(chatRoomMessageImpl, z, lVar);
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2, int i, HAvailableFCSErrorCode hAvailableFCSErrorCode, String str) {
                chatRoomMessageImpl.setStatus(MsgStatusEnum.fail);
                com.netease.nimlib.n.g.a().b(chatRoomMessageImpl);
                chatRoomMessageImpl.setAttachStatus(AttachStatusEnum.fail);
                l.a(chatRoomMessageImpl);
                com.netease.nimlib.session.d.a().b(chatRoomMessageImpl.getUuid());
                if (lVar2 != null) {
                    lVar2.a(7).o();
                }
            }

            @Override // com.netease.nimlib.net.a.b.c
            public void a(com.netease.nimlib.i.l lVar2) {
                a(lVar2, 400, (HAvailableFCSErrorCode) null, (String) null);
            }
        });
    }

    public static void a(ChatRoomMessageImpl chatRoomMessageImpl, boolean z, com.netease.nimlib.i.l lVar, long j) {
        if (TextUtils.isEmpty(chatRoomMessageImpl.getSessionId())) {
            com.netease.nimlib.log.c.b.a.f("core", "no message receiver");
            throw new IllegalArgumentException("Receiver cannot be null");
        }
        EnterChatRoomData enterChatRoomDataK = c.a().k(chatRoomMessageImpl.getSessionId());
        if (enterChatRoomDataK != null) {
            String account = enterChatRoomDataK.getAccount();
            if (account == null) {
                account = com.netease.nimlib.e.b();
            }
            chatRoomMessageImpl.setFromAccount(account);
        }
        com.netease.nimlib.n.g.a().b(chatRoomMessageImpl, j);
        com.netease.nimlib.session.d.a().a(chatRoomMessageImpl.getUuid());
        if (c(chatRoomMessageImpl, z, lVar)) {
            return;
        }
        b(chatRoomMessageImpl, z, lVar);
    }

    private static com.netease.nimlib.push.packet.b.c a(ChatRoomMessageImpl chatRoomMessageImpl, boolean z) {
        String content;
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, chatRoomMessageImpl.getUuid());
        cVar.a(2, chatRoomMessageImpl.getMsgType().getValue());
        if (chatRoomMessageImpl.getMsgType() != MsgTypeEnum.text && chatRoomMessageImpl.getMsgType() != MsgTypeEnum.tip) {
            content = chatRoomMessageImpl.getAttachStr(true);
        } else {
            content = chatRoomMessageImpl.getContent();
        }
        if (!TextUtils.isEmpty(content)) {
            cVar.a(3, content);
        } else {
            cVar.a(3, "");
        }
        if (!TextUtils.isEmpty(chatRoomMessageImpl.getRemoteExtensionStr())) {
            cVar.a(4, chatRoomMessageImpl.getRemoteExtensionStr());
        }
        if (z) {
            cVar.a(5, 1);
        }
        ChatRoomMessageExtension chatRoomMessageExtension = chatRoomMessageImpl.getChatRoomMessageExtension();
        if (chatRoomMessageExtension != null) {
            if (chatRoomMessageExtension.getRoleInfoTimeTag() >= 0) {
                cVar.a(6, chatRoomMessageExtension.getRoleInfoTimeTag());
            }
            if (!TextUtils.isEmpty(chatRoomMessageExtension.getSenderNick())) {
                cVar.a(7, chatRoomMessageExtension.getSenderNick());
            }
            if (!TextUtils.isEmpty(chatRoomMessageExtension.getSenderAvatar())) {
                cVar.a(8, chatRoomMessageExtension.getSenderAvatar());
            }
            if (chatRoomMessageExtension.getSenderExtension() != null) {
                cVar.a(9, com.netease.nimlib.session.j.a(chatRoomMessageExtension.getSenderExtension()));
            }
        }
        if (chatRoomMessageImpl.getNIMAntiSpamOption() != null) {
            NIMAntiSpamOption nIMAntiSpamOption = chatRoomMessageImpl.getNIMAntiSpamOption();
            if (!nIMAntiSpamOption.enable) {
                cVar.a(16, 0);
            }
            if (!TextUtils.isEmpty(nIMAntiSpamOption.content)) {
                cVar.a(10, 1);
                cVar.a(11, nIMAntiSpamOption.content);
            }
            if (!TextUtils.isEmpty(nIMAntiSpamOption.antiSpamConfigId)) {
                cVar.a(14, chatRoomMessageImpl.getNIMAntiSpamOption().antiSpamConfigId);
            }
        }
        if (chatRoomMessageImpl.getClientAntiSpam()) {
            cVar.a(15, 1);
        }
        if (chatRoomMessageImpl.getChatRoomConfig() != null && chatRoomMessageImpl.getChatRoomConfig().skipHistory) {
            cVar.a(12, 1);
        }
        if (chatRoomMessageImpl.getMsgType() == MsgTypeEnum.robot) {
            cVar.a(13, chatRoomMessageImpl.getContent());
        }
        if (chatRoomMessageImpl.getSubtype() > 0) {
            cVar.a(28, chatRoomMessageImpl.getSubtype());
        }
        if (!TextUtils.isEmpty(chatRoomMessageImpl.getYidunAntiCheating())) {
            cVar.a(29, chatRoomMessageImpl.getYidunAntiCheating());
        }
        if (!TextUtils.isEmpty(chatRoomMessageImpl.getEnv())) {
            cVar.a(30, chatRoomMessageImpl.getEnv());
        }
        if (!TextUtils.isEmpty(chatRoomMessageImpl.getNotifyTargetTags())) {
            cVar.a(31, chatRoomMessageImpl.getNotifyTargetTags());
        }
        if (!TextUtils.isEmpty(chatRoomMessageImpl.getYidunAntiSpamExt())) {
            cVar.a(32, chatRoomMessageImpl.getYidunAntiSpamExt());
        }
        if (com.netease.nimlib.c.f().enableChatRoomLocation) {
            Double locX = chatRoomMessageImpl.getLocX();
            if (locX != null) {
                cVar.a(34, locX.doubleValue());
            }
            Double locY = chatRoomMessageImpl.getLocY();
            if (locY != null) {
                cVar.a(35, locY.doubleValue());
            }
            Double locZ = chatRoomMessageImpl.getLocZ();
            if (locZ != null) {
                cVar.a(36, locZ.doubleValue());
            }
        }
        String toAccounts = chatRoomMessageImpl.getToAccounts();
        if (!TextUtils.isEmpty(toAccounts)) {
            cVar.a(37, toAccounts);
        }
        ac timeConsumingStatistics = chatRoomMessageImpl.getTimeConsumingStatistics();
        if (timeConsumingStatistics != null && timeConsumingStatistics.a() > 0) {
            cVar.a(39, timeConsumingStatistics.d().toString());
        }
        return cVar;
    }

    private static void a(com.netease.nimlib.chatroom.c.q qVar, String str) {
        d.e().a(new r(str, qVar, com.netease.nimlib.biz.g.a.f14840b), str);
    }
}
