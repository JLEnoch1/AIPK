package com.netease.nimlib.biz;

import com.netease.nimlib.sdk.settings.model.NoDisturbConfig;
import com.netease.nimlib.sdk.v2.setting.V2NIMDndConfig;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class e implements NoDisturbConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f14598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14600c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    private int[] a(String str) {
        try {
            String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i < 0 || i > 24 || i2 < 0 || i2 >= 60) {
                i2 = 0;
                i = 0;
            }
            return new int[]{i, i2};
        } catch (Exception unused) {
            return null;
        }
    }

    public int b() {
        return this.f14600c;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.f;
    }

    public boolean f() {
        return this.f14598a;
    }

    public boolean g() {
        return !this.f14599b && this.f14600c == 0 && this.d == 0 && this.e == 0 && this.f == 0;
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public String getStartTimeString() {
        return String.format("%s:%s", String.format("%02d", Integer.valueOf(this.f14600c)), String.format("%02d", Integer.valueOf(this.d)));
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public String getStopTimeString() {
        return String.format("%s:%s", String.format("%02d", Integer.valueOf(this.e)), String.format("%02d", Integer.valueOf(this.f)));
    }

    public V2NIMDndConfig h() {
        return V2NIMDndConfig.V2NIMDndConfigBuilder.builder(this.f14600c, this.d, this.e, this.f).withShowDetail(!this.f14598a).withDndOn(this.f14599b).build();
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public boolean isOpen() {
        return this.f14599b;
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public void setOpen(boolean z) {
        this.f14599b = z;
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public void setStartTime(String str) {
        int[] iArrA = a(str);
        if (iArrA == null || iArrA.length != 2) {
            return;
        }
        this.f14600c = iArrA[0];
        this.d = iArrA[1];
    }

    @Override // com.netease.nimlib.sdk.settings.model.NoDisturbConfig
    public void setStopTime(String str) {
        int[] iArrA = a(str);
        if (iArrA == null || iArrA.length != 2) {
            return;
        }
        this.e = iArrA[0];
        this.f = iArrA[1];
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(int i) {
        this.e = i;
    }

    public void d(int i) {
        this.f = i;
    }

    public void b(boolean z) {
        this.f14598a = z;
    }

    public boolean a() {
        return this.g;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public void a(int i) {
        this.f14600c = i;
    }

    public static e a(V2NIMDndConfig v2NIMDndConfig) {
        e eVar = new e();
        eVar.setOpen(v2NIMDndConfig.isDndOn());
        eVar.b(!v2NIMDndConfig.isShowDetail());
        eVar.a(v2NIMDndConfig.getFromH());
        eVar.b(v2NIMDndConfig.getFromM());
        eVar.c(v2NIMDndConfig.getToH());
        eVar.d(v2NIMDndConfig.getToM());
        return eVar;
    }
}
