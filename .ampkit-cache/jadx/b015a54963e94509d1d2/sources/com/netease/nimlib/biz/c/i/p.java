package com.netease.nimlib.biz.c.i;

import android.text.TextUtils;
import com.netease.nimlib.biz.c.i.p;
import com.netease.nimlib.biz.e.j.ad;
import com.netease.nimlib.sdk.SecondTimeoutConfig;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.TeamMessageReceipt;
import com.netease.nimlib.sdk.msg.model.TeamMsgAckInfo;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMLastMessageState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageAttachmentUploadState;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageSendingState;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Short, com.netease.nimlib.biz.d.a> f14420a = new ConcurrentHashMap();

    private IMMessageImpl b(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar instanceof IMMessageImpl) {
            return (IMMessageImpl) aVar;
        }
        if (aVar instanceof com.netease.nimlib.v2.i.b.d) {
            return com.netease.nimlib.v2.i.a.b.a((com.netease.nimlib.v2.i.b.d) aVar);
        }
        com.netease.nimlib.log.c.b.a.e("TalkResponseHandler", "getV1Message instanceof mismatch: " + aVar);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        long j;
        long j2;
        String strC;
        String str;
        long j3;
        com.netease.nimlib.i.l lVar;
        com.netease.nimlib.v2.i.a.a aVar2;
        Boolean boolValueOf;
        com.netease.nimlib.i.l lVar2;
        com.netease.nimlib.i.l lVar3;
        com.netease.nimlib.v2.i.b.d dVarA;
        MsgStatusEnum msgStatusEnum;
        MsgStatusEnum msgStatusEnum2;
        ?? r4;
        V2NIMMessageSendingState v2NIMMessageSendingState;
        com.netease.nimlib.v2.i.b.d dVarA2;
        int iD;
        com.netease.nimlib.push.packet.b.c cVarA = ((ad) aVar).a();
        if (aVar.n()) {
            long jE = cVarA.e(7);
            long jE2 = cVarA.e(12);
            strC = cVarA.c(40);
            String strC2 = cVarA.c(45);
            com.netease.nimlib.biz.l.o(jE);
            j2 = jE;
            str = strC2;
            j = jE2;
        } else {
            j = 0;
            j2 = 0;
            strC = null;
            str = null;
        }
        MsgStatusEnum msgStatusEnum3 = aVar.n() ? MsgStatusEnum.success : MsgStatusEnum.fail;
        int value = msgStatusEnum3.getValue();
        SecondTimeoutConfig secondTimeoutConfig = com.netease.nimlib.c.f().secondTimeoutForSendMessage;
        long j4 = secondTimeoutConfig == null ? 0L : secondTimeoutConfig.sendMessageSecondTimeout;
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        final short sL = aVar.j().l();
        if (aVarB == null || j4 <= 0) {
            j3 = j;
        } else {
            this.f14420a.put(Short.valueOf(sL), aVarB);
            j3 = j;
            Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: he5
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return p.a(runnable);
                }
            }).schedule(new Runnable() { // from class: ie5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22207a.a(sL);
                }
            }, j4, TimeUnit.MILLISECONDS);
        }
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            com.netease.nimlib.biz.d.a aVar3 = this.f14420a.get(Short.valueOf(sL));
            if (aVar3 != null) {
                com.netease.nimlib.i.l lVar4 = (com.netease.nimlib.i.l) aVar3.j();
                com.netease.nimlib.v2.i.a.a aVar4 = (com.netease.nimlib.v2.i.a.a) lVar4.h()[0];
                boolValueOf = Boolean.valueOf(aVar3.m());
                lVar = lVar4;
                aVar2 = aVar4;
            } else {
                lVar = null;
                aVar2 = null;
                boolValueOf = null;
            }
        } else {
            lVar = (com.netease.nimlib.i.l) aVarB.j();
            aVar2 = (com.netease.nimlib.v2.i.a.a) lVar.h()[0];
            boolValueOf = Boolean.valueOf(aVarB.m());
        }
        boolean z = boolValueOf != null && boolValueOf.booleanValue();
        if (aVar2 != null) {
            String sessionId = aVar2.getSessionId();
            String messageClientId = aVar2.getMessageClientId();
            SessionTypeEnum conversationTypeV1 = aVar2.getConversationTypeV1();
            MsgStatusEnum msgStatusEnum4 = MsgStatusEnum.fail;
            if (msgStatusEnum3 != msgStatusEnum4) {
                msgStatusEnum = msgStatusEnum4;
                lVar2 = lVar;
                r4 = 1;
                r4 = 1;
                r4 = 1;
                msgStatusEnum2 = msgStatusEnum3;
                MsgDBHelper.setMessageStatus(aVar2.getMessageId(), value, j2, j3);
                if (TextUtils.isEmpty(str)) {
                    com.netease.nimlib.v2.b.f.a(aVar2.getMessageClientId());
                    v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_SUCCEEDED;
                } else {
                    String messageClientId2 = aVar2.getMessageClientId();
                    V2NIMMessageSendingState v2NIMMessageSendingState2 = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                    com.netease.nimlib.v2.b.f.a(messageClientId2, v2NIMMessageSendingState2);
                    v2NIMMessageSendingState = v2NIMMessageSendingState2;
                }
                IMMessageImpl iMMessageImplQueryLatestMessage = MsgDBHelper.queryLatestMessage(sessionId, conversationTypeV1.getValue());
                if (iMMessageImplQueryLatestMessage == null || TextUtils.isEmpty(messageClientId) || !messageClientId.equals(iMMessageImplQueryLatestMessage.getUuid())) {
                    MsgDBHelper.setRecentStatus(aVar2.getMessageClientId(), value, j2);
                } else {
                    com.netease.nimlib.session.j.a(aVar2, MsgStatusEnum.statusOfValue(value), j2);
                }
                MsgDBHelper.updateMessageCallbackExt(aVar2.getMessageId(), strC);
                if (aVar.n() && aVar2.isInBlackList()) {
                    MsgDBHelper.setMessageBlacked(aVar2.getMessageId(), false);
                    aVar2.setInBlackList(false);
                }
            } else {
                lVar2 = lVar;
                msgStatusEnum = msgStatusEnum4;
                msgStatusEnum2 = msgStatusEnum3;
                r4 = 1;
                if (aVar.r() == 7101) {
                    MsgDBHelper.setMessageBlacked(aVar2.getMessageId(), true);
                    aVar2.setInBlackList(true);
                }
                String messageClientId3 = aVar2.getMessageClientId();
                v2NIMMessageSendingState = V2NIMMessageSendingState.V2NIM_MESSAGE_SENDING_STATE_FAILED;
                com.netease.nimlib.v2.b.f.a(messageClientId3, v2NIMMessageSendingState);
            }
            aVar2.setStatus(msgStatusEnum2);
            if (j2 > 0) {
                aVar2.setTime(j2);
            }
            aVar2.setServerId(j3);
            aVar2.setCallbackExtension(strC);
            aVar2.setYidunAntiSpamRes(str);
            com.netease.nimlib.n.g.a().c(aVar2);
            com.netease.nimlib.session.d.a().b(aVar2.getMessageClientId());
            if (aVar.n()) {
                com.netease.nimlib.session.a.d.a().b(aVar2);
                if (cVarA != null && cVarA.g(112) && (iD = cVarA.d(112)) >= 0) {
                    TeamMessageReceipt teamMessageReceipt = new TeamMessageReceipt(new TeamMsgAckInfo(aVar2.getSessionId(), aVar2.getMessageClientId(), aVar2.getServerIdString(), 0, iD));
                    ArrayList arrayList = new ArrayList((int) r4);
                    arrayList.add(teamMessageReceipt);
                    com.netease.nimlib.team.g.c().f(arrayList);
                    com.netease.nimlib.i.c.f(arrayList);
                }
            }
            int iR = aVar.r();
            com.netease.nimlib.n.g.a().a(aVar2, iR);
            com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.g(aVar2));
            IMMessageImpl iMMessageImplB = b(aVar2);
            if (iMMessageImplB != null) {
                if (iR != 200) {
                    com.netease.nimlib.v2.conversation.cache.a.a().a(iMMessageImplB, msgStatusEnum, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL, (boolean) r4);
                } else if (iMMessageImplB.getConfig() != null && !iMMessageImplB.getConfig().enableHistory) {
                    com.netease.nimlib.v2.conversation.cache.a.a().a(iMMessageImplB, MsgStatusEnum.success, V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL, (boolean) r4);
                }
                com.netease.nimlib.i.c.a(iMMessageImplB);
            }
            if (z && (dVarA2 = a(aVar2)) != null) {
                com.netease.nimlib.i.c.a(dVarA2, v2NIMMessageSendingState, (V2NIMMessageAttachmentUploadState) null);
            }
            com.netease.nimlib.session.j.a(aVar2, aVar.r());
        } else {
            lVar2 = lVar;
        }
        if (lVar2 != null) {
            if (!z || (dVarA = a(aVar2)) == null) {
                lVar3 = lVar2;
            } else {
                lVar3 = lVar2;
                lVar3.a(new com.netease.nimlib.v2.i.b.b.b(dVarA, str, com.netease.nimlib.v2.i.h.a().a(dVarA.getMessageClientId())));
            }
            lVar3.a(aVar.r()).o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("TalkResponseSingleThread");
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(short s) {
        this.f14420a.remove(Short.valueOf(s));
    }

    private com.netease.nimlib.v2.i.b.d a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar instanceof com.netease.nimlib.v2.i.b.d) {
            return (com.netease.nimlib.v2.i.b.d) aVar;
        }
        if (aVar instanceof IMMessageImpl) {
            return com.netease.nimlib.v2.i.a.b.a((IMMessageImpl) aVar);
        }
        com.netease.nimlib.log.c.b.a.e("TalkResponseHandler", "getV2Message instanceof mismatch: " + aVar);
        return null;
    }
}
