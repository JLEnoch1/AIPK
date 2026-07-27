package com.netease.nimlib.sdk.qchat;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;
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
@NIMService("圈组身份组服务")
public interface QChatRoleService {
    InvocationFuture<QChatAddChannelCategoryMemberRoleResult> addChannelCategoryMemberRole(QChatAddChannelCategoryMemberRoleParam qChatAddChannelCategoryMemberRoleParam);

    InvocationFuture<QChatAddChannelCategoryRoleResult> addChannelCategoryRole(QChatAddChannelCategoryRoleParam qChatAddChannelCategoryRoleParam);

    InvocationFuture<QChatAddChannelRoleResult> addChannelRole(QChatAddChannelRoleParam qChatAddChannelRoleParam);

    InvocationFuture<QChatAddMemberRoleResult> addMemberRole(QChatAddMemberRoleParam qChatAddMemberRoleParam);

    InvocationFuture<QChatAddMembersToServerRoleResult> addMembersToServerRole(QChatAddMembersToServerRoleParam qChatAddMembersToServerRoleParam);

    InvocationFuture<QChatCheckPermissionResult> checkPermission(QChatCheckPermissionParam qChatCheckPermissionParam);

    InvocationFuture<QChatCheckPermissionsResult> checkPermissions(QChatCheckPermissionsParam qChatCheckPermissionsParam);

    InvocationFuture<QChatCreateServerRoleResult> createServerRole(QChatCreateServerRoleParam qChatCreateServerRoleParam);

    InvocationFuture<Void> deleteServerRole(QChatDeleteServerRoleParam qChatDeleteServerRoleParam);

    InvocationFuture<QChatGetChannelCategoryMemberRolesResult> getChannelCategoryMemberRoles(QChatGetChannelCategoryMemberRolesParam qChatGetChannelCategoryMemberRolesParam);

    InvocationFuture<QChatGetChannelCategoryRolesResult> getChannelCategoryRoles(QChatGetChannelCategoryRolesParam qChatGetChannelCategoryRolesParam);

    InvocationFuture<QChatGetChannelRolesResult> getChannelRoles(QChatGetChannelRolesParam qChatGetChannelRolesParam);

    InvocationFuture<QChatGetExistingAccidsInServerRoleResult> getExistingAccidsInServerRole(QChatGetExistingAccidsInServerRoleParam qChatGetExistingAccidsInServerRoleParam);

    InvocationFuture<QChatGetExistingAccidsOfMemberRolesResult> getExistingAccidsOfMemberRoles(QChatGetExistingAccidsOfMemberRolesParam qChatGetExistingAccidsOfMemberRolesParam);

    InvocationFuture<QChatGetExistingChannelRolesByServerRoleIdsResult> getExistingChannelRolesByServerRoleIds(QChatGetExistingChannelRolesByServerRoleIdsParam qChatGetExistingChannelRolesByServerRoleIdsParam);

    InvocationFuture<QChatGetExistingServerRolesByAccidsResult> getExistingServerRolesByAccids(QChatGetExistingServerRolesByAccidsParam qChatGetExistingServerRolesByAccidsParam);

    InvocationFuture<QChatGetMemberRolesResult> getMemberRoles(QChatGetMemberRolesParam qChatGetMemberRolesParam);

    InvocationFuture<QChatGetMembersFromServerRoleResult> getMembersFromServerRole(QChatGetMembersFromServerRoleParam qChatGetMembersFromServerRoleParam);

    InvocationFuture<QChatGetServerRolesResult> getServerRoles(QChatGetServerRolesParam qChatGetServerRolesParam);

    InvocationFuture<QChatGetServerRolesByAccidResult> getServerRolesByAccid(QChatGetServerRolesByAccidParam qChatGetServerRolesByAccidParam);

    InvocationFuture<Void> removeChannelCategoryMemberRole(QChatRemoveChannelCategoryMemberRoleParam qChatRemoveChannelCategoryMemberRoleParam);

    InvocationFuture<Void> removeChannelCategoryRole(QChatRemoveChannelCategoryRoleParam qChatRemoveChannelCategoryRoleParam);

    InvocationFuture<Void> removeChannelRole(QChatRemoveChannelRoleParam qChatRemoveChannelRoleParam);

    InvocationFuture<Void> removeMemberRole(QChatRemoveMemberRoleParam qChatRemoveMemberRoleParam);

    InvocationFuture<QChatRemoveMembersFromServerRoleResult> removeMembersFromServerRole(QChatRemoveMembersFromServerRoleParam qChatRemoveMembersFromServerRoleParam);

    InvocationFuture<QChatUpdateChannelCategoryMemberRoleResult> updateChannelCategoryMemberRole(QChatUpdateChannelCategoryMemberRoleParam qChatUpdateChannelCategoryMemberRoleParam);

    InvocationFuture<QChatUpdateChannelCategoryRoleResult> updateChannelCategoryRole(QChatUpdateChannelCategoryRoleParam qChatUpdateChannelCategoryRoleParam);

    InvocationFuture<QChatUpdateChannelRoleResult> updateChannelRole(QChatUpdateChannelRoleParam qChatUpdateChannelRoleParam);

    InvocationFuture<QChatUpdateMemberRoleResult> updateMemberRole(QChatUpdateMemberRoleParam qChatUpdateMemberRoleParam);

    InvocationFuture<QChatUpdateServerRoleResult> updateServerRole(QChatUpdateServerRoleParam qChatUpdateServerRoleParam);

    InvocationFuture<QChatUpdateServerRolePrioritiesResult> updateServerRolePriorities(QChatUpdateServerRolePrioritiesParam qChatUpdateServerRolePrioritiesParam);
}
