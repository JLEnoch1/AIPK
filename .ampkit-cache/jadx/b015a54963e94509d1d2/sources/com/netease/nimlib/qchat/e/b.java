package com.netease.nimlib.qchat.e;

import androidx.annotation.NonNull;
import com.netease.nimlib.qchat.d.b.aa;
import com.netease.nimlib.qchat.d.b.ab;
import com.netease.nimlib.qchat.d.b.ac;
import com.netease.nimlib.qchat.d.b.ad;
import com.netease.nimlib.qchat.d.b.ae;
import com.netease.nimlib.qchat.d.b.ah;
import com.netease.nimlib.qchat.d.b.aj;
import com.netease.nimlib.qchat.d.b.ak;
import com.netease.nimlib.qchat.d.b.al;
import com.netease.nimlib.qchat.d.b.ap;
import com.netease.nimlib.qchat.d.b.aq;
import com.netease.nimlib.qchat.d.b.bo;
import com.netease.nimlib.qchat.d.b.bp;
import com.netease.nimlib.qchat.d.b.ci;
import com.netease.nimlib.qchat.d.b.cj;
import com.netease.nimlib.qchat.d.b.cs;
import com.netease.nimlib.qchat.d.b.ct;
import com.netease.nimlib.qchat.d.b.cz;
import com.netease.nimlib.qchat.d.b.da;
import com.netease.nimlib.qchat.d.b.db;
import com.netease.nimlib.qchat.d.b.dc;
import com.netease.nimlib.qchat.d.b.dd;
import com.netease.nimlib.qchat.d.b.df;
import com.netease.nimlib.qchat.d.b.dh;
import com.netease.nimlib.qchat.d.b.dv;
import com.netease.nimlib.qchat.d.b.m;
import com.netease.nimlib.qchat.d.b.n;
import com.netease.nimlib.qchat.d.b.q;
import com.netease.nimlib.qchat.d.b.r;
import com.netease.nimlib.qchat.d.b.x;
import com.netease.nimlib.qchat.d.b.y;
import com.netease.nimlib.qchat.d.b.z;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.qchat.QChatChannelService;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.param.QChatCreateChannelCategoryParam;
import com.netease.nimlib.sdk.qchat.param.QChatCreateChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatDeleteChannelCategoryParam;
import com.netease.nimlib.sdk.qchat.param.QChatDeleteChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelBlackWhiteMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelBlackWhiteRolesByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoriesByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoriesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoryBlackWhiteMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoryBlackWhiteRolesByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelMembersByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelUnreadInfosParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelsByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelsInCategoryByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelBlackWhiteMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelBlackWhiteRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelCategoryBlackWhiteMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelCategoryBlackWhiteRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetUserChannelCategoryPushConfigsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetUserChannelPushConfigsParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchChannelByPageParam;
import com.netease.nimlib.sdk.qchat.param.QChatSearchChannelMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeChannelAsVisitorParam;
import com.netease.nimlib.sdk.qchat.param.QChatSubscribeChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateCategoryInfoOfChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelBlackWhiteMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelBlackWhiteRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelCategoryBlackWhiteMembersParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelCategoryBlackWhiteRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelCategoryParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateUserChannelCategoryPushConfigParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateUserChannelPushConfigParam;
import com.netease.nimlib.sdk.qchat.result.QChatCreateChannelCategoryResult;
import com.netease.nimlib.sdk.qchat.result.QChatCreateChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelBlackWhiteRolesByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoriesByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoriesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryBlackWhiteMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryBlackWhiteRolesByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelMembersByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelUnreadInfosResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsInCategoryByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelBlackWhiteRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelCategoryBlackWhiteMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelCategoryBlackWhiteRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetUserPushConfigsResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelByPageResult;
import com.netease.nimlib.sdk.qchat.result.QChatSearchChannelMembersResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelAsVisitorResult;
import com.netease.nimlib.sdk.qchat.result.QChatSubscribeChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateCategoryInfoOfChannelResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelCategoryResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelResult;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a implements QChatChannelService {

    /* JADX INFO: renamed from: com.netease.nimlib.qchat.e.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16494a;

        static {
            int[] iArr = new int[QChatSubscribeType.values().length];
            f16494a = iArr;
            try {
                iArr[QChatSubscribeType.CHANNEL_MSG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16494a[QChatSubscribeType.CHANNEL_MSG_UNREAD_COUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16494a[QChatSubscribeType.CHANNEL_MSG_UNREAD_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16494a[QChatSubscribeType.SERVER_MSG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatCreateChannelResult> createChannel(QChatCreateChannelParam qChatCreateChannelParam) {
        a((com.netease.nimlib.biz.d.a) new n(qChatCreateChannelParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatCreateChannelParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatCreateChannelCategoryResult> createChannelCategory(QChatCreateChannelCategoryParam qChatCreateChannelCategoryParam) {
        a((com.netease.nimlib.biz.d.a) new m(null, com.netease.nimlib.qchat.d.a.a(qChatCreateChannelCategoryParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> deleteChannel(QChatDeleteChannelParam qChatDeleteChannelParam) {
        a((com.netease.nimlib.biz.d.a) new r(qChatDeleteChannelParam.getChannelId().longValue()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> deleteChannelCategory(QChatDeleteChannelCategoryParam qChatDeleteChannelCategoryParam) {
        a((com.netease.nimlib.biz.d.a) new q(qChatDeleteChannelCategoryParam.getCategoryId().longValue()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelBlackWhiteMembersByPageResult> getChannelBlackWhiteMembersByPage(QChatGetChannelBlackWhiteMembersByPageParam qChatGetChannelBlackWhiteMembersByPageParam) {
        if (qChatGetChannelBlackWhiteMembersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelBlackWhiteMembersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new x(qChatGetChannelBlackWhiteMembersByPageParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelBlackWhiteRolesByPageResult> getChannelBlackWhiteRolesByPage(QChatGetChannelBlackWhiteRolesByPageParam qChatGetChannelBlackWhiteRolesByPageParam) {
        if (qChatGetChannelBlackWhiteRolesByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelBlackWhiteRolesByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new z(qChatGetChannelBlackWhiteRolesByPageParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelCategoriesResult> getChannelCategories(QChatGetChannelCategoriesParam qChatGetChannelCategoriesParam) {
        a((com.netease.nimlib.biz.d.a) new ac(qChatGetChannelCategoriesParam.getCategoryIds()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelCategoriesByPageResult> getChannelCategoriesByPage(QChatGetChannelCategoriesByPageParam qChatGetChannelCategoriesByPageParam) {
        if (qChatGetChannelCategoriesByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelCategoriesByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ab(com.netease.nimlib.qchat.d.a.a(qChatGetChannelCategoriesByPageParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelCategoryBlackWhiteMembersByPageResult> getChannelCategoryBlackWhiteMembersByPage(QChatGetChannelCategoryBlackWhiteMembersByPageParam qChatGetChannelCategoryBlackWhiteMembersByPageParam) {
        if (qChatGetChannelCategoryBlackWhiteMembersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelCategoryBlackWhiteMembersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ad(com.netease.nimlib.qchat.d.a.a(qChatGetChannelCategoryBlackWhiteMembersByPageParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelCategoryBlackWhiteRolesByPageResult> getChannelCategoryBlackWhiteRolesByPage(QChatGetChannelCategoryBlackWhiteRolesByPageParam qChatGetChannelCategoryBlackWhiteRolesByPageParam) {
        if (qChatGetChannelCategoryBlackWhiteRolesByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelCategoryBlackWhiteRolesByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ae(com.netease.nimlib.qchat.d.a.a(qChatGetChannelCategoryBlackWhiteRolesByPageParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelMembersByPageResult> getChannelMembersByPage(QChatGetChannelMembersByPageParam qChatGetChannelMembersByPageParam) {
        if (qChatGetChannelMembersByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelMembersByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ah(qChatGetChannelMembersByPageParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelUnreadInfosResult> getChannelUnreadInfos(QChatGetChannelUnreadInfosParam qChatGetChannelUnreadInfosParam) {
        a((com.netease.nimlib.biz.d.a) new bo(qChatGetChannelUnreadInfosParam.getChannelIdInfos()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelsResult> getChannels(QChatGetChannelsParam qChatGetChannelsParam) {
        a((com.netease.nimlib.biz.d.a) new al(qChatGetChannelsParam.getChannelIds()));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelsByPageResult> getChannelsByPage(QChatGetChannelsByPageParam qChatGetChannelsByPageParam) {
        if (qChatGetChannelsByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelsByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new aj(qChatGetChannelsByPageParam.getServerId().longValue(), qChatGetChannelsByPageParam.getTimeTag().longValue(), qChatGetChannelsByPageParam.getLimit()));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetChannelsInCategoryByPageResult> getChannelsInCategoryByPage(QChatGetChannelsInCategoryByPageParam qChatGetChannelsInCategoryByPageParam) {
        if (qChatGetChannelsInCategoryByPageParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelsInCategoryByPageParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ak(com.netease.nimlib.qchat.d.a.a(qChatGetChannelsInCategoryByPageParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetExistingChannelBlackWhiteMembersResult> getExistingChannelBlackWhiteMembers(QChatGetExistingChannelBlackWhiteMembersParam qChatGetExistingChannelBlackWhiteMembersParam) {
        a((com.netease.nimlib.biz.d.a) new y(qChatGetExistingChannelBlackWhiteMembersParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetExistingChannelBlackWhiteRolesResult> getExistingChannelBlackWhiteRoles(QChatGetExistingChannelBlackWhiteRolesParam qChatGetExistingChannelBlackWhiteRolesParam) {
        a((com.netease.nimlib.biz.d.a) new aa(qChatGetExistingChannelBlackWhiteRolesParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetExistingChannelCategoryBlackWhiteMembersResult> getExistingChannelCategoryBlackWhiteMembers(QChatGetExistingChannelCategoryBlackWhiteMembersParam qChatGetExistingChannelCategoryBlackWhiteMembersParam) {
        a((com.netease.nimlib.biz.d.a) new ap(com.netease.nimlib.qchat.d.a.a(qChatGetExistingChannelCategoryBlackWhiteMembersParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetExistingChannelCategoryBlackWhiteRolesResult> getExistingChannelCategoryBlackWhiteRoles(QChatGetExistingChannelCategoryBlackWhiteRolesParam qChatGetExistingChannelCategoryBlackWhiteRolesParam) {
        a((com.netease.nimlib.biz.d.a) new aq(com.netease.nimlib.qchat.d.a.a(qChatGetExistingChannelCategoryBlackWhiteRolesParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetUserPushConfigsResult> getUserChannelCategoryPushConfigs(QChatGetUserChannelCategoryPushConfigsParam qChatGetUserChannelCategoryPushConfigsParam) {
        a((com.netease.nimlib.biz.d.a) new bp(com.netease.nimlib.qchat.d.a.a(qChatGetUserChannelCategoryPushConfigsParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatGetUserPushConfigsResult> getUserChannelPushConfigs(QChatGetUserChannelPushConfigsParam qChatGetUserChannelPushConfigsParam) {
        a((com.netease.nimlib.biz.d.a) new bp(com.netease.nimlib.qchat.d.a.a(qChatGetUserChannelPushConfigsParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatSearchChannelByPageResult> searchChannelByPage(QChatSearchChannelByPageParam qChatSearchChannelByPageParam) {
        if (qChatSearchChannelByPageParam != null && qChatSearchChannelByPageParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new cj(com.netease.nimlib.qchat.d.a.a(qChatSearchChannelByPageParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("searchChannelByPage with invalid param: " + qChatSearchChannelByPageParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatSearchChannelMembersResult> searchChannelMembers(@NonNull QChatSearchChannelMembersParam qChatSearchChannelMembersParam) {
        if (qChatSearchChannelMembersParam != null && qChatSearchChannelMembersParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new ci(com.netease.nimlib.qchat.d.a.a(qChatSearchChannelMembersParam)));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("searchChannelMembers with invalid param: " + qChatSearchChannelMembersParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatSubscribeChannelAsVisitorResult> subscribeAsVisitor(QChatSubscribeChannelAsVisitorParam qChatSubscribeChannelAsVisitorParam) {
        if (qChatSubscribeChannelAsVisitorParam != null && qChatSubscribeChannelAsVisitorParam.isValid()) {
            a((com.netease.nimlib.biz.d.a) new cs(qChatSubscribeChannelAsVisitorParam.getOperateType(), qChatSubscribeChannelAsVisitorParam.getChannelIdInfos()));
            return null;
        }
        a(b(), 414);
        com.netease.nimlib.log.c.b.a.N("subscribeAsVisitor with invalid param: " + qChatSubscribeChannelAsVisitorParam);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatSubscribeChannelResult> subscribeChannel(QChatSubscribeChannelParam qChatSubscribeChannelParam) {
        int i;
        if (qChatSubscribeChannelParam == null) {
            a(b(), 414);
            return null;
        }
        if (!com.netease.nimlib.c.f().qchatAutoSubscribe || ((i = AnonymousClass1.f16494a[qChatSubscribeChannelParam.getType().ordinal()]) != 1 && i != 2 && i != 3 && i != 4)) {
            a((com.netease.nimlib.biz.d.a) new ct(qChatSubscribeChannelParam.getType(), qChatSubscribeChannelParam.getOperateType(), qChatSubscribeChannelParam.getChannelIdInfos()));
            return null;
        }
        b().a(403).o();
        com.netease.nimlib.log.b.h(String.format("subscribe channel failed, manual subscribe is not allowed in auto subscribe mode. type: %s, operateType: %s, channel amount: %s", qChatSubscribeChannelParam.getType(), qChatSubscribeChannelParam.getOperateType(), Integer.valueOf(com.netease.nimlib.o.f.e(qChatSubscribeChannelParam.getChannelIdInfos()))));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatUpdateCategoryInfoOfChannelResult> updateCategoryInfoOfChannel(QChatUpdateCategoryInfoOfChannelParam qChatUpdateCategoryInfoOfChannelParam) {
        a((com.netease.nimlib.biz.d.a) new cz(com.netease.nimlib.qchat.d.a.a(qChatUpdateCategoryInfoOfChannelParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatUpdateChannelResult> updateChannel(QChatUpdateChannelParam qChatUpdateChannelParam) {
        a(qChatUpdateChannelParam.getChannelId().longValue(), new dh(qChatUpdateChannelParam.getAntiSpamConfig(), com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateChannelBlackWhiteMembers(QChatUpdateChannelBlackWhiteMembersParam qChatUpdateChannelBlackWhiteMembersParam) {
        a((com.netease.nimlib.biz.d.a) new da(qChatUpdateChannelBlackWhiteMembersParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateChannelBlackWhiteRoles(QChatUpdateChannelBlackWhiteRolesParam qChatUpdateChannelBlackWhiteRolesParam) {
        a((com.netease.nimlib.biz.d.a) new db(qChatUpdateChannelBlackWhiteRolesParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<QChatUpdateChannelCategoryResult> updateChannelCategory(QChatUpdateChannelCategoryParam qChatUpdateChannelCategoryParam) {
        a((com.netease.nimlib.biz.d.a) new df(null, com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelCategoryParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateChannelCategoryBlackWhiteMembers(QChatUpdateChannelCategoryBlackWhiteMembersParam qChatUpdateChannelCategoryBlackWhiteMembersParam) {
        a((com.netease.nimlib.biz.d.a) new dc(com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelCategoryBlackWhiteMembersParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateChannelCategoryBlackWhiteRoles(QChatUpdateChannelCategoryBlackWhiteRolesParam qChatUpdateChannelCategoryBlackWhiteRolesParam) {
        a((com.netease.nimlib.biz.d.a) new dd(com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelCategoryBlackWhiteRolesParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateUserChannelCategoryPushConfig(QChatUpdateUserChannelCategoryPushConfigParam qChatUpdateUserChannelCategoryPushConfigParam) {
        a((com.netease.nimlib.biz.d.a) new dv(com.netease.nimlib.qchat.d.a.a(qChatUpdateUserChannelCategoryPushConfigParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatChannelService
    public InvocationFuture<Void> updateUserChannelPushConfig(QChatUpdateUserChannelPushConfigParam qChatUpdateUserChannelPushConfigParam) {
        a((com.netease.nimlib.biz.d.a) new dv(com.netease.nimlib.qchat.d.a.a(qChatUpdateUserChannelPushConfigParam)));
        return null;
    }
}
