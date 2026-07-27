package com.netease.nimlib.biz.c.b;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.b.d;
import com.netease.nimlib.biz.e.b.e;
import com.netease.nimlib.biz.e.b.f;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.friend.model.FriendChangedNotify;
import com.netease.nimlib.sdk.msg.constant.SystemMessageStatus;
import com.netease.nimlib.sdk.msg.constant.SystemMessageType;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendAddApplicationStatus;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends i {
    private void b(e eVar) {
        List<c> listA = eVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList(listA.size());
        Iterator<c> it = listA.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.user.b bVarA = com.netease.nimlib.user.b.a(it.next());
            arrayList.add(bVarA);
            arrayList2.add(bVarA.getAccount());
        }
        if (arrayList.size() > 0) {
            com.netease.nimlib.user.c.b(arrayList);
            com.netease.nimlib.v2.conversation.cache.a.a().a((Collection<String>) arrayList2);
        }
        l.l(eVar.b());
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        byte bQ = aVar.q();
        if (bQ == 5) {
            a((e) aVar);
        }
        if (bQ == 6) {
            b((e) aVar);
            return;
        }
        switch (bQ) {
            case 101:
                a((com.netease.nimlib.biz.e.b.c) aVar);
                break;
            case 102:
                a((d) aVar);
                break;
            case 103:
                a((f) aVar);
                break;
        }
    }

    private void a(e eVar) {
        List<c> listA = eVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(listA.size());
        Iterator<c> it = listA.iterator();
        while (it.hasNext()) {
            com.netease.nimlib.friend.b bVarA = com.netease.nimlib.friend.b.a(it.next());
            arrayList.add(bVarA);
            arrayList4.add(bVarA.getAccount());
            if (bVarA.c().intValue() == 0) {
                arrayList3.add(bVarA.getAccount());
            } else {
                arrayList2.add(bVarA);
            }
        }
        if (arrayList.size() > 0) {
            if (com.netease.nimlib.v2.f.a(eVar.j())) {
                FriendDBHelper.saveFriendsV2(arrayList);
            } else {
                FriendDBHelper.saveFriends(arrayList);
            }
            com.netease.nimlib.v2.conversation.cache.a.a().a((Collection<String>) arrayList4);
        }
        l.p(eVar.b());
        com.netease.nimlib.i.c.a(new FriendChangedNotify(arrayList2, arrayList3));
    }

    private void a(com.netease.nimlib.biz.e.b.c cVar) {
        byte b2 = cVar.b();
        if (b2 != 1 && b2 != 3) {
            if (b2 == 4) {
                MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), cVar.a(), SystemMessageStatus.declined);
                com.netease.nimlib.i.c.b(new com.netease.nimlib.v2.d.a.a(cVar.a(), com.netease.nimlib.e.b(), com.netease.nimlib.e.b(), cVar.c(), V2NIMFriendAddApplicationStatus.V2NIM_FRIEND_ADD_APPLICATION_STATUS_REJECTED, com.netease.nimlib.n.f.a.b(true, cVar.j().q()), true, null, -1L));
                return;
            }
            return;
        }
        if (b2 == 1) {
            MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), cVar.a(), SystemMessageStatus.directAdd);
        } else {
            MsgDBHelper.setSystemMessageStatus(SystemMessageType.AddFriend.getValue(), cVar.a(), SystemMessageStatus.passed);
        }
        c cVarD = cVar.d();
        com.netease.nimlib.friend.a.a(cVar.a(), cVarD.d(0) == 1 ? cVarD.c(1) : null, com.netease.nimlib.v2.f.a(cVar.j()));
    }

    private void a(d dVar) {
        String strA = dVar.a();
        String strB = com.netease.nimlib.friend.c.b(strA);
        com.netease.nimlib.friend.a.a(strA);
        V2ConversationDBHelper.getInstance().completeDataByFriendNick(strA, strB, null, true);
    }

    private void a(f fVar) {
        if (fVar.n()) {
            com.netease.nimlib.friend.a.a(fVar.a(), com.netease.nimlib.v2.f.a(fVar.j()));
        }
    }
}
