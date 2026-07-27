package com.netease.nimlib.biz.c.b;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.b.d;
import com.netease.nimlib.e;
import com.netease.nimlib.friend.c;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import com.netease.nimlib.v2.f;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    private void b(com.netease.nimlib.biz.e.b.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.d.b.b bVar = (com.netease.nimlib.biz.d.b.b) b((com.netease.nimlib.biz.e.a) aVar);
            String strD = bVar.d();
            String strB = c.b(strD);
            com.netease.nimlib.friend.a.a(strD, bVar.e(), true);
            V2ConversationDBHelper.getInstance().completeDataByFriendNick(strD, strB, null, true);
        }
        a(aVar, null);
    }

    private void c(com.netease.nimlib.biz.e.b.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.friend.a.a(((d) b((com.netease.nimlib.biz.e.a) aVar)).d(), f.a(aVar.j()));
        }
        a(aVar, null);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        byte bQ = aVar.q();
        if (bQ == 1) {
            a((com.netease.nimlib.biz.e.b.a) aVar);
        } else if (bQ == 2) {
            b((com.netease.nimlib.biz.e.b.a) aVar);
        } else {
            if (bQ != 3) {
                return;
            }
            c((com.netease.nimlib.biz.e.b.a) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.b.a aVar) {
        com.netease.nimlib.biz.d.b.a aVar2 = (com.netease.nimlib.biz.d.b.a) b((com.netease.nimlib.biz.e.a) aVar);
        if (aVar.n()) {
            if (aVar2.e() != 1 && aVar2.e() != 3) {
                if (aVar2.e() == 4) {
                    com.netease.nimlib.i.c.b(new com.netease.nimlib.v2.d.a.a(aVar2.d(), e.b(), e.b(), aVar2.f(), V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_REJECTED, com.netease.nimlib.n.f.a.b(true, aVar.j().q()), true, null, -1L));
                }
            } else {
                com.netease.nimlib.friend.a.a(aVar2.d(), (String) null, aVar2.m());
            }
        }
        if (aVar2.m()) {
            if (aVar.n()) {
                if (aVar2.e() == 1) {
                    MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), aVar2.d(), SystemMessageStatus.directAdd);
                } else if (aVar2.e() == 3) {
                    MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), aVar2.d(), SystemMessageStatus.passed);
                } else if (aVar2.e() == 4) {
                    MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), aVar2.d(), SystemMessageStatus.declined);
                }
            } else if (aVar.r() == V2NIMErrorCode.V2NIM_ERROR_CODE_FRIEND_ALREADY_EXIST.getCode()) {
                MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), aVar2.d(), SystemMessageStatus.passed);
            } else if (aVar.r() != V2NIMErrorCode.V2NIM_ERROR_CODE_FRIEND_OPERATION_RATE_LIMIT.getCode() && ((aVar.r() < 190000 || aVar.r() > 199999) && (aVar.r() < 500 || aVar.r() > 599))) {
                MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), aVar2.d(), SystemMessageStatus.expired);
            }
        }
        a(aVar, null);
    }
}
