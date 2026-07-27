package com.netease.nimlib.v2.l.a;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.c.i {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.l.a.h$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17376a;

        static {
            int[] iArr = new int[com.netease.nimlib.v2.conversation.a.a.values().length];
            f17376a = iArr;
            try {
                iArr[com.netease.nimlib.v2.conversation.a.a.CLEAR_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17376a[com.netease.nimlib.v2.conversation.a.a.CLEAR_BY_TYPES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17376a[com.netease.nimlib.v2.conversation.a.a.CLEAR_BY_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else {
            a((com.netease.nimlib.v2.l.c.h) aVar);
            a(aVar, null);
        }
    }

    protected void a(com.netease.nimlib.v2.l.c.h hVar) {
        com.netease.nimlib.v2.conversation.a.a aVarB = hVar.b();
        if (aVarB == null) {
            return;
        }
        long jD = hVar.d();
        int i = AnonymousClass1.f17376a[aVarB.ordinal()];
        if (i == 1) {
            com.netease.nimlib.v2.k.b.b(com.netease.nimlib.v2.conversation.cache.a.a().a(jD));
            com.netease.nimlib.v2.conversation.cache.a.a().j();
        } else {
            if (i != 2) {
                return;
            }
            com.netease.nimlib.v2.k.b.b(com.netease.nimlib.v2.conversation.cache.a.a().a(hVar.c(), jD));
            com.netease.nimlib.v2.conversation.cache.a.a().i();
        }
    }
}
