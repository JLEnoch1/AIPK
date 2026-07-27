package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f3527a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f3528e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3532d;

        public a(int i6, int i7, int i8) {
            this.f3529a = i6;
            this.f3530b = i7;
            this.f3531c = i8;
            this.f3532d = com.google.android.exoplayer2.util.s0.n0(i8) ? com.google.android.exoplayer2.util.s0.a0(i8, i7) : -1;
        }

        public String toString() {
            int i6 = this.f3529a;
            int i7 = this.f3530b;
            int i8 = this.f3531c;
            StringBuilder sb = new StringBuilder(83);
            sb.append("AudioFormat[sampleRate=");
            sb.append(i6);
            sb.append(", channelCount=");
            sb.append(i7);
            sb.append(", encoding=");
            sb.append(i8);
            sb.append(']');
            return sb.toString();
        }
    }

    public static final class b extends Exception {
        public b(a aVar) {
            String strValueOf = String.valueOf(aVar);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 18);
            sb.append("Unhandled format: ");
            sb.append(strValueOf);
            super(sb.toString());
        }
    }

    ByteBuffer a();

    void b();

    void c();

    boolean d();

    boolean e();

    void f(ByteBuffer byteBuffer);

    void flush();

    a g(a aVar);
}
