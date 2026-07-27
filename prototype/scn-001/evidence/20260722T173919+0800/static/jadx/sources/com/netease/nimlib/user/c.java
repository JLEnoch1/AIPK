package com.netease.nimlib.user;

import android.text.TextUtils;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.e;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.RequestCallback;
import com.netease.nimlib.sdk.friend.model.BlackListChangedNotify;
import com.netease.nimlib.sdk.friend.model.MuteListChangedNotify;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.user.V2NIMUser;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.t;
import com.netease.nimlib.session.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final List<String> list, final ArrayList<b> arrayList, final RequestCallback<ArrayList<b>> requestCallback) {
        if (list == null || list.isEmpty()) {
            return;
        }
        final boolean z = list.size() > 500;
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.m.b(list.subList(0, z ? 500 : list.size()))) { // from class: com.netease.nimlib.user.c.3
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                if (!aVar.n()) {
                    RequestCallback requestCallback2 = requestCallback;
                    if (requestCallback2 != null) {
                        requestCallback2.onFailed(aVar.r());
                        return;
                    }
                    return;
                }
                ArrayList arrayListB = c.b((com.netease.nimlib.biz.e.m.b) aVar);
                if (arrayListB != null && !arrayListB.isEmpty()) {
                    arrayList.addAll(arrayListB);
                }
                if (z) {
                    List list2 = list;
                    c.b(list2.subList(500, list2.size()), arrayList, requestCallback);
                } else {
                    RequestCallback requestCallback3 = requestCallback;
                    if (requestCallback3 != null) {
                        requestCallback3.onSuccess(arrayList);
                    }
                }
            }
        });
    }

    public static boolean c(String str) {
        d userSpecialTag = UserDBHelper.getUserSpecialTag(str);
        return userSpecialTag == null || !userSpecialTag.b();
    }

    public static boolean d(String str) {
        return (TextUtils.isEmpty(str) || str.equals(e.b()) || UserInfoDBHelper.getUpdateTimeTag(str) > 0) ? false : true;
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(str);
        a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ArrayList<b> b(com.netease.nimlib.biz.e.m.b bVar) {
        if (!bVar.n()) {
            return null;
        }
        ArrayList<b> arrayList = new ArrayList<>();
        Iterator<com.netease.nimlib.push.packet.b.c> it = bVar.a().iterator();
        while (it.hasNext()) {
            arrayList.add(b.a(it.next()));
        }
        return arrayList;
    }

    public static void a(List<String> list) {
        a(list, (l) null);
    }

    public static void a(List<String> list, l lVar) {
        a(list, lVar, false, new ArrayList(), null);
    }

    public static void a(List<String> list, final l lVar, final boolean z, final List<b> list2, final List<String> list3) {
        if (list != null && !list.isEmpty()) {
            if (list.size() <= 500) {
                com.netease.nimlib.biz.d.m.b bVar = new com.netease.nimlib.biz.d.m.b(list, list2, list3);
                bVar.b(z);
                bVar.a(lVar);
                i.a().a(bVar);
                return;
            }
            b(list, new ArrayList(list.size()), new RequestCallback<ArrayList<b>>() { // from class: com.netease.nimlib.user.c.2
                @Override // com.netease.nimlib.sdk.RequestCallback
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(ArrayList<b> arrayList) {
                    if (!z) {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.b(arrayList).o();
                            return;
                        }
                        return;
                    }
                    ArrayList<V2NIMUser> arrayList2 = new ArrayList(f.c(arrayList, new f.b<b, V2NIMUser>() { // from class: com.netease.nimlib.user.c.2.1
                        @Override // com.netease.nimlib.o.f.b
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public V2NIMUser transform(b bVar2) {
                            return bVar2.d();
                        }
                    }));
                    List list4 = list2;
                    if (list4 != null) {
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((b) it.next()).d());
                        }
                    }
                    l lVar3 = lVar;
                    if (lVar3 != null) {
                        if (list3 == null) {
                            lVar3.b(arrayList2).o();
                            return;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (V2NIMUser v2NIMUser : arrayList2) {
                            linkedHashMap.put(v2NIMUser.getAccountId(), v2NIMUser);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (String str : list3) {
                            if (linkedHashMap.containsKey(str)) {
                                arrayList3.add(linkedHashMap.get(str));
                            }
                        }
                        lVar.b(arrayList3).o();
                    }
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onException(Throwable th) {
                    if (z) {
                        l lVar2 = lVar;
                        if (lVar2 != null) {
                            lVar2.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INTERNAL.getCode(), th.toString()).o();
                            return;
                        }
                        return;
                    }
                    l lVar3 = lVar;
                    if (lVar3 != null) {
                        lVar3.a(th).o();
                    }
                }

                @Override // com.netease.nimlib.sdk.RequestCallback
                public void onFailed(int i) {
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a(i).o();
                    }
                }
            });
            return;
        }
        ArrayList<V2NIMUser> arrayListB = f.b(list2, true, new f.b<b, V2NIMUser>() { // from class: com.netease.nimlib.user.c.1
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public V2NIMUser transform(b bVar2) {
                return bVar2.d();
            }
        });
        HashMap map = new HashMap();
        for (V2NIMUser v2NIMUser : arrayListB) {
            map.put(v2NIMUser.getAccountId(), v2NIMUser);
        }
        ArrayList arrayList = new ArrayList();
        if (list3 != null) {
            for (String str : list3) {
                if (map.containsKey(str)) {
                    arrayList.add(map.get(str));
                }
            }
        }
        lVar.b(arrayList).o();
    }

    public static void b(String str, boolean z) {
        UserDBHelper.markMute(str, z);
        com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) com.netease.nimlib.v2.conversation.cache.a.a().a(V2NIMConversationIdUtil.conversationId(str, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P));
        if (cVar != null && cVar.isMute() != z) {
            cVar.a(z);
            com.netease.nimlib.v2.k.b.b(f.a(cVar));
        }
        com.netease.nimlib.i.c.a(new MuteListChangedNotify(str, z));
    }

    public static boolean b(String str) {
        d userSpecialTag = UserDBHelper.getUserSpecialTag(str);
        if (userSpecialTag == null) {
            return false;
        }
        return userSpecialTag.c();
    }

    public static void b(List<b> list) {
        a(list, true);
    }

    public static void b(com.netease.nimlib.push.packet.b.c cVar) {
        boolean z = true;
        for (int i = 0; i < cVar.a(); i++) {
            if (cVar.a(i) == 1) {
                z = Integer.parseInt(cVar.b(i)) == 1;
                com.netease.nimlib.biz.l.e(z);
            }
        }
        com.netease.nimlib.i.c.c(z);
    }

    public static void a(List<String> list, RequestCallback<ArrayList<b>> requestCallback) {
        b(list, new ArrayList(list.size()), requestCallback);
    }

    public static void a(String str, boolean z) {
        UserDBHelper.markBlackList(str, z);
        com.netease.nimlib.i.c.a(z ? new BlackListChangedNotify(str, (String) null) : new BlackListChangedNotify((String) null, str));
    }

    public static b a(com.netease.nimlib.push.packet.b.c cVar) {
        b bVarQueryUserInfo = UserInfoDBHelper.queryUserInfo(e.b());
        if (bVarQueryUserInfo == null) {
            return null;
        }
        for (int i = 0; i < cVar.a(); i++) {
            int iA = cVar.a(i);
            if (iA != 13) {
                switch (iA) {
                    case 3:
                        bVarQueryUserInfo.b(cVar.b(i));
                        u.c().a(bVarQueryUserInfo.getAccount(), bVarQueryUserInfo.getName());
                        break;
                    case 4:
                        bVarQueryUserInfo.c(cVar.b(i));
                        break;
                    case 5:
                        bVarQueryUserInfo.d(cVar.b(i));
                        break;
                    case 6:
                        bVarQueryUserInfo.a(Integer.valueOf(cVar.b(i)));
                        break;
                    case 7:
                        bVarQueryUserInfo.e(cVar.b(i));
                        break;
                    case 8:
                        bVarQueryUserInfo.f(cVar.b(i));
                        break;
                    case 9:
                        bVarQueryUserInfo.g(cVar.b(i));
                        break;
                    case 10:
                        bVarQueryUserInfo.h(cVar.b(i));
                        break;
                }
            } else {
                bVarQueryUserInfo.b(Long.valueOf(cVar.b(i)).longValue());
                t.c().a(bVarQueryUserInfo.c());
            }
        }
        a(bVarQueryUserInfo);
        return bVarQueryUserInfo;
    }

    public static void a(b bVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bVar);
        b(arrayList);
    }

    public static void a(List<b> list, boolean z) {
        UserInfoDBHelper.saveUserInfo(list);
        com.netease.nimlib.i.c.b(list, z);
    }
}
