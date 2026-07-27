package com.beizi.ad.internal.i;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f6678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.beizi.ad.internal.i.a.c f6679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.beizi.ad.internal.i.a.a f6680c;
    public final com.beizi.ad.internal.i.b.c d;

    c(File file, com.beizi.ad.internal.i.a.c cVar, com.beizi.ad.internal.i.a.a aVar, com.beizi.ad.internal.i.b.c cVar2) {
        this.f6678a = file;
        this.f6679b = cVar;
        this.f6680c = aVar;
        this.d = cVar2;
    }

    File a(String str) {
        return new File(this.f6678a, this.f6679b.a(str));
    }
}
