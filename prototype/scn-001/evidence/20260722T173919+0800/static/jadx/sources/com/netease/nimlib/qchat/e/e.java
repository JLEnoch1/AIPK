package com.netease.nimlib.qchat.e;

import com.netease.nimlib.qchat.d.b.af;
import com.netease.nimlib.qchat.d.b.ag;
import com.netease.nimlib.qchat.d.b.ai;
import com.netease.nimlib.qchat.d.b.an;
import com.netease.nimlib.qchat.d.b.ao;
import com.netease.nimlib.qchat.d.b.ar;
import com.netease.nimlib.qchat.d.b.as;
import com.netease.nimlib.qchat.d.b.aw;
import com.netease.nimlib.qchat.d.b.ax;
import com.netease.nimlib.qchat.d.b.bj;
import com.netease.nimlib.qchat.d.b.bk;
import com.netease.nimlib.qchat.d.b.cd;
import com.netease.nimlib.qchat.d.b.ce;
import com.netease.nimlib.qchat.d.b.cf;
import com.netease.nimlib.qchat.d.b.cg;
import com.netease.nimlib.qchat.d.b.ch;
import com.netease.nimlib.qchat.d.b.de;
import com.netease.nimlib.qchat.d.b.dg;
import com.netease.nimlib.qchat.d.b.di;
import com.netease.nimlib.qchat.d.b.dk;
import com.netease.nimlib.qchat.d.b.ds;
import com.netease.nimlib.qchat.d.b.dt;
import com.netease.nimlib.qchat.d.b.k;
import com.netease.nimlib.qchat.d.b.l;
import com.netease.nimlib.qchat.d.b.p;
import com.netease.nimlib.qchat.d.b.t;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.qchat.QChatRoleService;
import com.netease.nimlib.sdk.qchat.enums.QChatRoleType;
import com.netease.nimlib.sdk.qchat.param.QChatAddChannelCategoryMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatAddChannelCategoryRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatAddChannelRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatAddMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatAddMembersToServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatCheckPermissionParam;
import com.netease.nimlib.sdk.qchat.param.QChatCheckPermissionsParam;
import com.netease.nimlib.sdk.qchat.param.QChatCreateServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatDeleteServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoryMemberRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelCategoryRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetChannelRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingAccidsInServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingAccidsOfMemberRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingChannelRolesByServerRoleIdsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetExistingServerRolesByAccidsParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMemberRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetMembersFromServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServerRolesByAccidParam;
import com.netease.nimlib.sdk.qchat.param.QChatGetServerRolesParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelCategoryMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelCategoryRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveChannelRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatRemoveMembersFromServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelCategoryMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelCategoryRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateChannelRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateMemberRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerRoleParam;
import com.netease.nimlib.sdk.qchat.param.QChatUpdateServerRolePrioritiesParam;
import com.netease.nimlib.sdk.qchat.result.QChatAddChannelCategoryMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddChannelCategoryRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddChannelRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatAddMembersToServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionResult;
import com.netease.nimlib.sdk.qchat.result.QChatCheckPermissionsResult;
import com.netease.nimlib.sdk.qchat.result.QChatCreateServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryMemberRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelCategoryRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetChannelRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsInServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingAccidsOfMemberRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingChannelRolesByServerRoleIdsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetExistingServerRolesByAccidsResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMemberRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetMembersFromServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesByAccidResult;
import com.netease.nimlib.sdk.qchat.result.QChatGetServerRolesResult;
import com.netease.nimlib.sdk.qchat.result.QChatRemoveMembersFromServerRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelCategoryMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelCategoryRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateChannelRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateMemberRoleResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRolePrioritiesResult;
import com.netease.nimlib.sdk.qchat.result.QChatUpdateServerRoleResult;

/* JADX INFO: loaded from: classes4.dex */
public class e extends a implements QChatRoleService {
    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatAddChannelCategoryMemberRoleResult> addChannelCategoryMemberRole(QChatAddChannelCategoryMemberRoleParam qChatAddChannelCategoryMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.c(com.netease.nimlib.qchat.d.a.a(qChatAddChannelCategoryMemberRoleParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatAddChannelCategoryRoleResult> addChannelCategoryRole(QChatAddChannelCategoryRoleParam qChatAddChannelCategoryRoleParam) {
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.d(com.netease.nimlib.qchat.d.a.a(qChatAddChannelCategoryRoleParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatAddChannelRoleResult> addChannelRole(QChatAddChannelRoleParam qChatAddChannelRoleParam) {
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.e(qChatAddChannelRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatAddMemberRoleResult> addMemberRole(QChatAddMemberRoleParam qChatAddMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.f(qChatAddMemberRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatAddMembersToServerRoleResult> addMembersToServerRole(QChatAddMembersToServerRoleParam qChatAddMembersToServerRoleParam) {
        a((com.netease.nimlib.biz.d.a) new com.netease.nimlib.qchat.d.b.g(qChatAddMembersToServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatCheckPermissionResult> checkPermission(QChatCheckPermissionParam qChatCheckPermissionParam) {
        a((com.netease.nimlib.biz.d.a) new k(com.netease.nimlib.qchat.d.a.a(qChatCheckPermissionParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatCheckPermissionsResult> checkPermissions(QChatCheckPermissionsParam qChatCheckPermissionsParam) {
        a((com.netease.nimlib.biz.d.a) new l(com.netease.nimlib.qchat.d.a.a(qChatCheckPermissionsParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatCreateServerRoleResult> createServerRole(QChatCreateServerRoleParam qChatCreateServerRoleParam) {
        if (qChatCreateServerRoleParam.getType().getValue() < QChatRoleType.CUSTOM.getValue()) {
            b().a(414).o();
            return null;
        }
        a((com.netease.nimlib.biz.d.a) new p(qChatCreateServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<Void> deleteServerRole(QChatDeleteServerRoleParam qChatDeleteServerRoleParam) {
        a((com.netease.nimlib.biz.d.a) new t(qChatDeleteServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetChannelCategoryMemberRolesResult> getChannelCategoryMemberRoles(QChatGetChannelCategoryMemberRolesParam qChatGetChannelCategoryMemberRolesParam) {
        if (qChatGetChannelCategoryMemberRolesParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelCategoryMemberRolesParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new af(com.netease.nimlib.qchat.d.a.a(qChatGetChannelCategoryMemberRolesParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetChannelCategoryRolesResult> getChannelCategoryRoles(QChatGetChannelCategoryRolesParam qChatGetChannelCategoryRolesParam) {
        if (qChatGetChannelCategoryRolesParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelCategoryRolesParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ag(com.netease.nimlib.qchat.d.a.a(qChatGetChannelCategoryRolesParam)));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetChannelRolesResult> getChannelRoles(QChatGetChannelRolesParam qChatGetChannelRolesParam) {
        if (qChatGetChannelRolesParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetChannelRolesParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ai(qChatGetChannelRolesParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetExistingAccidsInServerRoleResult> getExistingAccidsInServerRole(QChatGetExistingAccidsInServerRoleParam qChatGetExistingAccidsInServerRoleParam) {
        a((com.netease.nimlib.biz.d.a) new an(qChatGetExistingAccidsInServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetExistingAccidsOfMemberRolesResult> getExistingAccidsOfMemberRoles(QChatGetExistingAccidsOfMemberRolesParam qChatGetExistingAccidsOfMemberRolesParam) {
        a((com.netease.nimlib.biz.d.a) new ao(qChatGetExistingAccidsOfMemberRolesParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetExistingChannelRolesByServerRoleIdsResult> getExistingChannelRolesByServerRoleIds(QChatGetExistingChannelRolesByServerRoleIdsParam qChatGetExistingChannelRolesByServerRoleIdsParam) {
        a((com.netease.nimlib.biz.d.a) new ar(qChatGetExistingChannelRolesByServerRoleIdsParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetExistingServerRolesByAccidsResult> getExistingServerRolesByAccids(QChatGetExistingServerRolesByAccidsParam qChatGetExistingServerRolesByAccidsParam) {
        a((com.netease.nimlib.biz.d.a) new as(qChatGetExistingServerRolesByAccidsParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetMemberRolesResult> getMemberRoles(QChatGetMemberRolesParam qChatGetMemberRolesParam) {
        a((com.netease.nimlib.biz.d.a) new aw(qChatGetMemberRolesParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetMembersFromServerRoleResult> getMembersFromServerRole(QChatGetMembersFromServerRoleParam qChatGetMembersFromServerRoleParam) {
        if (qChatGetMembersFromServerRoleParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetMembersFromServerRoleParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new ax(qChatGetMembersFromServerRoleParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetServerRolesResult> getServerRoles(QChatGetServerRolesParam qChatGetServerRolesParam) {
        if (qChatGetServerRolesParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetServerRolesParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new bk(qChatGetServerRolesParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatGetServerRolesByAccidResult> getServerRolesByAccid(QChatGetServerRolesByAccidParam qChatGetServerRolesByAccidParam) {
        if (qChatGetServerRolesByAccidParam == null) {
            a(b(), 414);
            return null;
        }
        Integer limit = qChatGetServerRolesByAccidParam.getLimit();
        if (limit == null || limit.intValue() >= 0) {
            a((com.netease.nimlib.biz.d.a) new bj(qChatGetServerRolesByAccidParam));
            return null;
        }
        a(b(), 414);
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<Void> removeChannelCategoryMemberRole(QChatRemoveChannelCategoryMemberRoleParam qChatRemoveChannelCategoryMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new cd(qChatRemoveChannelCategoryMemberRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<Void> removeChannelCategoryRole(QChatRemoveChannelCategoryRoleParam qChatRemoveChannelCategoryRoleParam) {
        a((com.netease.nimlib.biz.d.a) new ce(qChatRemoveChannelCategoryRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<Void> removeChannelRole(QChatRemoveChannelRoleParam qChatRemoveChannelRoleParam) {
        a((com.netease.nimlib.biz.d.a) new cf(qChatRemoveChannelRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<Void> removeMemberRole(QChatRemoveMemberRoleParam qChatRemoveMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new cg(qChatRemoveMemberRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatRemoveMembersFromServerRoleResult> removeMembersFromServerRole(QChatRemoveMembersFromServerRoleParam qChatRemoveMembersFromServerRoleParam) {
        a((com.netease.nimlib.biz.d.a) new ch(qChatRemoveMembersFromServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateChannelCategoryMemberRoleResult> updateChannelCategoryMemberRole(QChatUpdateChannelCategoryMemberRoleParam qChatUpdateChannelCategoryMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new de(com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelCategoryMemberRoleParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateChannelCategoryRoleResult> updateChannelCategoryRole(QChatUpdateChannelCategoryRoleParam qChatUpdateChannelCategoryRoleParam) {
        a((com.netease.nimlib.biz.d.a) new dg(com.netease.nimlib.qchat.d.a.a(qChatUpdateChannelCategoryRoleParam)));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateChannelRoleResult> updateChannelRole(QChatUpdateChannelRoleParam qChatUpdateChannelRoleParam) {
        a((com.netease.nimlib.biz.d.a) new di(qChatUpdateChannelRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateMemberRoleResult> updateMemberRole(QChatUpdateMemberRoleParam qChatUpdateMemberRoleParam) {
        a((com.netease.nimlib.biz.d.a) new dk(qChatUpdateMemberRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateServerRoleResult> updateServerRole(QChatUpdateServerRoleParam qChatUpdateServerRoleParam) {
        a((com.netease.nimlib.biz.d.a) new dt(qChatUpdateServerRoleParam));
        return null;
    }

    @Override // com.netease.nimlib.sdk.qchat.QChatRoleService
    public InvocationFuture<QChatUpdateServerRolePrioritiesResult> updateServerRolePriorities(QChatUpdateServerRolePrioritiesParam qChatUpdateServerRolePrioritiesParam) {
        a((com.netease.nimlib.biz.d.a) new ds(qChatUpdateServerRolePrioritiesParam));
        return null;
    }
}
