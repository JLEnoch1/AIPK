package com.netease.nimlib.push.net;

import android.os.Handler;
import android.os.SystemClock;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes4.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f15979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15980c;
    private int d;
    private boolean e;
    private Handler f;
    private Runnable g;

    b() {
    }

    private void b(long j) {
        this.f15980c = true;
        e();
        a(j);
    }

    protected abstract void a(long j);

    protected abstract void b();

    public void d() {
        this.f15978a = 0L;
        this.f15979b = 0L;
        this.f15980c = false;
        this.e = false;
        this.d = 0;
        Handler handler = this.f;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        b();
    }

    protected abstract void e();

    protected abstract void f();

    void g() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f15980c) {
            if (this.d == 5) {
                com.netease.nimlib.log.c.b.a.O("reader idle timeout, link is not alive!");
                f();
                return;
            }
            com.netease.nimlib.log.c.b.a.O("reader idle timeout, begin to retry " + (this.d + 1) + HXBridgeUtil.SPLIT_MARK + 5);
            this.d = this.d + 1;
            b(SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
            return;
        }
        long j = this.f15978a;
        if (jElapsedRealtime - j < 240000) {
            long j2 = this.f15979b;
            if (jElapsedRealtime - j2 < 255000) {
                this.d = 0;
                long j3 = 255000 - (jElapsedRealtime - j2);
                long j4 = 240000 - (jElapsedRealtime - j);
                a(Math.max(Math.min(j3, j4), ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT));
                com.netease.nimlib.log.c.b.a.O(String.format("!waitingHeartBeat <= %s %s", Long.valueOf(j3), Long.valueOf(j4)));
                return;
            }
        }
        com.netease.nimlib.log.c.b.a.O(String.format("!waitingHeartBeat > %s %s", Long.valueOf(jElapsedRealtime - j), Long.valueOf(jElapsedRealtime - this.f15979b)));
        b(15000L);
    }

    void h() {
        Runnable runnable;
        if (this.e) {
            com.netease.nimlib.log.c.b.a.O("force check heart is waiting result,no need to repeat operations");
            return;
        }
        com.netease.nimlib.log.c.b.a.O("force check heart...");
        Handler handler = this.f;
        if (handler != null && (runnable = this.g) != null) {
            handler.removeCallbacks(runnable);
        }
        this.e = true;
        e();
        if (this.g == null) {
            this.g = new Runnable() { // from class: com.netease.nimlib.push.net.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.e) {
                        b.this.f();
                    }
                }
            };
        }
        if (this.f == null) {
            this.f = com.netease.nimlib.c.b.a.c().a("Keep-Alive-Force-Check");
        }
        this.f.postDelayed(this.g, PushUIConfig.dismissTime);
    }

    public void a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f15979b = jElapsedRealtime;
        this.f15978a = jElapsedRealtime;
        this.f15980c = false;
        this.e = false;
        this.d = 0;
        a(240000L);
    }

    public void a(boolean z) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            this.f15979b = jElapsedRealtime;
            return;
        }
        this.f15978a = jElapsedRealtime;
        this.f15980c = false;
        this.e = false;
    }
}
