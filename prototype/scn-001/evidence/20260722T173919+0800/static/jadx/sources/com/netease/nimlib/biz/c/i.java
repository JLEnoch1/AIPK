package com.netease.nimlib.biz.c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends a {
    protected void a(@NonNull com.netease.nimlib.biz.e.a aVar, @Nullable Object obj) {
        a(aVar, obj, aVar.r());
    }

    protected com.netease.nimlib.biz.d.a b(com.netease.nimlib.biz.e.a aVar) {
        return com.netease.nimlib.biz.i.a().c(aVar);
    }

    protected <T extends com.netease.nimlib.biz.d.a> T c(com.netease.nimlib.biz.e.a aVar) {
        return (T) b(aVar);
    }

    protected void a(@NonNull com.netease.nimlib.biz.e.a aVar, @Nullable Object obj, int i) {
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (aVarB == null || aVarB.j() == null || !(aVarB.j() instanceof com.netease.nimlib.i.a)) {
            return;
        }
        ((com.netease.nimlib.i.a) aVarB.j()).a(i).a(obj).o();
    }

    public String a() {
        return com.netease.nimlib.e.b();
    }
}
