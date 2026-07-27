package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a f9310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9312c;
    private long d;
    private long e;
    private long f;

    @RequiresApi(19)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f9313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f9314b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f9315c;
        private long d;
        private long e;

        public a(AudioTrack audioTrack) {
            this.f9313a = audioTrack;
        }

        public long a() {
            return this.e;
        }

        public long b() {
            return this.f9314b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f9313a.getTimestamp(this.f9314b);
            if (timestamp) {
                long j = this.f9314b.framePosition;
                if (this.d > j) {
                    this.f9315c++;
                }
                this.d = j;
                this.e = j + (this.f9315c << 32);
            }
            return timestamp;
        }
    }

    public c(AudioTrack audioTrack) {
        if (p54.f25124a >= 19) {
            this.f9310a = new a(audioTrack);
            g();
        } else {
            this.f9310a = null;
            h(3);
        }
    }

    private void h(int i) {
        this.f9311b = i;
        if (i == 0) {
            this.e = 0L;
            this.f = -1L;
            this.f9312c = System.nanoTime() / 1000;
            this.d = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            return;
        }
        if (i == 1) {
            this.d = ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT;
            return;
        }
        if (i == 2 || i == 3) {
            this.d = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.d = 500000L;
        }
    }

    public void a() {
        if (this.f9311b == 4) {
            g();
        }
    }

    @TargetApi(19)
    public long b() {
        a aVar = this.f9310a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    @TargetApi(19)
    public long c() {
        a aVar = this.f9310a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        return this.f9311b == 2;
    }

    @TargetApi(19)
    public boolean e(long j) {
        a aVar = this.f9310a;
        if (aVar == null || j - this.e < this.d) {
            return false;
        }
        this.e = j;
        boolean zC = aVar.c();
        int i = this.f9311b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zC) {
                        g();
                    }
                } else if (!zC) {
                    g();
                }
            } else if (!zC) {
                g();
            } else if (this.f9310a.a() > this.f) {
                h(2);
            }
        } else if (zC) {
            if (this.f9310a.b() < this.f9312c) {
                return false;
            }
            this.f = this.f9310a.a();
            h(1);
        } else if (j - this.f9312c > 500000) {
            h(3);
        }
        return zC;
    }

    public void f() {
        h(4);
    }

    public void g() {
        if (this.f9310a != null) {
            h(0);
        }
    }
}
