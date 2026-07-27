package com.netease.nimlib.qchat;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.o.f;
import com.netease.nimlib.qchat.d;
import com.netease.nimlib.qchat.d.b.bc;
import com.netease.nimlib.qchat.d.b.bo;
import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.qchat.model.aa;
import com.netease.nimlib.qchat.model.ac;
import com.netease.nimlib.qchat.model.ae;
import com.netease.nimlib.sdk.qchat.enums.QChatNotifyReason;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatAddServerRoleMembersAttachment;
import com.netease.nimlib.sdk.qchat.model.systemnotification.QChatDeleteServerRoleMembersAttachment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Long, QChatServerUnreadInfo> f16227a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<QChatChannelIdInfo, QChatUnreadInfo> f16228b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<QChatChannelIdInfo, Boolean> f16229c = new HashMap();
    private final Map<QChatChannelIdInfo, Set<QChatMessageImpl>> d = new HashMap();
    private final Map<QChatChannelIdInfo, Set<QChatMessageImpl>> e = new HashMap();
    private final Map<Long, QChatSubscribeType> f = new LinkedHashMap();
    private final Map<QChatChannelIdInfo, QChatSubscribeType> g = new LinkedHashMap();
    private final Set<Long> h = new LinkedHashSet();
    private final Map<QChatChannelIdInfo, QChatUnreadInfo> i = new LinkedHashMap();
    private final Map<QChatChannelIdInfo, QChatSubscribeType> j = new LinkedHashMap();
    private final Set<Long> k = new HashSet();
    private final Set<QChatChannelIdInfo> l = new HashSet();
    private final Set<Long> m = new HashSet();
    private final Handler n = com.netease.nimlib.c.b.a.c().a("qchat_cache_executor");
    private final Map<Long, aa> o = new HashMap();
    private final Map<Long, Boolean> p = new HashMap();
    private final Map<Long, Set<QChatMessageImpl>> q = new HashMap();
    private final Map<Long, Set<QChatMessageImpl>> r = new HashMap();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f16230a = new d();
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<QChatUnreadInfo> f16231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<QChatChannelIdInfo, QChatUnreadInfo> f16232b;

        public b(Map<QChatChannelIdInfo, QChatUnreadInfo> map, List<QChatUnreadInfo> list) {
            this.f16232b = map;
            this.f16231a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int mentionedCount;
            List<QChatUnreadInfo> list = this.f16231a;
            if (list == null || list.size() == 0) {
                return;
            }
            Map<Long, QChatServerUnreadInfo> mapB = d.a().b();
            HashMap map = new HashMap();
            for (QChatUnreadInfo qChatUnreadInfo : this.f16231a) {
                long serverId = qChatUnreadInfo.getServerId();
                ac acVar = (ac) map.get(Long.valueOf(serverId));
                if (acVar == null) {
                    QChatServerUnreadInfo qChatServerUnreadInfo = mapB.get(Long.valueOf(serverId));
                    if (qChatServerUnreadInfo != null) {
                        int unreadCount = qChatServerUnreadInfo.getUnreadCount();
                        mentionedCount = qChatServerUnreadInfo.getMentionedCount();
                        i = unreadCount;
                    } else {
                        i = 0;
                        mentionedCount = 0;
                    }
                    ac acVar2 = new ac(serverId, i, mentionedCount, qChatUnreadInfo.getMaxCount());
                    map.put(Long.valueOf(serverId), acVar2);
                    acVar = acVar2;
                }
                Map<QChatChannelIdInfo, QChatUnreadInfo> map2 = this.f16232b;
                QChatUnreadInfo qChatUnreadInfo2 = map2 == null ? null : map2.get(new QChatChannelIdInfo(serverId, qChatUnreadInfo.getChannelId()));
                int mentionedCount2 = qChatUnreadInfo.getMentionedCount();
                if (qChatUnreadInfo2 != null) {
                    mentionedCount2 -= qChatUnreadInfo2.getMentionedCount();
                }
                int mentionedCount3 = acVar.getMentionedCount() + mentionedCount2;
                if (mentionedCount3 < 0) {
                    acVar.b(0);
                } else if (mentionedCount3 > acVar.getMaxCount()) {
                    acVar.b(acVar.getMaxCount());
                } else {
                    acVar.b(mentionedCount3);
                }
                int unreadCount2 = qChatUnreadInfo.getUnreadCount();
                if (qChatUnreadInfo2 != null) {
                    unreadCount2 -= qChatUnreadInfo2.getUnreadCount();
                }
                int unreadCount3 = acVar.getUnreadCount() + unreadCount2;
                if (unreadCount3 < 0) {
                    acVar.a(0);
                } else if (unreadCount3 > acVar.getMaxCount()) {
                    acVar.a(acVar.getMaxCount());
                } else {
                    acVar.a(unreadCount3);
                }
            }
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                Long l = (Long) entry.getKey();
                QChatServerUnreadInfo qChatServerUnreadInfo2 = mapB.get(l);
                ac acVar3 = (ac) entry.getValue();
                if (!acVar3.equals(qChatServerUnreadInfo2)) {
                    mapB.put(l, acVar3);
                    arrayList.add(acVar3);
                }
            }
            if (arrayList.size() == 0) {
                return;
            }
            k.a(new com.netease.nimlib.qchat.b.g(arrayList));
        }
    }

    public static d a() {
        return a.f16230a;
    }

    private synchronized void j() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : new HashSet(this.q.entrySet())) {
            if (!this.o.containsKey(entry.getKey())) {
                return;
            }
            arrayList.add(entry.getKey());
            aa aaVar = this.o.get(entry.getKey());
            if (aaVar.b() != null) {
                for (QChatMessageImpl qChatMessageImpl : (Set) entry.getValue()) {
                    if (qChatMessageImpl.getMentionedRoleIdList() != null) {
                        Iterator it = qChatMessageImpl.getMentionedRoleIdList().iterator();
                        while (it.hasNext()) {
                            if (aaVar.b().contains((Long) it.next())) {
                                c(qChatMessageImpl);
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.q.remove((Long) it2.next());
        }
        arrayList.clear();
        for (Map.Entry entry2 : new HashSet(this.r.entrySet())) {
            if (!this.o.containsKey(entry2.getKey())) {
                return;
            }
            arrayList.add(entry2.getKey());
            aa aaVar2 = this.o.get(entry2.getKey());
            if (aaVar2.b() != null) {
                for (QChatMessageImpl qChatMessageImpl2 : (Set) entry2.getValue()) {
                    if (qChatMessageImpl2.getMentionedRoleIdList() != null) {
                        Iterator it3 = qChatMessageImpl2.getMentionedRoleIdList().iterator();
                        while (it3.hasNext()) {
                            if (aaVar2.b().contains((Long) it3.next())) {
                                d(qChatMessageImpl2);
                            }
                        }
                    }
                }
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            this.r.remove((Long) it4.next());
        }
        arrayList.clear();
    }

    public synchronized Map<Long, QChatServerUnreadInfo> b() {
        return this.f16227a;
    }

    public synchronized void c() {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "reset");
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.i.clear();
        this.j.clear();
        this.k.clear();
        this.l.clear();
        this.m.clear();
        d();
    }

    public synchronized void d() {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "resetUnread");
        this.f16227a.clear();
        this.f16228b.clear();
        this.f16229c.clear();
        this.d.clear();
        this.e.clear();
        this.o.clear();
        this.p.clear();
        this.q.clear();
        this.r.clear();
    }

    public synchronized Map<QChatSubscribeType, Set<Long>> e() {
        HashMap map;
        map = new HashMap();
        for (Long l : new HashSet(this.f.keySet())) {
            QChatSubscribeType qChatSubscribeType = this.f.get(l);
            Set hashSet = (Set) map.get(qChatSubscribeType);
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(qChatSubscribeType, hashSet);
            }
            hashSet.add(l);
        }
        return map;
    }

    public synchronized Map<QChatSubscribeType, Set<QChatChannelIdInfo>> f() {
        HashMap map;
        map = new HashMap();
        for (QChatChannelIdInfo qChatChannelIdInfo : new HashSet(this.g.keySet())) {
            QChatSubscribeType qChatSubscribeType = this.g.get(qChatChannelIdInfo);
            Set hashSet = (Set) map.get(qChatSubscribeType);
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(qChatSubscribeType, hashSet);
            }
            hashSet.add(qChatChannelIdInfo);
        }
        for (QChatChannelIdInfo qChatChannelIdInfo2 : new HashSet(this.j.keySet())) {
            QChatSubscribeType qChatSubscribeType2 = this.j.get(qChatChannelIdInfo2);
            Set hashSet2 = (Set) map.get(qChatSubscribeType2);
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
                map.put(qChatSubscribeType2, hashSet2);
            }
            hashSet2.add(qChatChannelIdInfo2);
        }
        return map;
    }

    public synchronized List<Long> g() {
        if (this.k.size() == 0) {
            return null;
        }
        return new ArrayList(this.k);
    }

    public synchronized List<QChatChannelIdInfo> h() {
        if (this.l.size() == 0) {
            return null;
        }
        return new ArrayList(this.l);
    }

    public synchronized List<Long> i() {
        if (this.m.size() == 0) {
            return null;
        }
        return new ArrayList(this.m);
    }

    public synchronized void a(List<Long> list, QChatSubscribeType qChatSubscribeType, boolean z) {
        if (list == null) {
            return;
        }
        if (z) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                this.f.remove(it.next());
            }
        } else {
            Iterator<Long> it2 = list.iterator();
            while (it2.hasNext()) {
                this.f.put(it2.next(), qChatSubscribeType);
            }
        }
    }

    public synchronized void b(List<QChatChannelIdInfo> list, QChatSubscribeType qChatSubscribeType, boolean z) {
        if (list == null) {
            return;
        }
        if (qChatSubscribeType == null) {
            return;
        }
        if (qChatSubscribeType == QChatSubscribeType.SERVER_MSG) {
            return;
        }
        if (qChatSubscribeType.getValue() >= QChatSubscribeType.CHANNEL_MSG_TYPING.getValue()) {
            if (z) {
                Iterator<QChatChannelIdInfo> it = list.iterator();
                while (it.hasNext()) {
                    this.j.remove(it.next());
                }
            } else {
                Iterator<QChatChannelIdInfo> it2 = list.iterator();
                while (it2.hasNext()) {
                    this.j.put(it2.next(), qChatSubscribeType);
                }
            }
        } else if (z) {
            Iterator<QChatChannelIdInfo> it3 = list.iterator();
            while (it3.hasNext()) {
                this.g.remove(it3.next());
            }
        } else {
            Iterator<QChatChannelIdInfo> it4 = list.iterator();
            while (it4.hasNext()) {
                this.g.put(it4.next(), qChatSubscribeType);
            }
        }
    }

    public synchronized void a(List<Long> list, List<QChatUnreadInfo> list2) {
        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("cacheAutoSubscribe: serverIds=%s, channelIds of unreadInfos=%s", com.netease.nimlib.o.f.f(list), com.netease.nimlib.o.f.f(com.netease.nimlib.o.f.c(list2, new f.b() { // from class: a15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return Long.valueOf(((QChatUnreadInfo) obj).getChannelId());
            }
        }))));
        com.netease.nimlib.o.f.a(this.h, list);
        if (com.netease.nimlib.o.f.d((Collection) list2)) {
            for (QChatUnreadInfo qChatUnreadInfo : list2) {
                this.i.put(new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId()), qChatUnreadInfo);
            }
        }
    }

    public synchronized void e(List<QChatUnreadInfo> list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (QChatUnreadInfo qChatUnreadInfo : list) {
            QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId());
            QChatUnreadInfo qChatUnreadInfoD = d(qChatChannelIdInfo);
            if (qChatUnreadInfoD != null && qChatUnreadInfo.getTime() < qChatUnreadInfoD.getTime()) {
                com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("updateUnreadInfoCache but getTime mismatch %s %s", qChatUnreadInfo, qChatUnreadInfoD));
            } else {
                this.f16228b.put(qChatChannelIdInfo, qChatUnreadInfo);
                if (!a(qChatUnreadInfoD, qChatUnreadInfo)) {
                    map.put(qChatChannelIdInfo, qChatUnreadInfoD);
                    a(qChatUnreadInfo);
                    arrayList.add(qChatUnreadInfo);
                }
            }
        }
        a(map, arrayList);
    }

    public synchronized boolean c(long j) {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "removeFromAutoSubscribeServerCache: serverId=" + j);
        return this.h.remove(Long.valueOf(j));
    }

    public synchronized Set<QChatChannelIdInfo> d(List<Long> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return null;
        }
        com.netease.nimlib.log.b.h("removeSubscribeChannelAsVisitorCache: serverIds = " + list);
        HashSet hashSet = new HashSet();
        for (QChatChannelIdInfo qChatChannelIdInfo : this.l) {
            if (list.contains(qChatChannelIdInfo.getServerId())) {
                hashSet.add(qChatChannelIdInfo);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.l.remove((QChatChannelIdInfo) it.next());
        }
        return hashSet;
    }

    public synchronized void c(List<Long> list, boolean z) {
        if (list == null) {
            return;
        }
        com.netease.nimlib.log.b.h("cacheEnterServerAsVisitor: serverIds = " + list + ",remove = " + z);
        if (z) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                this.m.remove(it.next());
            }
        } else {
            this.m.addAll(list);
        }
    }

    public synchronized void b(final Long l) {
        if (l == null) {
            return;
        }
        com.netease.nimlib.log.b.h("removeChannelSubscribeTypes: serverId = " + l);
        com.netease.nimlib.o.f.a(this.g.entrySet(), new f.b() { // from class: f05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.b(l, (Map.Entry) obj);
            }
        });
        com.netease.nimlib.o.f.a(this.j.entrySet(), new f.b() { // from class: u05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.a(l, (Map.Entry) obj);
            }
        });
    }

    public synchronized boolean a(long j) {
        if (this.m.size() == 0) {
            return false;
        }
        return this.m.contains(Long.valueOf(j));
    }

    public synchronized void f(List<Long> list) {
        if (list != null) {
            if (list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (Long l : list) {
                    if (this.o.containsKey(l)) {
                        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("requestingServerRoles skip as cache: %s %s", l, this.o.get(l)));
                    } else if (this.p.containsKey(l) && this.p.get(l) != null && this.p.get(l).booleanValue()) {
                        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("requestingServerRoles skip as requesting: %s %s", l, this.p.get(l)));
                    } else {
                        arrayList.add(l);
                        this.p.put(l, Boolean.TRUE);
                    }
                }
                if (arrayList.size() == 0) {
                    com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("requestingServerRoles skip as requestServerIds null", new Object[0]));
                    return;
                }
                if (arrayList.size() <= 10) {
                    com.netease.nimlib.log.b.h(String.format("QChatCache requestingServerRoles size %s < MAX_SUBSCRIBE_LIMIT %s", Integer.valueOf(arrayList.size()), 100));
                    e.j().b(new bc(arrayList));
                } else {
                    com.netease.nimlib.log.b.h(String.format("QChatCache requestingServerRoles size %s", Integer.valueOf(arrayList.size())));
                    int size = list.size() / 10;
                    int size2 = list.size() % 10;
                    int i = 0;
                    while (i < size) {
                        int i2 = i * 10;
                        i++;
                        List<Long> listSubList = list.subList(i2, i * 10);
                        com.netease.nimlib.log.c.b.a.c("QChatCache", String.format("QChatCache requestingServerRoles size %s cycle %s", Integer.valueOf(listSubList.size()), Integer.valueOf(size)));
                        e.j().b(new bc(listSubList));
                    }
                    if (size2 > 0) {
                        int i3 = size * 10;
                        List<Long> listSubList2 = list.subList(i3, size2 + i3);
                        bc bcVar = new bc(listSubList2);
                        com.netease.nimlib.log.c.b.a.c("QChatCache", String.format("QChatCache requestingServerRoles size %s remainder %s", Integer.valueOf(listSubList2.size()), Integer.valueOf(size)));
                        e.j().b(bcVar);
                    }
                }
                return;
            }
        }
        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("requestingServerRoles skip as serverIds null", new Object[0]));
    }

    public synchronized QChatSubscribeType a(Long l) {
        if (l == null) {
            return null;
        }
        com.netease.nimlib.log.b.h("removeServerSubscribeType: serverId = " + l);
        return this.f.remove(l);
    }

    public synchronized List<Long> c(List<Long> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return null;
        }
        com.netease.nimlib.log.b.h("removeSubscribeServerAsVisitorCache: serverIds = " + list);
        ArrayList arrayList = new ArrayList();
        for (Long l : list) {
            if (this.k.remove(l)) {
                arrayList.add(l);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(Long l, Map.Entry entry) {
        return Boolean.valueOf(entry.getKey() != null && l.equals(((QChatChannelIdInfo) entry.getKey()).getServerId()));
    }

    public synchronized void b(List<QChatChannelIdInfo> list) {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "removeAutoSubscribeChannelCache: channelIdInfos = " + com.netease.nimlib.o.f.f(list));
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return;
        }
        Iterator<QChatChannelIdInfo> it = list.iterator();
        while (it.hasNext()) {
            this.i.remove(it.next());
        }
    }

    public synchronized QChatUnreadInfo d(QChatChannelIdInfo qChatChannelIdInfo) {
        return this.f16228b.get(qChatChannelIdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Long l, Map.Entry entry) {
        return Boolean.valueOf(entry.getKey() != null && l.equals(((QChatChannelIdInfo) entry.getKey()).getServerId()));
    }

    public synchronized aa d(long j) {
        return this.o.get(Long.valueOf(j));
    }

    private synchronized void d(QChatMessageImpl qChatMessageImpl) {
        c(qChatMessageImpl, false);
    }

    public synchronized void a(QChatChannelIdInfo qChatChannelIdInfo) {
        if (qChatChannelIdInfo == null) {
            return;
        }
        com.netease.nimlib.log.b.h("removeServerSubscribeType: channelIdInfo = " + qChatChannelIdInfo);
        this.g.remove(qChatChannelIdInfo);
        this.j.remove(qChatChannelIdInfo);
    }

    private synchronized void e(QChatChannelIdInfo qChatChannelIdInfo) {
        if (qChatChannelIdInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new QChatChannelIdInfo(qChatChannelIdInfo.getServerId().longValue(), qChatChannelIdInfo.getChannelId().longValue()));
        e.j().b(new bo(arrayList));
        this.f16229c.put(qChatChannelIdInfo, Boolean.TRUE);
    }

    public synchronized void b(final long j) {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "removeAutoSubscribeChannelCache: serverId = " + j);
        com.netease.nimlib.o.f.a(this.i.entrySet(), new f.b() { // from class: r15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.a(j, (Map.Entry) obj);
            }
        });
    }

    public synchronized boolean c(Long l) {
        if (l == null) {
            return false;
        }
        return this.m.contains(l);
    }

    public synchronized void a(List<Long> list) {
        com.netease.nimlib.log.c.b.a.d("QChatCache", "removeAutoSubscribeServerCache: serverIds = " + com.netease.nimlib.o.f.f(list));
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return;
        }
        final HashSet hashSet = new HashSet(list);
        com.netease.nimlib.o.f.a(this.h, new f.b() { // from class: n15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return Boolean.valueOf(hashSet.contains((Long) obj));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean c(com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.util.Map<com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo, java.lang.Boolean> r0 = r2.f16229c     // Catch: java.lang.Throwable -> L1c
            boolean r0 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1c
            java.util.Map<com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo, java.lang.Boolean> r1 = r2.f16229c     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L1c
            boolean r3 = r0.equals(r3)     // Catch: java.lang.Throwable -> L1c
            if (r3 == 0) goto L19
            r3 = 1
            goto L1a
        L19:
            r3 = 0
        L1a:
            monitor-exit(r2)
            return r3
        L1c:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.qchat.d.c(com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo):boolean");
    }

    private synchronized void c(QChatMessageImpl qChatMessageImpl) {
        c(qChatMessageImpl, true);
    }

    public synchronized QChatUnreadInfo b(long j, long j2, boolean z) {
        if (z) {
            return this.i.remove(new QChatChannelIdInfo(j, j2));
        }
        return this.i.get(new QChatChannelIdInfo(j, j2));
    }

    public synchronized void e(long j) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        f(arrayList);
    }

    private synchronized void c(QChatMessageImpl qChatMessageImpl, boolean z) {
        if (e(qChatMessageImpl)) {
            QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatMessageImpl.getQChatServerId(), qChatMessageImpl.getQChatChannelId());
            QChatUnreadInfo qChatUnreadInfoD = d(qChatChannelIdInfo);
            if (qChatUnreadInfoD == null) {
                com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("modifyMentionedRoles %s by id but unreadInfo is null %s", Boolean.valueOf(z), qChatMessageImpl));
                return;
            }
            if (!(qChatUnreadInfoD instanceof ae)) {
                com.netease.nimlib.log.c.b.a.f("QChatCache", String.format("modifyMentionedRoles %s by id but %s", Boolean.valueOf(z), qChatUnreadInfoD));
                return;
            }
            HashMap map = new HashMap();
            map.put(qChatChannelIdInfo, ((ae) qChatUnreadInfoD).a());
            ((ae) qChatUnreadInfoD).b(qChatUnreadInfoD.getMentionedCount() + 1);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(qChatUnreadInfoD);
            a(map, arrayList);
        }
    }

    public synchronized Map<QChatSubscribeType, Set<QChatChannelIdInfo>> b(Long l, boolean z) {
        QChatSubscribeType qChatSubscribeTypeRemove;
        QChatSubscribeType qChatSubscribeTypeRemove2;
        if (l == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (QChatChannelIdInfo qChatChannelIdInfo : new HashSet(this.g.keySet())) {
            if (l.equals(qChatChannelIdInfo.getServerId())) {
                if (z) {
                    qChatSubscribeTypeRemove2 = this.g.remove(qChatChannelIdInfo);
                } else {
                    qChatSubscribeTypeRemove2 = this.g.get(qChatChannelIdInfo);
                }
                if (qChatSubscribeTypeRemove2 != null) {
                    Set hashSet = (Set) map.get(qChatSubscribeTypeRemove2);
                    if (hashSet == null) {
                        hashSet = new HashSet();
                        map.put(qChatSubscribeTypeRemove2, hashSet);
                    }
                    hashSet.add(qChatChannelIdInfo);
                }
            }
        }
        for (QChatChannelIdInfo qChatChannelIdInfo2 : new HashSet(this.j.keySet())) {
            if (l.equals(qChatChannelIdInfo2.getServerId())) {
                if (z) {
                    qChatSubscribeTypeRemove = this.j.remove(qChatChannelIdInfo2);
                } else {
                    qChatSubscribeTypeRemove = this.j.get(qChatChannelIdInfo2);
                }
                if (qChatSubscribeTypeRemove != null) {
                    Set hashSet2 = (Set) map.get(qChatSubscribeTypeRemove);
                    if (hashSet2 == null) {
                        hashSet2 = new HashSet();
                        map.put(qChatSubscribeTypeRemove, hashSet2);
                    }
                    hashSet2.add(qChatChannelIdInfo2);
                }
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(long j, Map.Entry entry) {
        QChatChannelIdInfo qChatChannelIdInfo = (QChatChannelIdInfo) entry.getKey();
        return Boolean.valueOf(qChatChannelIdInfo == null || qChatChannelIdInfo.getServerId().longValue() == j);
    }

    private synchronized boolean e(QChatMessageImpl qChatMessageImpl) {
        if (qChatMessageImpl == null) {
            return false;
        }
        QChatUnreadInfo qChatUnreadInfo = this.f16228b.get(new QChatChannelIdInfo(qChatMessageImpl.getQChatServerId(), qChatMessageImpl.getQChatChannelId()));
        if (qChatUnreadInfo == null) {
            com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("needUpdateUnreadForMentionedRoles but unreadInfo null %s", qChatMessageImpl));
            return false;
        }
        if (qChatMessageImpl.getUpdateTime() > qChatUnreadInfo.getTime()) {
            return true;
        }
        com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("needUpdateUnreadForMentionedRoles but getTime mismatch %s", qChatMessageImpl));
        return false;
    }

    public synchronized QChatSubscribeType a(Long l, boolean z) {
        if (l == null) {
            return null;
        }
        if (z) {
            return this.f.remove(l);
        }
        return this.f.get(l);
    }

    public synchronized Pair<QChatChannelIdInfo, List<QChatSubscribeType>> a(long j, long j2, boolean z) {
        QChatSubscribeType qChatSubscribeTypeRemove;
        QChatSubscribeType qChatSubscribeTypeRemove2;
        QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(j, j2);
        ArrayList arrayList = new ArrayList();
        if (z) {
            qChatSubscribeTypeRemove = this.g.remove(qChatChannelIdInfo);
            qChatSubscribeTypeRemove2 = this.j.remove(qChatChannelIdInfo);
        } else {
            qChatSubscribeTypeRemove = this.g.get(qChatChannelIdInfo);
            qChatSubscribeTypeRemove2 = this.j.get(qChatChannelIdInfo);
        }
        if (qChatSubscribeTypeRemove != null) {
            arrayList.add(qChatSubscribeTypeRemove);
        }
        if (qChatSubscribeTypeRemove2 != null) {
            arrayList.add(qChatSubscribeTypeRemove2);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return new Pair<>(qChatChannelIdInfo, arrayList);
    }

    private synchronized void f(long j) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (QChatChannelIdInfo qChatChannelIdInfo : new HashSet(this.f16228b.keySet())) {
            if (Objects.equals(qChatChannelIdInfo.getServerId(), Long.valueOf(j))) {
                hashSet.add(qChatChannelIdInfo);
                hashSet2.add(qChatChannelIdInfo);
                if (hashSet2.size() == 100) {
                    a(hashSet2);
                    hashSet2.clear();
                }
            }
        }
        a(hashSet2);
        hashSet2.clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            this.f16228b.remove((QChatChannelIdInfo) it.next());
        }
    }

    public synchronized List<QChatChannelIdInfo> a(long j, boolean z) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<Map.Entry<QChatChannelIdInfo, QChatUnreadInfo>> it = this.i.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<QChatChannelIdInfo, QChatUnreadInfo> next = it.next();
            if (next != null && next.getKey() != null) {
                QChatChannelIdInfo key = next.getKey();
                if (key.getServerId().longValue() == j) {
                    arrayList.add(key);
                    if (z) {
                        it.remove();
                    }
                }
            } else {
                it.remove();
            }
        }
        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("getChannelAutoSubscribeCache: serverId=%s, remove=%s, result=%s", Long.valueOf(j), Boolean.valueOf(z), arrayList));
        return arrayList;
    }

    public synchronized void b(List<QChatChannelIdInfo> list, boolean z) {
        if (list == null) {
            return;
        }
        com.netease.nimlib.log.b.h("cacheSubscribeChannelAsVisitor: channelIdInfos = " + list + ",remove = " + z);
        if (z) {
            Iterator<QChatChannelIdInfo> it = list.iterator();
            while (it.hasNext()) {
                this.l.remove(it.next());
            }
        } else {
            this.l.addAll(list);
        }
    }

    public synchronized boolean b(QChatChannelIdInfo qChatChannelIdInfo) {
        if (qChatChannelIdInfo == null) {
            return false;
        }
        com.netease.nimlib.log.b.h("removeSubscribeChannelAsVisitorCache: channelIdInfo = " + qChatChannelIdInfo);
        return this.l.remove(qChatChannelIdInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(List list, Map.Entry entry) {
        return Boolean.valueOf(entry.getKey() != null && list.contains(((QChatChannelIdInfo) entry.getKey()).getServerId()));
    }

    public synchronized void a(List<Long> list, boolean z) {
        if (list == null) {
            return;
        }
        com.netease.nimlib.log.b.h("cacheSubscribeServerAsVisitor: serverIds = " + list + ",remove = " + z);
        if (z) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                this.k.remove(it.next());
            }
        } else {
            this.k.addAll(list);
        }
    }

    public synchronized void b(QChatMessageImpl qChatMessageImpl) {
        b(qChatMessageImpl, false);
    }

    private synchronized void b(QChatMessageImpl qChatMessageImpl, boolean z) {
        if (a(qChatMessageImpl, z)) {
            QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatMessageImpl.getQChatServerId(), qChatMessageImpl.getQChatChannelId());
            QChatUnreadInfo qChatUnreadInfoD = d(qChatChannelIdInfo);
            if (qChatUnreadInfoD instanceof ae) {
                HashMap map = new HashMap();
                map.put(qChatChannelIdInfo, ((ae) qChatUnreadInfoD).a());
                int i = z ? 1 : -1;
                ((ae) qChatUnreadInfoD).a(qChatUnreadInfoD.getUnreadCount() + i);
                if (qChatMessageImpl.isMentionedAll()) {
                    ((ae) qChatUnreadInfoD).b(qChatUnreadInfoD.getMentionedCount() + i);
                } else if (qChatMessageImpl.getMentionedAccidListOfRole() != null && qChatMessageImpl.getMentionedAccidListOfRole().size() > 0) {
                    HashSet hashSet = new HashSet(qChatMessageImpl.getMentionedAccidListOfRole());
                    if (TextUtils.isEmpty(com.netease.nimlib.e.b()) && hashSet.contains(com.netease.nimlib.e.b())) {
                        ((ae) qChatUnreadInfoD).b(qChatUnreadInfoD.getMentionedCount() + i);
                    }
                } else if (qChatMessageImpl.getMentionedRoleIdList() != null && qChatMessageImpl.getMentionedRoleIdList().size() > 0) {
                    aa aaVar = this.o.get(Long.valueOf(qChatMessageImpl.getQChatServerId()));
                    if (aaVar == null) {
                        if (z) {
                            if (!this.q.containsKey(Long.valueOf(qChatMessageImpl.getQChatServerId())) || this.q.get(Long.valueOf(qChatMessageImpl.getQChatServerId())) == null) {
                                this.q.put(Long.valueOf(qChatMessageImpl.getQChatServerId()), new HashSet());
                            }
                            this.q.get(Long.valueOf(qChatMessageImpl.getQChatServerId())).add(qChatMessageImpl);
                        } else {
                            if (!this.r.containsKey(Long.valueOf(qChatMessageImpl.getQChatServerId())) || this.r.get(Long.valueOf(qChatMessageImpl.getQChatServerId())) == null) {
                                this.r.put(Long.valueOf(qChatMessageImpl.getQChatServerId()), new HashSet());
                            }
                            this.r.get(Long.valueOf(qChatMessageImpl.getQChatServerId())).add(qChatMessageImpl);
                        }
                        e(qChatMessageImpl.getQChatServerId());
                    } else {
                        Iterator it = qChatMessageImpl.getMentionedRoleIdList().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Long l = (Long) it.next();
                            if (l != null && aaVar.b().contains(l)) {
                                ((ae) qChatUnreadInfoD).b(qChatUnreadInfoD.getMentionedCount() + i);
                                break;
                            }
                        }
                    }
                } else if (qChatMessageImpl.isMentionedMe()) {
                    ((ae) qChatUnreadInfoD).b(qChatUnreadInfoD.getMentionedCount() + i);
                }
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(qChatUnreadInfoD);
                a(map, arrayList);
            }
        }
    }

    public synchronized void a(final List<Long> list, long j) {
        ae aeVar;
        if (list != null) {
            if (list.size() != 0) {
                Map<QChatChannelIdInfo, QChatUnreadInfo> map = new HashMap<>();
                ArrayList<QChatUnreadInfo> arrayList = new ArrayList(this.f16228b.values());
                if (!this.d.isEmpty()) {
                    com.netease.nimlib.o.f.a(this.d.entrySet(), new f.b() { // from class: f15
                        @Override // com.netease.nimlib.o.f.b
                        public final Object transform(Object obj) {
                            return d.b(list, (Map.Entry) obj);
                        }
                    });
                }
                if (!this.e.isEmpty()) {
                    com.netease.nimlib.o.f.a(this.e.entrySet(), new f.b() { // from class: j15
                        @Override // com.netease.nimlib.o.f.b
                        public final Object transform(Object obj) {
                            return d.a(list, (Map.Entry) obj);
                        }
                    });
                }
                for (QChatUnreadInfo qChatUnreadInfo : arrayList) {
                    QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId());
                    if (list.contains(Long.valueOf(qChatUnreadInfo.getServerId())) && (aeVar = (ae) d(qChatChannelIdInfo)) != null) {
                        map.put(qChatChannelIdInfo, aeVar);
                        ae aeVarA = aeVar.a();
                        aeVarA.a(0);
                        aeVarA.b(0);
                        aeVarA.a(j);
                        aeVarA.b(j);
                        this.f16228b.put(qChatChannelIdInfo, aeVarA);
                    }
                }
                ArrayList arrayList2 = new ArrayList(list.size());
                Iterator<Long> it = list.iterator();
                while (it.hasNext()) {
                    ac acVar = (ac) this.f16227a.get(it.next());
                    if (acVar != null) {
                        acVar.a(0);
                        acVar.b(0);
                        arrayList2.add(acVar);
                    }
                }
                a(map, new ArrayList<>(this.f16228b.values()));
                k.a(new com.netease.nimlib.qchat.b.g(arrayList2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(List list, Map.Entry entry) {
        return Boolean.valueOf(entry.getKey() != null && list.contains(((QChatChannelIdInfo) entry.getKey()).getServerId()));
    }

    private synchronized void a(QChatUnreadInfo qChatUnreadInfo) {
        QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId());
        if (c(qChatChannelIdInfo)) {
            this.f16229c.put(qChatChannelIdInfo, Boolean.FALSE);
            if (this.d.containsKey(qChatChannelIdInfo)) {
                Iterator<QChatMessageImpl> it = this.d.get(qChatChannelIdInfo).iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
                this.d.remove(qChatChannelIdInfo);
            }
            if (this.e.containsKey(qChatChannelIdInfo)) {
                Iterator<QChatMessageImpl> it2 = this.e.get(qChatChannelIdInfo).iterator();
                while (it2.hasNext()) {
                    b(it2.next());
                }
                this.e.remove(qChatChannelIdInfo);
            }
            j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022 A[Catch: all -> 0x001b, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x0007, B:7:0x000d, B:14:0x0022, B:15:0x0026, B:17:0x002c, B:19:0x0042, B:20:0x0050, B:22:0x006c, B:23:0x007a, B:24:0x009d), top: B:29:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void b(java.util.List<java.lang.Long> r7, java.util.List<com.netease.nimlib.qchat.model.aa> r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r7 == 0) goto L1e
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Throwable -> L1b
        L7:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L1b
            java.util.Map<java.lang.Long, java.lang.Boolean> r1 = r6.p     // Catch: java.lang.Throwable -> L1b
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1b
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L1b
            goto L7
        L1b:
            r7 = move-exception
            goto La2
        L1e:
            if (r8 != 0) goto L22
            monitor-exit(r6)
            return
        L22:
            java.util.Iterator r7 = r8.iterator()     // Catch: java.lang.Throwable -> L1b
        L26:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L1b
            if (r8 == 0) goto L9d
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L1b
            com.netease.nimlib.qchat.model.aa r8 = (com.netease.nimlib.qchat.model.aa) r8     // Catch: java.lang.Throwable -> L1b
            java.util.Map<java.lang.Long, com.netease.nimlib.qchat.model.aa> r0 = r6.o     // Catch: java.lang.Throwable -> L1b
            long r1 = r8.a()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto L50
            java.util.Map<java.lang.Long, com.netease.nimlib.qchat.model.aa> r0 = r6.o     // Catch: java.lang.Throwable -> L1b
            long r1 = r8.a()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            r0.put(r1, r8)     // Catch: java.lang.Throwable -> L1b
            goto L26
        L50:
            long r0 = r8.c()     // Catch: java.lang.Throwable -> L1b
            java.util.Map<java.lang.Long, com.netease.nimlib.qchat.model.aa> r2 = r6.o     // Catch: java.lang.Throwable -> L1b
            long r3 = r8.a()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L1b
            com.netease.nimlib.qchat.model.aa r2 = (com.netease.nimlib.qchat.model.aa) r2     // Catch: java.lang.Throwable -> L1b
            long r2 = r2.c()     // Catch: java.lang.Throwable -> L1b
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto L7a
            java.util.Map<java.lang.Long, com.netease.nimlib.qchat.model.aa> r0 = r6.o     // Catch: java.lang.Throwable -> L1b
            long r1 = r8.a()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            r0.put(r1, r8)     // Catch: java.lang.Throwable -> L1b
            goto L26
        L7a:
            java.lang.String r0 = "QChatCache"
            java.lang.String r1 = "onServerRoleIdsUpdate skip %s %s"
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L1b
            r3 = 0
            r2[r3] = r8     // Catch: java.lang.Throwable -> L1b
            java.util.Map<java.lang.Long, com.netease.nimlib.qchat.model.aa> r3 = r6.o     // Catch: java.lang.Throwable -> L1b
            long r4 = r8.a()     // Catch: java.lang.Throwable -> L1b
            java.lang.Long r8 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r8 = r3.get(r8)     // Catch: java.lang.Throwable -> L1b
            r3 = 1
            r2[r3] = r8     // Catch: java.lang.Throwable -> L1b
            java.lang.String r8 = java.lang.String.format(r1, r2)     // Catch: java.lang.Throwable -> L1b
            com.netease.nimlib.log.c.b.a.d(r0, r8)     // Catch: java.lang.Throwable -> L1b
            goto L26
        L9d:
            r6.j()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r6)
            return
        La2:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.qchat.d.b(java.util.List, java.util.List):void");
    }

    private synchronized boolean a(QChatMessageImpl qChatMessageImpl, boolean z) {
        if (qChatMessageImpl == null) {
            return false;
        }
        if (qChatMessageImpl.isHistoryEnable() && qChatMessageImpl.isNeedBadge()) {
            if (TextUtils.equals(qChatMessageImpl.getFromAccount(), com.netease.nimlib.e.b())) {
                return false;
            }
            long qChatServerId = qChatMessageImpl.getQChatServerId();
            long qChatChannelId = qChatMessageImpl.getQChatChannelId();
            QChatNotifyReason notifyReason = qChatMessageImpl.getNotifyReason();
            if (qChatServerId > 0 && qChatChannelId > 0 && qChatMessageImpl.getTime() >= 0 && notifyReason != null) {
                QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(qChatServerId, qChatChannelId);
                if (this.l.contains(qChatChannelIdInfo)) {
                    return false;
                }
                QChatUnreadInfo qChatUnreadInfoD = d(qChatChannelIdInfo);
                if (qChatUnreadInfoD != null) {
                    if (qChatMessageImpl.getUpdateTime() <= qChatUnreadInfoD.getTime()) {
                        com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("needUpdateUnreadInfo by message but getTime mismatch %s %s", qChatMessageImpl, qChatUnreadInfoD));
                        return false;
                    }
                    if (z) {
                        if (qChatMessageImpl.getTime() <= qChatUnreadInfoD.getLastMsgTime()) {
                            com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("needUpdateUnreadInfo by message but LastMsgTime mismatch %s %s", qChatMessageImpl, qChatUnreadInfoD));
                            return false;
                        }
                    } else if (qChatMessageImpl.getTime() <= qChatUnreadInfoD.getAckTimeTag()) {
                        com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("needUpdateUnreadInfo by message STATUS_DELETE but AckTimeTag mismatch %s %s", qChatMessageImpl, qChatUnreadInfoD));
                        return false;
                    }
                    return true;
                }
                com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("increaseUnreadInfo but unreadInfo == null %s", notifyReason));
                if (notifyReason == QChatNotifyReason.notifyAll) {
                    if (!c(qChatChannelIdInfo)) {
                        e(qChatChannelIdInfo);
                        e(qChatServerId);
                    } else if (z) {
                        if (!this.d.containsKey(qChatChannelIdInfo)) {
                            this.d.put(qChatChannelIdInfo, new HashSet());
                        }
                        this.d.get(qChatChannelIdInfo).add(qChatMessageImpl);
                    } else {
                        if (!this.e.containsKey(qChatChannelIdInfo)) {
                            this.e.put(qChatChannelIdInfo, new HashSet());
                        }
                        this.e.get(qChatChannelIdInfo).add(qChatMessageImpl);
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private synchronized void a(Collection<QChatChannelIdInfo> collection) {
        if (collection != null) {
            if (collection.size() != 0) {
                e.j().b(new bo(new ArrayList(collection)));
                Iterator<QChatChannelIdInfo> it = collection.iterator();
                while (it.hasNext()) {
                    this.f16229c.put(it.next(), Boolean.TRUE);
                }
            }
        }
    }

    public synchronized void a(long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return;
        }
        QChatChannelIdInfo qChatChannelIdInfo = new QChatChannelIdInfo(j, j2);
        QChatUnreadInfo qChatUnreadInfoD = d(qChatChannelIdInfo);
        if (qChatUnreadInfoD == null) {
            com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("increaseUnreadInfo by id but unreadInfo is null", new Object[0]));
            return;
        }
        if (!(qChatUnreadInfoD instanceof ae)) {
            com.netease.nimlib.log.c.b.a.f("QChatCache", String.format("increaseUnreadInfo by id but %s", qChatUnreadInfoD));
            return;
        }
        HashMap map = new HashMap();
        map.put(qChatChannelIdInfo, ((ae) qChatUnreadInfoD).a());
        ((ae) qChatUnreadInfoD).a(qChatUnreadInfoD.getUnreadCount() + 1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(qChatUnreadInfoD);
        a(map, arrayList);
    }

    public synchronized void a(QChatMessageImpl qChatMessageImpl) {
        b(qChatMessageImpl, true);
    }

    private synchronized void a(Map<QChatChannelIdInfo, QChatUnreadInfo> map, List<QChatUnreadInfo> list) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (QChatUnreadInfo qChatUnreadInfo : list) {
            if (qChatUnreadInfo instanceof ae) {
                if (qChatUnreadInfo.getUnreadCount() <= qChatUnreadInfo.getMaxCount()) {
                    QChatUnreadInfo qChatUnreadInfo2 = map.get(new QChatChannelIdInfo(qChatUnreadInfo.getServerId(), qChatUnreadInfo.getChannelId()));
                    if (qChatUnreadInfo2 == null) {
                        arrayList.add(qChatUnreadInfo);
                    } else if (qChatUnreadInfo2.getUnreadCount() != qChatUnreadInfo.getUnreadCount() || qChatUnreadInfo2.getMentionedCount() != qChatUnreadInfo.getMentionedCount()) {
                        arrayList.add(qChatUnreadInfo);
                        arrayList2.add(qChatUnreadInfo2);
                    }
                }
                if (qChatUnreadInfo.getUnreadCount() < 0) {
                    ((ae) qChatUnreadInfo).a(0);
                } else if (qChatUnreadInfo.getUnreadCount() > qChatUnreadInfo.getMaxCount()) {
                    ((ae) qChatUnreadInfo).a(qChatUnreadInfo.getMaxCount());
                }
                if (qChatUnreadInfo.getMentionedCount() < 0) {
                    ((ae) qChatUnreadInfo).b(0);
                } else if (qChatUnreadInfo.getMentionedCount() > qChatUnreadInfo.getMaxCount()) {
                    ((ae) qChatUnreadInfo).b(qChatUnreadInfo.getMaxCount());
                }
            }
        }
        if (arrayList.size() == 0) {
            com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("notifyUnreadInfoChanged but notifyUnreadInfos is empty: %s %s", com.netease.nimlib.o.f.f(list), com.netease.nimlib.o.f.f(map.values())));
            return;
        }
        this.n.post(new b(map, arrayList));
        com.netease.nimlib.qchat.b.f fVar = new com.netease.nimlib.qchat.b.f(arrayList);
        fVar.a(arrayList2);
        k.a(fVar);
    }

    public synchronized void a(QChatAddServerRoleMembersAttachment qChatAddServerRoleMembersAttachment, long j) {
        a(qChatAddServerRoleMembersAttachment.getServerId().longValue(), qChatAddServerRoleMembersAttachment.getRoleId().longValue(), qChatAddServerRoleMembersAttachment.getAddAccids(), j, true);
    }

    public synchronized void a(QChatDeleteServerRoleMembersAttachment qChatDeleteServerRoleMembersAttachment, long j) {
        a(qChatDeleteServerRoleMembersAttachment.getServerId().longValue(), qChatDeleteServerRoleMembersAttachment.getRoleId().longValue(), qChatDeleteServerRoleMembersAttachment.getDeleteAccids(), j, false);
    }

    public synchronized void a(long j, long j2, List<String> list, long j3, boolean z) {
        if (list == null) {
            com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("modifyServerRoles %s %s %s %s %s skip as accids null", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z)));
            return;
        }
        HashSet hashSet = new HashSet(list);
        if (!TextUtils.isEmpty(com.netease.nimlib.e.b()) && hashSet.contains(com.netease.nimlib.e.b())) {
            if (this.o.containsKey(Long.valueOf(j)) && this.o.get(Long.valueOf(j)) != null) {
                aa aaVar = this.o.get(Long.valueOf(j));
                if (j3 <= aaVar.c()) {
                    com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("modifyServerRoles %s %s %s %s %s skip as timetag <= %s", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z), Long.valueOf(aaVar.c())));
                    return;
                }
                if (z) {
                    if (aaVar.b().contains(Long.valueOf(j2))) {
                        com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("modifyServerRoles %s %s %s %s %s contains true %s", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z), com.netease.nimlib.o.f.f(aaVar.b())));
                    } else {
                        aaVar.b().add(Long.valueOf(j2));
                    }
                } else if (aaVar.b().contains(Long.valueOf(j2))) {
                    aaVar.b().remove(Long.valueOf(j2));
                } else {
                    com.netease.nimlib.log.c.b.a.e("QChatCache", String.format("modifyServerRoles %s %s %s %s %s contains false %s", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z), com.netease.nimlib.o.f.f(aaVar.b())));
                }
                f(j);
                return;
            }
            com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("modifyServerRoles %s %s %s %s %s skip as containsKey false", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z)));
            f(j);
            return;
        }
        com.netease.nimlib.log.c.b.a.d("QChatCache", String.format("modifyServerRoles %s %s %s %s %s skip as getAccount %s", Long.valueOf(j), Long.valueOf(j2), com.netease.nimlib.o.f.f(list), Long.valueOf(j3), Boolean.valueOf(z), com.netease.nimlib.e.b()));
    }

    private boolean a(QChatUnreadInfo qChatUnreadInfo, QChatUnreadInfo qChatUnreadInfo2) {
        if (qChatUnreadInfo == qChatUnreadInfo2) {
            return true;
        }
        return qChatUnreadInfo != null && qChatUnreadInfo2 != null && qChatUnreadInfo.getServerId() == qChatUnreadInfo2.getServerId() && qChatUnreadInfo.getChannelId() == qChatUnreadInfo2.getChannelId() && qChatUnreadInfo.getUnreadCount() == qChatUnreadInfo2.getUnreadCount() && qChatUnreadInfo.getMentionedCount() == qChatUnreadInfo2.getMentionedCount();
    }
}
