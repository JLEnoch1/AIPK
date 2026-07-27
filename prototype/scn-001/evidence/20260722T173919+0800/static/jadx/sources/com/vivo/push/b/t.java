package com.vivo.push.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class t extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f19021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f19022b;

    public t(int i) {
        super(i);
        this.f19021a = null;
        this.f19022b = null;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void c(com.vivo.push.a aVar) {
        super.c(aVar);
        aVar.a("content", this.f19021a);
        aVar.a("error_msg", this.f19022b);
    }

    public final ArrayList<String> d() {
        return this.f19021a;
    }

    public final List<String> e() {
        return this.f19022b;
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    public final String toString() {
        return "OnSetTagsCommand";
    }

    @Override // com.vivo.push.b.s, com.vivo.push.o
    protected final void d(com.vivo.push.a aVar) {
        super.d(aVar);
        this.f19021a = aVar.c("content");
        this.f19022b = aVar.c("error_msg");
    }
}
