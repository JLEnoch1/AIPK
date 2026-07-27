package anet.channel.strategy;

import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
class ConnHistoryItem implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    byte f1661a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f1662b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f1663c = 0;

    ConnHistoryItem() {
    }

    void a(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - (z ? this.f1662b : this.f1663c) > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
            this.f1661a = (byte) ((this.f1661a << 1) | (!z ? 1 : 0));
            if (z) {
                this.f1662b = jCurrentTimeMillis;
            } else {
                this.f1663c = jCurrentTimeMillis;
            }
        }
    }

    boolean b() {
        return (this.f1661a & 1) == 1;
    }

    boolean c() {
        return a() >= 3 && System.currentTimeMillis() - this.f1663c <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    boolean d() {
        long j = this.f1662b;
        long j2 = this.f1663c;
        if (j <= j2) {
            j = j2;
        }
        return j != 0 && System.currentTimeMillis() - j > 86400000;
    }

    int a() {
        int i = 0;
        for (int i2 = this.f1661a & 255; i2 > 0; i2 >>= 1) {
            i += i2 & 1;
        }
        return i;
    }
}
