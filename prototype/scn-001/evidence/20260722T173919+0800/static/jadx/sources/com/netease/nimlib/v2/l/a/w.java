package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class w extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.l.a.w$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17378a;

        static {
            int[] iArr = new int[com.netease.nimlib.v2.conversation.a.b.values().length];
            f17378a = iArr;
            try {
                iArr[com.netease.nimlib.v2.conversation.a.b.CREATE_CONVERSATION_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17378a[com.netease.nimlib.v2.conversation.a.b.DELETE_CONVERSATION_GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17378a[com.netease.nimlib.v2.conversation.a.b.UPDATE_CONVERSATION_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17378a[com.netease.nimlib.v2.conversation.a.b.ADD_CONVERSATION_TO_GROUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17378a[com.netease.nimlib.v2.conversation.a.b.REMOVE_CONVERSATION_FROM_GROUP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void b(com.netease.nimlib.v2.conversation.b.a aVar, List<String> list) {
        com.netease.nimlib.v2.k.a.b(aVar.getGroupId(), list);
    }

    private void c(com.netease.nimlib.v2.conversation.b.a aVar, List<String> list) {
        com.netease.nimlib.v2.k.a.a(aVar);
        if (com.netease.nimlib.o.f.d((Collection) list)) {
            a(aVar, list);
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.v2.l.c.x xVar = (com.netease.nimlib.v2.l.c.x) aVar;
            com.netease.nimlib.v2.conversation.a.b bVarC = xVar.c();
            com.netease.nimlib.v2.conversation.b.a aVarA = xVar.a();
            List<String> listD = xVar.d();
            if (aVarA == null) {
                return;
            }
            int i = AnonymousClass1.f17378a[bVarC.ordinal()];
            if (i == 1) {
                c(aVarA, listD);
                return;
            }
            if (i == 2) {
                a(aVarA, xVar.b());
                return;
            }
            if (i == 3) {
                a(aVarA);
            } else if (i == 4) {
                a(aVarA, listD);
            } else {
                if (i != 5) {
                    return;
                }
                b(aVarA, listD);
            }
        }
    }

    private void a(com.netease.nimlib.v2.conversation.b.a aVar, List<String> list) {
        com.netease.nimlib.v2.k.a.a(aVar.getGroupId(), com.netease.nimlib.v2.conversation.cache.a.a().d(list));
    }

    private void a(com.netease.nimlib.v2.conversation.b.a aVar) {
        com.netease.nimlib.v2.k.a.b(aVar);
    }

    private void a(com.netease.nimlib.v2.conversation.b.a aVar, long j) {
        List<V2NIMConversation> listA = com.netease.nimlib.v2.conversation.cache.a.a().a(aVar.getGroupId(), j);
        com.netease.nimlib.v2.k.a.a(aVar.getGroupId());
        if (com.netease.nimlib.o.f.c((Collection) listA)) {
            return;
        }
        com.netease.nimlib.v2.k.b.b(listA);
    }
}
