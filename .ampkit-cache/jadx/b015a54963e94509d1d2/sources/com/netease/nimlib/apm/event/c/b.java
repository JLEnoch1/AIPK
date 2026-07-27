package com.netease.nimlib.apm.event.c;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14246a = "https://statistic.live.126.net/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14247b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14248c = 0;
    private long d = 0;
    private long e = 0;

    public String a() {
        return this.f14246a;
    }

    public int b() {
        return this.f14247b;
    }

    public long c() {
        return this.f14248c;
    }

    public long d() {
        return this.d;
    }

    public long e() {
        return this.e;
    }

    public boolean f() {
        if (TextUtils.isEmpty(this.f14246a)) {
            return false;
        }
        long j = this.f14248c;
        return j >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT && j <= TTAdConstant.AD_MAX_EVENT_TIME && this.f14247b <= 10000 && this.d >= 1000 && this.e <= TTAdConstant.AD_MAX_EVENT_TIME;
    }

    public void a(String str) {
        this.f14246a = str;
    }

    public void b(long j) {
        this.d = j;
    }

    public void c(long j) {
        this.e = j;
    }

    public void a(int i) {
        this.f14247b = i;
    }

    public void a(long j) {
        this.f14248c = j;
    }
}
