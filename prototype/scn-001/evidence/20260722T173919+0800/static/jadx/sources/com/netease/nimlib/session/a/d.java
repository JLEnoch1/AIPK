package com.netease.nimlib.session.a;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.biz.c.i.b;
import com.netease.nimlib.biz.d.j.k;
import com.netease.nimlib.biz.e.j.o;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.QueryDirectionEnum;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.a.c;
import com.netease.nimlib.session.a.d;
import com.netease.nimlib.session.a.e;
import com.netease.nimlib.session.j;
import com.netease.nimlib.session.y;
import com.netease.nimlib.v2.i.a.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes4.dex */
public class d implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f16651a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f16652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final Map<String, e> f16653c = new HashMap();

    @NonNull
    private final Map<String, c> d = new HashMap();

    @NonNull
    private final Map<String, com.netease.nimlib.v2.i.a.a> g = new HashMap();
    private volatile boolean e = false;

    @NonNull
    private final Set<String> f = new HashSet();

    @NonNull
    private final Handler h = com.netease.nimlib.c.b.a.c().a();
    private volatile boolean i = false;

    /* JADX INFO: renamed from: com.netease.nimlib.session.a.d$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16663a;

        static {
            int[] iArr = new int[b.values().length];
            f16663a = iArr;
            try {
                iArr[b.ROAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16663a[b.OFFLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface a<T, S> {
        @Nullable
        S onCallback(@Nullable T t);
    }

    private d() {
    }

    private synchronized void e() {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: reset");
        this.f16652b = null;
        this.f16653c.clear();
        this.d.clear();
        this.f.clear();
        this.g.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        try {
            synchronized (a()) {
                if (this.g.isEmpty()) {
                    com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", "on timer without new message");
                    return;
                }
                HashMap map = new HashMap(this.g);
                this.g.clear();
                this.i = false;
                a(map);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.f("SessionReliableHelper", "recordOnlineMessageDone on exception. " + th);
        }
    }

    public synchronized void b() {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: onCallLogin");
        e();
    }

    public synchronized void c() {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: onCallLogout");
        e();
    }

    public synchronized void d() {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: onToClearAllMessages()");
        this.f16653c.clear();
        this.e = true;
        MsgDBHelper.removeAllSessionReliableInfo();
    }

    public static d a() {
        return f16651a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(IMMessage iMMessage) {
        if (iMMessage == null) {
            return null;
        }
        return iMMessage.getUuid();
    }

    public synchronized void b(com.netease.nimlib.v2.i.a.a aVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onSendMessageDone(message: %s)", IMMessageImpl.toStringSimple(aVar)));
        c(aVar);
    }

    public synchronized void a(f fVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onSyncReliableInfo %s", fVar));
        this.f16652b = fVar;
        this.d.clear();
        f fVar2 = this.f16652b;
        if (fVar2 == null) {
            com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "get null syncReliableInfo on sync reliable info");
            return;
        }
        y yVarA = fVar2.a();
        if (yVarA == null) {
            yVarA = y.a();
        }
        com.netease.nimlib.push.g.a(yVarA.b());
        Map<String, g> mapC = this.f16652b.c();
        if (mapC == null) {
            com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "get null syncSessionReliableInfos on sync reliable info");
            return;
        }
        for (g gVar : mapC.values()) {
            if (gVar == null) {
                com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", "get null SyncSessionReliableInfo on sync reliable info");
            } else {
                String strA = j.a(gVar.c(), gVar.b());
                c cVar = new c(gVar.b(), gVar.c(), this);
                this.d.put(strA, cVar);
                if (!gVar.p()) {
                    cVar.d();
                }
                if (!gVar.q()) {
                    cVar.b();
                }
            }
        }
    }

    public synchronized e c(String str, SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.log.c.b.a.b("SessionReliableHelper", String.format("function: getCurrentSessionReliableInfo(sessionId: %s, sessionType: %s)", str, sessionTypeEnum));
        return this.f16653c.get(j.a(sessionTypeEnum, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(IMMessage iMMessage) {
        if (iMMessage == null) {
            return null;
        }
        return iMMessage.getUuid();
    }

    public synchronized void b(String str, SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onToClearMessages(sessionId: %s, sessionType: %s)", str, sessionTypeEnum));
        String strA = j.a(sessionTypeEnum, str);
        this.f16653c.remove(strA);
        this.f.add(strA);
        MsgDBHelper.removeSessionReliableInfo(str, sessionTypeEnum);
    }

    @NonNull
    public synchronized ArrayList<IMMessage> c(@Nullable com.netease.nimlib.session.a.a aVar) {
        long jC;
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getMessagesFromDatabase(param: %s)", aVar));
        if (aVar == null) {
            return new ArrayList<>();
        }
        IMMessageImpl iMMessageImpl = (IMMessageImpl) aVar.l();
        GetMessageDirectionEnum getMessageDirectionEnumH = aVar.h();
        GetMessageDirectionEnum getMessageDirectionEnum = GetMessageDirectionEnum.BACKWARD;
        QueryDirectionEnum queryDirectionEnum = getMessageDirectionEnumH == getMessageDirectionEnum ? QueryDirectionEnum.QUERY_NEW : QueryDirectionEnum.QUERY_OLD;
        if (queryDirectionEnum == QueryDirectionEnum.QUERY_OLD && iMMessageImpl.getMessageId() <= 0) {
            iMMessageImpl.setTime(Math.max(0L, iMMessageImpl.getTime() - 1));
        }
        if (aVar.h() == getMessageDirectionEnum) {
            jC = Math.max(0L, aVar.d());
            if (iMMessageImpl.getMessageId() <= 0) {
                jC = Math.max(0L, jC - 1);
            }
        } else {
            jC = aVar.c();
        }
        return com.netease.nimlib.o.f.c(MsgDBHelper.queryMessageListExWrapper(aVar.i(), iMMessageImpl, jC, queryDirectionEnum, aVar.g(), queryDirectionEnum == QueryDirectionEnum.QUERY_NEW, false), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.session.a.d.3
            @Override // com.netease.nimlib.o.f.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public IMMessage transform(IMMessageImpl iMMessageImpl2) {
                return iMMessageImpl2;
            }
        });
    }

    @Nullable
    public synchronized e b(@NonNull com.netease.nimlib.session.a.a aVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getParentInfoOfAnchor(%s)", aVar));
        IMMessageImpl iMMessageImpl = (IMMessageImpl) aVar.l();
        e eVarA = e.a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), iMMessageImpl.getTime(), iMMessageImpl.getServerId(), iMMessageImpl.getUuid());
        if (eVarA == null && (eVarA = e.a(iMMessageImpl.getSessionId(), iMMessageImpl.getSessionType(), iMMessageImpl.getTime())) == null) {
            return null;
        }
        return a(eVarA);
    }

    private List<Pair<SessionTypeEnum, String>> b(List<IMMessageImpl> list) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: getSessionListFromMessages");
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList(0);
        }
        return com.netease.nimlib.o.f.b(com.netease.nimlib.o.f.a((Collection) list, true, new f.b() { // from class: w15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.b((IMMessageImpl) obj);
            }
        }).keySet(), true, new f.b() { // from class: y15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.b((String) obj);
            }
        });
    }

    private void c(com.netease.nimlib.v2.i.a.a aVar) {
        com.netease.nimlib.log.c.b.a.c("SessionReliableHelper", String.format("function: recordOnlineMessageDone(message: %s)", IMMessageImpl.toStringSimple(aVar)));
        if (aVar == null) {
            return;
        }
        this.g.put(j.a(aVar.getConversationTypeV1(), aVar.getSessionId()), aVar);
        if (this.i) {
            return;
        }
        this.i = true;
        this.h.postDelayed(new Runnable() { // from class: o15
            @Override // java.lang.Runnable
            public final void run() {
                this.f24705a.f();
            }
        }, PushUIConfig.dismissTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(IMMessageImpl iMMessageImpl) {
        if (iMMessageImpl == null) {
            return null;
        }
        return j.a(iMMessageImpl.getSessionType(), iMMessageImpl.getSessionId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pair b(String str) {
        if (w.a((CharSequence) str)) {
            return null;
        }
        return j.c(str);
    }

    @NonNull
    private List<c> c(@Nullable List<Pair<SessionTypeEnum, String>> list) {
        com.netease.nimlib.log.c.b.a.b("SessionReliableHelper", "function: getSavedSyncMessageSituations: " + com.netease.nimlib.o.f.f(list));
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList(0);
        }
        return com.netease.nimlib.o.f.b(list, true, new f.b() { // from class: k15
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f23217a.a((Pair) obj);
            }
        });
    }

    public synchronized void a(List<com.netease.nimlib.push.packet.b.c> list, @NonNull b bVar, String str) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: onReceivedSyncMessage");
        b(a(list, str), bVar);
    }

    private void b(List<Pair<SessionTypeEnum, String>> list, @NonNull b bVar) {
        com.netease.nimlib.log.c.b.a.b("SessionReliableHelper", String.format("function: markReceivedSyncMessage(sessions: %s, source: %s)", com.netease.nimlib.o.f.f(list), bVar));
        List<c> listC = c(list);
        if (com.netease.nimlib.o.f.c((Collection) listC)) {
            return;
        }
        for (c cVar : listC) {
            if (cVar != null) {
                int i = AnonymousClass5.f16663a[bVar.ordinal()];
                if (i == 1) {
                    cVar.c();
                } else if (i == 2) {
                    cVar.a();
                }
            }
        }
    }

    private void c(List<Pair<SessionTypeEnum, String>> list, @NonNull b bVar) {
        com.netease.nimlib.log.c.b.a.b("SessionReliableHelper", String.format("function: markSavedSyncMessage(sessions: %s, source: %s)", com.netease.nimlib.o.f.f(list), bVar));
        List<c> listC = c(list);
        if (com.netease.nimlib.o.f.c((Collection) listC)) {
            return;
        }
        for (c cVar : listC) {
            if (cVar != null) {
                int i = AnonymousClass5.f16663a[bVar.ordinal()];
                if (i == 1) {
                    cVar.d();
                } else if (i == 2) {
                    cVar.b();
                }
            }
        }
    }

    public synchronized void a(List<IMMessageImpl> list, @NonNull b bVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onSavedSyncMessage(messages: size=%s, source: %s)", Integer.valueOf(com.netease.nimlib.o.f.e(list)), bVar));
        c(b(list), bVar);
    }

    private boolean b(@Nullable e eVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: canMergeReliableInfo(info: %s)", eVar));
        return (this.e || eVar == null || !eVar.a() || !eVar.b() || this.f.contains(eVar.d())) ? false : true;
    }

    @Override // com.netease.nimlib.session.a.c.a
    public synchronized void a(String str, SessionTypeEnum sessionTypeEnum) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onAllSyncMessageSaved(sessionId: %s, sessionType: %s)", str, sessionTypeEnum));
        f fVar = this.f16652b;
        if (fVar == null) {
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", "all sync message saved without reliable information");
            return;
        }
        g gVarA = fVar.a(str, sessionTypeEnum);
        if (gVarA == null) {
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", String.format("all sync message saved without reliable information of (%s, %s)", str, sessionTypeEnum));
            return;
        }
        e eVarA = gVarA.a();
        if (!eVarA.a()) {
            if (gVarA.o()) {
                com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("all sync message saved with only next of (%s, %s)", str, sessionTypeEnum));
            } else {
                com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", String.format("all sync message saved without start information of (%s, %s)", str, sessionTypeEnum));
            }
        } else {
            if (eVarA.b() && c(eVarA)) {
                a(str, sessionTypeEnum, eVarA);
            }
        }
    }

    private synchronized boolean c(@NonNull final e eVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: mergeSessionReliableInfo(info: %s)", eVar));
        if (!b(eVar)) {
            return false;
        }
        List<e> listQueryMayOverLappedInfos = MsgDBHelper.queryMayOverLappedInfos(eVar);
        if (com.netease.nimlib.o.f.d((Collection) listQueryMayOverLappedInfos)) {
            final ArrayList arrayList = new ArrayList();
            com.netease.nimlib.o.f.f(listQueryMayOverLappedInfos, new f.b() { // from class: l05
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.a(eVar, arrayList, (e) obj);
                }
            });
            MsgDBHelper.removeSessionReliableInfo(arrayList);
        }
        long jSaveSessionReliableInfo = MsgDBHelper.saveSessionReliableInfo(eVar);
        if (jSaveSessionReliableInfo <= 0) {
            return false;
        }
        eVar.a(Long.valueOf(jSaveSessionReliableInfo));
        if (Objects.equals(MsgDBHelper.queryLastSessionReliableInfo(eVar.f(), eVar.g()).e(), eVar.e())) {
            a(eVar.f(), eVar.g(), eVar);
        }
        return true;
    }

    public synchronized void a(long j) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onSyncDone(timestamp: %s)", Long.valueOf(j)));
        f fVar = this.f16652b;
        if (fVar != null) {
            fVar.a(j);
        }
    }

    public synchronized void a(com.netease.nimlib.v2.i.a.a aVar) {
        com.netease.nimlib.log.c.b.a.c("SessionReliableHelper", String.format("function: onReceivedMessage(message: %s)", IMMessageImpl.toStringSimple(aVar)));
        c(aVar);
    }

    public synchronized void a(@NonNull final com.netease.nimlib.session.a.a aVar, final l lVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: onShouldGetMessagesFromServer(param: %s)", aVar));
        List<MsgTypeEnum> listI = aVar.i();
        final k kVar = new k(aVar.a(), aVar.b(), aVar.c(), aVar.d(), aVar.e(), aVar.g(), GetMessageDirectionEnum.BACKWARD.equals(aVar.h()), true, listI == null ? null : (MsgTypeEnum[]) listI.toArray(new MsgTypeEnum[0]), true, null, false);
        i.a().a(new com.netease.nimlib.biz.g.c(kVar) { // from class: com.netease.nimlib.session.a.d.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                com.netease.nimlib.biz.c.i.b.a(aVar2, kVar, new b.a() { // from class: com.netease.nimlib.session.a.d.1.1
                    @Override // com.netease.nimlib.biz.c.i.b.a
                    public void a(int i, @Nullable ArrayList<IMMessageImpl> arrayList, boolean z, Throwable th) {
                        if (th == null && i == 200) {
                            if (aVar.h() != GetMessageDirectionEnum.BACKWARD && com.netease.nimlib.o.f.d((Collection) arrayList)) {
                                Collections.reverse(arrayList);
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            kVar.a(lVar);
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            d.this.a(kVar, aVar, arrayList, lVar);
                            return;
                        }
                        if (aVar.j()) {
                            AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                            d.this.a(i, "failed to get message from server", lVar);
                        } else {
                            AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                            ArrayList<IMMessage> arrayListC = d.this.c(aVar);
                            AnonymousClass1 anonymousClass15 = AnonymousClass1.this;
                            d.this.a((List<IMMessage>) arrayListC, false, aVar.k(), lVar);
                        }
                    }
                }, com.netease.nimlib.e.b());
            }
        });
    }

    public synchronized void a(@Nullable k kVar, @Nullable final com.netease.nimlib.session.a.a aVar, @Nullable List<IMMessageImpl> list, @Nullable l lVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "function: onSavedMessagesFromServer");
        if (list == null) {
            list = new ArrayList<>(0);
        }
        if (kVar == null) {
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", "cancel handle messages from server, request is null");
        } else if (kVar.j() == null) {
            com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "cancel handle messages from server, request has no attachment(transaction)");
        } else {
            MsgTypeEnum[] msgTypeEnumArrF = kVar.f();
            if (msgTypeEnumArrF != null && msgTypeEnumArrF.length > 0) {
                com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "cancel handle messages from server, should be not continuously");
            } else {
                e eVarA = a(aVar, list);
                if (eVarA != null) {
                    c(eVarA);
                }
            }
        }
        if (lVar != null && aVar != null) {
            if (aVar.h() != GetMessageDirectionEnum.BACKWARD && com.netease.nimlib.o.f.d((Collection) list)) {
                Collections.reverse(list);
            }
            ArrayList<IMMessage> arrayListC = c(aVar);
            Set setC = com.netease.nimlib.o.f.c(arrayListC, true, new f.b() { // from class: g05
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.c((IMMessage) obj);
                }
            });
            ArrayList arrayList = new ArrayList();
            for (IMMessageImpl iMMessageImpl : list) {
                if (iMMessageImpl != null && !setC.contains(iMMessageImpl.getUuid())) {
                    arrayList.add(iMMessageImpl);
                }
            }
            final Set setC2 = com.netease.nimlib.o.f.c(arrayList, true, new f.b() { // from class: v05
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.b((IMMessage) obj);
                }
            });
            List<IMMessage> listA = com.netease.nimlib.o.f.a(arrayListC, arrayList, aVar.g(), new Comparator() { // from class: b15
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return d.a(aVar, (IMMessage) obj, (IMMessage) obj2);
                }
            });
            com.netease.nimlib.o.f.a((Collection) listA, new f.b() { // from class: g15
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.a(setC2, (IMMessage) obj);
                }
            });
            a(listA, true, aVar.k(), lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(com.netease.nimlib.session.a.a aVar, IMMessage iMMessage, IMMessage iMMessage2) {
        int iCompare = Long.compare(iMMessage.getTime(), iMMessage2.getTime());
        return aVar.h() != GetMessageDirectionEnum.BACKWARD ? -iCompare : iCompare;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(Set set, IMMessage iMMessage) {
        return Boolean.valueOf(iMMessage == null || set.contains(iMMessage.getUuid()));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean a(com.netease.nimlib.session.a.a r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.lang.String r0 = "SessionReliableHelper"
            java.lang.String r1 = "function: needCheckHasLastMessage(param: %s)"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L57
            r4 = 0
            r3[r4] = r10     // Catch: java.lang.Throwable -> L57
            java.lang.String r1 = java.lang.String.format(r1, r3)     // Catch: java.lang.Throwable -> L57
            com.netease.nimlib.log.c.b.a.d(r0, r1)     // Catch: java.lang.Throwable -> L57
            if (r10 == 0) goto L55
            boolean r0 = r10.m()     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L1b
            goto L55
        L1b:
            java.lang.String r0 = r10.a()     // Catch: java.lang.Throwable -> L57
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r1 = r10.b()     // Catch: java.lang.Throwable -> L57
            com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum r3 = r10.h()     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = com.netease.nimlib.session.j.a(r1, r0)     // Catch: java.lang.Throwable -> L57
            java.util.Map<java.lang.String, com.netease.nimlib.session.a.e> r1 = r9.f16653c     // Catch: java.lang.Throwable -> L57
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L57
            com.netease.nimlib.session.a.e r0 = (com.netease.nimlib.session.a.e) r0     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L37
            monitor-exit(r9)
            return r2
        L37:
            com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum r1 = com.netease.nimlib.sdk.msg.model.GetMessageDirectionEnum.BACKWARD     // Catch: java.lang.Throwable -> L57
            if (r3 == r1) goto L52
            long r5 = r10.d()     // Catch: java.lang.Throwable -> L57
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L53
            long r5 = r10.d()     // Catch: java.lang.Throwable -> L57
            long r0 = r0.j()     // Catch: java.lang.Throwable -> L57
            int r10 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r10 <= 0) goto L52
            goto L53
        L52:
            r2 = 0
        L53:
            monitor-exit(r9)
            return r2
        L55:
            monitor-exit(r9)
            return r4
        L57:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.session.a.d.a(com.netease.nimlib.session.a.a):boolean");
    }

    @NonNull
    public synchronized ArrayList<IMMessage> a(@Nullable com.netease.nimlib.session.a.a aVar, @Nullable final e eVar) {
        long jMax;
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getReliableMessagesFromDatabase(param: %s, parentOfAnchor: %s)", aVar, eVar));
        if (aVar != null && eVar != null) {
            IMMessageImpl iMMessageImpl = (IMMessageImpl) aVar.l();
            GetMessageDirectionEnum getMessageDirectionEnumH = aVar.h();
            GetMessageDirectionEnum getMessageDirectionEnum = GetMessageDirectionEnum.BACKWARD;
            final boolean z = getMessageDirectionEnumH == getMessageDirectionEnum;
            if (aVar.h() == getMessageDirectionEnum) {
                jMax = Math.min(aVar.d(), eVar.m());
                if (jMax <= 0) {
                    jMax = Math.max(aVar.d(), eVar.m());
                }
            } else {
                jMax = Math.max(aVar.c(), eVar.j());
            }
            if (!z && iMMessageImpl.getMessageId() <= 0) {
                iMMessageImpl.setTime(Math.max(0L, iMMessageImpl.getTime() - 1));
            } else if (z && iMMessageImpl.getMessageId() <= 0) {
                jMax = Math.max(0L, jMax - 1);
            }
            QueryDirectionEnum queryDirectionEnum = z ? QueryDirectionEnum.QUERY_NEW : QueryDirectionEnum.QUERY_OLD;
            ArrayList<IMMessage> arrayListC = com.netease.nimlib.o.f.c(MsgDBHelper.queryMessageListExWrapper(aVar.i(), iMMessageImpl, jMax, queryDirectionEnum, aVar.g(), queryDirectionEnum == QueryDirectionEnum.QUERY_NEW, false), new f.b<IMMessageImpl, IMMessage>() { // from class: com.netease.nimlib.session.a.d.2
                @Override // com.netease.nimlib.o.f.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public IMMessage transform(IMMessageImpl iMMessageImpl2) {
                    return iMMessageImpl2;
                }
            });
            if (!eVar.c()) {
                return arrayListC;
            }
            ArrayList arrayList = new ArrayList();
            for (int size = arrayListC.size() - 1; size >= 0; size--) {
                IMMessage iMMessage = arrayListC.get(size);
                if (iMMessage != null) {
                    if (iMMessage.getTime() == jMax) {
                        arrayList.add(iMMessage);
                        arrayListC.remove(size);
                    } else if ((!z || iMMessage.getTime() >= jMax) && (z || iMMessage.getTime() <= jMax)) {
                    }
                }
            }
            Collections.reverse(arrayList);
            if (com.netease.nimlib.o.f.c((Collection) arrayList)) {
                return arrayListC;
            }
            com.netease.nimlib.o.f.a((Collection) arrayList, new f.b() { // from class: s15
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.a(z, eVar, (IMMessage) obj);
                }
            });
            arrayListC.addAll(arrayList);
            return arrayListC;
        }
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(boolean z, e eVar, IMMessage iMMessage) {
        if (iMMessage == null) {
            return Boolean.TRUE;
        }
        long serverId = iMMessage.getServerId();
        if (z) {
            if (serverId > eVar.k()) {
                return Boolean.TRUE;
            }
            if (serverId < eVar.k()) {
                return Boolean.FALSE;
            }
            if (iMMessage.getMessageId() > MsgDBHelper.queryMessageIdByUuid(eVar.l())) {
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        if (serverId < eVar.h()) {
            return Boolean.TRUE;
        }
        if (serverId > eVar.h()) {
            return Boolean.FALSE;
        }
        if (iMMessage.getMessageId() < MsgDBHelper.queryMessageIdByUuid(eVar.i())) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public synchronized void a(final String str, final SessionTypeEnum sessionTypeEnum, final a<IMMessage, Void> aVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getLastMessage(sessionId: %s, sessionType: %s, callback: %s)", str, sessionTypeEnum, aVar));
        i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.j.l(com.netease.nimlib.o.f.a(new Pair(sessionTypeEnum, str)))) { // from class: com.netease.nimlib.session.a.d.4
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar2) {
                if (!(aVar2 instanceof o) || !aVar2.n()) {
                    a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.onCallback(null);
                        return;
                    }
                    return;
                }
                List<com.netease.nimlib.push.packet.b.c> listA = ((o) aVar2).a();
                if (com.netease.nimlib.o.f.c((Collection) listA)) {
                    a aVar4 = aVar;
                    if (aVar4 != null) {
                        aVar4.onCallback(null);
                        return;
                    }
                    return;
                }
                boolean z = false;
                com.netease.nimlib.push.packet.b.c cVar = listA.get(0);
                long jE = cVar.e(3);
                String strC = cVar.c(4);
                long jE2 = cVar.e(5);
                IMMessageImpl iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(strC);
                if (iMMessageImplQueryMessageByUuid != null && iMMessageImplQueryMessageByUuid.getServerId() == jE && iMMessageImplQueryMessageByUuid.getTime() == jE2) {
                    z = true;
                }
                if (z) {
                    if (((e) d.this.f16653c.get(j.a(sessionTypeEnum, str))) == null) {
                        new e(str, sessionTypeEnum).a(jE2, jE, strC);
                    }
                }
                a aVar5 = aVar;
                if (aVar5 != null) {
                    aVar5.onCallback(z ? iMMessageImplQueryMessageByUuid : null);
                }
            }
        });
    }

    private void a(String str, SessionTypeEnum sessionTypeEnum, e eVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: putCurrentSessionReliableInfo(sessionId: %s, sessionType: %s, info: %s)", str, sessionTypeEnum, eVar));
        this.f16653c.put(j.a(sessionTypeEnum, str), eVar);
    }

    @Nullable
    private e a(@NonNull e eVar) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getParentInfo(info: %s)", eVar));
        List<e> listQueryParentInfos = MsgDBHelper.queryParentInfos(eVar);
        if (com.netease.nimlib.o.f.c((Collection) listQueryParentInfos)) {
            return null;
        }
        int iE = com.netease.nimlib.o.f.e(listQueryParentInfos);
        e eVar2 = listQueryParentInfos.get(0);
        if (iE > 1) {
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", String.format("get more than one(%s) parent infos with %s", Integer.valueOf(iE), eVar));
            Iterator<e> it = listQueryParentInfos.iterator();
            while (it.hasNext()) {
                eVar2.b(it.next());
            }
            c(eVar2);
            listQueryParentInfos = MsgDBHelper.queryParentInfos(eVar);
        }
        if (com.netease.nimlib.o.f.c((Collection) listQueryParentInfos)) {
            return null;
        }
        if (com.netease.nimlib.o.f.e(listQueryParentInfos) > 1) {
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", String.format("fixed parentInfos' size(%s) is still unexpected", Integer.valueOf(iE)));
        }
        return listQueryParentInfos.get(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ c a(Pair pair) {
        if (pair != null && pair.first != null && !w.a((CharSequence) pair.second)) {
            String strA = j.a((SessionTypeEnum) pair.first, (String) pair.second);
            c cVar = this.d.get(strA);
            if (cVar != null) {
                return cVar;
            }
            com.netease.nimlib.log.c.b.a.e("SessionReliableHelper", String.format("session(%s) does not exist when getting saved sync message situations", strA));
            return null;
        }
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", "get null element when getting saved sync message situations");
        return null;
    }

    private List<Pair<SessionTypeEnum, String>> a(List<com.netease.nimlib.push.packet.b.c> list, final String str) {
        com.netease.nimlib.log.c.b.a.b("SessionReliableHelper", "function: getSessionListFromMessageProperties");
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList(0);
        }
        return com.netease.nimlib.o.f.b(com.netease.nimlib.o.f.a((Collection) list, true, new f.b() { // from class: o05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.a(str, (com.netease.nimlib.push.packet.b.c) obj);
            }
        }).keySet(), true, new f.b() { // from class: r05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return d.a((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(String str, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        return j.a(SessionTypeEnum.typeOfValue(cVar.d(0)), com.netease.nimlib.session.g.a(cVar, cVar.c(1), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pair a(String str) {
        if (w.a((CharSequence) str)) {
            return null;
        }
        return j.c(str);
    }

    private synchronized void a(@NonNull Map<String, com.netease.nimlib.v2.i.a.a> map) {
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: handleNewMessageFromServer(message: %s)", com.netease.nimlib.o.f.a(map.values(), ", ", new f.b() { // from class: k05
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return IMMessageImpl.toStringSimple((a) obj);
            }
        })));
        f fVar = this.f16652b;
        if (!map.isEmpty() && fVar != null) {
            for (com.netease.nimlib.v2.i.a.a aVar : map.values()) {
                if (aVar != null) {
                    String sessionId = aVar.getSessionId();
                    SessionTypeEnum conversationTypeV1 = aVar.getConversationTypeV1();
                    if (!w.a((CharSequence) sessionId) && conversationTypeV1 != null) {
                        e eVar = this.f16653c.get(j.a(conversationTypeV1, sessionId));
                        long jB = fVar.b();
                        if (eVar != null) {
                            eVar.b(aVar.getCreateTime(), aVar.getServerIdV1(), aVar.getMessageClientId());
                            if (c(eVar)) {
                                a(sessionId, conversationTypeV1, eVar);
                            }
                        } else if (jB > 0) {
                            e eVar2 = new e(sessionId, conversationTypeV1);
                            eVar2.a(jB, 0L, (String) null);
                            eVar2.b(aVar.getCreateTime(), aVar.getServerIdV1(), aVar.getMessageClientId());
                            if (c(eVar2)) {
                                a(sessionId, conversationTypeV1, eVar2);
                            }
                        }
                    }
                    return;
                }
            }
        }
    }

    @Nullable
    private e a(@Nullable com.netease.nimlib.session.a.a aVar, @Nullable List<IMMessageImpl> list) {
        IMMessage iMMessage;
        SessionTypeEnum sessionType;
        String strA;
        com.netease.nimlib.log.c.b.a.d("SessionReliableHelper", String.format("function: getReliableInfoFromServerMessages(param: %s, messages: %s)", aVar, a(list)));
        if ((aVar == null || !aVar.m()) && com.netease.nimlib.o.f.c((Collection) list)) {
            return null;
        }
        if (aVar != null && aVar.m()) {
            strA = aVar.a();
            sessionType = aVar.b();
        } else {
            if (!com.netease.nimlib.o.f.d((Collection) list) || (iMMessage = (IMMessage) com.netease.nimlib.o.f.e(list, new f.b() { // from class: a25
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.a((IMMessageImpl) obj);
                }
            })) == null) {
                return null;
            }
            String sessionId = iMMessage.getSessionId();
            sessionType = iMMessage.getSessionType();
            strA = sessionId;
        }
        e eVar = new e(strA, sessionType);
        e eVarA = e.a(list, true);
        e eVarA2 = e.a(aVar);
        if (eVarA2 == null || aVar.e() > 0 || w.b((CharSequence) aVar.f())) {
            return eVarA;
        }
        if (com.netease.nimlib.o.f.c((Collection) list) || eVarA == null) {
            if (aVar.c() <= 0 || aVar.d() <= 0) {
                return null;
            }
            return eVarA2;
        }
        GetMessageDirectionEnum getMessageDirectionEnumH = aVar.h();
        if (eVarA2.a() && eVarA2.b() && aVar.g() > 0 && com.netease.nimlib.o.f.e(list) < aVar.g()) {
            eVarA2.b(eVarA);
            return eVarA2;
        }
        if (getMessageDirectionEnumH == GetMessageDirectionEnum.BACKWARD && aVar.c() > 0) {
            if (eVarA2.j() < eVarA.j()) {
                eVar.a(eVarA2.j(), eVarA2.h(), eVarA2.i());
            } else {
                eVar.a(eVarA.j(), eVarA.h(), eVarA.i());
            }
            eVar.b(eVarA.m(), eVarA.k(), eVarA.l());
            return eVar;
        }
        if (getMessageDirectionEnumH != GetMessageDirectionEnum.FORWARD || aVar.d() <= 0) {
            return eVarA;
        }
        eVar.a(eVarA.j(), eVarA.h(), eVarA.i());
        if (eVarA2.m() > eVarA.m()) {
            eVar.b(eVarA2.m(), eVarA2.k(), eVarA2.l());
        } else {
            eVar.b(eVarA.m(), eVarA.k(), eVarA.l());
        }
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(IMMessageImpl iMMessageImpl) {
        return Boolean.valueOf(iMMessageImpl != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(e eVar, List list, e eVar2) {
        if (eVar2 == null) {
            return Boolean.TRUE;
        }
        Long lE = eVar2.e();
        if (lE != null && eVar.b(eVar2)) {
            list.add(lE);
        }
        return Boolean.TRUE;
    }

    String a(List<IMMessageImpl> list) {
        return list == null ? "null" : list.isEmpty() ? StringUtil.EMPTY_LIST_STRING : String.format("from %s to %s", IMMessageImpl.toStringSimple((IMMessage) list.get(0)), IMMessageImpl.toStringSimple((IMMessage) list.get(list.size() - 1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<IMMessage> list, boolean z, boolean z2, l lVar) {
        if (lVar == null) {
            return;
        }
        if (z2) {
            lVar.b(com.netease.nimlib.o.f.b(list, true, new f.b() { // from class: t05
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return d.a((IMMessage) obj);
                }
            })).o();
        } else {
            lVar.b(new com.netease.nimlib.session.c(z, list)).o();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ V2NIMMessage a(IMMessage iMMessage) {
        if (iMMessage instanceof IMMessageImpl) {
            return com.netease.nimlib.v2.i.a.b.a((IMMessageImpl) iMMessage);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, l lVar) {
        if (lVar == null) {
            return;
        }
        lVar.a(i, str).o();
    }
}
