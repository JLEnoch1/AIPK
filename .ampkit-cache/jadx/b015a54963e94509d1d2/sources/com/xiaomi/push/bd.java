package com.xiaomi.push;

/* JADX INFO: loaded from: classes5.dex */
public class bd implements bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f19304b;

    public bd(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f19303a = str;
        this.f19304b = str2;
    }

    @Override // com.xiaomi.push.bf
    public String a() {
        return this.f19303a;
    }

    @Override // com.xiaomi.push.bf
    public String b() {
        return this.f19304b;
    }
}
