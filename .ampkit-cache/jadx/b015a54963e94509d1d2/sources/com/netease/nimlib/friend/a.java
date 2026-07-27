package com.netease.nimlib.friend;

import android.text.TextUtils;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.sdk.friend.model.Friend;
import com.netease.nimlib.sdk.friend.model.FriendChangedNotify;
import com.netease.nimlib.sdk.v2.friend.enums.V2NIMFriendDeletionType;
import com.netease.nimlib.v2.conversation.cache.V2ConversationDBHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static void a(final String str, String str2, boolean z) {
        long jY = l.y();
        final b bVarQueryFriend = FriendDBHelper.queryFriend(str);
        boolean z2 = bVarQueryFriend != null;
        if (bVarQueryFriend == null) {
            bVarQueryFriend = b.a(str);
        } else {
            bVarQueryFriend.a((Integer) 1);
            bVarQueryFriend.b((Integer) 1);
        }
        bVarQueryFriend.e(str2);
        FriendDBHelper.saveFriend(bVarQueryFriend, z);
        com.netease.nimlib.i.c.a(new FriendChangedNotify(bVarQueryFriend, (String) null));
        if (z2 || jY <= 0) {
            com.netease.nimlib.i.c.a(bVarQueryFriend);
            return;
        }
        com.netease.nimlib.biz.d.b.c cVar = new com.netease.nimlib.biz.d.b.c(jY);
        cVar.b(z);
        i.a().a(new com.netease.nimlib.biz.g.c(cVar) { // from class: com.netease.nimlib.friend.a.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                super.a(aVar);
                if (!aVar.n()) {
                    com.netease.nimlib.log.c.b.a.f("FriendHelper", "get friend list failed, code=" + aVar.r());
                    com.netease.nimlib.i.c.a(bVarQueryFriend);
                    return;
                }
                if (aVar instanceof com.netease.nimlib.biz.e.b.b) {
                    com.netease.nimlib.biz.e.b.b bVar = (com.netease.nimlib.biz.e.b.b) aVar;
                    l.p(bVar.b());
                    List<com.netease.nimlib.push.packet.b.c> listA = bVar.a();
                    if (listA == null || listA.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList(listA.size());
                    Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
                    b bVar2 = null;
                    while (it.hasNext()) {
                        b bVarA = b.a(it.next());
                        arrayList.add(bVarA);
                        if (Objects.equals(bVarA.getAccount(), str)) {
                            bVar2 = bVarA;
                        }
                    }
                    FriendDBHelper.saveFriends(arrayList);
                    if (bVar2 != null) {
                        com.netease.nimlib.i.c.a(bVar2);
                    } else {
                        com.netease.nimlib.i.c.a(bVarQueryFriend);
                    }
                }
            }
        });
    }

    public static void b(String str) {
        a(str, false, false);
    }

    public static Map<String, Object> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectA = com.netease.nimlib.o.l.a(str);
            Iterator<String> itKeys = jSONObjectA.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectA.get(next));
            }
            return map;
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.f("FriendHelper", "FriendHelper getMapFromJsonString exception, e=" + e.getMessage());
            return null;
        }
    }

    public static void a(String str) {
        FriendDBHelper.deleteFriendInfo(str);
        com.netease.nimlib.i.c.a(new FriendChangedNotify((Friend) null, str));
        com.netease.nimlib.i.c.a(str, V2NIMFriendDeletionType.V2NIM_FRIEND_DELETION_TYPE_BY_SELF);
    }

    public static void a(String str, boolean z, boolean z2) {
        FriendDBHelper.deleteFriend(str, z);
        com.netease.nimlib.i.c.a(new FriendChangedNotify((Friend) null, str));
        com.netease.nimlib.i.c.a(str, z2 ? V2NIMFriendDeletionType.V2NIM_FRIEND_DELETION_TYPE_BY_SELF : V2NIMFriendDeletionType.V2NIM_FRIEND_DELETION_TYPE_BY_FRIEND);
    }

    public static void a(com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        b bVarQueryFriend;
        if (cVar == null || cVar.a() == 0 || (bVarQueryFriend = FriendDBHelper.queryFriend(cVar.c(4))) == null) {
            return;
        }
        String alias = bVarQueryFriend.getAlias();
        for (int i = 0; i < cVar.a(); i++) {
            int iA = cVar.a(i);
            switch (iA) {
                case 4:
                    bVarQueryFriend.b(cVar.c(iA));
                    break;
                case 5:
                    bVarQueryFriend.a(Integer.valueOf(cVar.d(i)));
                    break;
                case 6:
                    bVarQueryFriend.b(Integer.valueOf(cVar.d(i)));
                    break;
                case 7:
                    bVarQueryFriend.a(Byte.valueOf((byte) cVar.d(i)));
                    break;
                case 8:
                    bVarQueryFriend.c(cVar.c(iA));
                    break;
                case 9:
                    bVarQueryFriend.b(Long.valueOf(cVar.e(i)));
                    break;
                case 10:
                    bVarQueryFriend.d(cVar.c(iA));
                    break;
                case 11:
                    bVarQueryFriend.c(Long.valueOf(cVar.e(iA)));
                    break;
                case 12:
                    bVarQueryFriend.a(Long.valueOf(cVar.e(iA)));
                    break;
                case 13:
                    bVarQueryFriend.e(cVar.c(iA));
                    break;
            }
        }
        FriendDBHelper.saveFriend(bVarQueryFriend, z);
        V2ConversationDBHelper.getInstance().completeDataByFriend(alias, bVarQueryFriend, true);
        com.netease.nimlib.i.c.a(new FriendChangedNotify(bVarQueryFriend, (String) null));
        com.netease.nimlib.i.c.b(bVarQueryFriend);
    }

    public static String a(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            try {
                return new JSONObject(map).toString();
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.f("FriendHelper", "FriendHelper getJsonStringFromMap exception, e=" + e.getMessage());
            }
        }
        return null;
    }
}
