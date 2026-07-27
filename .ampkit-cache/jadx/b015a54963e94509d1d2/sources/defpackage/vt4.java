package defpackage;

import com.bykv.vk.component.ttvideo.player.C;

/* JADX INFO: loaded from: classes5.dex */
public final class vt4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f27209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27211c;

    public vt4(int i, int i2, int i3, int i4) {
        this.f27210b = ((((long) i) / (((long) i3) * ((long) (i4 != 2 ? 1 : 2)))) * C.MICROS_PER_SECOND) / ((long) i2);
    }
}
