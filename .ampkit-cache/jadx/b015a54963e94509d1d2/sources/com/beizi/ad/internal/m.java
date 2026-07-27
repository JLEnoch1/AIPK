package com.beizi.ad.internal;

import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LinkedList<com.beizi.ad.internal.d.a> f6724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6725b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f6726c = new ArrayList<>();

    @Override // com.beizi.ad.internal.f
    public long a(long j) {
        long j2 = this.f6725b;
        if (j2 > 0) {
            return j - j2;
        }
        return -1L;
    }

    @Override // com.beizi.ad.internal.f
    public LinkedList<com.beizi.ad.internal.d.a> b() {
        return this.f6724a;
    }

    public abstract void e();

    public void g() {
        this.f6725b = System.currentTimeMillis();
    }

    protected void h() {
        this.f6726c.clear();
    }

    protected com.beizi.ad.internal.d.a i() {
        LinkedList<com.beizi.ad.internal.d.a> linkedList = this.f6724a;
        if (linkedList == null || linkedList.getFirst() == null) {
            return null;
        }
        this.f6726c.add(this.f6724a.getFirst().a());
        return this.f6724a.removeFirst();
    }

    protected void a(LinkedList<com.beizi.ad.internal.d.a> linkedList) {
        this.f6724a = linkedList;
    }
}
