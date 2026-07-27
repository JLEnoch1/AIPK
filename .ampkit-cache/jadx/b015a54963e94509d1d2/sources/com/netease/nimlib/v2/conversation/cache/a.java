package com.netease.nimlib.v2.conversation.cache;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.friend.FriendDBHelper;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMLastMessageState;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMLastMessage;
import com.netease.nimlib.sdk.v2.conversation.option.V2NIMConversationOption;
import com.netease.nimlib.sdk.v2.conversation.params.V2NIMConversationFilter;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationResult;
import com.netease.nimlib.sdk.v2.message.V2NIMMessageRefer;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.team.c;
import com.netease.nimlib.user.UserDBHelper;
import com.netease.nimlib.user.UserInfoDBHelper;
import com.netease.nimlib.v2.conversation.b.e;
import com.netease.nimlib.v2.conversation.cache.a;
import com.netease.nimlib.v2.l.b.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SortedSet<V2NIMConversation> f17111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, V2NIMConversation> f17112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<V2NIMConversationFilter, Integer> f17113c;
    private int d;
    private boolean e;
    private final Set<String> f;
    private final List<c> g;
    private final List<com.netease.nimlib.superteam.b> h;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.conversation.cache.a$a, reason: collision with other inner class name */
    private static class C0588a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f17114a = new a();
    }

    public static a a() {
        return C0588a.f17114a;
    }

    public void b(Collection<c> collection) {
        if (com.netease.nimlib.c.m()) {
            if (!f.c((Collection) collection)) {
                this.g.addAll(collection);
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "addTempTeams size:" + this.g.size());
        }
    }

    public void c(Collection<com.netease.nimlib.superteam.b> collection) {
        if (com.netease.nimlib.c.m()) {
            if (!f.c((Collection) collection)) {
                this.h.addAll(collection);
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "addTempSuperTeams size:" + this.h.size());
        }
    }

    public void d() {
        this.h.clear();
    }

    public void e() {
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempFriend start");
            if (this.f.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempFriend tempFriendSet is empty");
                return;
            }
            ArrayList<String> arrayList = new ArrayList(this.f);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (String str : arrayList) {
                if (((com.netease.nimlib.v2.conversation.b.c) a(V2NIMConversationIdUtil.conversationId(str, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P))) != null) {
                    arrayList2.add(str);
                }
            }
            if (arrayList2.isEmpty()) {
                b();
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempFriend accountList is empty");
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempFriend accountList size:" + arrayList2.size());
            ArrayList<String> muteList = UserDBHelper.getMuteList();
            Map<String, com.netease.nimlib.friend.b> mapQueryFriendsMap = FriendDBHelper.queryFriendsMap(arrayList2);
            Map<String, com.netease.nimlib.user.b> mapQueryUserInfoMap = UserInfoDBHelper.queryUserInfoMap(arrayList2);
            for (Map.Entry<String, com.netease.nimlib.friend.b> entry : mapQueryFriendsMap.entrySet()) {
                String key = entry.getKey();
                com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a(V2NIMConversationIdUtil.conversationId(key, V2NIMConversationType.V2NIM_CONVERSATION_TYPE_P2P));
                if (cVar != null) {
                    com.netease.nimlib.friend.b value = entry.getValue();
                    com.netease.nimlib.user.b bVar = mapQueryUserInfoMap.get(key);
                    cVar.b((value == null || TextUtils.isEmpty(value.getAlias())) ? (bVar == null || TextUtils.isEmpty(bVar.getName())) ? key : bVar.getName() : value.getAlias());
                    if (bVar != null) {
                        cVar.c(bVar.getAvatar());
                        cVar.a(muteList.contains(key));
                    }
                }
            }
            b();
        }
    }

    public void f() {
        com.netease.nimlib.v2.conversation.b.c cVar;
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempTeam start");
            if (this.g.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempTeam tempTeamList is empty");
                return;
            }
            ArrayList<c> arrayList = new ArrayList(this.g);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempTeam tempTeamList size:" + arrayList.size());
            for (c cVar2 : arrayList) {
                if (cVar2 != null && (cVar = (com.netease.nimlib.v2.conversation.b.c) a(V2NIMConversationIdUtil.conversationId(cVar2.getId(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_TEAM))) != null) {
                    if (TextUtils.isEmpty(cVar2.getName())) {
                        cVar.b(cVar2.getId());
                    } else {
                        cVar.b(cVar2.getName());
                    }
                    cVar.c(cVar2.getIcon());
                    TeamMessageNotifyTypeEnum messageNotifyType = cVar2.getMessageNotifyType();
                    if (messageNotifyType == null || messageNotifyType == TeamMessageNotifyTypeEnum.All) {
                        cVar.a(false);
                    } else {
                        cVar.a(true);
                    }
                }
            }
            c();
        }
    }

    public void g() {
        com.netease.nimlib.v2.conversation.b.c cVar;
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempSuperTeam start");
            if (this.h.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempSuperTeam tempSuperTeamList is empty");
                return;
            }
            ArrayList<com.netease.nimlib.superteam.b> arrayList = new ArrayList(this.h);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "completeDataByTempSuperTeam tempSuperTeamList size:" + arrayList.size());
            for (com.netease.nimlib.superteam.b bVar : arrayList) {
                if (bVar != null && (cVar = (com.netease.nimlib.v2.conversation.b.c) a(V2NIMConversationIdUtil.conversationId(bVar.getId(), V2NIMConversationType.V2NIM_CONVERSATION_TYPE_SUPER_TEAM))) != null) {
                    if (TextUtils.isEmpty(bVar.getName())) {
                        cVar.b(bVar.getId());
                    } else {
                        cVar.b(bVar.getName());
                    }
                    cVar.c(bVar.getIcon());
                    TeamMessageNotifyTypeEnum messageNotifyType = bVar.getMessageNotifyType();
                    if (messageNotifyType == null || messageNotifyType == TeamMessageNotifyTypeEnum.All) {
                        cVar.a(false);
                    } else {
                        cVar.a(true);
                    }
                }
            }
            d();
        }
    }

    public int h() {
        return this.d;
    }

    public synchronized void i() {
        a(true);
    }

    public synchronized void j() {
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread start");
            try {
                HashMap map = new HashMap();
                Iterator<V2NIMConversationFilter> it = this.f17113c.keySet().iterator();
                while (it.hasNext()) {
                    map.put(it.next(), 0);
                }
                a((Map<V2NIMConversationFilter, Integer>) map, true);
                a(0, true);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread error", th);
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread end，totalUnreadCount:" + this.d);
        }
    }

    public synchronized void k() {
        if (com.netease.nimlib.c.m()) {
            List<V2NIMConversation> listQueryAllConversations = V2ConversationDBHelper.getInstance().queryAllConversations();
            if (f.c((Collection) listQueryAllConversations)) {
                a(true);
                this.e = true;
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "loadData conversations is empty");
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "loadData conversations size:" + listQueryAllConversations.size());
            this.f17112b.clear();
            this.f17111a.clear();
            for (V2NIMConversation v2NIMConversation : listQueryAllConversations) {
                this.f17112b.put(v2NIMConversation.getConversationId(), v2NIMConversation);
                this.f17111a.add(v2NIMConversation);
            }
            a(true);
            this.e = true;
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "loadData end,cacheHashMap size:" + this.f17112b.size() + ",conversationCacheSet size:" + this.f17111a.size());
        }
    }

    public synchronized void l() {
        this.f17112b.clear();
        this.f17111a.clear();
        this.e = false;
        this.d = 0;
        this.f17113c.clear();
        b.a().d();
        V2ConversationDBHelper.getInstance().clearTask();
    }

    public boolean m() {
        return this.e;
    }

    private a() {
        this.d = -1;
        this.e = false;
        this.f = new HashSet();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.f17111a = Collections.synchronizedSortedSet(new TreeSet(new Comparator() { // from class: mm4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return a.a((V2NIMConversation) obj, (V2NIMConversation) obj2);
            }
        }));
        this.f17112b = new ConcurrentHashMap();
        this.f17113c = new ConcurrentHashMap();
    }

    public void a(Collection<String> collection) {
        if (com.netease.nimlib.c.m()) {
            if (!f.c((Collection) collection)) {
                this.f.addAll(collection);
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "addTempFriends size:" + this.f.size());
        }
    }

    public synchronized List<V2NIMConversation> d(Collection<String> collection) {
        ArrayList arrayList = new ArrayList();
        if (!this.f17112b.isEmpty() && !f.c((Collection) collection)) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                V2NIMConversation v2NIMConversation = this.f17112b.get(it.next());
                if (v2NIMConversation != null) {
                    arrayList.add(v2NIMConversation);
                }
            }
            return arrayList;
        }
        return arrayList;
    }

    public void b() {
        this.f.clear();
    }

    public void c() {
        this.g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(V2NIMConversation v2NIMConversation, V2NIMConversation v2NIMConversation2) {
        if (v2NIMConversation == null || v2NIMConversation2 == null) {
            return 0;
        }
        return Long.compare(v2NIMConversation2.getSortOrder(), v2NIMConversation.getSortOrder());
    }

    public V2NIMError b(V2NIMConversationFilter v2NIMConversationFilter) {
        if (v2NIMConversationFilter == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "unsubscribeConversationFilter error,filter is null");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "filter is null");
        }
        if (!this.f17113c.containsKey(v2NIMConversationFilter)) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "unsubscribeConversationFilter error,filter is not subscribed");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_NOT_EXIST.getCode(), "filter is not subscribed");
        }
        this.f17113c.remove(v2NIMConversationFilter);
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "unsubscribeConversationFilter end,filter:" + v2NIMConversationFilter);
        return null;
    }

    public synchronized int c(V2NIMConversationFilter v2NIMConversationFilter) {
        int unreadCount = 0;
        if (this.f17112b.isEmpty()) {
            return 0;
        }
        for (V2NIMConversation v2NIMConversation : this.f17112b.values()) {
            if (a(v2NIMConversation, v2NIMConversationFilter)) {
                unreadCount += v2NIMConversation.getUnreadCount();
            }
        }
        return unreadCount;
    }

    private void a(int i, boolean z) {
        if (this.e && this.d == i) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "setTotalUnreadCount same value:" + i);
            return;
        }
        this.d = i;
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "setTotalUnreadCount:" + i);
        if (z) {
            com.netease.nimlib.v2.k.b.a(i);
        }
    }

    private void a(@NonNull Map<V2NIMConversationFilter, Integer> map, boolean z) {
        Map<V2NIMConversationFilter, Integer> map2 = this.f17113c;
        if (map2 != null && !map2.isEmpty()) {
            try {
                for (Map.Entry<V2NIMConversationFilter, Integer> entry : this.f17113c.entrySet()) {
                    Integer num = map.get(entry.getKey());
                    int iIntValue = 0;
                    int iIntValue2 = num == null ? 0 : num.intValue();
                    if (entry.getValue() != null) {
                        iIntValue = entry.getValue().intValue();
                    }
                    com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshFilterUnread filter:" + entry.getKey() + ",unreadCountByFilter:" + iIntValue2 + ",oldUnreadCountByFilter:" + iIntValue);
                    if (!this.e || iIntValue2 != iIntValue) {
                        entry.setValue(Integer.valueOf(iIntValue2));
                        if (z) {
                            com.netease.nimlib.v2.k.b.a(entry.getKey(), iIntValue2);
                        }
                    }
                }
                return;
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshFilterUnread error", th);
                return;
            }
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshFilterUnread conversationFilterUnreadMap is empty");
    }

    public synchronized int c(List<String> list) {
        int unreadCount = 0;
        if (this.f17112b.isEmpty()) {
            return 0;
        }
        if (f.c((Collection) list)) {
            return 0;
        }
        for (V2NIMConversation v2NIMConversation : this.f17112b.values()) {
            if (list.contains(v2NIMConversation.getConversationId())) {
                unreadCount += v2NIMConversation.getUnreadCount();
            }
        }
        return unreadCount;
    }

    public List<String> b(List<String> list, List<V2NIMConversationOperationResult> list2) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (list2 != null && !list2.isEmpty()) {
                for (String str : list) {
                    Iterator<V2NIMConversationOperationResult> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        if (str.equals(it.next().getConversationId())) {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        arrayList.add(str);
                    }
                }
            } else {
                arrayList.addAll(list);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public synchronized List<V2NIMConversation> f(Collection<V2NIMConversation> collection) {
        return a(collection, true, true, false, null, null);
    }

    public synchronized com.netease.nimlib.v2.conversation.b.c b(com.netease.nimlib.v2.conversation.b.c cVar) {
        return a(cVar, false);
    }

    public synchronized void a(boolean z) {
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshUnread start,isNotify:" + z);
            try {
                HashMap map = new HashMap();
                int unreadCount = 0;
                for (V2NIMConversation v2NIMConversation : this.f17112b.values()) {
                    unreadCount += v2NIMConversation.getUnreadCount();
                    for (V2NIMConversationFilter v2NIMConversationFilter : this.f17113c.keySet()) {
                        if (a(v2NIMConversation, v2NIMConversationFilter)) {
                            Integer num = map.get(v2NIMConversationFilter);
                            map.put(v2NIMConversationFilter, Integer.valueOf((num == null ? 0 : num.intValue()) + v2NIMConversation.getUnreadCount()));
                        }
                    }
                }
                a(map, z);
                a(unreadCount, z);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshUnread error", th);
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshUnread end，totalUnreadCount:" + this.d);
        }
    }

    public synchronized void b(boolean z) {
        if (com.netease.nimlib.c.m()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllConversationLastMessage start, onlyDeleteLocal = " + z);
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            Iterator<V2NIMConversation> it = this.f17111a.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
                if (!z || cVar.d()) {
                    ContentValues contentValues = new ContentValues();
                    cVar.a(contentValues);
                    map.put(cVar.getConversationId(), contentValues);
                    arrayList.add(cVar);
                }
            }
            V2ConversationDBHelper.getInstance().lambda$updateConversationsAsync$1(map);
            com.netease.nimlib.v2.k.b.b(arrayList);
            i.a().a(new com.netease.nimlib.v2.l.b.b());
        }
    }

    public synchronized List<V2NIMConversation> e(Collection<V2NIMConversation> collection) {
        return a(collection, false, (Collection<V2NIMConversation>) null, (Collection<String>) null);
    }

    public V2NIMError a(V2NIMConversationFilter v2NIMConversationFilter) {
        if (!com.netease.nimlib.c.m()) {
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_ILLEGAL_STATE.getCode(), "not v2 mode");
        }
        if (v2NIMConversationFilter == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "subscribeConversationFilter error,filter is null");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER.getCode(), "filter is null");
        }
        if (this.f17113c.containsKey(v2NIMConversationFilter)) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "subscribeConversationFilter error,filter is already subscribed");
            return new com.netease.nimlib.v2.f.a(V2NIMErrorCode.V2NIM_ERROR_CODE_RESOURCE_ALREADY_EXIST.getCode(), "filter is already subscribed");
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "subscribeConversationFilter start,filter:" + v2NIMConversationFilter);
        int unreadCount = 0;
        for (V2NIMConversation v2NIMConversation : this.f17112b.values()) {
            if (a(v2NIMConversation, v2NIMConversationFilter)) {
                unreadCount += v2NIMConversation.getUnreadCount();
            }
        }
        this.f17113c.put(v2NIMConversationFilter, Integer.valueOf(unreadCount));
        com.netease.nimlib.v2.k.b.a(v2NIMConversationFilter, unreadCount);
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "subscribeConversationFilter end, unreadCount:" + unreadCount + ",filter:" + v2NIMConversationFilter);
        return null;
    }

    public synchronized void b(String str) {
        if (com.netease.nimlib.c.m()) {
            if (TextUtils.isEmpty(str)) {
                com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "refreshConversationsLastMessage conversationIds is null");
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshConversationsLastMessage start, conversationId = " + str);
            a((List<String>) f.a(str));
        }
    }

    public synchronized boolean b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversation conversationId is null");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversation start, conversationId = " + str + "，clearMessage = " + z);
        com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) this.f17112b.get(str);
        if (cVar == null) {
            return false;
        }
        this.f17112b.remove(str);
        this.f17111a.remove(cVar);
        V2ConversationDBHelper.getInstance().deleteConversation(str, z);
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversation end, cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
        return true;
    }

    public V2NIMConversationResult a(long j, int i) {
        return a(j, i, (V2NIMConversationOption) null);
    }

    public synchronized V2NIMConversationResult a(long j, int i, V2NIMConversationOption v2NIMConversationOption) {
        e eVar = new e();
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        eVar.a(0L);
        boolean z = true;
        eVar.a(true);
        eVar.a(arrayList);
        if (this.f17111a.isEmpty()) {
            return eVar;
        }
        long sortOrder = 0;
        int i2 = 0;
        int i3 = 0;
        for (V2NIMConversation v2NIMConversation : this.f17111a) {
            i2++;
            if (j == 0 || v2NIMConversation.getSortOrder() < j) {
                if (a(v2NIMConversation, v2NIMConversationOption)) {
                    arrayList.add(v2NIMConversation);
                    i3++;
                    sortOrder = v2NIMConversation.getSortOrder();
                    if (i3 >= i) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (i3 >= i && i2 != this.f17111a.size()) {
            z = false;
        }
        if (!z) {
            j2 = sortOrder;
        }
        eVar.a(j2);
        eVar.a(z);
        return eVar;
    }

    public synchronized boolean b(List<V2NIMConversation> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations start, conversations.size = " + list.size());
                ArrayList arrayList = new ArrayList();
                Iterator<V2NIMConversation> it = list.iterator();
                while (it.hasNext()) {
                    String conversationId = it.next().getConversationId();
                    arrayList.add(conversationId);
                    V2NIMConversation v2NIMConversation = this.f17112b.get(conversationId);
                    if (v2NIMConversation != null) {
                        this.f17112b.remove(conversationId);
                        this.f17111a.remove(v2NIMConversation);
                    }
                }
                V2ConversationDBHelper.getInstance().deleteConversationsAsync(arrayList, false);
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations end, cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
                return true;
            }
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations conversationIds is null");
        return false;
    }

    public List<V2NIMConversation> a(List<String> list, List<V2NIMConversationOperationResult> list2) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            if (list2 != null && !list2.isEmpty()) {
                for (String str : list) {
                    Iterator<V2NIMConversationOperationResult> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        if (str.equals(it.next().getConversationId())) {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        arrayList.add(str);
                    }
                }
            } else {
                arrayList.addAll(list);
            }
            return d(arrayList);
        }
        return new ArrayList();
    }

    public synchronized boolean b(List<String> list, boolean z) {
        if (list != null) {
            if (!list.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations start, conversationIds = " + list + "，clearMessage = " + z);
                for (String str : list) {
                    V2NIMConversation v2NIMConversation = this.f17112b.get(str);
                    if (v2NIMConversation != null) {
                        this.f17112b.remove(str);
                        this.f17111a.remove(v2NIMConversation);
                    }
                }
                V2ConversationDBHelper.getInstance().deleteConversationsAsync(list, z);
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations end, cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
                return true;
            }
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversations conversationIds is null");
        return false;
    }

    public synchronized V2NIMConversation a(String str) {
        if (!this.f17112b.isEmpty() && !TextUtils.isEmpty(str)) {
            return this.f17112b.get(str);
        }
        return null;
    }

    public synchronized boolean a(com.netease.nimlib.v2.conversation.b.c cVar) {
        if (cVar == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "insertConversation conversation is null");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "insertConversation start, conversationId = " + cVar.getConversationId());
        String conversationId = cVar.getConversationId();
        V2NIMConversation v2NIMConversation = this.f17112b.get(conversationId);
        if (v2NIMConversation != null) {
            this.f17111a.remove(v2NIMConversation);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "insertConversation remove old conversation = " + v2NIMConversation + ",new conversation = " + cVar + ",conversationCacheSet size = " + this.f17111a.size());
        }
        this.f17112b.put(conversationId, cVar);
        this.f17111a.add(cVar);
        V2ConversationDBHelper.getInstance().insertOrReplaceConversationAsync(cVar);
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "insertConversation end, conversationId = " + conversationId + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
        return true;
    }

    public List<V2NIMConversation> b(String str, long j) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByGroup clearUnreadGroupId is empty");
            return arrayList;
        }
        if (this.f17112b.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByGroup cache is empty");
            return arrayList;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByGroup start clearUnreadGroupId = " + str + " clearUnreadVersion = " + j);
        HashMap map = new HashMap();
        Iterator<V2NIMConversation> it = this.f17112b.values().iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
            List<String> groupIds = cVar.getGroupIds();
            if (cVar.b(7, j) && !f.c((Collection) groupIds) && groupIds.contains(str)) {
                if (cVar.getUnreadCount() > 0) {
                    cVar.a(0);
                    map.put(cVar.getConversationId(), cVar.b(cVar.getUnreadCount()));
                    arrayList.add(cVar);
                }
                cVar.a(7, j);
            }
        }
        if (!map.isEmpty()) {
            V2ConversationDBHelper.getInstance().updateConversationsAsync(map);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByGroup end changedConversations size = " + arrayList.size() + ",clearUnreadGroupId = " + str + " clearUnreadVersion = " + j);
        return arrayList;
    }

    public synchronized com.netease.nimlib.v2.conversation.b.c a(com.netease.nimlib.v2.conversation.b.c cVar, boolean z) {
        if (cVar == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversation conversation is null");
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation start, conversationId = " + cVar.getConversationId() + ",allowInsert = " + z);
        String conversationId = cVar.getConversationId();
        if (TextUtils.isEmpty(conversationId)) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversation conversationId is empty");
            return null;
        }
        com.netease.nimlib.v2.conversation.b.c cVar2 = (com.netease.nimlib.v2.conversation.b.c) this.f17112b.get(conversationId);
        if (cVar2 == null) {
            if (z && cVar.c() == 0) {
                this.f17112b.put(conversationId, cVar);
                this.f17111a.add(cVar);
                V2ConversationDBHelper.getInstance().insertOrReplaceConversationAsync(cVar);
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation end, conversationId = " + conversationId + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
                return cVar;
            }
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversation oldConversation is null,conversationId = " + conversationId);
            return null;
        }
        ContentValues contentValues = new ContentValues();
        com.netease.nimlib.v2.conversation.b.c cVarA = cVar2.a(cVar, contentValues);
        if (cVarA == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversation newConversation is null");
            return null;
        }
        if (cVarA.c() != 0) {
            this.f17111a.remove(cVar2);
            this.f17112b.remove(conversationId);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation remove old conversation = " + cVar2 + ",new conversation = " + cVar + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
            V2ConversationDBHelper.getInstance().deleteConversationAsync(conversationId, false);
            StringBuilder sb = new StringBuilder();
            sb.append("updateConversation delete conversation = ");
            sb.append(cVarA);
            sb.append(",cacheHashMap size = ");
            sb.append(this.f17112b.size());
            sb.append(",conversationCacheSet size = ");
            sb.append(this.f17111a.size());
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", sb.toString());
            return cVarA;
        }
        if (contentValues.size() <= 0) {
            return null;
        }
        this.f17111a.remove(cVar2);
        this.f17112b.put(conversationId, cVarA);
        this.f17111a.add(cVarA);
        V2ConversationDBHelper.getInstance().completeData(cVarA);
        V2ConversationDBHelper.getInstance().updateConversationAsync(conversationId, contentValues);
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation update conversationId = " + conversationId + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
        return cVarA;
    }

    public synchronized void a(String str, boolean z) {
        if (com.netease.nimlib.c.m()) {
            if (TextUtils.isEmpty(str)) {
                com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "clearConversationLastMessage conversationId is null");
                return;
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearConversationLastMessage start, conversationId = " + str + ",onlyDeleteLocal = " + z);
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a().a(str);
            if (cVar == null) {
                return;
            }
            if (!z || cVar.d()) {
                ContentValues contentValues = new ContentValues();
                cVar.a(contentValues);
                V2ConversationDBHelper.getInstance().lambda$updateConversationAsync$0(str, contentValues);
                ArrayList arrayList = new ArrayList();
                arrayList.add(cVar);
                com.netease.nimlib.v2.k.b.b(arrayList);
                i.a().a(new d(Collections.singletonList(str)));
            }
        }
    }

    public synchronized void a(com.netease.nimlib.v2.i.a.a aVar, boolean z) {
        if (com.netease.nimlib.c.m()) {
            if (aVar == null) {
                com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "deleteConversationLastMessage message is null");
            } else {
                a(f.a(aVar), z);
            }
        }
    }

    public synchronized void a(List<? extends com.netease.nimlib.v2.i.a.a> list, boolean z) {
        V2NIMMessageRefer messageRefer;
        if (com.netease.nimlib.c.m()) {
            if (list != null && !list.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversationsLastMessage start, messageList.size = " + list.size() + ",onlyDeleteLocal = " + z);
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator<? extends com.netease.nimlib.v2.i.a.a> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    com.netease.nimlib.v2.i.a.a next = it.next();
                    String strConversationId = V2NIMConversationIdUtil.conversationId(next.getSessionId(), next.getConversationTypeV1());
                    com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a(strConversationId);
                    if (cVar != null && (!z || cVar.d())) {
                        V2NIMLastMessage lastMessage = cVar.getLastMessage();
                        if (lastMessage != null && (messageRefer = lastMessage.getMessageRefer()) != null && messageRefer.getMessageClientId() != null && messageRefer.getMessageClientId().equals(next.getMessageClientId())) {
                            ContentValues contentValues = new ContentValues();
                            cVar.a(strConversationId, contentValues);
                            map.put(strConversationId, contentValues);
                            arrayList.add(cVar);
                            break;
                        }
                    }
                }
                V2ConversationDBHelper.getInstance().lambda$updateConversationsAsync$1(map);
                com.netease.nimlib.v2.k.b.b(arrayList);
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversationsLastMessage end, updateConversationList.size = " + arrayList.size());
                return;
            }
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "deleteConversationsLastMessage messageList is empty");
        }
    }

    public synchronized void a(com.netease.nimlib.v2.i.a.a aVar, com.netease.nimlib.push.packet.b.c cVar) {
        if (com.netease.nimlib.c.m()) {
            if (aVar != null && cVar != null) {
                String strConversationId = V2NIMConversationIdUtil.conversationId(aVar.getSessionId(), aVar.getConversationTypeV1());
                com.netease.nimlib.v2.conversation.b.c cVar2 = (com.netease.nimlib.v2.conversation.b.c) a().a(strConversationId);
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "revokeConversationsLastMessage start, conversationId = " + strConversationId);
                if (cVar2 == null) {
                    com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage v2NIMConversation is null");
                    return;
                }
                V2NIMLastMessage lastMessage = cVar2.getLastMessage();
                if (lastMessage == null) {
                    com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage lastMessage is null");
                    return;
                }
                V2NIMMessageRefer messageRefer = lastMessage.getMessageRefer();
                if (messageRefer == null) {
                    com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage messageRefer is null");
                    return;
                }
                String messageClientId = messageRefer.getMessageClientId();
                if (TextUtils.isEmpty(messageClientId)) {
                    com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage messageClientId is empty");
                    return;
                }
                if (!messageClientId.equals(aVar.getMessageClientId())) {
                    com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage messageClientId is not equal");
                    return;
                }
                if (lastMessage.getLastMessageState() != V2NIMLastMessageState.V2NIM_MESSAGE_STATE_REVOKED) {
                    com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "revokeConversationsLastMessage update last message");
                    ContentValues contentValues = new ContentValues();
                    cVar2.a(strConversationId, cVar.b(), contentValues);
                    V2ConversationDBHelper.getInstance().lambda$updateConversationAsync$0(strConversationId, contentValues);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(cVar2);
                    com.netease.nimlib.v2.k.b.b(arrayList);
                }
                return;
            }
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "revokeConversationsLastMessage message is null or property is null");
        }
    }

    public synchronized void a(List<String> list) {
        V2NIMLastMessage lastMessage;
        if (com.netease.nimlib.c.m()) {
            if (list != null && !list.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "refreshConversationsLastMessage start, conversationIds.size = " + list.size());
                HashMap map = new HashMap();
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String next = it.next();
                    com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a(next);
                    if (cVar != null && (lastMessage = cVar.getLastMessage()) != null && lastMessage.getLastMessageState() == V2NIMLastMessageState.V2NIM_LAST_MESSAGE_STATE_CLIENT_FILL) {
                        ContentValues contentValues = new ContentValues();
                        cVar.a(next, contentValues);
                        map.put(next, contentValues);
                        arrayList.add(cVar);
                        break;
                    }
                }
                V2ConversationDBHelper.getInstance().lambda$updateConversationsAsync$1(map);
                com.netease.nimlib.v2.k.b.b(arrayList);
                return;
            }
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "refreshConversationsLastMessage conversationIds is empty");
        }
    }

    public synchronized boolean a(IMMessageImpl iMMessageImpl, V2NIMLastMessageState v2NIMLastMessageState) {
        if (!com.netease.nimlib.c.m()) {
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV1Message start");
        return a(com.netease.nimlib.v2.i.a.b.a(iMMessageImpl), v2NIMLastMessageState);
    }

    public synchronized boolean a(IMMessageImpl iMMessageImpl, MsgStatusEnum msgStatusEnum, V2NIMLastMessageState v2NIMLastMessageState, boolean z) {
        if (!com.netease.nimlib.c.m()) {
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV1Message start");
        com.netease.nimlib.v2.i.b.d dVarA = com.netease.nimlib.v2.i.a.b.a(iMMessageImpl);
        dVarA.setStatus(msgStatusEnum);
        return a(dVarA, v2NIMLastMessageState, z);
    }

    public synchronized boolean a(com.netease.nimlib.v2.i.b.d dVar, V2NIMLastMessageState v2NIMLastMessageState) {
        return a(dVar, v2NIMLastMessageState, false);
    }

    public synchronized boolean a(com.netease.nimlib.v2.i.b.d dVar, V2NIMLastMessageState v2NIMLastMessageState, boolean z) {
        V2NIMMessageRefer messageRefer;
        if (!com.netease.nimlib.c.m()) {
            return false;
        }
        if (dVar == null) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversationByV2Message message is null");
            return false;
        }
        String conversationId = dVar.getConversationId();
        if (TextUtils.isEmpty(conversationId)) {
            com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversationByV2Message conversationId is empty");
            return false;
        }
        if (!dVar.getMessageConfig().isLastMessageUpdateEnabled()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message conversationUpdateEnabled is false");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message start, conversationId = " + conversationId);
        com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) this.f17112b.get(conversationId);
        if (cVar != null) {
            V2NIMLastMessage lastMessage = cVar.getLastMessage();
            if (lastMessage != null && (messageRefer = lastMessage.getMessageRefer()) != null) {
                if (messageRefer.getCreateTime() > dVar.getCreateTime()) {
                    com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message end,last message time > current message time, conversationId = " + conversationId);
                    return false;
                }
                if (messageRefer.getCreateTime() == dVar.getCreateTime() && !z) {
                    com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message end,last message time = current message time, conversationId = " + conversationId);
                    return false;
                }
            }
            ContentValues contentValues = new ContentValues();
            cVar.a(dVar, v2NIMLastMessageState, contentValues);
            this.f17111a.remove(cVar);
            this.f17111a.add(cVar);
            V2ConversationDBHelper.getInstance().lambda$updateConversationAsync$0(conversationId, contentValues);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message update conversationId = " + conversationId + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
            ArrayList arrayList = new ArrayList();
            arrayList.add(cVar);
            com.netease.nimlib.v2.k.b.b(arrayList);
        } else {
            com.netease.nimlib.v2.conversation.b.c cVarA = com.netease.nimlib.v2.conversation.b.c.a(dVar);
            this.f17112b.put(conversationId, cVarA);
            this.f17111a.add(cVarA);
            V2ConversationDBHelper.getInstance().completeData(cVarA);
            V2ConversationDBHelper.getInstance().insertOrReplaceConversation(cVarA);
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversationByV2Message insert conversationId = " + conversationId + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
            com.netease.nimlib.v2.k.b.a(cVarA);
        }
        return true;
    }

    public synchronized List<V2NIMConversation> a(Collection<V2NIMConversation> collection, boolean z, Collection<V2NIMConversation> collection2, Collection<String> collection3) {
        return a(collection, z, false, true, collection2, collection3);
    }

    public synchronized List<V2NIMConversation> a(Collection<V2NIMConversation> collection, boolean z, boolean z2, boolean z3, Collection<V2NIMConversation> collection2, Collection<String> collection3) {
        ArrayList arrayList = new ArrayList();
        if (collection != null && !collection.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations start, conversations size = " + collection.size() + ",allowInsert = " + z + ",updateDBSync = " + z2 + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
            HashMap map = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (V2NIMConversation v2NIMConversation : collection) {
                com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) v2NIMConversation;
                String conversationId = cVar.getConversationId();
                if (!TextUtils.isEmpty(conversationId)) {
                    com.netease.nimlib.v2.conversation.b.c cVar2 = (com.netease.nimlib.v2.conversation.b.c) this.f17112b.get(conversationId);
                    if (cVar2 == null) {
                        if (z && cVar.c() == 0) {
                            this.f17112b.put(conversationId, cVar);
                            this.f17111a.add(cVar);
                            arrayList3.add(cVar);
                            if (z3) {
                                V2ConversationDBHelper.getInstance().completeData(cVar);
                            }
                        }
                    } else {
                        ContentValues contentValues = new ContentValues();
                        com.netease.nimlib.v2.conversation.b.c cVarA = cVar2.a(cVar, contentValues);
                        if (cVarA.c() != 0) {
                            this.f17112b.remove(conversationId);
                            this.f17111a.remove(cVar2);
                            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations remove old conversation = " + cVar2 + ",new conversation = " + v2NIMConversation + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
                            arrayList2.add(conversationId);
                        } else if (contentValues.size() > 0) {
                            arrayList.add(cVarA);
                            map.put(conversationId, contentValues);
                            this.f17111a.remove(cVar2);
                            this.f17112b.put(conversationId, cVarA);
                            this.f17111a.add(cVarA);
                            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations remove old conversation = " + cVar2 + ",new conversation = " + v2NIMConversation + ",cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
                            if (z3) {
                                V2ConversationDBHelper.getInstance().completeData(cVarA);
                            }
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                if (collection3 != null) {
                    collection3.addAll(arrayList2);
                }
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations delete conversationIds = " + arrayList2);
                if (z2) {
                    V2ConversationDBHelper.getInstance().deleteConversations(arrayList2, false);
                } else {
                    V2ConversationDBHelper.getInstance().deleteConversationsAsync(arrayList2, false);
                }
            }
            if (!arrayList3.isEmpty()) {
                if (collection2 != null) {
                    collection2.addAll(arrayList3);
                }
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations insert conversations size = " + arrayList3.size());
                if (z2) {
                    V2ConversationDBHelper.getInstance().insertOrReplaceConversations(arrayList3);
                } else {
                    V2ConversationDBHelper.getInstance().insertOrReplaceConversationsAsync(arrayList3);
                }
            }
            if (!map.isEmpty()) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations update conversations size = " + map.size());
                if (z2) {
                    V2ConversationDBHelper.getInstance().lambda$updateConversationsAsync$1(map);
                } else {
                    V2ConversationDBHelper.getInstance().updateConversationsAsync(map);
                }
            }
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversations end, cacheHashMap size = " + this.f17112b.size() + ",conversationCacheSet size = " + this.f17111a.size());
            return arrayList;
        }
        com.netease.nimlib.log.c.b.a.f("V2ConversationCacheHelper", "updateConversations conversations is null");
        return arrayList;
    }

    public synchronized V2NIMConversation a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && str2 != null) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) a(str);
            if (cVar == null) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation localExtension conversation is null");
                return null;
            }
            cVar.d(str2);
            V2ConversationDBHelper.getInstance().updateConversationAsync(str, str2);
            return cVar;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateConversation localExtension conversationId is null or localExtension is null");
        return null;
    }

    public synchronized List<V2NIMConversation> a(String str, long j) {
        ArrayList arrayList = new ArrayList();
        if (this.f17112b.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversationGroup cache is empty");
            return arrayList;
        }
        HashMap map = new HashMap();
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversationGroup start groupId = " + str + " deleteConversationGroupVersion = " + j);
        Iterator<V2NIMConversation> it = this.f17112b.values().iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
            List<String> groupIds = cVar.getGroupIds();
            if (!f.c((Collection) groupIds) && cVar.b(4, j) && groupIds.contains(str)) {
                groupIds.remove(str);
                cVar.a(4, j);
                map.put(cVar.getConversationId(), cVar.b(groupIds));
                arrayList.add(cVar);
            }
        }
        if (!map.isEmpty()) {
            V2ConversationDBHelper.getInstance().updateConversationsAsync(map);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "deleteConversationGroup end changedConversations size = " + arrayList.size() + ",groupId = " + str + " deleteConversationGroupVersion = " + j);
        return arrayList;
    }

    public synchronized List<V2NIMConversation> a(long j) {
        ArrayList arrayList = new ArrayList();
        if (this.f17112b.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread cache is empty");
            return arrayList;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread start clearUnreadVersion = " + j);
        HashMap map = new HashMap();
        Iterator<V2NIMConversation> it = this.f17112b.values().iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
            if (cVar.b(7, j)) {
                if (cVar.getUnreadCount() > 0) {
                    cVar.a(0);
                    map.put(cVar.getConversationId(), cVar.b(cVar.getUnreadCount()));
                    arrayList.add(cVar);
                }
                cVar.a(7, j);
            }
        }
        if (!map.isEmpty()) {
            V2ConversationDBHelper.getInstance().updateConversationsAsync(map);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearAllUnread end changedConversations size = " + arrayList.size() + ",clearUnreadVersion = " + j);
        return arrayList;
    }

    public List<V2NIMConversation> a(List<V2NIMConversationType> list, long j) {
        ArrayList arrayList = new ArrayList();
        if (f.c((Collection) list)) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByTypes clearUnreadConversationTypeList is empty");
            return arrayList;
        }
        if (this.f17112b.isEmpty()) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByTypes cache is empty");
            return arrayList;
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByTypes start clearUnreadConversationTypeList size = " + list.size() + " clearUnreadVersion = " + j);
        HashMap map = new HashMap();
        Iterator<V2NIMConversation> it = this.f17112b.values().iterator();
        while (it.hasNext()) {
            com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) it.next();
            if (cVar.b(7, j) && list.contains(cVar.getType())) {
                if (cVar.getUnreadCount() > 0) {
                    cVar.a(0);
                    map.put(cVar.getConversationId(), cVar.b(cVar.getUnreadCount()));
                    arrayList.add(cVar);
                }
                cVar.a(7, j);
            }
        }
        if (!map.isEmpty()) {
            V2ConversationDBHelper.getInstance().updateConversationsAsync(map);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "clearUnreadByTypes end changedConversations size = " + arrayList.size() + ",clearUnreadConversationTypeList size = " + list.size() + " clearUnreadVersion = " + j);
        return arrayList;
    }

    private boolean a(V2NIMConversation v2NIMConversation, V2NIMConversationOption v2NIMConversationOption) {
        if (v2NIMConversation == null) {
            return false;
        }
        if (v2NIMConversationOption == null) {
            return true;
        }
        List<V2NIMConversationType> conversationTypes = v2NIMConversationOption.getConversationTypes();
        List<String> conversationGroupIds = v2NIMConversationOption.getConversationGroupIds();
        boolean zIsOnlyUnread = v2NIMConversationOption.isOnlyUnread();
        boolean zC = f.c((Collection) conversationTypes);
        boolean zC2 = conversationGroupIds == null;
        boolean z = !zIsOnlyUnread;
        if (!f.c((Collection) conversationTypes)) {
            zC = conversationTypes.contains(v2NIMConversation.getType());
        }
        if (conversationGroupIds != null) {
            if (conversationGroupIds.isEmpty()) {
                zC2 = f.c((Collection) v2NIMConversation.getGroupIds());
            } else {
                List<String> groupIds = v2NIMConversation.getGroupIds();
                Iterator<String> it = conversationGroupIds.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (groupIds.contains(it.next())) {
                        zC2 = true;
                        break;
                    }
                }
            }
        }
        if (zIsOnlyUnread) {
            z = v2NIMConversation.getUnreadCount() > 0;
        }
        return zC && zC2 && z;
    }

    private boolean a(V2NIMConversation v2NIMConversation, V2NIMConversationFilter v2NIMConversationFilter) {
        if (v2NIMConversation == null || v2NIMConversationFilter == null) {
            return false;
        }
        Set<V2NIMConversationType> conversationTypeSet = v2NIMConversationFilter.getConversationTypeSet();
        String conversationGroupId = v2NIMConversationFilter.getConversationGroupId();
        boolean zIsIgnoreMuted = v2NIMConversationFilter.isIgnoreMuted();
        boolean zC = f.c((Collection) conversationTypeSet);
        boolean z = conversationGroupId == null;
        boolean z2 = !zIsIgnoreMuted;
        if (!f.c((Collection) conversationTypeSet)) {
            zC = conversationTypeSet.contains(v2NIMConversation.getType());
        }
        if (conversationGroupId != null) {
            List<String> groupIds = v2NIMConversation.getGroupIds();
            z = groupIds != null && groupIds.contains(conversationGroupId);
        }
        if (zIsIgnoreMuted) {
            z2 = !v2NIMConversation.isMute();
        }
        return zC && z && z2;
    }

    protected synchronized void a(@NonNull Map<String, V2NIMConversation> map, boolean z, final long j) {
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateCache start isAll:" + z + " syncCursor:" + j + " cache:" + map.size());
        if (z) {
            this.f17112b.clear();
            this.f17111a.clear();
            for (V2NIMConversation v2NIMConversation : map.values()) {
                com.netease.nimlib.v2.conversation.b.c cVar = (com.netease.nimlib.v2.conversation.b.c) v2NIMConversation;
                if (cVar != null && cVar.c() == 0) {
                    this.f17112b.put(v2NIMConversation.getConversationId(), v2NIMConversation);
                    this.f17111a.add(v2NIMConversation);
                }
            }
            final ArrayList arrayList = new ArrayList(this.f17112b.values());
            V2ConversationDBHelper.getInstance().executeDBTask(new Runnable() { // from class: pl4
                @Override // java.lang.Runnable
                public final void run() {
                    a.a(arrayList, j);
                }
            });
        } else {
            com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateCache reset db end isAll:false syncCursor:" + j);
            com.netease.nimlib.v2.n.b.a(j);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateCache end isAll:" + z + " syncCursor:" + j + " cache:" + this.f17112b.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ArrayList arrayList, long j) {
        if (f.c((Collection) arrayList) || V2ConversationDBHelper.getInstance().resetConversations(arrayList)) {
            com.netease.nimlib.v2.n.b.a(j);
        }
        com.netease.nimlib.log.c.b.a.d("V2ConversationCacheHelper", "updateCache reset db end isAll:true syncCursor:" + j);
    }
}
