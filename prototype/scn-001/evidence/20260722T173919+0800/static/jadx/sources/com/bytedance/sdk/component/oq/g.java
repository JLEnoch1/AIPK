package com.bytedance.sdk.component.oq;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements Comparable<g>, Runnable {
    private int mPriority;
    private String name;

    public g(String str, int i) {
        this.mPriority = 0;
        this.mPriority = i == 0 ? 5 : i;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public void setPriority(int i) {
        this.mPriority = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(g gVar) {
        if (getPriority() < gVar.getPriority()) {
            return 1;
        }
        return getPriority() >= gVar.getPriority() ? -1 : 0;
    }

    public g(String str) {
        this.mPriority = 5;
        this.name = str;
    }
}
