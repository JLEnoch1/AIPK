package com.netease.nimlib.v2.i;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum;
import com.netease.nimlib.sdk.msg.model.GetMessagesDynamicallyParam;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageQueryDirection;
import com.netease.nimlib.sdk.v2.message.enums.V2NIMMessageType;
import com.netease.nimlib.sdk.v2.message.option.V2NIMMessageListOption;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.a.d;
import com.netease.nimlib.session.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d f17347a;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.i.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17348a;

        static {
            int[] iArr = new int[y.values().length];
            f17348a = iArr;
            try {
                iArr[y.REMOTE_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17348a[y.DYNAMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17348a[y.LOCAL_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private d() {
    }

    public static d a() {
        if (f17347a == null) {
            synchronized (d.class) {
                if (f17347a == null) {
                    f17347a = new d();
                }
            }
        }
        return f17347a;
    }

    private boolean b(l lVar, V2NIMMessageListOption v2NIMMessageListOption) {
        if (v2NIMMessageListOption == null) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid option: null").o();
            return false;
        }
        String conversationId = v2NIMMessageListOption.getConversationId();
        if (conversationId == null || !V2NIMConversationIdUtil.isConversationIdValid(conversationId)) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid conversationId: " + conversationId).o();
            return false;
        }
        List<V2NIMMessageType> messageTypes = v2NIMMessageListOption.getMessageTypes();
        if (com.netease.nimlib.o.f.d((Collection) messageTypes) && messageTypes.contains(null)) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid messageType: null").o();
        }
        if (v2NIMMessageListOption.getBeginTime() < 0) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid beginTime: " + v2NIMMessageListOption.getBeginTime()).o();
            return false;
        }
        if (v2NIMMessageListOption.getEndTime() < 0) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid endTime" + v2NIMMessageListOption.getEndTime()).o();
            return false;
        }
        if (v2NIMMessageListOption.getEndTime() > 0 && v2NIMMessageListOption.getBeginTime() > v2NIMMessageListOption.getEndTime()) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "beginTime larger than endTime. beginTime: " + v2NIMMessageListOption.getBeginTime() + " endTime: " + v2NIMMessageListOption.getEndTime()).o();
            return false;
        }
        int limit = v2NIMMessageListOption.getLimit();
        if (limit <= 0) {
            lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid limit: " + limit).o();
            return false;
        }
        V2NIMMessage anchorMessage = v2NIMMessageListOption.getAnchorMessage();
        if (anchorMessage != null) {
            if (!com.netease.nimlib.v2.m.a.a(lVar, anchorMessage)) {
                return false;
            }
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) anchorMessage;
            String conversationId2 = dVar.getConversationId();
            if (!conversationId.equals(conversationId2)) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("conversationId of anchorMessage must be the same with conversationId. conversationId of anchorMessage: %s, conversationId: %s", conversationId2, conversationId)).o();
                return false;
            }
            String messageClientId = dVar.getMessageClientId();
            if (messageClientId == null || messageClientId.isEmpty()) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid clientId: " + messageClientId).o();
                return false;
            }
            long createTime = dVar.getCreateTime();
            V2NIMMessageQueryDirection direction = v2NIMMessageListOption.getDirection();
            if (v2NIMMessageListOption.getBeginTime() > 0 && direction == V2NIMMessageQueryDirection.V2NIM_QUERY_DIRECTION_ASC && createTime != v2NIMMessageListOption.getBeginTime()) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("time of anchorMessage is not equal to beginTime. anchor time: %s, beginTime: %s", Long.valueOf(createTime), Long.valueOf(v2NIMMessageListOption.getBeginTime()))).o();
                return false;
            }
            if (v2NIMMessageListOption.getEndTime() > 0 && ((direction == null || direction == V2NIMMessageQueryDirection.V2NIM_QUERY_DIRECTION_DESC) && createTime != v2NIMMessageListOption.getEndTime())) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), String.format("time of anchorMessage is not equal to endTime. anchor time: %s, endTime: %s", Long.valueOf(createTime), Long.valueOf(v2NIMMessageListOption.getEndTime()))).o();
                return false;
            }
        }
        return true;
    }

    public void a(@NonNull final l lVar, @Nullable V2NIMMessageListOption v2NIMMessageListOption) {
        if (b(lVar, v2NIMMessageListOption)) {
            final com.netease.nimlib.session.a.a aVarA = a(v2NIMMessageListOption);
            if (aVarA == null) {
                lVar.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "invalid option").o();
                return;
            }
            final String strA = aVarA.a();
            final SessionTypeEnum sessionTypeEnumB = aVarA.b();
            long jC = aVarA.c();
            long jD = aVarA.d();
            final int iG = aVarA.g();
            GetMessageDirectionEnum getMessageDirectionEnumH = aVarA.h();
            if (getMessageDirectionEnumH == null) {
                getMessageDirectionEnumH = GetMessageDirectionEnum.FORWARD;
            }
            GetMessageDirectionEnum getMessageDirectionEnum = GetMessageDirectionEnum.BACKWARD;
            if (getMessageDirectionEnumH != getMessageDirectionEnum) {
                jC = jD;
            }
            if (AnonymousClass1.f17348a[y.a(com.netease.nimlib.push.g.b()).ordinal()] == 1) {
                com.netease.nimlib.session.a.d.a().a(aVarA, lVar);
                return;
            }
            if (getMessageDirectionEnumH == getMessageDirectionEnum && jC <= 0) {
                com.netease.nimlib.session.a.d.a().a(aVarA, lVar);
                return;
            }
            com.netease.nimlib.session.a.e eVarB = com.netease.nimlib.session.a.d.a().b(aVarA);
            if (eVarB == null) {
                if (com.netease.nimlib.session.a.d.a().a(aVarA)) {
                    com.netease.nimlib.session.a.d.a().a(strA, sessionTypeEnumB, new d.a() { // from class: c15
                        @Override // com.netease.nimlib.session.a.d.a
                        public final Object onCallback(Object obj) {
                            return this.f2375a.a(aVarA, lVar, strA, sessionTypeEnumB, iG, (IMMessage) obj);
                        }
                    });
                    return;
                } else {
                    com.netease.nimlib.session.a.d.a().a(aVarA, lVar);
                    return;
                }
            }
            ArrayList<IMMessage> arrayListA = com.netease.nimlib.session.a.d.a().a(aVarA, eVarB);
            com.netease.nimlib.session.a.e eVarA = com.netease.nimlib.session.a.e.a(aVarA);
            if (com.netease.nimlib.o.f.e(arrayListA) < iG && !eVarB.a(eVarA)) {
                com.netease.nimlib.session.a.d.a().a(aVarA, lVar);
            } else {
                lVar.b(a(arrayListA)).o();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void a(com.netease.nimlib.session.a.a aVar, l lVar, String str, SessionTypeEnum sessionTypeEnum, int i, IMMessage iMMessage) {
        if (iMMessage == null) {
            com.netease.nimlib.log.c.b.a.c("V2MessageGetter", "on getLastMessage calllback, lastMessage: null");
            com.netease.nimlib.session.a.d.a().a(aVar, lVar);
            return null;
        }
        com.netease.nimlib.log.c.b.a.c("V2MessageGetter", String.format("on getLastMessage calllback, lastMessage: (uuid: %s, serverId: %s, time: %s, content: %s)", iMMessage.getUuid(), Long.valueOf(iMMessage.getServerId()), Long.valueOf(iMMessage.getTime()), iMMessage.getContent()));
        List<V2NIMMessage> listA = a(com.netease.nimlib.session.a.d.a().a(aVar, com.netease.nimlib.session.a.d.a().c(str, sessionTypeEnum)));
        if (com.netease.nimlib.o.f.e(listA) >= i) {
            lVar.b(listA).o();
            return null;
        }
        com.netease.nimlib.session.a.d.a().a(aVar, lVar);
        return null;
    }

    @Nullable
    private com.netease.nimlib.session.a.a a(@Nullable V2NIMMessageListOption v2NIMMessageListOption) {
        String str;
        long createTime;
        long j;
        if (v2NIMMessageListOption == null) {
            return null;
        }
        String conversationId = v2NIMMessageListOption.getConversationId();
        String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(conversationId);
        SessionTypeEnum sessionTypeEnumSessionTypeV1 = V2NIMConversationIdUtil.sessionTypeV1(V2NIMConversationIdUtil.conversationType(conversationId));
        if (strConversationTargetId == null || sessionTypeEnumSessionTypeV1 == null) {
            return null;
        }
        V2NIMMessage anchorMessage = v2NIMMessageListOption.getAnchorMessage();
        if (anchorMessage instanceof com.netease.nimlib.v2.i.b.d) {
            com.netease.nimlib.v2.i.b.d dVar = (com.netease.nimlib.v2.i.b.d) anchorMessage;
            String messageClientId = dVar.getMessageClientId();
            long serverIdV1 = dVar.getServerIdV1();
            createTime = anchorMessage.getCreateTime();
            str = messageClientId;
            j = serverIdV1;
        } else {
            str = null;
            createTime = 0;
            j = 0;
        }
        GetMessageDirectionEnum getMessageDirectionEnum = v2NIMMessageListOption.getDirection() == V2NIMMessageQueryDirection.V2NIM_QUERY_DIRECTION_ASC ? GetMessageDirectionEnum.BACKWARD : GetMessageDirectionEnum.FORWARD;
        ArrayList arrayListC = com.netease.nimlib.o.f.c(v2NIMMessageListOption.getMessageTypes(), new f.b() { // from class: w05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.v2.i.d.a((V2NIMMessageType) obj);
            }
        });
        long beginTime = v2NIMMessageListOption.getBeginTime();
        if (beginTime == 0 && getMessageDirectionEnum == GetMessageDirectionEnum.BACKWARD) {
            beginTime = Math.max(0L, createTime);
        }
        long endTime = v2NIMMessageListOption.getEndTime();
        if (endTime == 0 && getMessageDirectionEnum != GetMessageDirectionEnum.BACKWARD) {
            endTime = Math.max(0L, createTime);
        }
        return new com.netease.nimlib.session.a.a(new GetMessagesDynamicallyParam(strConversationTargetId, sessionTypeEnumSessionTypeV1, beginTime, endTime, j, str, v2NIMMessageListOption.getLimit(), getMessageDirectionEnum, arrayListC, v2NIMMessageListOption.isStrictMode()).createStandardizedParam(false), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ MsgTypeEnum a(V2NIMMessageType v2NIMMessageType) {
        if (v2NIMMessageType == null) {
            return null;
        }
        return MsgTypeEnum.typeOfValue(v2NIMMessageType.getValue());
    }

    private List<V2NIMMessage> a(Collection<? extends IMMessage> collection) {
        return com.netease.nimlib.o.f.b(collection, true, new f.b() { // from class: h05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.v2.i.d.a((IMMessage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ V2NIMMessage a(IMMessage iMMessage) {
        if (iMMessage instanceof IMMessageImpl) {
            return com.netease.nimlib.v2.i.a.b.a((IMMessageImpl) iMMessage);
        }
        return null;
    }
}
