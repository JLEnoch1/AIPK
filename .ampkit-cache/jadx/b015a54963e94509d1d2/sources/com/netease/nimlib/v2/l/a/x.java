package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class x extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.l.a.x$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f17380b;

        static {
            int[] iArr = new int[com.netease.nimlib.v2.conversation.a.a.values().length];
            f17380b = iArr;
            try {
                iArr[com.netease.nimlib.v2.conversation.a.a.CLEAR_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17380b[com.netease.nimlib.v2.conversation.a.a.CLEAR_BY_TYPES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17380b[com.netease.nimlib.v2.conversation.a.a.CLEAR_BY_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[com.netease.nimlib.v2.conversation.a.c.values().length];
            f17379a = iArr2;
            try {
                iArr2[com.netease.nimlib.v2.conversation.a.c.CREATE_CONVERSATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.DELETE_CONVERSATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.ONE_CLICK_CLEAR_CONVERSATION_UNREAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.UPDATE_CONVERSATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.SET_CONVERSATION_TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.CLEAR_CONVERSATION_UNREAD.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.ADD_CONVERSATION_TO_GROUP.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.REMOVE_CONVERSATION_FROM_GROUP.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.MODIFY_CONVERSATION_ON_SEND_MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.MODIFY_CONVERSATION_ON_DELETE_MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.MODIFY_CONVERSATION_ON_RECALL_MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f17379a[com.netease.nimlib.v2.conversation.a.c.MODIFY_CONVERSATION_ON_CLEAR_MESSAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    private static void b(com.netease.nimlib.v2.l.c.y yVar) {
        com.netease.nimlib.v2.conversation.a.a aVarC = yVar.c();
        long jF = yVar.f();
        int i = AnonymousClass1.f17380b[aVarC.ordinal()];
        if (i == 1) {
            List<V2NIMConversation> listA = com.netease.nimlib.v2.conversation.cache.a.a().a(jF);
            com.netease.nimlib.v2.k.b.b(listA);
            if (com.netease.nimlib.o.f.d((Collection) listA)) {
                com.netease.nimlib.v2.conversation.cache.a.a().i();
                return;
            }
            return;
        }
        if (i == 2) {
            List<V2NIMConversation> listA2 = com.netease.nimlib.v2.conversation.cache.a.a().a(yVar.d(), jF);
            com.netease.nimlib.v2.k.b.b(listA2);
            if (com.netease.nimlib.o.f.d((Collection) listA2)) {
                com.netease.nimlib.v2.conversation.cache.a.a().i();
                return;
            }
            return;
        }
        if (i != 3) {
            return;
        }
        List<V2NIMConversation> listB = com.netease.nimlib.v2.conversation.cache.a.a().b(yVar.e(), jF);
        com.netease.nimlib.v2.k.b.b(listB);
        if (com.netease.nimlib.o.f.d((Collection) listB)) {
            com.netease.nimlib.v2.conversation.cache.a.a().i();
        }
    }

    private static void c(com.netease.nimlib.v2.l.c.y yVar) {
        if (yVar == null) {
            return;
        }
        List<V2NIMConversation> listA = yVar.a();
        if (com.netease.nimlib.o.f.c((Collection) listA)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<V2NIMConversation> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getConversationId());
        }
        com.netease.nimlib.v2.conversation.cache.a.a().b(listA);
        com.netease.nimlib.v2.k.b.a(arrayList);
        com.netease.nimlib.v2.conversation.cache.a.a().i();
    }

    private static void d(com.netease.nimlib.v2.l.c.y yVar) {
        if (yVar == null) {
            return;
        }
        List<V2NIMConversation> listA = yVar.a();
        ArrayList arrayList = new ArrayList();
        com.netease.nimlib.v2.conversation.cache.a.a().a((Collection<V2NIMConversation>) listA, true, (Collection<V2NIMConversation>) arrayList, (Collection<String>) null);
        if (com.netease.nimlib.o.f.d((Collection) arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.k.b.a((V2NIMConversation) it.next());
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.v2.l.c.y yVar = (com.netease.nimlib.v2.l.c.y) aVar;
            if (com.netease.nimlib.v2.conversation.cache.b.a().b()) {
                com.netease.nimlib.v2.conversation.cache.b.a().a(yVar);
            } else {
                a(yVar);
            }
        }
    }

    public static void a(com.netease.nimlib.v2.l.c.y yVar) {
        com.netease.nimlib.v2.conversation.a.c cVarB = yVar.b();
        com.netease.nimlib.log.c.b.a.d("V2OnlineSyncConversationNotifyHandler", "processV2OnlineSyncConversationNotify notifyType = " + cVarB);
        switch (AnonymousClass1.f17379a[cVarB.ordinal()]) {
            case 1:
                d(yVar);
                break;
            case 2:
                c(yVar);
                break;
            case 3:
                b(yVar);
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                a(cVarB, yVar);
                break;
        }
    }

    private static void a(com.netease.nimlib.v2.conversation.a.c cVar, com.netease.nimlib.v2.l.c.y yVar) {
        if (cVar == null || yVar == null) {
            return;
        }
        List<V2NIMConversation> listA = yVar.a();
        boolean z = false;
        boolean z2 = true;
        boolean z3 = cVar == com.netease.nimlib.v2.conversation.a.c.MODIFY_CONVERSATION_ON_SEND_MESSAGE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<V2NIMConversation> listA2 = com.netease.nimlib.v2.conversation.cache.a.a().a(listA, z3, arrayList, arrayList2);
        if (com.netease.nimlib.o.f.d((Collection) listA2)) {
            com.netease.nimlib.v2.k.b.b(listA2);
            z = true;
        }
        if (com.netease.nimlib.o.f.d((Collection) arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.k.b.a((V2NIMConversation) it.next());
            }
            z = true;
        }
        if (com.netease.nimlib.o.f.d((Collection) arrayList2)) {
            com.netease.nimlib.v2.k.b.a(arrayList2);
        } else {
            z2 = z;
        }
        if (z2) {
            com.netease.nimlib.v2.conversation.cache.a.a().i();
        }
    }
}
