package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.enums.QChatMultiSpotNotifyType;

/* JADX INFO: loaded from: classes4.dex */
public class bv extends cn {

    /* JADX INFO: renamed from: com.netease.nimlib.qchat.d.a.bv$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16235a;

        static {
            int[] iArr = new int[QChatMultiSpotNotifyType.values().length];
            f16235a = iArr;
            try {
                iArr[QChatMultiSpotNotifyType.QCHAT_IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16235a[QChatMultiSpotNotifyType.QCHAT_OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n() && (aVar instanceof com.netease.nimlib.qchat.d.c.cf)) {
            com.netease.nimlib.qchat.d.c.cf cfVar = (com.netease.nimlib.qchat.d.c.cf) aVar;
            QChatMultiSpotNotifyType qChatMultiSpotNotifyTypeTypeOfValue = QChatMultiSpotNotifyType.typeOfValue(cfVar.a());
            com.netease.nimlib.qchat.model.j jVarB = cfVar.b();
            if (!com.netease.nimlib.c.n()) {
                com.netease.nimlib.qchat.k.a(new com.netease.nimlib.qchat.b.e(qChatMultiSpotNotifyTypeTypeOfValue, jVarB));
                return;
            }
            if (qChatMultiSpotNotifyTypeTypeOfValue == null || jVarB == null) {
                return;
            }
            int i = AnonymousClass1.f16235a[qChatMultiSpotNotifyTypeTypeOfValue.ordinal()];
            if (i == 1) {
                com.netease.nimlib.v2.d.a().b(jVarB.c());
            } else {
                if (i != 2) {
                    return;
                }
                com.netease.nimlib.v2.d.a().a(jVarB.c());
            }
        }
    }
}
