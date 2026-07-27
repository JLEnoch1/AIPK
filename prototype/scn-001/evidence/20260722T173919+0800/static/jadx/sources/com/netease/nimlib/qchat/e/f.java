package com.netease.nimlib.qchat.e;

import androidx.annotation.NonNull;
import com.netease.nimlib.qchat.d.b.at;
import com.netease.nimlib.qchat.d.b.au;
import com.netease.nimlib.qchat.d.b.bh;
import com.netease.nimlib.qchat.d.b.bi;
import com.netease.nimlib.qchat.d.b.bl;
import com.netease.nimlib.qchat.d.b.bm;
import com.netease.nimlib.qchat.d.b.bp;
import com.netease.nimlib.qchat.d.b.bq;
import com.netease.nimlib.qchat.d.b.br;
import com.netease.nimlib.qchat.d.b.bt;
import com.netease.nimlib.qchat.d.b.bu;
import com.netease.nimlib.qchat.d.b.bv;
import com.netease.nimlib.qchat.d.b.cb;
import com.netease.nimlib.qchat.d.b.cc;
import com.netease.nimlib.qchat.d.b.cl;
import com.netease.nimlib.qchat.d.b.cm;
import com.netease.nimlib.qchat.d.b.cp;
import com.netease.nimlib.qchat.d.b.cq;
import com.netease.nimlib.qchat.d.b.cv;
import com.netease.nimlib.qchat.d.b.cw;
import com.netease.nimlib.qchat.d.b.dm;
import com.netease.nimlib.qchat.d.b.dp;
import com.netease.nimlib.qchat.d.b.dq;
import com.netease.nimlib.qchat.d.b.dr;
import com.netease.nimlib.qchat.d.b.dv;
import com.netease.nimlib.qchat.d.b.i;
import com.netease.nimlib.qchat.d.b.o;
import com.netease.nimlib.qchat.d.b.s;
import com.netease.nimlib.qchat.d.b.u;
import com.netease.nimlib.qchat.d.b.v;
import com.netease.nimlib.qchat.d.b.w;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.qchat.QChatServerService;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.param.QChatAcceptServerApplyParam;
import com.netease.nimlib.sdk.qchat.param.QChatAcceptServerInviteParam;
import com.netease.nimlib.sdk.qchat.param.QChatApplyServerJoinParam;
import com.netease.nimlib.sdk.qchat.param.QChatBanServerMemberParam;
import com.netease.nimlib.sdk.qchat.param.QChatCreateServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatDeleteServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatEnterServerAsVisitorParam;
import com.netease.nimlib.sdk.qchat.param.QChatGenerateInviteCodeParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetBannedServerMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetInviteApplyRecordOfSelfParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetInviteApplyRecordOfServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServerMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServerMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServersParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetUserServerPushConfigsParam;
import com.netease.nimlib.sdk.qchat.param.QChatInviteServerMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatJoinByInviteCodeParam;
import com.netease.nimlib.sdk.qchat.param.QChatKickServerMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatLeaveServerAsVisitorParam;
import com.netease.nimlib.sdk.qchat.param.QChatLeaveServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatRejectServerApplyParam;
import com.netease.nimlib.sdk.qchat.param.QChatRejectServerInviteParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchServerByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchServerMemberByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatServerMarkReadParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeAllChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeServerAsVisitorParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatUnbanServerMemberParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateMyMemberInfoParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerMemberInfoParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateUserServerPushConfigParam;
import com.netease.nimlib.sdk.qchat.result.QChatApplyServerJoinResult;
import com.netease.nimlib.sdk.qchat.result.QChatCreateServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatEnterServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatGenerateInviteCodeResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetBannedServerMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetInviteApplyRecordOfSelfResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetInviteApplyRecordOfServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetUserPushConfigsResult;
import com.netease.nimlib.sdk.qchat.result.QChatInviteServerMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatLeaveServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchServerMemberByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatServerMarkReadResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeAllChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeServerResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMyMemberInfoResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerMemberInfoResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerResult;

/* JADX INFO: loaded from: classes4.dex */
public class f extends a implements QChatServerService {

    /* JADX INFO: renamed from: com.netease.nimlib.qchat.e.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16504a;

        static {
            int[] iArr = new int[QChatSubscribeType.values().length];
            f16504a = iArr;
            try {
                iArr[QChatSubscribeType.CHANNEL_MSG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16504a[QChatSubscribeType.CHANNEL_MSG_UNREAD_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16504a[QChatSubscribeType.CHANNEL_MSG_UNREAD_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16504a[QChatSubscribeType.SERVER_MSG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> acceptServerApply(QChatAcceptServerApplyParam qChatAcceptServerApplyParam) {
        Long requestId = qChatAcceptServerApplyParam.getRequestId();
        if (requestId == null) {
            a(b(), 414);
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, requestId.longValue());
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.a(qChatAcceptServerApplyParam.getServerId().longValue(), qChatAcceptServerApplyParam.getAccid(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> acceptServerInvite(QChatAcceptServerInviteParam qChatAcceptServerInviteParam) {
        Long requestId = qChatAcceptServerInviteParam.getRequestId();
        if (requestId == null) {
            a(b(), 414);
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, requestId.longValue());
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.b(qChatAcceptServerInviteParam.getServerId().longValue(), qChatAcceptServerInviteParam.getAccid(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatApplyServerJoinResult> applyServerJoin(QChatApplyServerJoinParam qChatApplyServerJoinParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (qChatApplyServerJoinParam.getTtl() != null) {
            cVar.a(1, qChatApplyServerJoinParam.getTtl().longValue());
        }
        a((com.netease.nimlib.biz.d.a) new i(qChatApplyServerJoinParam.getServerId().longValue(), qChatApplyServerJoinParam.getPostscript(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> banServerMember(QChatBanServerMemberParam qChatBanServerMemberParam) {
        if (qChatBanServerMemberParam != null && qChatBanServerMemberParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new dp(com.netease.nimlib.qchat.d.a.a(qChatBanServerMemberParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("banServerMember with invalid param: " + qChatBanServerMemberParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatCreateServerResult> createServer(QChatCreateServerParam qChatCreateServerParam) {
        a((com.netease.nimlib.biz.d.a) new o(qChatCreateServerParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatCreateServerParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> deleteServer(QChatDeleteServerParam qChatDeleteServerParam) {
        a((com.netease.nimlib.biz.d.a) new s(qChatDeleteServerParam.getServerId().longValue()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatEnterServerAsVisitorResult> enterAsVisitor(QChatEnterServerAsVisitorParam qChatEnterServerAsVisitorParam) {
        if (qChatEnterServerAsVisitorParam != null && qChatEnterServerAsVisitorParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new u(qChatEnterServerAsVisitorParam.getServerIds()));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("enterAsVisitor with invalid param: " + qChatEnterServerAsVisitorParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGenerateInviteCodeResult> generateInviteCode(@NonNull QChatGenerateInviteCodeParam qChatGenerateInviteCodeParam) {
        if (qChatGenerateInviteCodeParam != null && qChatGenerateInviteCodeParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new v(com.netease.nimlib.qchat.d.a.a(qChatGenerateInviteCodeParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("generateInviteCode with invalid param: " + qChatGenerateInviteCodeParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetBannedServerMembersByPageResult> getBannedServerMembersByPage(QChatGetBannedServerMembersByPageParam qChatGetBannedServerMembersByPageParam) {
        if (qChatGetBannedServerMembersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetBannedServerMembersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new w(qChatGetBannedServerMembersByPageParam.getServerId().longValue(), qChatGetBannedServerMembersByPageParam.getTimeTag().longValue(), limit));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetInviteApplyRecordOfSelfResult> getInviteApplyRecordOfSelf(@NonNull QChatGetInviteApplyRecordOfSelfParam qChatGetInviteApplyRecordOfSelfParam) {
        if (qChatGetInviteApplyRecordOfSelfParam == null || !qChatGetInviteApplyRecordOfSelfParam.isValid()) {
            a(b(), 414);
            return null;
        }
        a((com.netease.nimlib.biz.d.a) new au(com.netease.nimlib.qchat.d.a.a(qChatGetInviteApplyRecordOfSelfParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetInviteApplyRecordOfServerResult> getInviteApplyRecordOfServer(@NonNull QChatGetInviteApplyRecordOfServerParam qChatGetInviteApplyRecordOfServerParam) {
        if (qChatGetInviteApplyRecordOfServerParam != null && qChatGetInviteApplyRecordOfServerParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new at(com.netease.nimlib.qchat.d.a.a(qChatGetInviteApplyRecordOfServerParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("getInviteApplyHistoryByServer with invalid param: " + qChatGetInviteApplyRecordOfServerParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetServerMembersResult> getServerMembers(QChatGetServerMembersParam qChatGetServerMembersParam) {
        a((com.netease.nimlib.biz.d.a) new bi(qChatGetServerMembersParam.getServerIdAccidPairList()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetServerMembersByPageResult> getServerMembersByPage(QChatGetServerMembersByPageParam qChatGetServerMembersByPageParam) {
        if (qChatGetServerMembersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetServerMembersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new bh(qChatGetServerMembersByPageParam.getServerId().longValue(), qChatGetServerMembersByPageParam.getTimeTag().longValue(), qChatGetServerMembersByPageParam.getLimit()));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetServersResult> getServers(QChatGetServersParam qChatGetServersParam) {
        a((com.netease.nimlib.biz.d.a) new bm(qChatGetServersParam.getServerIds()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetServersByPageResult> getServersByPage(QChatGetServersByPageParam qChatGetServersByPageParam) {
        if (qChatGetServersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetServersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new bl(qChatGetServersByPageParam.getTimeTag().longValue(), qChatGetServersByPageParam.getLimit()));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatGetUserPushConfigsResult> getUserServerPushConfigs(QChatGetUserServerPushConfigsParam qChatGetUserServerPushConfigsParam) {
        if (qChatGetUserServerPushConfigsParam != null && qChatGetUserServerPushConfigsParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new bp(com.netease.nimlib.qchat.d.a.a(qChatGetUserServerPushConfigsParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("getUserServerPushConfigs with invalid param: " + qChatGetUserServerPushConfigsParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatInviteServerMembersResult> inviteServerMembers(QChatInviteServerMembersParam qChatInviteServerMembersParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        if (qChatInviteServerMembersParam.getTtl() != null) {
            cVar.a(1, qChatInviteServerMembersParam.getTtl().longValue());
        }
        a((com.netease.nimlib.biz.d.a) new bq(qChatInviteServerMembersParam.getServerId().longValue(), qChatInviteServerMembersParam.getAccids(), qChatInviteServerMembersParam.getPostscript(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> joinByInviteCode(@NonNull QChatJoinByInviteCodeParam qChatJoinByInviteCodeParam) {
        if (qChatJoinByInviteCodeParam != null && qChatJoinByInviteCodeParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new br(com.netease.nimlib.qchat.d.a.a(qChatJoinByInviteCodeParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("joinServerByInviteCode with invalid param: " + qChatJoinByInviteCodeParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> kickServerMembers(QChatKickServerMembersParam qChatKickServerMembersParam) {
        a((com.netease.nimlib.biz.d.a) new bt(qChatKickServerMembersParam.getServerId().longValue(), qChatKickServerMembersParam.getAccids()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatLeaveServerAsVisitorResult> leaveAsVisitor(QChatLeaveServerAsVisitorParam qChatLeaveServerAsVisitorParam) {
        if (qChatLeaveServerAsVisitorParam != null && qChatLeaveServerAsVisitorParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new bu(qChatLeaveServerAsVisitorParam.getServerIds()));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("leaveAsVisitor with invalid param: " + qChatLeaveServerAsVisitorParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> leaveServer(QChatLeaveServerParam qChatLeaveServerParam) {
        a((com.netease.nimlib.biz.d.a) new bv(qChatLeaveServerParam.getServerId().longValue()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatServerMarkReadResult> markRead(@NonNull QChatServerMarkReadParam qChatServerMarkReadParam) {
        a((com.netease.nimlib.biz.d.a) new cp(qChatServerMarkReadParam.getServerIds()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> rejectServerApply(QChatRejectServerApplyParam qChatRejectServerApplyParam) {
        Long requestId = qChatRejectServerApplyParam.getRequestId();
        if (requestId == null) {
            a(b(), 414);
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, requestId.longValue());
        a((com.netease.nimlib.biz.d.a) new cb(qChatRejectServerApplyParam.getServerId().longValue(), qChatRejectServerApplyParam.getAccid(), qChatRejectServerApplyParam.getPostscript(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> rejectServerInvite(QChatRejectServerInviteParam qChatRejectServerInviteParam) {
        Long requestId = qChatRejectServerInviteParam.getRequestId();
        if (requestId == null) {
            a(b(), 414);
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, requestId.longValue());
        a((com.netease.nimlib.biz.d.a) new cc(qChatRejectServerInviteParam.getServerId().longValue(), qChatRejectServerInviteParam.getAccid(), qChatRejectServerInviteParam.getPostscript(), cVar));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatSearchServerByPageResult> searchServerByPage(@NonNull QChatSearchServerByPageParam qChatSearchServerByPageParam) {
        if (qChatSearchServerByPageParam != null && qChatSearchServerByPageParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new cm(com.netease.nimlib.qchat.d.a.a(qChatSearchServerByPageParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("searchServerByPage with invalid param: " + qChatSearchServerByPageParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatSearchServerMemberByPageResult> searchServerMemberByPage(@NonNull QChatSearchServerMemberByPageParam qChatSearchServerMemberByPageParam) {
        if (qChatSearchServerMemberByPageParam != null && qChatSearchServerMemberByPageParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new cl(com.netease.nimlib.qchat.d.a.a(qChatSearchServerMemberByPageParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("searchServerMemberByPage with invalid param: " + qChatSearchServerMemberByPageParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatSubscribeAllChannelResult> subscribeAllChannel(@NonNull QChatSubscribeAllChannelParam qChatSubscribeAllChannelParam) {
        int i;
        if (qChatSubscribeAllChannelParam == null || !qChatSubscribeAllChannelParam.isValid()) {
            a(b(), 414);
            com.netease.nimlib.log.b.h("subscribeAllChannel with invalid param: " + qChatSubscribeAllChannelParam);
            return null;
        }
        if (!com.netease.nimlib.c.f().qchatAutoSubscribe || ((i = AnonymousClass1.f16504a[qChatSubscribeAllChannelParam.getType().ordinal()]) != 1 && i != 2 && i != 3 && i != 4)) {
            a((com.netease.nimlib.biz.d.a) new cq(qChatSubscribeAllChannelParam.getType(), qChatSubscribeAllChannelParam.getServerIds()));
            return null;
        }
        b().a(403).o();
        com.netease.nimlib.log.b.h(String.format("subscribe server failed, manual subscribe is not allowed in auto subscribe mode. type: %s, server amount: %s", qChatSubscribeAllChannelParam.getType(), Integer.valueOf(com.netease.nimlib.o.f.e(qChatSubscribeAllChannelParam.getServerIds()))));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatSubscribeServerAsVisitorResult> subscribeAsVisitor(QChatSubscribeServerAsVisitorParam qChatSubscribeServerAsVisitorParam) {
        if (qChatSubscribeServerAsVisitorParam != null && qChatSubscribeServerAsVisitorParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new cv(qChatSubscribeServerAsVisitorParam.getOperateType(), qChatSubscribeServerAsVisitorParam.getServerIds()));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("subscribeAsVisitor with invalid param: " + qChatSubscribeServerAsVisitorParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatSubscribeServerResult> subscribeServer(QChatSubscribeServerParam qChatSubscribeServerParam) {
        int i;
        if (qChatSubscribeServerParam == null) {
            a(b(), 414);
            return null;
        }
        if (!com.netease.nimlib.c.f().qchatAutoSubscribe || ((i = AnonymousClass1.f16504a[qChatSubscribeServerParam.getType().ordinal()]) != 1 && i != 2 && i != 3 && i != 4)) {
            a((com.netease.nimlib.biz.d.a) new cw(qChatSubscribeServerParam.getType(), qChatSubscribeServerParam.getOperateType(), qChatSubscribeServerParam.getServerIds()));
            return null;
        }
        b().a(403).o();
        com.netease.nimlib.log.b.h(String.format("subscribe server failed, manual subscribe is not allowed in auto subscribe mode. type: %s, operateType: %s, server amount: %s", qChatSubscribeServerParam.getType(), qChatSubscribeServerParam.getOperateType(), Integer.valueOf(com.netease.nimlib.o.f.e(qChatSubscribeServerParam.getServerIds()))));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> unbanServerMember(QChatUnbanServerMemberParam qChatUnbanServerMemberParam) {
        if (qChatUnbanServerMemberParam != null && qChatUnbanServerMemberParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new dp(com.netease.nimlib.qchat.d.a.a(qChatUnbanServerMemberParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("unbanServerMember with invalid param: " + qChatUnbanServerMemberParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatUpdateMyMemberInfoResult> updateMyMemberInfo(QChatUpdateMyMemberInfoParam qChatUpdateMyMemberInfoParam) {
        a((com.netease.nimlib.biz.d.a) new dm(qChatUpdateMyMemberInfoParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatUpdateMyMemberInfoParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatUpdateServerResult> updateServer(QChatUpdateServerParam qChatUpdateServerParam) {
        a((com.netease.nimlib.biz.d.a) new dr(qChatUpdateServerParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatUpdateServerParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<QChatUpdateServerMemberInfoResult> updateServerMemberInfo(QChatUpdateServerMemberInfoParam qChatUpdateServerMemberInfoParam) {
        a((com.netease.nimlib.biz.d.a) new dq(qChatUpdateServerMemberInfoParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatUpdateServerMemberInfoParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatServerService
    public InvocationFuture<Void> updateUserServerPushConfig(QChatUpdateUserServerPushConfigParam qChatUpdateUserServerPushConfigParam) {
        if (qChatUpdateUserServerPushConfigParam != null && qChatUpdateUserServerPushConfigParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new dv(com.netease.nimlib.qchat.d.a.a(qChatUpdateUserServerPushConfigParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("updateUserServerPushConfig with invalid param: " + qChatUpdateUserServerPushConfigParam);
        return null;
    }
}
