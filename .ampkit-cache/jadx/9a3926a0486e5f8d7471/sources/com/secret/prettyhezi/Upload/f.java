package com.secret.prettyhezi.Upload;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class f implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f7582d;
    long id;
    a[] items;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f7583t;

    static class a implements Serializable {
        long id;
        String res;

        a() {
        }
    }

    public f(long j6, boolean z5, int i6) {
        this.id = j6;
        this.f7582d = z5 ? 1 : 0;
        this.f7583t = i6;
    }
}
