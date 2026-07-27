package com.netease.nimlib.v2.l.a;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;

/* JADX INFO: loaded from: classes4.dex */
public class v extends com.netease.nimlib.biz.c.a {

    /* JADX INFO: renamed from: com.netease.nimlib.v2.l.a.v$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17377a;

        static {
            int[] iArr = new int[V2NIMLoginClientChange.values().length];
            f17377a = iArr;
            try {
                iArr[V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17377a[V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17377a[V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LOGOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        V2NIMLoginClientChange v2NIMLoginClientChangeA;
        if (aVar instanceof com.netease.nimlib.v2.l.c.w) {
            com.netease.nimlib.v2.l.c.w wVar = (com.netease.nimlib.v2.l.c.w) aVar;
            if (wVar.n() && (v2NIMLoginClientChangeA = wVar.a()) != null) {
                int i = AnonymousClass1.f17377a[v2NIMLoginClientChangeA.ordinal()];
                if (i == 1) {
                    com.netease.nimlib.v2.d.a().a(V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LIST, com.netease.nimlib.v2.d.a().c(), wVar.b());
                    return;
                }
                if (i == 2) {
                    com.netease.nimlib.v2.d.a().b(wVar.b());
                    return;
                }
                if (i == 3) {
                    com.netease.nimlib.v2.d.a().a(wVar.b());
                    return;
                }
                com.netease.nimlib.log.c.b.a.e("V2MultiSpotLoginNotifyHandler", "notify.loginClientChange " + wVar.a());
            }
        }
    }
}
