package com.netease.nimlib.qchat.cache;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.qchat.cache.b;
import com.netease.nimlib.sdk.qchat.model.QChatMessageCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final Handler f16223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final Map<String, Long> f16225c;

    @NonNull
    private final Map<String, List<b>> d;

    @NonNull
    private final Set<String> e;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f16226a = new c();
    }

    public static c a() {
        return a.f16226a;
    }

    private boolean a(int i) {
        return i == 1 || i == 2;
    }

    private void c(List<com.netease.nimlib.push.packet.b.c> list) {
        final ArrayList arrayList = new ArrayList();
        f.a((Collection) list, new f.b() { // from class: mv4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f24405a.b(arrayList, (c) obj);
            }
        });
        Map<String, ArrayList<com.netease.nimlib.push.packet.b.c>> mapE = e(list);
        Pair<Set<String>, Set<String>> pairA = a(mapE);
        Iterator it = ((Set) pairA.first).iterator();
        while (it.hasNext()) {
            f(mapE.get((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            d((com.netease.nimlib.push.packet.b.c) it2.next());
        }
        a((Collection<String>) pairA.second);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ QChatMessageCache d(b bVar) {
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "post clear messages");
        c();
    }

    private Map<String, ArrayList<com.netease.nimlib.push.packet.b.c>> e(List<com.netease.nimlib.push.packet.b.c> list) {
        HashMap mapA = f.a((Collection) list, true, new f.b() { // from class: tv4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.e((c) obj);
            }
        });
        Iterator it = mapA.entrySet().iterator();
        while (it.hasNext()) {
            f.b((ArrayList) ((Map.Entry) it.next()).getValue(), new Comparator() { // from class: uv4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return com.netease.nimlib.qchat.cache.c.b((c) obj, (c) obj2);
                }
            });
        }
        return mapA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String f(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        long jE = cVar.e(1);
        long jE2 = cVar.e(2);
        if (jE <= 0 || jE2 <= 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("received qchat message property with invalid server id: %s or channel id: %s", Long.valueOf(jE), Long.valueOf(jE2)));
        }
        return a(jE, jE2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(com.netease.nimlib.push.packet.b.c cVar) {
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "post on message come");
        c(f.a(cVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(com.netease.nimlib.push.packet.b.c cVar) {
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "post on message update");
        c(cVar);
    }

    public void b(final com.netease.nimlib.push.packet.b.c cVar) {
        if (this.f16224b) {
            this.f16223a.post(new Runnable() { // from class: nw4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24674a.g(cVar);
                }
            });
        }
    }

    private c() {
        boolean z = com.netease.nimlib.c.f().enabledQChatMessageCache;
        this.f16224b = z;
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", String.format("init QChatMessageCacheManager, enable: %s, MAX_CHANNEL=%s MAX_MESSAGE_PER_CHANNEL=%s", Boolean.valueOf(z), 100, 20));
        this.d = new ConcurrentHashMap();
        if (!z) {
            this.f16223a = com.netease.nimlib.c.b.a.c().b();
            this.f16225c = new HashMap(0);
            this.e = new HashSet(0);
            return;
        }
        this.f16223a = com.netease.nimlib.c.b.a.c().a("QChatMessageCache");
        this.f16225c = QChatMessageDBHelper.queryChannelsLastTime();
        Set<String> setQueryMissedReplyUuid = QChatMessageDBHelper.queryMissedReplyUuid();
        Set<String> setQueryMissedThreadUuid = QChatMessageDBHelper.queryMissedThreadUuid();
        HashSet hashSet = new HashSet((((setQueryMissedReplyUuid.size() + setQueryMissedThreadUuid.size()) << 2) / 3) + 1);
        this.e = hashSet;
        hashSet.addAll(setQueryMissedReplyUuid);
        hashSet.addAll(setQueryMissedThreadUuid);
    }

    @NonNull
    static String a(long j, long j2) {
        return j + HXBridgeUtil.UNDERLINE_STR + j2;
    }

    @Nullable
    static Pair<Long, Long> a(String str) {
        if (w.a((CharSequence) str)) {
            return null;
        }
        String[] strArrSplit = str.split(HXBridgeUtil.UNDERLINE_STR);
        if (strArrSplit.length < 2) {
            return null;
        }
        try {
            return new Pair<>(Long.valueOf(Long.parseLong(strArrSplit[0])), Long.valueOf(Long.parseLong(strArrSplit[1])));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "invalid session key", th);
            return null;
        }
    }

    private void d(List<com.netease.nimlib.push.packet.b.c> list) {
        if (f.c((Collection) list)) {
            return;
        }
        for (Map.Entry entry : f.a((Collection) list, true, new f.b() { // from class: cw4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.f((c) obj);
            }
        }).entrySet()) {
            String str = (String) entry.getKey();
            Pair<Long, Long> pairA = a(str);
            if (pairA == null) {
                com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("invalid sessionKey %s in handling quick comments", str));
            } else {
                long jLongValue = ((Long) pairA.first).longValue();
                long jLongValue2 = ((Long) pairA.second).longValue();
                if (f.c((Collection) entry.getValue())) {
                    com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("invalid sessionKey %s in handling quick comments", str));
                } else {
                    for (com.netease.nimlib.push.packet.b.c cVar : (ArrayList) entry.getValue()) {
                        a(jLongValue, jLongValue2, cVar.e(3), cVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(List list) {
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "post on quick comments come");
        d((List<com.netease.nimlib.push.packet.b.c>) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(List list) {
        com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", "post on messages come");
        c((List<com.netease.nimlib.push.packet.b.c>) list);
    }

    public void b(final List<com.netease.nimlib.push.packet.b.c> list) {
        if (this.f16224b) {
            this.f16223a.post(new Runnable() { // from class: lw4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f24041a.g(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String e(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        long jE = cVar.e(1);
        long jE2 = cVar.e(2);
        if (jE <= 0 || jE2 <= 0) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("received qchat message property with invalid server id: %s or channel id: %s", Long.valueOf(jE), Long.valueOf(jE2)));
        }
        return a(jE, jE2);
    }

    private void f(final List<com.netease.nimlib.push.packet.b.c> list) {
        if (f.c((Collection) list)) {
            return;
        }
        long jE = list.get(0).e(1);
        long jE2 = list.get(0).e(2);
        c(jE, jE2, list);
        Pair<List<com.netease.nimlib.push.packet.b.c>, List<String>> pairA = a(jE, jE2, list);
        List list2 = (List) pairA.first;
        if (f.d((Collection) list2)) {
            b(jE, jE2, f.c(list2, new f.b() { // from class: iv4
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return this.f22872a.a(list, (c) obj);
                }
            }));
        }
        d(jE, jE2, (List) pairA.second);
    }

    public void b() {
        if (this.f16224b) {
            this.f16223a.post(new Runnable() { // from class: xv4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27879a.d();
                }
            });
        }
    }

    @Nullable
    public List<QChatMessageCache> b(long j, long j2) {
        if (this.f16224b) {
            return f.b(d(j, j2), true, new f.b() { // from class: ev4
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return com.netease.nimlib.qchat.cache.c.d((b) obj);
                }
            });
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean b(List list, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return Boolean.TRUE;
        }
        boolean zA = a(cVar.d(16));
        if (zA) {
            list.add(cVar);
        }
        return Boolean.valueOf(zA);
    }

    public void a(final com.netease.nimlib.push.packet.b.c cVar) {
        if (this.f16224b) {
            this.f16223a.post(new Runnable() { // from class: bw4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2288a.h(cVar);
                }
            });
        }
    }

    private void c(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return;
        }
        String strC = cVar.c(13);
        long jE = cVar.e(1);
        long jE2 = cVar.e(2);
        int iD = cVar.d(16);
        if (QChatMessageDBHelper.queryUuidAmount(strC) <= 0) {
            if (a(iD)) {
                d(cVar);
                return;
            } else {
                c(f.a(cVar));
                return;
            }
        }
        if (a(iD)) {
            d(jE, jE2, f.a(strC));
        } else {
            a(jE, jE2, strC, cVar, null, null);
        }
        d(cVar);
    }

    public void a(final List<com.netease.nimlib.push.packet.b.c> list) {
        if (this.f16224b) {
            this.f16223a.post(new Runnable() { // from class: dw4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20294a.h(list);
                }
            });
        }
    }

    private Pair<Set<String>, Set<String>> a(Map<String, ArrayList<com.netease.nimlib.push.packet.b.c>> map) {
        int i;
        HashSet<String> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (String str : map.keySet()) {
            if (this.f16225c.containsKey(str)) {
                hashSet2.add(str);
            } else {
                hashSet.add(str);
            }
        }
        Iterator it = hashSet2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            ArrayList<com.netease.nimlib.push.packet.b.c> arrayList = map.get(str2);
            Long l = this.f16225c.get(str2);
            if (!f.c((Collection) arrayList) && l != null) {
                long jE = arrayList.get(0).e(7);
                if (jE > l.longValue()) {
                    this.f16225c.put(str2, Long.valueOf(jE));
                }
            } else {
                com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("can not find channel %s from cache or new properties", str2));
            }
        }
        for (String str3 : hashSet) {
            ArrayList<com.netease.nimlib.push.packet.b.c> arrayList2 = map.get(str3);
            if (f.c((Collection) arrayList2)) {
                com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("can not find channel %s new properties", str3));
            } else {
                this.f16225c.put(str3, Long.valueOf(arrayList2.get(0).e(7)));
            }
        }
        if (this.f16225c.size() <= 100) {
            return new Pair<>(map.keySet(), new HashSet(0));
        }
        ArrayList arrayList3 = new ArrayList(this.f16225c.entrySet());
        f.b(arrayList3, new Comparator() { // from class: pw4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return com.netease.nimlib.qchat.cache.c.a((Map.Entry) obj, (Map.Entry) obj2);
            }
        });
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        for (i = 0; i < arrayList3.size(); i++) {
            String str4 = (String) ((Map.Entry) arrayList3.get(i)).getKey();
            if (w.a((CharSequence) str4)) {
                com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null entry or empty session key in sorted last time entry list");
            } else if (i < 100 && map.containsKey(str4)) {
                hashSet4.add(str4);
            } else if (i >= 100 && !hashSet.contains(str4)) {
                hashSet3.add(str4);
            }
        }
        Iterator it2 = hashSet3.iterator();
        while (it2.hasNext()) {
            this.f16225c.remove((String) it2.next());
        }
        return new Pair<>(hashSet4, hashSet3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int b(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        return -Long.compare(cVar.e(7), cVar2.e(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean d(String str, b bVar) {
        if (bVar == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(bVar.a(str) != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(long j, com.netease.nimlib.push.packet.b.c cVar) {
        return Boolean.valueOf(cVar != null && cVar.e(7) >= j);
    }

    private void b(long j, long j2, List<b> list) {
        if (f.c((Collection) list)) {
            return;
        }
        this.d.put(a(j, j2), f.a(list, d(j, j2), 0, new Comparator() { // from class: wv4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return com.netease.nimlib.qchat.cache.c.a((b) obj, (b) obj2);
            }
        }));
        QChatMessageDBHelper.saveMessages(list);
        for (b bVar : list) {
            if (bVar.d()) {
                this.e.add(bVar.c());
            }
            if (bVar.e()) {
                this.e.add(bVar.b());
            }
            String strA = bVar.a();
            if (this.e.contains(strA) && d(bVar.f())) {
                this.e.remove(strA);
            }
        }
    }

    private void d(long j, long j2, List<String> list) {
        if (f.c((Collection) list)) {
            return;
        }
        String strA = a(j, j2);
        List<b> listD = d(j, j2);
        for (final String str : list) {
            int iA = f.a((List) listD, new f.b() { // from class: zv4
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return com.netease.nimlib.qchat.cache.c.b(str, (b) obj);
                }
            });
            if (iA >= 0) {
                listD.remove(iA);
            }
        }
        if (f.c((Collection) listD)) {
            this.f16225c.remove(strA);
        }
        this.d.put(strA, listD);
        QChatMessageDBHelper.deleteMessages(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.netease.nimlib.push.packet.b.c c(b bVar) {
        if (bVar == null) {
            return null;
        }
        return bVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c(String str, b bVar) {
        if (bVar == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(bVar.a(str) != null);
    }

    private void c(long j, long j2, List<com.netease.nimlib.push.packet.b.c> list) {
        List<b> listD = d(j, j2);
        f.b(listD, true, new f.b() { // from class: hw4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.b((b) obj);
            }
        });
        HashSet hashSet = new HashSet(f.b(listD, true, new f.b() { // from class: jw4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.a((b) obj);
            }
        }));
        HashSet hashSet2 = new HashSet(((f.e(list) << 2) / 3) + 1);
        Iterator<com.netease.nimlib.push.packet.b.c> it = list.iterator();
        while (it.hasNext()) {
            String strC = it.next().c(13);
            if (!hashSet.contains(strC) && !hashSet2.contains(strC)) {
                hashSet2.add(strC);
            } else {
                it.remove();
            }
        }
    }

    private boolean d(com.netease.nimlib.push.packet.b.c cVar) {
        long j;
        if (cVar == null) {
            return false;
        }
        String strC = cVar.c(13);
        long jE = cVar.e(1);
        long jE2 = cVar.e(2);
        List<b> listD = d(jE, jE2);
        if (w.a((CharSequence) strC) || jE <= 0 || jE2 <= 0 || f.c((Collection) listD)) {
            return false;
        }
        for (b bVar : listD) {
            if (bVar != null) {
                boolean zB = bVar.b(cVar);
                boolean zC = bVar.c(cVar);
                if (zB || zC) {
                    j = jE2;
                    a(jE, jE2, bVar.a(), null, zC ? bVar.g() : null, zB ? bVar.h() : null);
                } else {
                    j = jE2;
                }
                jE2 = j;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(String str, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(Objects.equals(cVar.c(13), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.netease.nimlib.push.packet.b.c b(b bVar) {
        if (bVar == null) {
            return null;
        }
        return bVar.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(String str, b bVar) {
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null cache in caches");
            return Boolean.FALSE;
        }
        com.netease.nimlib.push.packet.b.c cVarF = bVar.f();
        if (cVarF == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null property in caches");
            return Boolean.FALSE;
        }
        return Boolean.valueOf(Objects.equals(str, cVarF.c(13)));
    }

    private void c(long j, long j2) {
        String strA = a(j, j2);
        this.f16225c.remove(strA);
        if (this.d.containsKey(strA)) {
            this.d.put(strA, new ArrayList(0));
        }
        QChatMessageDBHelper.deleteChannel(j, j2);
    }

    private void c() {
        this.f16225c.clear();
        this.d.clear();
        QChatMessageDBHelper.clearMessages();
    }

    private List<b> d(long j, long j2) {
        String strA = a(j, j2);
        List<b> list = this.d.get(strA);
        if (list != null) {
            return list;
        }
        List<b> listQueryMessages = QChatMessageDBHelper.queryMessages(j, j2);
        this.d.put(strA, listQueryMessages);
        return listQueryMessages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(Map.Entry entry, Map.Entry entry2) {
        return -Long.compare(((Long) entry.getValue()).longValue(), ((Long) entry2.getValue()).longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b a(List list, com.netease.nimlib.push.packet.b.c cVar) {
        Pair<com.netease.nimlib.push.packet.b.c, com.netease.nimlib.push.packet.b.c> pairA = a(cVar, (List<com.netease.nimlib.push.packet.b.c>) list);
        return new b(cVar, (com.netease.nimlib.push.packet.b.c) pairA.first, (com.netease.nimlib.push.packet.b.c) pairA.second, null);
    }

    @NonNull
    private Pair<List<com.netease.nimlib.push.packet.b.c>, List<String>> a(long j, long j2, List<com.netease.nimlib.push.packet.b.c> list) {
        if (f.c((Collection) list)) {
            return new Pair<>(new ArrayList(0), new ArrayList(0));
        }
        ArrayList arrayListB = f.b(d(j, j2), true, new f.b() { // from class: qw4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.c((b) obj);
            }
        });
        List listA = f.a(list, arrayListB, 20, new Comparator() { // from class: rw4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return com.netease.nimlib.qchat.cache.c.a((c) obj, (c) obj2);
            }
        });
        final long jE = f.c((Collection) listA) ? 0L : ((com.netease.nimlib.push.packet.b.c) listA.get(listA.size() - 1)).e(7);
        return new Pair<>(f.d(list, new f.b() { // from class: hv4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.b(jE, (c) obj);
            }
        }), f.b(arrayListB, true, new f.b() { // from class: jv4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.a(jE, (c) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        return -Long.compare(cVar.e(7), cVar2.e(7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(long j, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar != null && cVar.e(7) < j) {
            return cVar.c(13);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(b bVar, b bVar2) {
        return -Long.compare(bVar.f().e(7), bVar2.f().e(7));
    }

    @NonNull
    private Pair<com.netease.nimlib.push.packet.b.c, com.netease.nimlib.push.packet.b.c> a(com.netease.nimlib.push.packet.b.c cVar, List<com.netease.nimlib.push.packet.b.c> list) {
        com.netease.nimlib.push.packet.b.c cVarA;
        if (cVar == null) {
            return new Pair<>(null, null);
        }
        long jE = cVar.e(1);
        long jE2 = cVar.e(2);
        if (jE > 0 && jE2 > 0) {
            List<b> listD = d(jE, jE2);
            final String strC = cVar.c(30);
            if (w.b((CharSequence) strC)) {
                b bVar = (b) f.e(listD, new f.b() { // from class: pv4
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return com.netease.nimlib.qchat.cache.c.d(strC, (b) obj);
                    }
                });
                cVarA = bVar == null ? null : bVar.a(strC);
                if (cVarA == null) {
                    cVarA = (com.netease.nimlib.push.packet.b.c) f.e(list, new f.b() { // from class: qv4
                        @Override // com.netease.nimlib.o.f.b
                        public final Object transform(Object obj) {
                            return com.netease.nimlib.qchat.cache.c.b(strC, (c) obj);
                        }
                    });
                }
            } else {
                cVarA = null;
            }
            final String strC2 = cVar.c(26);
            if (w.b((CharSequence) strC2)) {
                b bVar2 = (b) f.e(listD, new f.b() { // from class: rv4
                    @Override // com.netease.nimlib.o.f.b
                    public final Object transform(Object obj) {
                        return com.netease.nimlib.qchat.cache.c.c(strC2, (b) obj);
                    }
                });
                cVarA = bVar2 != null ? bVar2.a(strC2) : null;
                if (cVarA == null) {
                    cVarA = (com.netease.nimlib.push.packet.b.c) f.e(list, new f.b() { // from class: sv4
                        @Override // com.netease.nimlib.o.f.b
                        public final Object transform(Object obj) {
                            return com.netease.nimlib.qchat.cache.c.a(strC2, (c) obj);
                        }
                    });
                }
            }
            return new Pair<>(cVarA, cVarA);
        }
        com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("find refer messages with invalid qchat server ID %s and qchat channel ID %s", Long.valueOf(jE), Long.valueOf(jE2)));
        return new Pair<>(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(String str, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(Objects.equals(cVar.c(13), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(b bVar) {
        com.netease.nimlib.push.packet.b.c cVarF;
        if (bVar == null || (cVarF = bVar.f()) == null) {
            return null;
        }
        return cVarF.c(13);
    }

    private void a(Collection<String> collection) {
        if (f.c((Collection) collection)) {
            return;
        }
        for (String str : collection) {
            Pair<Long, Long> pairA = a(str);
            if (pairA == null) {
                com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("invalid sessionKey %s in deleting channel", str));
            } else {
                c(((Long) pairA.first).longValue(), ((Long) pairA.second).longValue());
            }
        }
    }

    private void a(long j, long j2, final String str, com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2, com.netease.nimlib.push.packet.b.c cVar3) {
        String strA = a(j, j2);
        List<b> listD = d(j, j2);
        if (w.a((CharSequence) str)) {
            return;
        }
        int iA = f.a((List) listD, new f.b() { // from class: ew4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.a(str, (b) obj);
            }
        });
        if (iA < 0 || iA >= f.e(listD)) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", String.format("can not find element when updating message and refer. index is %s with %s cache in %s_%s)", Integer.valueOf(iA), Integer.valueOf(f.e(listD)), Long.valueOf(j), Long.valueOf(j2)));
            return;
        }
        b bVar = listD.get(iA);
        if (cVar != null) {
            bVar.a(cVar);
        }
        if (cVar2 != null) {
            bVar.c(cVar2);
        }
        if (cVar3 != null) {
            bVar.b(cVar3);
        }
        listD.set(iA, bVar);
        this.d.put(strA, listD);
        QChatMessageDBHelper.updateMessage(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(String str, b bVar) {
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null property in cache");
            return Boolean.FALSE;
        }
        com.netease.nimlib.push.packet.b.c cVarF = bVar.f();
        if (cVarF == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null property in cache");
            return Boolean.FALSE;
        }
        return Boolean.valueOf(Objects.equals(str, cVarF.c(13)));
    }

    private void a(long j, long j2, final long j3, com.netease.nimlib.push.packet.b.c cVar) {
        String strA = a(j, j2);
        List<b> listD = d(j, j2);
        if (j3 <= 0) {
            return;
        }
        int iA = f.a((List) listD, new f.b() { // from class: ov4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return com.netease.nimlib.qchat.cache.c.a(j3, (b) obj);
            }
        });
        if (iA < 0 || iA >= f.e(listD)) {
            com.netease.nimlib.log.c.b.a.d("QChatMessageCacheManager", String.format("can not find element when updating comment. index is %s with %s cache in %s_%s)", Integer.valueOf(iA), Integer.valueOf(f.e(listD)), Long.valueOf(j), Long.valueOf(j2)));
            return;
        }
        b bVar = listD.get(iA);
        bVar.d(cVar);
        listD.set(iA, bVar);
        this.d.put(strA, listD);
        QChatMessageDBHelper.updateMessage(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(long j, b bVar) {
        if (bVar == null) {
            com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null property in cache");
            return Boolean.FALSE;
        }
        com.netease.nimlib.push.packet.b.c cVarF = bVar.f();
        if (cVarF != null) {
            return Boolean.valueOf(j == cVarF.e(14));
        }
        com.netease.nimlib.log.c.b.a.e("QChatMessageCacheManager", "null property in cache");
        return Boolean.FALSE;
    }
}
