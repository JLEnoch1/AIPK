package com.netease.nimlib.biz.c.i;

import android.text.TextUtils;
import com.netease.nimlib.biz.e.j.ab;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.sdk.friend.model.AddFriendNotify;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.msg.model.CustomNotification;
import com.netease.nimlib.sdk.msg.model.CustomNotificationConfig;
import com.netease.nimlib.sdk.msg.model.NIMAntiSpamOption;
import com.netease.nimlib.sdk.msg.model.SystemMessage;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendDeletionType;
import com.netease.nimlib.sdk.v2.notification.V2NIMCustomNotification;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.aa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class n extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList<Long> f14418a;

    private void b(SystemMessage systemMessage) {
        com.netease.nimlib.session.j.b(systemMessage);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        V2NIMCustomNotification v2NIMCustomNotificationA;
        if (aVar.n()) {
            boolean zM = com.netease.nimlib.c.m();
            if (aVar instanceof ab) {
                a(((ab) aVar).a(), false, aVar, zM, true);
            } else if (aVar instanceof com.netease.nimlib.biz.e.f.i) {
                List<com.netease.nimlib.push.packet.b.c> listA = ((com.netease.nimlib.biz.e.f.i) aVar).a();
                Collections.sort(listA, new Comparator<com.netease.nimlib.push.packet.b.c>() { // from class: com.netease.nimlib.biz.c.i.n.1
                    @Override // java.util.Comparator
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public int compare(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
                        return Long.compare(cVar.e(0), cVar2.e(0));
                    }
                });
                ArrayList arrayList = new ArrayList();
                this.f14418a = com.netease.nimlib.biz.l.O();
                ArrayList arrayList2 = new ArrayList();
                for (com.netease.nimlib.push.packet.b.c cVar : listA) {
                    long jE = cVar.e(6);
                    if (!this.f14418a.contains(Long.valueOf(jE)) && (v2NIMCustomNotificationA = a(cVar, true, aVar, zM, false)) != null) {
                        arrayList2.add(v2NIMCustomNotificationA);
                    }
                    if (jE > 0) {
                        arrayList.add(Long.valueOf(jE));
                    }
                }
                com.netease.nimlib.i.c.c(arrayList2);
                a(arrayList);
                this.f14418a.retainAll(arrayList);
                com.netease.nimlib.biz.l.a(this.f14418a);
            }
            com.netease.nimlib.i.c.a(MsgDBHelper.querySystemMessageUnreadNum());
        }
    }

    private V2NIMCustomNotification a(com.netease.nimlib.push.packet.b.c cVar, boolean z, com.netease.nimlib.biz.e.a aVar, boolean z2, boolean z3) {
        int iD = cVar.d(1);
        if (iD != 100 && iD != 101 && iD != 103 && iD != 102) {
            a(cVar, z, z2);
            return null;
        }
        return a(cVar, aVar, z3);
    }

    private V2NIMCustomNotification a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.biz.e.a aVar, boolean z) {
        Boolean boolValueOf;
        List<String> listA;
        long jE = cVar.e(6);
        Boolean boolValueOf2 = null;
        if (jE > 0 && !aa.a().a(Long.valueOf(jE))) {
            com.netease.nimlib.log.c.b.a.N("receive repeated custom notification，msgId = " + jE);
            return null;
        }
        CustomNotification customNotification = new CustomNotification();
        customNotification.setTime(cVar.e(0));
        customNotification.setContent(cVar.c(5));
        customNotification.setFromAccount(cVar.c(3));
        com.netease.nimlib.log.c.b.a.P("receive custom notification: sessionId: " + cVar.c(3) + ", content: " + cVar.c(5));
        customNotification.setApnsText(cVar.c(8));
        String strC = cVar.c(9);
        if (!TextUtils.isEmpty(strC)) {
            customNotification.setPushPayload(com.netease.nimlib.session.j.b(strC));
        }
        int iD = cVar.d(1);
        if (iD != 103) {
            customNotification.setSendToOnlineUserOnly(cVar.d(7) == 0);
        } else if (jE > 0) {
            customNotification.setSendToOnlineUserOnly(false);
        }
        if (iD == 100) {
            customNotification.setSessionType(SessionTypeEnum.P2P);
            customNotification.setSessionId(cVar.c(3));
        } else if (iD == 101) {
            customNotification.setSessionType(SessionTypeEnum.Team);
            customNotification.setSessionId(cVar.c(2));
        } else if (iD == 103) {
            customNotification.setSessionType(SessionTypeEnum.SUPER_TEAM);
            customNotification.setSessionId(cVar.c(2));
        } else if (iD == 102) {
            customNotification.setSessionType(SessionTypeEnum.Ysf);
            customNotification.setSessionId(cVar.c(3));
        }
        CustomNotificationConfig customNotificationConfig = new CustomNotificationConfig();
        customNotificationConfig.enablePush = cVar.d(107) == 1;
        if (cVar.g(110)) {
            customNotificationConfig.enablePushNick = cVar.d(110) == 1;
        } else if (aVar.j() != null && aVar.j().j() == 30) {
            customNotificationConfig.enablePushNick = true;
        } else {
            customNotificationConfig.enablePushNick = false;
        }
        customNotificationConfig.enableUnreadCount = cVar.d(109) == 1;
        customNotification.setConfig(customNotificationConfig);
        NIMAntiSpamOption nIMAntiSpamOption = new NIMAntiSpamOption();
        NIMAntiSpamOption nIMAntiSpamOption2 = (cVar.g(12) || cVar.g(13)) ? new NIMAntiSpamOption() : null;
        if (cVar.g(12)) {
            boolean z2 = cVar.d(12) == 1;
            nIMAntiSpamOption.enable = z2;
            if (nIMAntiSpamOption2 != null) {
                nIMAntiSpamOption2.enable = z2;
            }
        }
        if (cVar.g(13)) {
            String strC2 = cVar.c(13);
            nIMAntiSpamOption.content = strC2;
            if (nIMAntiSpamOption2 != null) {
                nIMAntiSpamOption2.content = strC2;
            }
        }
        customNotification.setNIMAntiSpamOption(nIMAntiSpamOption);
        if (cVar.g(21)) {
            customNotification.setEnv(cVar.c(21));
        }
        if (cVar.g(105)) {
            boolValueOf = Boolean.valueOf(cVar.d(105) == 1);
        } else {
            boolValueOf = null;
        }
        if (cVar.g(18)) {
            String strC3 = cVar.c(18);
            listA = strC3.equals("#%@all@%#") ? null : com.netease.nimlib.session.j.a(strC3);
        } else {
            listA = null;
        }
        String strC4 = cVar.g(19) ? cVar.c(19) : null;
        if (cVar.g(20)) {
            boolValueOf2 = Boolean.valueOf(cVar.d(20) == 1);
        }
        V2NIMCustomNotification v2NIMCustomNotificationA = com.netease.nimlib.v2.i.a.b.a(customNotification, listA, strC4, boolValueOf2, boolValueOf, nIMAntiSpamOption2);
        com.netease.nimlib.i.c.a(customNotification, v2NIMCustomNotificationA, z);
        if (jE > 0) {
            this.f14418a.add(Long.valueOf(jE));
        }
        return v2NIMCustomNotificationA;
    }

    private void a(com.netease.nimlib.push.packet.b.c cVar, boolean z, boolean z2) {
        int iD = cVar.d(1);
        boolean z3 = iD == 6;
        SystemMessage systemMessage = new SystemMessage();
        systemMessage.setMessageServerId(String.valueOf(cVar.e(6)));
        systemMessage.setFromAccount(cVar.c(3));
        systemMessage.setTargetId(cVar.c(2));
        systemMessage.setTime(cVar.e(0));
        systemMessage.setContent(cVar.c(4));
        systemMessage.setAttach(cVar.c(5));
        systemMessage.setStatus(SystemMessageStatus.init);
        systemMessage.setUnread(!z3);
        systemMessage.setType(iD);
        a(systemMessage);
        if (iD == 2) {
            b(systemMessage);
        }
        if (!z3) {
            MsgDBHelper.saveSystemMessage(systemMessage, iD);
            com.netease.nimlib.i.c.a(systemMessage);
        }
        a(systemMessage, iD, z, z2);
    }

    private void a(SystemMessage systemMessage) {
        if (TextUtils.isEmpty(systemMessage.getAttach())) {
            return;
        }
        systemMessage.setAttachObject(com.netease.nimlib.team.b.a(systemMessage.getAttach()));
    }

    private void a(SystemMessage systemMessage, int i, boolean z, boolean z2) {
        if (i != 5) {
            if (i == 6) {
                if (!z) {
                    com.netease.nimlib.friend.a.b(systemMessage.getFromAccount());
                    return;
                } else {
                    if (z2) {
                        FriendDBHelper.deleteFriend(systemMessage.getFromAccount(), false);
                        com.netease.nimlib.i.c.a(systemMessage.getFromAccount(), V2NIMFriendDeletionType.V2NIM_FRIEND_DELETION_TYPE_BY_FRIEND);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        com.netease.nimlib.session.j.a(systemMessage);
        if (systemMessage.getAttachObject() != null) {
            AddFriendNotify addFriendNotify = (AddFriendNotify) systemMessage.getAttachObject();
            AddFriendNotify.Event event = addFriendNotify.getEvent();
            AddFriendNotify.Event event2 = AddFriendNotify.Event.RECV_ADD_FRIEND_DIRECT;
            if (event == event2 || addFriendNotify.getEvent() == AddFriendNotify.Event.RECV_AGREE_ADD_FRIEND) {
                if (z2) {
                    if (addFriendNotify.getEvent() == event2) {
                        MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), systemMessage.getFromAccount(), SystemMessageStatus.directAdd);
                    } else {
                        MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), systemMessage.getFromAccount(), SystemMessageStatus.passed);
                    }
                    com.netease.nimlib.friend.a.a(systemMessage.getFromAccount(), addFriendNotify.getServerExt(), true);
                } else if (!z) {
                    com.netease.nimlib.friend.a.a(systemMessage.getFromAccount(), addFriendNotify.getServerExt(), false);
                }
            }
            if (z2) {
                if (addFriendNotify.getEvent() == AddFriendNotify.Event.RECV_ADD_FRIEND_VERIFY_REQUEST) {
                    com.netease.nimlib.i.c.a(new com.netease.nimlib.v2.d.a.a(systemMessage.getFromAccount(), com.netease.nimlib.e.b(), systemMessage.getFromAccount(), systemMessage.getContent(), V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_INIT, systemMessage.getTime(), false, systemMessage.getMessageServerId(), systemMessage.getMessageId()));
                } else if (addFriendNotify.getEvent() == AddFriendNotify.Event.RECV_REJECT_ADD_FRIEND) {
                    MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), systemMessage.getFromAccount(), SystemMessageStatus.declined);
                    com.netease.nimlib.i.c.b(new com.netease.nimlib.v2.d.a.a(com.netease.nimlib.e.b(), systemMessage.getFromAccount(), systemMessage.getFromAccount(), systemMessage.getContent(), V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_REJECTED, systemMessage.getTime(), true, systemMessage.getMessageServerId(), systemMessage.getMessageId()));
                }
            }
        }
    }

    protected void a(List<Long> list) {
        com.netease.nimlib.biz.d.e.a aVar = new com.netease.nimlib.biz.d.e.a();
        aVar.a((byte) 7);
        aVar.b((byte) 3);
        aVar.a(list);
        com.netease.nimlib.biz.i.a().a(aVar, com.netease.nimlib.biz.g.a.d);
    }
}
