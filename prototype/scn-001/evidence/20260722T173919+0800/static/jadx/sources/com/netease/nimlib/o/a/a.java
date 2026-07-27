package com.netease.nimlib.o.a;

/* JADX INFO: loaded from: classes4.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f15855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f15856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15857c;
    private int d;

    public a(Runnable runnable, int i) {
        int i2 = f15855a;
        f15855a = i2 + 1;
        this.d = i2;
        this.f15856b = runnable;
        this.f15857c = i;
    }

    public static int a(a aVar, a aVar2) {
        int i = aVar.f15857c;
        int i2 = aVar2.f15857c;
        return i != i2 ? i2 - i : aVar.d - aVar2.d;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f15856b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
