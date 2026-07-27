package com.netease.nimlib.chatroom.b;

import android.os.SystemClock;
import com.netease.nimlib.chatroom.d.w;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.msg.constant.MsgDirectionEnum;
import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomChatBannedNotificationAttachment;
import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomMessageRevokeNotificationAttachment;
import com.netease.nimlib.sdk.v2.chatroom.attachment.V2NIMChatroomNotificationAttachment;
import com.netease.nimlib.sdk.v2.chatroom.config.V2NIMChatroomTagConfig;
import com.netease.nimlib.sdk.v2.chatroom.enums.V2NIMChatroomMessageNotificationType;
import com.netease.nimlib.sdk.v2.chatroom.params.V2NIMChatroomEnterParams;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class p extends e {

    /* JADX INFO: renamed from: com.netease.nimlib.chatroom.b.p$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14898a;

        static {
            int[] iArr = new int[V2NIMChatroomMessageNotificationType.values().length];
            f14898a = iArr;
            try {
                iArr[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_ENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_EXIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_CHAT_BANNED_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_CHAT_BANNED_REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_TEMP_CHAT_BANNED_ADDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_TEMP_CHAT_BANNED_REMOVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_TAG_TEMP_CHAT_BANNED_ADDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_TAG_TEMP_CHAT_BANNED_REMOVED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_ROOM_INFO_UPDATED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MEMBER_INFO_UPDATED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_CHAT_BANNED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_CHAT_BANNED_REMOVED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_MESSAGE_REVOKE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_TAGS_UPDATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f14898a[V2NIMChatroomMessageNotificationType.V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_ROLE_UPDATE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        long j;
        boolean z;
        String str;
        ChatRoomMessageImpl chatRoomMessageImpl;
        int i;
        com.netease.nimlib.v2.chatroom.a aVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str2;
        int i2;
        com.netease.nimlib.v2.chatroom.a aVar3;
        String str3;
        long jQ = aVar.j() != null ? aVar.j().q() : 0L;
        int iS = aVar.s();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!(aVar instanceof w)) {
            com.netease.nimlib.log.c.b.a.f("RoomTalkNotifyHandler", "response is not instanceof RoomTalkNotify");
            return;
        }
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayList3 = new ArrayList();
        arrayList3.add(((w) aVar).a());
        String strP = aVar.j().p();
        com.netease.nimlib.log.c.b.a.d("RoomTalkNotifyHandler", "RoomTalkNotify roomId = " + strP);
        ArrayList arrayList4 = new ArrayList();
        boolean zT = aVar.t();
        ArrayList arrayList5 = zT ? new ArrayList() : null;
        com.netease.nimlib.v2.chatroom.a aVarE = e(aVar);
        int iA = aVarE != null ? aVarE.a() : 0;
        String strD = d(aVar);
        boolean z2 = false;
        for (com.netease.nimlib.push.packet.b.c cVar : arrayList3) {
            ChatRoomMessageImpl chatRoomMessageImplA = zT ? com.netease.nimlib.chatroom.g.a(cVar, aVarE, true) : com.netease.nimlib.chatroom.g.a(cVar, strD, true);
            if (chatRoomMessageImplA == null) {
                com.netease.nimlib.log.c.b.a.d("RoomTalkNotifyHandler", "history == null ");
            } else {
                if (z2) {
                    j = jElapsedRealtime;
                    z = z2;
                } else {
                    if (zT) {
                        com.netease.nimlib.v2.chatroom.c.a aVarA = com.netease.nimlib.v2.chatroom.c.b.c().a(aVarE.a());
                        j = jElapsedRealtime;
                        if (aVarA != null) {
                            aVarA.a(chatRoomMessageImplA.getTime());
                        }
                    } else {
                        j = jElapsedRealtime;
                        com.netease.nimlib.chatroom.a.a aVarA2 = com.netease.nimlib.chatroom.a.b.d().a(strP);
                        if (aVarA2 != null) {
                            aVarA2.a(chatRoomMessageImplA.getTime());
                        }
                    }
                    z = true;
                }
                chatRoomMessageImplA.setDirect(MsgDirectionEnum.In);
                arrayList4.add(chatRoomMessageImplA);
                if (zT && arrayList5 != null) {
                    com.netease.nimlib.v2.chatroom.g.g gVarA = com.netease.nimlib.v2.chatroom.d.a.a(strD, chatRoomMessageImplA);
                    arrayList5.add(gVarA);
                    a(aVarE, iA, strD, gVarA);
                }
                if (zT) {
                    chatRoomMessageImpl = chatRoomMessageImplA;
                    str = strD;
                    i = iA;
                    i2 = 1;
                    aVar2 = aVarE;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    str2 = strP;
                    com.netease.nimlib.n.f.a().a(chatRoomMessageImplA, jQ, iS, j, a());
                } else {
                    str = strD;
                    chatRoomMessageImpl = chatRoomMessageImplA;
                    i = iA;
                    aVar2 = aVarE;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    str2 = strP;
                    i2 = 1;
                    com.netease.nimlib.n.f.a().b(chatRoomMessageImplA, jQ, iS, j, a());
                }
                Object[] objArr = new Object[3];
                objArr[0] = chatRoomMessageImpl.getMsgType();
                objArr[i2] = chatRoomMessageImpl.getAttachStr();
                objArr[2] = chatRoomMessageImpl.getNotifyTargetTags();
                com.netease.nimlib.log.c.b.a.c("RoomTalkNotifyHandler", String.format("processResponse messages %s %s %s", objArr));
                Boolean boolIsNeedHighPriorityMsgAck = chatRoomMessageImpl.isNeedHighPriorityMsgAck();
                com.netease.nimlib.log.c.b.a.c("RoomTalkNotifyHandler", "processResponse messages isNeedHighPriorityMsgAck = " + boolIsNeedHighPriorityMsgAck);
                if (boolIsNeedHighPriorityMsgAck == null || !boolIsNeedHighPriorityMsgAck.booleanValue()) {
                    aVar3 = aVar2;
                    str3 = str2;
                } else {
                    com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
                    cVar2.a(i2, chatRoomMessageImpl.getUuid());
                    str3 = str2;
                    cVar2.a(2, str3);
                    aVar3 = aVar2;
                    if (aVar3 == null) {
                        com.netease.nimlib.chatroom.d.e().a(new com.netease.nimlib.chatroom.o(str3, new com.netease.nimlib.chatroom.c.b(cVar2)) { // from class: com.netease.nimlib.chatroom.b.p.1
                            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                            public void a(com.netease.nimlib.biz.e.a aVar4) {
                                super.a(aVar4);
                                com.netease.nimlib.log.c.b.a.c("RoomTalkNotifyHandler", String.format("ChatRoomMsgAckResponse result = %s", Integer.valueOf(aVar4.r())));
                            }
                        }, str3);
                    } else {
                        aVar3.a(new com.netease.nimlib.v2.chatroom.q.b(aVar3, new com.netease.nimlib.chatroom.c.b(cVar2)) { // from class: com.netease.nimlib.chatroom.b.p.2
                            @Override // com.netease.nimlib.v2.chatroom.q.b, com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                            public void a(com.netease.nimlib.biz.e.a aVar4) {
                                super.a(aVar4);
                                com.netease.nimlib.log.c.b.a.c("RoomTalkNotifyHandler", String.format("ChatRoomMsgAckResponse result = %s", Integer.valueOf(aVar4.r())));
                            }
                        });
                    }
                }
                strP = str3;
                aVarE = aVar3;
                z2 = z;
                jElapsedRealtime = j;
                iA = i;
                arrayList4 = arrayList;
                arrayList5 = arrayList2;
                strD = str;
            }
        }
        com.netease.nimlib.v2.chatroom.a aVar4 = aVarE;
        ArrayList<IMMessageImpl> arrayList6 = arrayList4;
        ArrayList arrayList7 = arrayList5;
        String str4 = strP;
        if (!zT) {
            com.netease.nimlib.chatroom.c.a().u(str4).a(arrayList6);
            ArrayList arrayList8 = new ArrayList();
            arrayList8.addAll(arrayList6);
            com.netease.nimlib.chatroom.g.a((ArrayList<IMMessageImpl>) arrayList8);
            com.netease.nimlib.chatroom.c.a().u(str4).b(arrayList6);
            return;
        }
        ArrayList arrayList9 = new ArrayList();
        for (IMMessageImpl iMMessageImpl : arrayList6) {
            arrayList9.add(iMMessageImpl.getUuid());
            com.netease.nimlib.n.f.a().a(iMMessageImpl, 200);
        }
        com.netease.nimlib.v2.chatroom.h.a aVarH = aVar4.h();
        if (aVarH == null) {
            com.netease.nimlib.log.c.b.a.f("RoomTalkNotifyHandler", "v2ChatroomMessageCache == null");
        } else {
            aVarH.a(arrayList9);
            aVarH.b(arrayList7);
        }
    }

    private void a(com.netease.nimlib.v2.chatroom.a aVar, int i, String str, com.netease.nimlib.v2.chatroom.g.g gVar) {
        com.netease.nimlib.v2.chatroom.g.c cVar;
        List<String> listA;
        V2NIMMessageAttachment attachment = gVar.getAttachment();
        if (attachment instanceof V2NIMChatroomNotificationAttachment) {
            V2NIMChatroomNotificationAttachment v2NIMChatroomNotificationAttachment = (V2NIMChatroomNotificationAttachment) attachment;
            switch (AnonymousClass3.f14898a[v2NIMChatroomNotificationAttachment.getType().ordinal()]) {
                case 1:
                    com.netease.nimlib.v2.chatroom.g.e eVar = (com.netease.nimlib.v2.chatroom.g.e) ((com.netease.nimlib.v2.chatroom.a.f) v2NIMChatroomNotificationAttachment).getCurrentMember();
                    if (!Objects.equals(str, eVar.getAccountId()) && (cVar = (com.netease.nimlib.v2.chatroom.g.c) aVar.o()) != null) {
                        cVar.a(cVar.getOnlineUserCount() + 1);
                    }
                    com.netease.nimlib.v2.chatroom.j.a.a(i, eVar);
                    break;
                case 2:
                    com.netease.nimlib.v2.chatroom.g.c cVar2 = (com.netease.nimlib.v2.chatroom.g.c) aVar.o();
                    if (cVar2 != null) {
                        cVar2.a(cVar2.getOnlineUserCount() - 1);
                    }
                    com.netease.nimlib.v2.chatroom.j.a.a(i, v2NIMChatroomNotificationAttachment.getOperatorId());
                    break;
                case 3:
                case 4:
                    V2NIMChatroomChatBannedNotificationAttachment v2NIMChatroomChatBannedNotificationAttachment = (V2NIMChatroomChatBannedNotificationAttachment) v2NIMChatroomNotificationAttachment;
                    List<String> targetIds = v2NIMChatroomNotificationAttachment.getTargetIds();
                    if (targetIds != null && targetIds.contains(str)) {
                        com.netease.nimlib.v2.chatroom.j.a.a(i, v2NIMChatroomChatBannedNotificationAttachment.isChatBanned());
                        break;
                    }
                    break;
                case 5:
                case 6:
                    V2NIMChatroomChatBannedNotificationAttachment v2NIMChatroomChatBannedNotificationAttachment2 = (V2NIMChatroomChatBannedNotificationAttachment) v2NIMChatroomNotificationAttachment;
                    List<String> targetIds2 = v2NIMChatroomNotificationAttachment.getTargetIds();
                    if (targetIds2 != null && targetIds2.contains(str)) {
                        com.netease.nimlib.v2.chatroom.j.a.a(i, v2NIMChatroomChatBannedNotificationAttachment2.isTempChatBanned(), v2NIMChatroomChatBannedNotificationAttachment2.getTempChatBannedDuration());
                        break;
                    }
                    break;
                case 7:
                case 8:
                    com.netease.nimlib.v2.chatroom.a.a aVar2 = (com.netease.nimlib.v2.chatroom.a.a) v2NIMChatroomNotificationAttachment;
                    String targetTag = aVar2.getTargetTag();
                    if (targetTag != null && (listA = a(aVar)) != null && listA.contains(targetTag)) {
                        com.netease.nimlib.v2.chatroom.j.a.a(i, aVar2.isTempChatBanned(), aVar2.getTempChatBannedDuration());
                        break;
                    }
                    break;
                case 9:
                    com.netease.nimlib.v2.chatroom.a.f fVar = (com.netease.nimlib.v2.chatroom.a.f) v2NIMChatroomNotificationAttachment;
                    if (fVar.a() != null) {
                        aVar.a(fVar.a());
                        com.netease.nimlib.v2.chatroom.j.a.a(i, aVar.o());
                    } else {
                        com.netease.nimlib.log.c.b.a.d("RoomTalkNotifyHandler", "V2NIM_CHATROOM_MESSAGE_NOTIFICATION_TYPE_ROOM_INFO_UPDATED chatroom info is null");
                    }
                    break;
                case 10:
                    com.netease.nimlib.v2.chatroom.j.a.b(i, (com.netease.nimlib.v2.chatroom.g.e) ((com.netease.nimlib.v2.chatroom.a.f) v2NIMChatroomNotificationAttachment).getCurrentMember());
                    break;
                case 11:
                    aVar.a(true);
                    com.netease.nimlib.v2.chatroom.j.a.b(i, true);
                    break;
                case 12:
                    aVar.a(false);
                    com.netease.nimlib.v2.chatroom.j.a.b(i, false);
                    break;
                case 13:
                    V2NIMChatroomMessageRevokeNotificationAttachment v2NIMChatroomMessageRevokeNotificationAttachment = (V2NIMChatroomMessageRevokeNotificationAttachment) v2NIMChatroomNotificationAttachment;
                    com.netease.nimlib.v2.chatroom.j.a.a(i, v2NIMChatroomMessageRevokeNotificationAttachment.getMessageClientId(), v2NIMChatroomMessageRevokeNotificationAttachment.getMessageTime());
                    break;
                case 14:
                    com.netease.nimlib.v2.chatroom.j.a.b(i, v2NIMChatroomNotificationAttachment.getTags());
                    break;
                case 15:
                    com.netease.nimlib.v2.chatroom.a.c cVar3 = (com.netease.nimlib.v2.chatroom.a.c) v2NIMChatroomNotificationAttachment;
                    com.netease.nimlib.v2.chatroom.j.a.a(i, cVar3.getPreviousRole(), (com.netease.nimlib.v2.chatroom.g.e) cVar3.getCurrentMember());
                    break;
            }
        }
    }

    private List<String> a(com.netease.nimlib.v2.chatroom.a aVar) {
        if (aVar == null) {
            return new ArrayList();
        }
        com.netease.nimlib.v2.chatroom.b.d dVarD = aVar.d();
        if (dVarD == null) {
            return new ArrayList();
        }
        V2NIMChatroomEnterParams v2NIMChatroomEnterParamsG = dVarD.g();
        if (v2NIMChatroomEnterParamsG == null) {
            return new ArrayList();
        }
        V2NIMChatroomTagConfig tagConfig = v2NIMChatroomEnterParamsG.getTagConfig();
        if (tagConfig == null) {
            return new ArrayList();
        }
        return tagConfig.getTags();
    }
}
