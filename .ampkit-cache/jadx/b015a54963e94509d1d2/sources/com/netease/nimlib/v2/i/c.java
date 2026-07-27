package com.netease.nimlib.v2.i;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.option.V2NIMClearHistoryMessageOption;
import com.netease.nimlib.sdk.v2.message.params.V2NIMMessageRevokeParams;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile c f17343a;

    private c() {
    }

    public static c a() {
        if (f17343a == null) {
            synchronized (c.class) {
                if (f17343a == null) {
                    f17343a = new c();
                }
            }
        }
        return f17343a;
    }

    public void b(@NonNull l lVar, V2NIMMessage v2NIMMessage, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, false, true)) {
            com.netease.nimlib.biz.f.g.a(lVar, (com.netease.nimlib.v2.i.a.a) v2NIMMessage, str, true);
        }
    }

    public void b(@NonNull l lVar, List<V2NIMMessage> list, String str) {
        Iterator<V2NIMMessage> it = list.iterator();
        while (it.hasNext()) {
            if (!com.netease.nimlib.v2.m.a.a(lVar, it.next(), false, true)) {
                return;
            }
        }
        HashSet hashSet = new HashSet();
        Iterator<V2NIMMessage> it2 = list.iterator();
        while (it2.hasNext()) {
            hashSet.add(it2.next().getConversationId());
            if (hashSet.size() >= 2) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "more than one conversation").o();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<V2NIMMessage> it3 = list.iterator();
        while (it3.hasNext()) {
            arrayList.add((com.netease.nimlib.v2.i.b.d) it3.next());
        }
        com.netease.nimlib.biz.f.g.a(lVar, (List<com.netease.nimlib.v2.i.a.a>) arrayList, str, true, true);
    }

    public void a(@NonNull l lVar, V2NIMMessage v2NIMMessage, V2NIMMessageRevokeParams v2NIMMessageRevokeParams) {
        if (a(lVar, v2NIMMessage)) {
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            if (v2NIMMessageRevokeParams == null) {
                v2NIMMessageRevokeParams = V2NIMMessageRevokeParams.V2NIMMessageRevokeParamsBuilder.builder().build();
            }
            if (dVar.getConversationType() == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM) {
                com.netease.nimlib.superteam.e.a(lVar, dVar, v2NIMMessageRevokeParams.getPushContent(), v2NIMMessageRevokeParams.getPushPayload(), true, v2NIMMessageRevokeParams.getPostscript(), v2NIMMessageRevokeParams.getServerExtension(), v2NIMMessageRevokeParams.getEnv(), true);
            } else {
                com.netease.nimlib.biz.f.g.a(lVar, (com.netease.nimlib.v2.i.a.a) dVar, v2NIMMessageRevokeParams.getPushContent(), v2NIMMessageRevokeParams.getPushPayload(), true, v2NIMMessageRevokeParams.getPostscript(), v2NIMMessageRevokeParams.getServerExtension(), v2NIMMessageRevokeParams.getEnv(), true);
            }
        }
    }

    private boolean a(@NonNull l lVar, V2NIMMessage v2NIMMessage) {
        if (!com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, false, true)) {
            return false;
        }
        if (((com.netease.nimlib.v2.i.b.d) v2NIMMessage).getServerIdV1() < 0) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "ServerId isInvalid: " + v2NIMMessage).o();
            return false;
        }
        if (TextUtils.equals(v2NIMMessage.getSenderId(), com.netease.nimlib.e.b()) || com.netease.nimlib.biz.f.g.a((com.netease.nimlib.v2.i.a.a) v2NIMMessage)) {
            return true;
        }
        lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "You can not revoke this message: " + v2NIMMessage).o();
        return false;
    }

    public void a(@NonNull l lVar, V2NIMMessage v2NIMMessage, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, v2NIMMessage, false, true)) {
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) v2NIMMessage;
            com.netease.nimlib.biz.f.g.a((com.netease.nimlib.v2.i.a.a) dVar, false);
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS.getCode()).o();
            com.netease.nimlib.v2.conversation.cache.a.a().a((com.netease.nimlib.v2.i.a.a) dVar, false);
            com.netease.nimlib.i.c.p(com.netease.nimlib.o.f.a(new com.netease.nimlib.v2.i.b.c(com.netease.nimlib.v2.i.b.i.a((com.netease.nimlib.v2.i.a.a) dVar), y.a(), str)));
        }
    }

    public void a(@NonNull l lVar, List<V2NIMMessage> list, String str) {
        if (com.netease.nimlib.v2.m.a.a(lVar, list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<V2NIMMessage> it = list.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) it.next();
                arrayList.add(dVar);
                arrayList2.add(new com.netease.nimlib.v2.i.b.c(com.netease.nimlib.v2.i.b.i.a((com.netease.nimlib.v2.i.a.a) dVar), y.a(), str));
            }
            com.netease.nimlib.session.j.b((List<com.netease.nimlib.v2.i.a.a>) arrayList, false);
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS).o();
            com.netease.nimlib.v2.conversation.cache.a.a().a((List<? extends com.netease.nimlib.v2.i.a.a>) arrayList, false);
            com.netease.nimlib.i.c.p(arrayList2);
        }
    }

    public void a(@NonNull final l lVar, final V2NIMClearHistoryMessageOption v2NIMClearHistoryMessageOption) {
        if (v2NIMClearHistoryMessageOption == null) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "V2NIMClearHistoryMessageOption option is null").o();
            return;
        }
        if (!V2NIMConversationIdUtil.isConversationIdValid(v2NIMClearHistoryMessageOption.getConversationId())) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid conversationId: " + v2NIMClearHistoryMessageOption.getConversationId()).o();
            return;
        }
        String conversationId = v2NIMClearHistoryMessageOption.getConversationId();
        final String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(conversationId);
        final SessionTypeEnum sessionTypeEnumA = com.netease.nimlib.v2.i.a.b.a(V2NIMConversationIdUtil.conversationType(conversationId));
        com.netease.nimlib.biz.d.j.c cVar = new com.netease.nimlib.biz.d.j.c(strConversationTargetId, sessionTypeEnumA, v2NIMClearHistoryMessageOption.isDeleteRoam(), v2NIMClearHistoryMessageOption.isOnlineSync(), v2NIMClearHistoryMessageOption.getServerExtension());
        cVar.a(lVar);
        com.netease.nimlib.biz.g.c cVar2 = new com.netease.nimlib.biz.g.c(cVar, com.netease.nimlib.biz.g.a.f14839a) { // from class: com.netease.nimlib.v2.i.c.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (aVar.n()) {
                    com.netease.nimlib.session.a.d.a().b(strConversationTargetId, sessionTypeEnumA);
                    MsgDBHelper.clearMessage(strConversationTargetId, sessionTypeEnumA, true);
                    q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(strConversationTargetId, sessionTypeEnumA);
                    if (qVarQueryRecentContact != null) {
                        com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.a(strConversationTargetId, sessionTypeEnumA, qVarQueryRecentContact));
                    }
                    com.netease.nimlib.i.c.q(com.netease.nimlib.o.f.a(new com.netease.nimlib.v2.i.b.a(v2NIMClearHistoryMessageOption.getConversationId(), aVar instanceof com.netease.nimlib.biz.e.j.d ? ((com.netease.nimlib.biz.e.j.d) aVar).a() : 0L, v2NIMClearHistoryMessageOption.getServerExtension())));
                }
                lVar.a(aVar.r()).o();
            }
        };
        cVar.b(true);
        com.netease.nimlib.biz.i.a().a(cVar2);
    }
}
