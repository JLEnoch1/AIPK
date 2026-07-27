package com.netease.nimlib.v2.conversation.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import android.text.TextUtils;
import com.netease.nimlib.c.b.b;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.i.c;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMLastMessage;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageAttachment;
import com.netease.nimlib.sdk.v2.message.attachment.V2NIMMessageNotificationAttachment;
import com.netease.nimlib.sdk.v2.team.model.V2NIMUpdatedTeamInfo;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.q;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import com.netease.nimlib.user.UserInfoDBHelper;
import com.netease.nimlib.v2.b.e;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class V2ConversationDBHelper {
    private static final String FORMAT_DELETE_ALL = "DELETE FROM %s";
    private static final String FORMAT_EQUAL_ONE_COL = "%s=?";
    private static final String FORMAT_IN_ONE_COL = "%s IN (%s)";
    private static final String FORMAT_UPDATE_ONE_COL = "UPDATE %s SET %s=? WHERE %s=?";
    private static final String FORMAT_UPDATE_ONE_COL_ALL = "UPDATE %s SET %s=?";
    private static final String FORMAT_UPDATE_ONE_COL_IN = "UPDATE %s SET %s=? WHERE %s IN (%s)";
    private static final String TAG = "V2ConversationDBHelper";
    private static final int TIMEOUT = 10000;
    private com.netease.nimlib.c.b.b taskExecutor;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper$10, reason: invalid class name */
    static /* synthetic */ class AnonymousClass10 {
        static final /* synthetic */ int[] $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType;

        static {
            int[] iArr = new int[V2NIMConversationType.values().length];
            $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType = iArr;
            try {
                iArr[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static class InstanceHolder {
        private static final V2ConversationDBHelper INSTANCE = new V2ConversationDBHelper();

        private InstanceHolder() {
        }
    }

    private static void clearConversationMessage(String str) {
        String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(str);
        V2NIMConversationType v2NIMConversationTypeConversationType = V2NIMConversationIdUtil.conversationType(str);
        SessionTypeEnum sessionTypeEnum = SessionTypeEnum.None;
        int i = AnonymousClass10.$SwitchMap$com$netease$nimlib$sdk$v2$conversation$enums$V2NIMConversationType[v2NIMConversationTypeConversationType.ordinal()];
        SessionTypeEnum sessionTypeEnum2 = i != 1 ? i != 2 ? i != 3 ? sessionTypeEnum : SessionTypeEnum.SUPER_TEAM : SessionTypeEnum.Team : SessionTypeEnum.P2P;
        if (sessionTypeEnum2 != sessionTypeEnum) {
            MsgDBHelper.clearMessage(strConversationTargetId, sessionTypeEnum2, false);
            MsgDBHelper.deleteRecentContact(strConversationTargetId, sessionTypeEnum2);
            q qVar = new q();
            qVar.a(strConversationTargetId);
            qVar.a(sessionTypeEnum2);
            c.b(qVar);
        }
    }

    private com.netease.nimlib.v2.b.b database() {
        return e.a().e();
    }

    private List<String> fromJsonArray(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
            return arrayList;
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("fromJsonArray error", th);
            return new ArrayList();
        }
    }

    public static V2ConversationDBHelper getInstance() {
        return InstanceHolder.INSTANCE;
    }

    private V2NIMUpdatedTeamInfo getTeamNameFromLastMessage(V2NIMLastMessage v2NIMLastMessage) {
        if (v2NIMLastMessage == null) {
            return null;
        }
        V2NIMMessageAttachment attachment = v2NIMLastMessage.getAttachment();
        if (attachment instanceof V2NIMMessageNotificationAttachment) {
            return ((V2NIMMessageNotificationAttachment) attachment).getUpdatedTeamInfo();
        }
        return null;
    }

    private Cursor rawQuery(String str) {
        return rawQuery(str, null);
    }

    public boolean clear() {
        try {
            database().a(String.format(FORMAT_DELETE_ALL, "conversation"));
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clear error", th);
            return false;
        }
    }

    public boolean clearAllUnreadCount() {
        try {
            database().a(String.format(FORMAT_UPDATE_ONE_COL_ALL, "conversation", "unread_count"), new Integer[]{0});
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearAllUnreadCount error", th);
            return false;
        }
    }

    public void clearAllUnreadCountAsync() {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.8
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.clearAllUnreadCount();
            }
        });
    }

    public boolean clearRemote() {
        try {
            database().a("conversation", String.format(FORMAT_EQUAL_ONE_COL, "is_local"), new String[]{"0"});
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearRemote error", th);
            return false;
        }
    }

    public void clearTask() {
        this.taskExecutor.b();
    }

    public boolean clearUnreadCountByIds(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                String str = String.format(FORMAT_UPDATE_ONE_COL_IN, "conversation", "unread_count", "conversation_id", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Collections.nCopies(list.size(), "?")));
                Object[] objArr = new Object[list.size() + 1];
                objArr[0] = 0;
                int i = 0;
                while (i < list.size()) {
                    int i2 = i + 1;
                    objArr[i2] = list.get(i);
                    i = i2;
                }
                database().a(str, objArr);
                return true;
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(TAG, "clearUnreadCountByIds error", th);
            }
        }
        return false;
    }

    public void clearUnreadCountByIdsAsync(final List<String> list) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.9
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.clearUnreadCountByIds(list);
            }
        });
    }

    public void completeData(com.netease.nimlib.v2.conversation.b.c cVar) {
        V2NIMConversationType type;
        if (cVar == null) {
            return;
        }
        String conversationId = cVar.getConversationId();
        if (TextUtils.isEmpty(conversationId) || (type = cVar.getType()) == null || type == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_UNKNOWN) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.log.c.b.a.d(TAG, "completeData conversationId: " + conversationId);
        String strConversationTargetId = V2NIMConversationIdUtil.conversationTargetId(conversationId);
        if (type == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P) {
            com.netease.nimlib.user.b bVarQueryUserInfo = UserInfoDBHelper.queryUserInfo(strConversationTargetId);
            com.netease.nimlib.friend.b bVarQueryFriend = FriendDBHelper.queryFriend(strConversationTargetId);
            String name = (bVarQueryFriend == null || TextUtils.isEmpty(bVarQueryFriend.getAlias())) ? (bVarQueryUserInfo == null || TextUtils.isEmpty(bVarQueryUserInfo.getName())) ? null : bVarQueryUserInfo.getName() : bVarQueryFriend.getAlias();
            if (TextUtils.isEmpty(name)) {
                if (TextUtils.isEmpty(cVar.getName())) {
                    V2NIMLastMessage lastMessage = cVar.getLastMessage();
                    if (lastMessage == null || TextUtils.isEmpty(lastMessage.getSenderName())) {
                        name = strConversationTargetId;
                    } else {
                        com.netease.nimlib.log.c.b.a.d(TAG, "completeData senderName: " + lastMessage.getSenderName());
                        name = lastMessage.getSenderName();
                    }
                } else {
                    name = cVar.getName();
                }
            }
            cVar.b(name);
            if (bVarQueryUserInfo != null) {
                cVar.c(bVarQueryUserInfo.getAvatar());
                cVar.a(!com.netease.nimlib.user.c.c(strConversationTargetId));
            } else {
                com.netease.nimlib.log.c.b.a.d(TAG, "completeData queryUserInfo is null,conversationId: " + conversationId + ",cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            }
        } else if (type == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM) {
            com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(strConversationTargetId);
            if (cVarQueryTeam == null) {
                V2NIMUpdatedTeamInfo teamNameFromLastMessage = getTeamNameFromLastMessage(cVar.getLastMessage());
                if (teamNameFromLastMessage != null) {
                    String name2 = teamNameFromLastMessage.getName();
                    com.netease.nimlib.log.c.b.a.d(TAG, "completeData teamName: " + name2);
                    if (!TextUtils.isEmpty(name2)) {
                        strConversationTargetId = name2;
                    }
                    cVar.b(strConversationTargetId);
                    cVar.c(teamNameFromLastMessage.getAvatar());
                } else {
                    cVar.b(strConversationTargetId);
                }
                com.netease.nimlib.log.c.b.a.d(TAG, "completeData queryTeam is null,conversationId: " + conversationId + ",cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                return;
            }
            if (!TextUtils.isEmpty(cVarQueryTeam.getName())) {
                strConversationTargetId = cVarQueryTeam.getName();
            }
            cVar.b(strConversationTargetId);
            cVar.c(cVarQueryTeam.getIcon());
            TeamMessageNotifyTypeEnum messageNotifyType = cVarQueryTeam.getMessageNotifyType();
            if (messageNotifyType == null || messageNotifyType == TeamMessageNotifyTypeEnum.All) {
                cVar.a(false);
            } else {
                cVar.a(true);
            }
        } else if (type == V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM) {
            com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(strConversationTargetId);
            if (bVarQuerySuperTeam == null) {
                V2NIMUpdatedTeamInfo teamNameFromLastMessage2 = getTeamNameFromLastMessage(cVar.getLastMessage());
                if (teamNameFromLastMessage2 != null) {
                    String name3 = teamNameFromLastMessage2.getName();
                    com.netease.nimlib.log.c.b.a.d(TAG, "completeData teamName: " + name3);
                    if (!TextUtils.isEmpty(name3)) {
                        strConversationTargetId = name3;
                    }
                    cVar.b(strConversationTargetId);
                    cVar.c(teamNameFromLastMessage2.getAvatar());
                } else {
                    cVar.b(strConversationTargetId);
                }
                cVar.b(strConversationTargetId);
                com.netease.nimlib.log.c.b.a.d(TAG, "completeData querySuperTeam is null,conversationId: " + conversationId + ",cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
                return;
            }
            if (!TextUtils.isEmpty(bVarQuerySuperTeam.getName())) {
                strConversationTargetId = bVarQuerySuperTeam.getName();
            }
            cVar.b(strConversationTargetId);
            cVar.c(bVarQuerySuperTeam.getIcon());
            TeamMessageNotifyTypeEnum messageNotifyType2 = bVarQuerySuperTeam.getMessageNotifyType();
            if (messageNotifyType2 == null || messageNotifyType2 == TeamMessageNotifyTypeEnum.All) {
                cVar.a(false);
            } else {
                cVar.a(true);
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "completeData conversationId: " + conversationId + ",cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void completeDataByFriend(java.lang.String r6, com.netease.nimlib.friend.b r7, boolean r8) {
        /*
            r5 = this;
            if (r7 != 0) goto L3
            return
        L3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "completeDataByFriend oldAlias: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ",newAlias: "
            r0.append(r1)
            java.lang.String r1 = r7.getAlias()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "V2ConversationDBHelper"
            com.netease.nimlib.log.c.b.a.d(r1, r0)
            java.lang.String r0 = r7.getAlias()
            boolean r2 = android.text.TextUtils.equals(r6, r0)
            if (r2 == 0) goto L35
            java.lang.String r6 = "completeDataByFriend oldAlias equals newAlias,return"
            com.netease.nimlib.log.c.b.a.d(r1, r6)
            return
        L35:
            com.netease.nimlib.v2.conversation.cache.a r2 = com.netease.nimlib.v2.conversation.cache.a.a()
            java.lang.String r3 = r7.getAccount()
            com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType r4 = com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P
            java.lang.String r3 = com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil.conversationId(r3, r4)
            com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation r2 = r2.a(r3)
            com.netease.nimlib.v2.conversation.b.c r2 = (com.netease.nimlib.v2.conversation.b.c) r2
            if (r2 != 0) goto L51
            java.lang.String r6 = "completeDataByFriend conversation is null,return"
            com.netease.nimlib.log.c.b.a.d(r1, r6)
            return
        L51:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r3 = 1
            if (r1 != 0) goto L66
            java.lang.String r6 = r2.getName()
            boolean r6 = r0.equals(r6)
            if (r6 != 0) goto L90
            r2.b(r0)
            goto L91
        L66:
            java.lang.String r0 = r2.getName()
            boolean r6 = android.text.TextUtils.equals(r6, r0)
            if (r6 == 0) goto L90
            java.lang.String r6 = r7.getAccount()
            java.lang.String r7 = r7.getAccount()
            com.netease.nimlib.user.b r7 = com.netease.nimlib.user.UserInfoDBHelper.queryUserInfo(r7)
            if (r7 == 0) goto L8c
            java.lang.String r0 = r7.getName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L8c
            java.lang.String r6 = r7.getName()
        L8c:
            r2.b(r6)
            goto L91
        L90:
            r3 = 0
        L91:
            if (r3 == 0) goto L9c
            if (r8 == 0) goto L9c
            java.util.ArrayList r6 = com.netease.nimlib.o.f.a(r2)
            com.netease.nimlib.v2.k.b.b(r6)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.completeDataByFriend(java.lang.String, com.netease.nimlib.friend.b, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void completeDataByFriendNick(java.lang.String r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "completeDataByFriendNick oldAlias: "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ",newAlias: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "V2ConversationDBHelper"
            com.netease.nimlib.log.c.b.a.d(r1, r0)
            boolean r0 = android.text.TextUtils.equals(r5, r6)
            if (r0 == 0) goto L2a
            java.lang.String r4 = "completeDataByFriendNick oldAlias equals newAlias,return"
            com.netease.nimlib.log.c.b.a.d(r1, r4)
            return
        L2a:
            com.netease.nimlib.v2.conversation.cache.a r0 = com.netease.nimlib.v2.conversation.cache.a.a()
            com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType r2 = com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P
            java.lang.String r2 = com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil.conversationId(r4, r2)
            com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation r0 = r0.a(r2)
            com.netease.nimlib.v2.conversation.b.c r0 = (com.netease.nimlib.v2.conversation.b.c) r0
            if (r0 != 0) goto L42
            java.lang.String r4 = "completeDataByFriendNick conversation is null,return"
            com.netease.nimlib.log.c.b.a.d(r1, r4)
            return
        L42:
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            r2 = 1
            if (r1 != 0) goto L57
            java.lang.String r4 = r0.getName()
            boolean r4 = r6.equals(r4)
            if (r4 != 0) goto L79
            r0.b(r6)
            goto L7a
        L57:
            java.lang.String r6 = r0.getName()
            boolean r5 = android.text.TextUtils.equals(r5, r6)
            if (r5 == 0) goto L79
            com.netease.nimlib.user.b r5 = com.netease.nimlib.user.UserInfoDBHelper.queryUserInfo(r4)
            if (r5 == 0) goto L75
            java.lang.String r6 = r5.getName()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L75
            java.lang.String r4 = r5.getName()
        L75:
            r0.b(r4)
            goto L7a
        L79:
            r2 = 0
        L7a:
            if (r2 == 0) goto L85
            if (r7 == 0) goto L85
            java.util.ArrayList r4 = com.netease.nimlib.o.f.a(r0)
            com.netease.nimlib.v2.k.b.b(r4)
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.completeDataByFriendNick(java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public void completeDataBySuperTeam(String str, com.netease.nimlib.superteam.b bVar, boolean z) {
        boolean z2;
        if (bVar == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "completeDataBySuperTeam oldName: " + str + ",newName: " + bVar.getName());
        com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a.a().a(V2NIMConversationIdUtil.conversationId(bVar.getId(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM));
        if (cVar == null) {
            return;
        }
        String name = bVar.getName();
        boolean z3 = false;
        boolean z4 = true;
        if (TextUtils.isEmpty(name)) {
            if (TextUtils.equals(str, cVar.getName())) {
                cVar.b(bVar.getId());
                z2 = true;
            }
            z2 = false;
        } else {
            if ((TextUtils.equals(str, cVar.getName()) && !name.equals(str)) || TextUtils.equals(bVar.getId(), cVar.getName())) {
                cVar.b(name);
                z2 = true;
            }
            z2 = false;
        }
        if (!TextUtils.equals(bVar.getIcon(), cVar.getAvatar())) {
            cVar.c(bVar.getIcon());
            z2 = true;
        }
        boolean zIsMute = cVar.isMute();
        TeamMessageNotifyTypeEnum messageNotifyType = bVar.getMessageNotifyType();
        if (messageNotifyType != null && messageNotifyType != TeamMessageNotifyTypeEnum.All) {
            z3 = true;
        }
        if (zIsMute != z3) {
            cVar.a(z3);
        } else {
            z4 = z2;
        }
        if (z4 && z) {
            com.netease.nimlib.v2.k.b.b(f.a(cVar));
        }
    }

    public void completeDataByTeam(String str, com.netease.nimlib.team.c cVar, boolean z) {
        boolean z2;
        if (cVar == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "completeDataByTeam oldName: " + str + ",newName: " + cVar.getName());
        com.netease.nimlib.v2.conversation.b.c cVar2 = (com.netease.nimlib.v2.conversation.b.c) a.a().a(V2NIMConversationIdUtil.conversationId(cVar.getId(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM));
        if (cVar2 == null) {
            com.netease.nimlib.log.c.b.a.d(TAG, "completeDataByTeam conversation is null,return");
            return;
        }
        String name = cVar.getName();
        boolean z3 = false;
        boolean z4 = true;
        if (TextUtils.isEmpty(name)) {
            if (TextUtils.equals(str, cVar2.getName())) {
                cVar2.b(cVar.getId());
                z2 = true;
            }
            z2 = false;
        } else {
            if ((TextUtils.equals(str, cVar2.getName()) && !name.equals(str)) || TextUtils.equals(cVar.getId(), cVar2.getName())) {
                cVar2.b(name);
                z2 = true;
            }
            z2 = false;
        }
        if (!TextUtils.equals(cVar.getIcon(), cVar2.getAvatar())) {
            cVar2.c(cVar.getIcon());
            z2 = true;
        }
        boolean zIsMute = cVar2.isMute();
        TeamMessageNotifyTypeEnum messageNotifyType = cVar.getMessageNotifyType();
        if (messageNotifyType != null && messageNotifyType != TeamMessageNotifyTypeEnum.All) {
            z3 = true;
        }
        if (zIsMute != z3) {
            cVar2.a(z3);
        } else {
            z4 = z2;
        }
        if (z4 && z) {
            com.netease.nimlib.v2.k.b.b(f.a(cVar2));
        }
    }

    public void completeDataByUser(String str, com.netease.nimlib.user.b bVar, boolean z) {
        com.netease.nimlib.v2.conversation.b.c cVar;
        boolean z2;
        if (bVar == null || (cVar = (com.netease.nimlib.v2.conversation.b.c) a.a().a(V2NIMConversationIdUtil.conversationId(bVar.getAccount(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P))) == null) {
            return;
        }
        String name = bVar.getName();
        boolean z3 = true;
        if (TextUtils.isEmpty(name)) {
            if (TextUtils.equals(str, cVar.getName())) {
                cVar.b(bVar.getAccount());
                z2 = true;
            }
            z2 = false;
        } else {
            if ((TextUtils.equals(str, cVar.getName()) && !name.equals(str)) || TextUtils.equals(bVar.getAccount(), cVar.getName())) {
                cVar.b(name);
                z2 = true;
            }
            z2 = false;
        }
        if (TextUtils.equals(bVar.getAvatar(), cVar.getAvatar())) {
            cVar.c(bVar.getAvatar());
        } else {
            z3 = z2;
        }
        if (z3 && z) {
            com.netease.nimlib.v2.k.b.b(f.a(cVar));
        }
    }

    public boolean deleteConversation(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            database().a("conversation", String.format(FORMAT_EQUAL_ONE_COL, "conversation_id"), new String[]{str});
            if (!z) {
                return true;
            }
            clearConversationMessage(str);
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteConversation error", th);
            return false;
        }
    }

    public void deleteConversationAsync(final String str, final boolean z) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.4
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.deleteConversation(str, z);
            }
        });
    }

    public boolean deleteConversations(List<String> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            try {
                database().a("conversation", String.format(FORMAT_IN_ONE_COL, "conversation_id", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Collections.nCopies(list.size(), "?"))), (String[]) list.toArray(new String[0]));
                if (!z) {
                    return true;
                }
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    clearConversationMessage(it.next());
                }
                return true;
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(TAG, "deleteConversations error", th);
            }
        }
        return false;
    }

    public void deleteConversationsAsync(final List<String> list, final boolean z) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.5
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.deleteConversations(list, z);
            }
        });
    }

    public void executeDBTask(Runnable runnable) {
        if (!this.taskExecutor.c()) {
            this.taskExecutor.a();
        }
        this.taskExecutor.execute(runnable);
    }

    public boolean insertOrReplaceConversation(com.netease.nimlib.v2.conversation.b.c cVar) {
        try {
            com.netease.nimlib.v2.b.b bVarDatabase = database();
            if (bVarDatabase == null || cVar == null) {
                return false;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("conversation_id", cVar.getConversationId());
            contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
            contentValues.put("stick_top", Integer.valueOf(cVar.isStickTop() ? 1 : 0));
            contentValues.put("group_ids", toJsonArray(cVar.getGroupIds()));
            contentValues.put("local_extension", cVar.getLocalExtension());
            contentValues.put("server_extension", cVar.getServerExtension());
            contentValues.put("last_message", cVar.a());
            contentValues.put("last_message_status", Integer.valueOf(cVar.b()));
            contentValues.put("unread_count", Integer.valueOf(cVar.getUnreadCount()));
            contentValues.put("create_time", Long.valueOf(cVar.getCreateTime()));
            contentValues.put("sort_order", Long.valueOf(cVar.getSortOrder()));
            contentValues.put("update_time", Long.valueOf(cVar.getUpdateTime()));
            contentValues.put("is_local", Boolean.valueOf(cVar.d()));
            bVarDatabase.c("conversation", null, contentValues);
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "insertOrReplaceConversation error", th);
            return false;
        }
    }

    public void insertOrReplaceConversationAsync(final com.netease.nimlib.v2.conversation.b.c cVar) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.1
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.insertOrReplaceConversation(cVar);
            }
        });
    }

    public boolean insertOrReplaceConversations(Collection<V2NIMConversation> collection) {
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        com.netease.nimlib.v2.b.b bVar = null;
        try {
            com.netease.nimlib.v2.b.b bVarDatabase = database();
            if (bVarDatabase == null) {
                if (bVarDatabase != null) {
                    try {
                        bVarDatabase.g();
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d(TAG, "insertOrReplaceConversations endTransaction error", th);
                    }
                }
                return false;
            }
            try {
                bVarDatabase.f();
                Iterator<V2NIMConversation> it = collection.iterator();
                while (true) {
                    int i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("conversation_id", cVar.getConversationId());
                    contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
                    if (!cVar.isStickTop()) {
                        i = 0;
                    }
                    contentValues.put("stick_top", Integer.valueOf(i));
                    contentValues.put("group_ids", toJsonArray(cVar.getGroupIds()));
                    contentValues.put("local_extension", cVar.getLocalExtension());
                    contentValues.put("server_extension", cVar.getServerExtension());
                    contentValues.put("last_message", cVar.a());
                    contentValues.put("last_message_status", Integer.valueOf(cVar.b()));
                    contentValues.put("unread_count", Integer.valueOf(cVar.getUnreadCount()));
                    contentValues.put("create_time", Long.valueOf(cVar.getCreateTime()));
                    contentValues.put("sort_order", Long.valueOf(cVar.getSortOrder()));
                    contentValues.put("update_time", Long.valueOf(cVar.getUpdateTime()));
                    contentValues.put("is_local", Boolean.valueOf(cVar.d()));
                    bVarDatabase.c("conversation", null, contentValues);
                }
                bVarDatabase.h();
                try {
                    bVarDatabase.g();
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d(TAG, "insertOrReplaceConversations endTransaction error", th2);
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVarDatabase;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "insertOrReplaceConversations error", th);
                    return false;
                } finally {
                    if (bVar != null) {
                        try {
                            bVar.g();
                        } catch (Throwable th4) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "insertOrReplaceConversations endTransaction error", th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public void insertOrReplaceConversationsAsync(final Collection<V2NIMConversation> collection) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.2
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.insertOrReplaceConversations(collection);
            }
        });
    }

    public List<V2NIMConversation> queryAllConversations() {
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorRawQuery = rawQuery("select conversation_id,type,stick_top,group_ids,local_extension,server_extension,last_message,last_message_status,unread_count,create_time,sort_order,update_time,is_local from conversation");
            if (cursorRawQuery == null) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return arrayList;
            }
            while (cursorRawQuery.moveToNext()) {
                try {
                    com.netease.nimlib.v2.conversation.b.c cVar = new com.netease.nimlib.v2.conversation.b.c();
                    cVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("conversation_id")));
                    cVar.a(V2NIMConversationType.typeOfValue(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("type"))));
                    boolean z = false;
                    cVar.b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("stick_top")) == 1);
                    cVar.a(fromJsonArray(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("group_ids"))));
                    cVar.d(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("local_extension")));
                    cVar.e(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("server_extension")));
                    cVar.a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("last_message")), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("last_message_status")), true);
                    cVar.a(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("unread_count")));
                    cVar.b(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("create_time")));
                    cVar.a(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("sort_order")));
                    cVar.c(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("update_time")));
                    if (cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("is_local")) == 1) {
                        z = true;
                    }
                    cVar.c(z);
                    completeData(cVar);
                    arrayList.add(cVar);
                } finally {
                }
            }
            cursorRawQuery.close();
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "queryAllConversations error", th);
        }
        return arrayList;
    }

    public boolean resetConversations(Collection<V2NIMConversation> collection) {
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        com.netease.nimlib.v2.b.b bVar = null;
        try {
            com.netease.nimlib.v2.b.b bVarDatabase = database();
            if (bVarDatabase == null) {
                if (bVarDatabase != null) {
                    try {
                        bVarDatabase.g();
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d(TAG, "resetConversations endTransaction error", th);
                    }
                }
                return false;
            }
            try {
                clearRemote();
                bVarDatabase.f();
                Iterator<V2NIMConversation> it = collection.iterator();
                while (true) {
                    int i = 1;
                    if (!it.hasNext()) {
                        break;
                    }
                    com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("conversation_id", cVar.getConversationId());
                    contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
                    if (!cVar.isStickTop()) {
                        i = 0;
                    }
                    contentValues.put("stick_top", Integer.valueOf(i));
                    contentValues.put("group_ids", toJsonArray(cVar.getGroupIds()));
                    contentValues.put("local_extension", cVar.getLocalExtension());
                    contentValues.put("server_extension", cVar.getServerExtension());
                    contentValues.put("last_message", cVar.a());
                    contentValues.put("last_message_status", Integer.valueOf(cVar.b()));
                    contentValues.put("unread_count", Integer.valueOf(cVar.getUnreadCount()));
                    contentValues.put("create_time", Long.valueOf(cVar.getCreateTime()));
                    contentValues.put("sort_order", Long.valueOf(cVar.getSortOrder()));
                    contentValues.put("update_time", Long.valueOf(cVar.getUpdateTime()));
                    contentValues.put("is_local", Boolean.valueOf(cVar.d()));
                    bVarDatabase.c("conversation", null, contentValues);
                }
                bVarDatabase.h();
                try {
                    bVarDatabase.g();
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d(TAG, "resetConversations endTransaction error", th2);
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVarDatabase;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "resetConversations error", th);
                    return false;
                } finally {
                    if (bVar != null) {
                        try {
                            bVar.g();
                        } catch (Throwable th4) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "resetConversations endTransaction error", th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public void resetConversationsAsync(final Collection<V2NIMConversation> collection) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.3
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.resetConversations(collection);
            }
        });
    }

    public boolean stickTopConversation(String str, boolean z) {
        try {
            String str2 = String.format(FORMAT_UPDATE_ONE_COL, "conversation", "stick_top", "conversation_id");
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(z ? 1 : 0);
            objArr[1] = str;
            database().a(str2, objArr);
            return true;
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "stickTopConversation error", th);
            return false;
        }
    }

    public void stickTopConversationAsync(final String str, final boolean z) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.6
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.stickTopConversation(str, z);
            }
        });
    }

    public String toJsonArray(List<String> list) {
        if (list != null && !list.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                return jSONArray.toString();
            } catch (Throwable th) {
                com.netease.nimlib.log.b.d("toJsonArray error", th);
            }
        }
        return "";
    }

    public boolean updateConversation(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            try {
                database().a(String.format(FORMAT_UPDATE_ONE_COL, "conversation", "local_extension", "conversation_id"), (Object[]) new String[]{str2, str});
                return true;
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(TAG, "updateConversation error", th);
            }
        }
        return false;
    }

    public void updateConversationAsync(final String str, final String str2) {
        executeDBTask(new Runnable() { // from class: com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper.7
            @Override // java.lang.Runnable
            public void run() {
                V2ConversationDBHelper.this.updateConversation(str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: updateConversations, reason: merged with bridge method [inline-methods] */
    public boolean lambda$updateConversationsAsync$1(Map<String, ContentValues> map) {
        com.netease.nimlib.v2.b.b bVarDatabase;
        if (map == null || map.isEmpty()) {
            return false;
        }
        try {
            bVarDatabase = database();
            if (bVarDatabase == null) {
                return false;
            }
            try {
                bVarDatabase.f();
                for (Map.Entry<String, ContentValues> entry : map.entrySet()) {
                    bVarDatabase.a("conversation", entry.getValue(), String.format(FORMAT_EQUAL_ONE_COL, "conversation_id"), new String[]{entry.getKey()});
                }
                bVarDatabase.h();
                try {
                    bVarDatabase.g();
                } catch (Throwable th) {
                    com.netease.nimlib.log.c.b.a.d(TAG, "updateConversations endTransaction error", th);
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "updateConversations error", th);
                    if (bVarDatabase != null) {
                        try {
                            bVarDatabase.g();
                        } catch (Throwable th3) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "updateConversations endTransaction error", th3);
                        }
                    }
                    return false;
                } finally {
                    if (bVarDatabase != null) {
                        try {
                            bVarDatabase.g();
                        } catch (Throwable th4) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "updateConversations endTransaction error", th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bVarDatabase = null;
        }
    }

    public void updateConversationsAsync(final Map<String, ContentValues> map) {
        executeDBTask(new Runnable() { // from class: z54
            @Override // java.lang.Runnable
            public final void run() {
                this.f28623a.lambda$updateConversationsAsync$1(map);
            }
        });
    }

    private V2ConversationDBHelper() {
        this.taskExecutor = new com.netease.nimlib.c.b.b(TAG, new b.a(1, 1, 10000, false));
    }

    private Cursor rawQuery(String str, String[] strArr) {
        try {
            return database().a(str, strArr);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.d("raw query error", th);
            return null;
        }
    }

    public void updateConversationAsync(final String str, final ContentValues contentValues) {
        executeDBTask(new Runnable() { // from class: a64
            @Override // java.lang.Runnable
            public final void run() {
                this.f1181a.lambda$updateConversationAsync$0(str, contentValues);
            }
        });
    }

    /* JADX INFO: renamed from: updateConversation, reason: merged with bridge method [inline-methods] */
    public boolean lambda$updateConversationAsync$0(String str, ContentValues contentValues) {
        if (!TextUtils.isEmpty(str) && contentValues != null && contentValues.size() != 0) {
            try {
                com.netease.nimlib.v2.b.b bVarDatabase = database();
                if (bVarDatabase == null) {
                    return false;
                }
                bVarDatabase.a("conversation", contentValues, String.format(FORMAT_EQUAL_ONE_COL, "conversation_id"), new String[]{str});
                return true;
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(TAG, "updateConversation error", th);
            }
        }
        return false;
    }
}
