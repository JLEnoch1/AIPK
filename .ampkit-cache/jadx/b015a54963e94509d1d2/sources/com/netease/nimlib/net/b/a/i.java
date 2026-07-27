package com.netease.nimlib.net.b.a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i implements Comparable<i>, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15789b;

    public i(long j) {
        this.f15788a = j;
    }

    public long a() {
        return this.f15788a;
    }

    public void b() {
        this.f15789b = true;
    }

    public boolean c() {
        return this.f15789b;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        long j = this.f15788a;
        long j2 = iVar.f15788a;
        if (j == j2) {
            return 0;
        }
        return j > j2 ? 1 : -1;
    }
}
