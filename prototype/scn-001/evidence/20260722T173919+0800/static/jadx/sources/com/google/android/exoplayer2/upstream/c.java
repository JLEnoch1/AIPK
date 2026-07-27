package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import defpackage.mf;
import defpackage.n32;
import defpackage.sv1;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface c {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10140c;
        public final int d;

        public a(int i, int i2, int i3, int i4) {
            this.f10138a = i;
            this.f10139b = i2;
            this.f10140c = i3;
            this.d = i4;
        }

        public boolean a(int i) {
            if (i == 1) {
                if (this.f10138a - this.f10139b <= 1) {
                    return false;
                }
            } else if (this.f10140c - this.d <= 1) {
                return false;
            }
            return true;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10142b;

        public b(int i, long j) {
            mf.a(j >= 0);
            this.f10141a = i;
            this.f10142b = j;
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.c$c, reason: collision with other inner class name */
    public static final class C0438c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sv1 f10143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n32 f10144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f10145c;
        public final int d;

        public C0438c(sv1 sv1Var, n32 n32Var, IOException iOException, int i) {
            this.f10143a = sv1Var;
            this.f10144b = n32Var;
            this.f10145c = iOException;
            this.d = i;
        }
    }

    long a(C0438c c0438c);

    int b(int i);

    @Nullable
    b c(a aVar, C0438c c0438c);

    void d(long j);
}
