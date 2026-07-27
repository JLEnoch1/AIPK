package com.netease.nimlib.push;

/* JADX INFO: loaded from: classes4.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15948c;
    private String d;
    private String e;
    private int f;
    private int g;

    @Override // com.netease.nimlib.push.e
    public int a() {
        return this.f;
    }

    @Override // com.netease.nimlib.push.e
    public String b() {
        return this.f15946a;
    }

    @Override // com.netease.nimlib.push.e
    public int c() {
        return this.g;
    }

    @Override // com.netease.nimlib.push.e
    public String d() {
        return this.d;
    }

    @Override // com.netease.nimlib.push.e
    public String e() {
        return this.f15947b;
    }

    public void a(int i) {
        this.f = i;
    }

    public void b(int i) {
        this.g = i;
    }

    public static f a(com.netease.nimlib.push.packet.b.c cVar) {
        f fVar = new f();
        fVar.f15946a = cVar.c(17);
        fVar.f15947b = cVar.c(103);
        fVar.f15948c = cVar.d(104);
        fVar.d = cVar.c(102);
        fVar.e = cVar.c(106);
        return fVar;
    }
}
