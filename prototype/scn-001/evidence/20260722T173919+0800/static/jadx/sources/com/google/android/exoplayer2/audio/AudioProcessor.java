package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.p54;
import defpackage.sl2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f9271a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class UnhandledAudioFormatException extends Exception {
        public UnhandledAudioFormatException(a aVar) {
            super("Unhandled format: " + aVar);
        }
    }

    public static final class a {
        public static final a e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f9273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9274c;
        public final int d;

        public a(int i, int i2, int i3) {
            this.f9272a = i;
            this.f9273b = i2;
            this.f9274c = i3;
            this.d = p54.w0(i3) ? p54.e0(i3, i2) : -1;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9272a == aVar.f9272a && this.f9273b == aVar.f9273b && this.f9274c == aVar.f9274c;
        }

        public int hashCode() {
            return sl2.b(Integer.valueOf(this.f9272a), Integer.valueOf(this.f9273b), Integer.valueOf(this.f9274c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f9272a + ", channelCount=" + this.f9273b + ", encoding=" + this.f9274c + ']';
        }
    }

    ByteBuffer a();

    void b(ByteBuffer byteBuffer);

    boolean c();

    @CanIgnoreReturnValue
    a d(a aVar) throws UnhandledAudioFormatException;

    void e();

    void flush();

    boolean isActive();

    void reset();
}
