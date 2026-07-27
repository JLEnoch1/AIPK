package com.beizi.ad.internal.i.a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class g extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6676a;

    public g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.f6676a = j;
    }

    @Override // com.beizi.ad.internal.i.a.e, com.beizi.ad.internal.i.a.a
    public /* bridge */ /* synthetic */ void a(File file) throws IOException {
        super.a(file);
    }

    @Override // com.beizi.ad.internal.i.a.e
    protected boolean a(File file, long j, int i) {
        return j <= this.f6676a;
    }
}
