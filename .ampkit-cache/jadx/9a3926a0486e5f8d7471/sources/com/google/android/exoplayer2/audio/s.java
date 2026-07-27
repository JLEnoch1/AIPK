package com.google.android.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f3634f;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f3635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f3636b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f3637c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f3638d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f3639e;

        public a(AudioTrack audioTrack) {
            this.f3635a = audioTrack;
        }

        public long a() {
            return this.f3639e;
        }

        public long b() {
            return this.f3636b.nanoTime / 1000;
        }

        public boolean c() {
            boolean timestamp = this.f3635a.getTimestamp(this.f3636b);
            if (timestamp) {
                long j6 = this.f3636b.framePosition;
                if (this.f3638d > j6) {
                    this.f3637c++;
                }
                this.f3638d = j6;
                this.f3639e = j6 + (this.f3637c << 32);
            }
            return timestamp;
        }
    }

    public s(AudioTrack audioTrack) {
        if (com.google.android.exoplayer2.util.s0.f4801a >= 19) {
            this.f3629a = new a(audioTrack);
            g();
        } else {
            this.f3629a = null;
            h(3);
        }
    }

    private void h(int i6) {
        this.f3630b = i6;
        long j6 = 10000;
        if (i6 == 0) {
            this.f3633e = 0L;
            this.f3634f = -1L;
            this.f3631c = System.nanoTime() / 1000;
        } else if (i6 != 1) {
            if (i6 == 2 || i6 == 3) {
                j6 = 10000000;
            } else {
                if (i6 != 4) {
                    throw new IllegalStateException();
                }
                j6 = 500000;
            }
        }
        this.f3632d = j6;
    }

    public void a() {
        if (this.f3630b == 4) {
            g();
        }
    }

    public long b() {
        a aVar = this.f3629a;
        if (aVar != null) {
            return aVar.a();
        }
        return -1L;
    }

    public long c() {
        a aVar = this.f3629a;
        if (aVar != null) {
            return aVar.b();
        }
        return -9223372036854775807L;
    }

    public boolean d() {
        return this.f3630b == 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(long j6) {
        a aVar = this.f3629a;
        if (aVar == null || j6 - this.f3633e < this.f3632d) {
            return false;
        }
        this.f3633e = j6;
        boolean zC = aVar.c();
        int i6 = this.f3630b;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            throw new IllegalStateException();
                        }
                    } else if (zC) {
                        g();
                    }
                } else if (!zC) {
                }
            } else if (zC) {
                if (this.f3629a.a() > this.f3634f) {
                    h(2);
                }
            }
        } else if (zC) {
            if (this.f3629a.b() < this.f3631c) {
                return false;
            }
            this.f3634f = this.f3629a.a();
            h(1);
        } else if (j6 - this.f3631c > 500000) {
            h(3);
        }
        return zC;
    }

    public void f() {
        h(4);
    }

    public void g() {
        if (this.f3629a != null) {
            h(0);
        }
    }
}
