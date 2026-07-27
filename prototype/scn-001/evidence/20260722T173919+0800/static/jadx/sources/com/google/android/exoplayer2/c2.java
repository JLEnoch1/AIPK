package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.z1;
import defpackage.i22;
import defpackage.nb3;
import defpackage.qx2;
import defpackage.x53;
import defpackage.y53;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface c2 extends z1.b {

    public interface a {
        void a();

        void b();
    }

    boolean c();

    void e();

    int f();

    boolean g();

    String getName();

    int getState();

    void h();

    void i(y53 y53Var, v0[] v0VarArr, nb3 nb3Var, long j, boolean z, boolean z2, long j2, long j3) throws ExoPlaybackException;

    boolean isReady();

    void k(v0[] v0VarArr, nb3 nb3Var, long j, long j2) throws ExoPlaybackException;

    void l() throws IOException;

    boolean m();

    x53 n();

    void p(float f, float f2) throws ExoPlaybackException;

    void q(int i, qx2 qx2Var);

    void reset();

    void s(long j, long j2) throws ExoPlaybackException;

    void start() throws ExoPlaybackException;

    void stop();

    @Nullable
    nb3 t();

    long u();

    void v(long j) throws ExoPlaybackException;

    @Nullable
    i22 w();
}
