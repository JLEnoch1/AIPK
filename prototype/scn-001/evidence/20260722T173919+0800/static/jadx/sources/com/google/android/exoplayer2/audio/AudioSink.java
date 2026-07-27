package com.google.android.exoplayer2.audio;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import defpackage.gj;
import defpackage.qx2;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface AudioSink {

    public static final class InitializationException extends Exception {
        public final int audioTrackState;
        public final v0 format;
        public final boolean isRecoverable;

        public InitializationException(int i, int i2, int i3, int i4, v0 v0Var, boolean z, @Nullable Exception exc) {
            StringBuilder sb = new StringBuilder();
            sb.append("AudioTrack init failed ");
            sb.append(i);
            sb.append(" ");
            sb.append("Config(");
            sb.append(i2);
            sb.append(", ");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append(")");
            sb.append(z ? " (recoverable)" : "");
            super(sb.toString(), exc);
            this.audioTrackState = i;
            this.isRecoverable = z;
            this.format = v0Var;
        }
    }

    public static final class UnexpectedDiscontinuityException extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        public UnexpectedDiscontinuityException(long j, long j2) {
            super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
            this.actualPresentationTimeUs = j;
            this.expectedPresentationTimeUs = j2;
        }
    }

    public static final class WriteException extends Exception {
        public final int errorCode;
        public final v0 format;
        public final boolean isRecoverable;

        public WriteException(int i, v0 v0Var, boolean z) {
            super("AudioTrack write failed: " + i);
            this.isRecoverable = z;
            this.errorCode = i;
            this.format = v0Var;
        }
    }

    public interface a {
        void a(Exception exc);

        void b(long j);

        void c();

        void d(int i, long j, long j2);

        void e();

        void f();

        void onSkipSilenceEnabledChanged(boolean z);
    }

    boolean a(v0 v0Var);

    x1 b();

    boolean c();

    void d(x1 x1Var);

    boolean e();

    void f(int i);

    void flush();

    void g();

    void h(com.google.android.exoplayer2.audio.a aVar);

    void i(gj gjVar);

    boolean j(ByteBuffer byteBuffer, long j, int i) throws WriteException, InitializationException;

    void k(a aVar);

    int l(v0 v0Var);

    void m();

    void n() throws WriteException;

    long o(boolean z);

    void p(long j);

    void pause();

    void play();

    void q();

    void r(@Nullable qx2 qx2Var);

    void reset();

    void s();

    @RequiresApi(23)
    void setPreferredDevice(@Nullable AudioDeviceInfo audioDeviceInfo);

    void setVolume(float f);

    void t(v0 v0Var, int i, @Nullable int[] iArr) throws ConfigurationException;

    void u(boolean z);

    public static final class ConfigurationException extends Exception {
        public final v0 format;

        public ConfigurationException(Throwable th, v0 v0Var) {
            super(th);
            this.format = v0Var;
        }

        public ConfigurationException(String str, v0 v0Var) {
            super(str);
            this.format = v0Var;
        }
    }
}
