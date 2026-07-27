package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.b;
import com.google.android.exoplayer2.c2;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.j;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x1;
import com.google.common.collect.ImmutableList;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.ea0;
import defpackage.eb2;
import defpackage.gj;
import defpackage.i22;
import defpackage.i32;
import defpackage.mf;
import defpackage.p54;
import defpackage.w11;
import defpackage.w53;
import defpackage.yy1;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class i extends MediaCodecRenderer implements i22 {
    private final Context P0;
    private final b.a Q0;
    private final AudioSink R0;
    private int S0;
    private boolean T0;

    @Nullable
    private v0 U0;
    private long V0;
    private boolean W0;
    private boolean X0;
    private boolean Y0;
    private boolean Z0;

    @Nullable
    private c2.a a1;

    @RequiresApi(23)
    private static final class b {
        @DoNotInline
        public static void a(AudioSink audioSink, @Nullable Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    private final class c implements AudioSink.a {
        private c() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(Exception exc) {
            yy1.d("MediaCodecAudioRenderer", "Audio sink error", exc);
            i.this.Q0.l(exc);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void b(long j) {
            i.this.Q0.B(j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void c() {
            if (i.this.a1 != null) {
                i.this.a1.a();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void d(int i, long j, long j2) {
            i.this.Q0.D(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void e() {
            i.this.x1();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void f() {
            if (i.this.a1 != null) {
                i.this.a1.b();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void onSkipSilenceEnabledChanged(boolean z) {
            i.this.Q0.C(z);
        }
    }

    public i(Context context, j.b bVar, com.google.android.exoplayer2.mediacodec.l lVar, boolean z, @Nullable Handler handler, @Nullable com.google.android.exoplayer2.audio.b bVar2, AudioSink audioSink) {
        super(1, bVar, lVar, z, 44100.0f);
        this.P0 = context.getApplicationContext();
        this.R0 = audioSink;
        this.Q0 = new b.a(handler, bVar2);
        audioSink.k(new c());
    }

    private static boolean r1(String str) {
        if (p54.f25124a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(p54.f25126c)) {
            String str2 = p54.f25125b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    private static boolean s1() {
        if (p54.f25124a == 23) {
            String str = p54.d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    private int t1(com.google.android.exoplayer2.mediacodec.k kVar, v0 v0Var) {
        int i;
        if (!"OMX.google.raw.decoder".equals(kVar.f9554a) || (i = p54.f25124a) >= 24 || (i == 23 && p54.z0(this.P0))) {
            return v0Var.m;
        }
        return -1;
    }

    private static List<com.google.android.exoplayer2.mediacodec.k> v1(com.google.android.exoplayer2.mediacodec.l lVar, v0 v0Var, boolean z, AudioSink audioSink) throws MediaCodecUtil.DecoderQueryException {
        com.google.android.exoplayer2.mediacodec.k kVarV;
        String str = v0Var.l;
        if (str == null) {
            return ImmutableList.of();
        }
        if (audioSink.a(v0Var) && (kVarV = MediaCodecUtil.v()) != null) {
            return ImmutableList.of(kVarV);
        }
        List<com.google.android.exoplayer2.mediacodec.k> listA = lVar.a(str, z, false);
        String strM = MediaCodecUtil.m(v0Var);
        return strM == null ? ImmutableList.copyOf((Collection) listA) : ImmutableList.builder().j(listA).j(lVar.a(strM, z, false)).l();
    }

    private void y1() {
        long jO = this.R0.o(c());
        if (jO != Long.MIN_VALUE) {
            if (!this.X0) {
                jO = Math.max(this.V0, jO);
            }
            this.V0 = jO;
            this.X0 = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void F() {
        this.Y0 = true;
        try {
            this.R0.flush();
            try {
                super.F();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.F();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void G(boolean z, boolean z2) throws ExoPlaybackException {
        super.G(z, z2);
        this.Q0.p(this.K0);
        if (z().f28302a) {
            this.R0.s();
        } else {
            this.R0.g();
        }
        this.R0.r(C());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void H(long j, boolean z) throws ExoPlaybackException {
        super.H(j, z);
        if (this.Z0) {
            this.R0.m();
        } else {
            this.R0.flush();
        }
        this.V0 = j;
        this.W0 = true;
        this.X0 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void H0(Exception exc) {
        yy1.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.Q0.k(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void I() {
        try {
            super.I();
        } finally {
            if (this.Y0) {
                this.Y0 = false;
                this.R0.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void I0(String str, j.a aVar, long j, long j2) {
        this.Q0.m(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void J() {
        super.J();
        this.R0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void J0(String str) {
        this.Q0.n(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.f
    protected void K() {
        y1();
        this.R0.pause();
        super.K();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    protected ea0 K0(w11 w11Var) throws ExoPlaybackException {
        ea0 ea0VarK0 = super.K0(w11Var);
        this.Q0.q(w11Var.f27270b, ea0VarK0);
        return ea0VarK0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void L0(v0 v0Var, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        v0 v0Var2 = this.U0;
        int[] iArr = null;
        if (v0Var2 != null) {
            v0Var = v0Var2;
        } else if (n0() != null) {
            v0 v0VarG = new v0.b().g0("audio/raw").a0("audio/raw".equals(v0Var.l) ? v0Var.A : (p54.f25124a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? p54.c0(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).P(v0Var.B).Q(v0Var.C).J(mediaFormat.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT)).h0(mediaFormat.getInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_SAMPLE_RATE)).G();
            if (this.T0 && v0VarG.y == 6 && (i = v0Var.y) < 6) {
                iArr = new int[i];
                for (int i2 = 0; i2 < v0Var.y; i2++) {
                    iArr[i2] = i2;
                }
            }
            v0Var = v0VarG;
        }
        try {
            this.R0.t(v0Var, 0, iArr);
        } catch (AudioSink.ConfigurationException e) {
            throw x(e, e.format, 5001);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void M0(long j) {
        this.R0.p(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void O0() {
        super.O0();
        this.R0.q();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void P0(DecoderInputBuffer decoderInputBuffer) {
        if (!this.W0 || decoderInputBuffer.k()) {
            return;
        }
        if (Math.abs(decoderInputBuffer.e - this.V0) > 500000) {
            this.V0 = decoderInputBuffer.e;
        }
        this.W0 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected ea0 R(com.google.android.exoplayer2.mediacodec.k kVar, v0 v0Var, v0 v0Var2) {
        ea0 ea0VarF = kVar.f(v0Var, v0Var2);
        int i = ea0VarF.e;
        if (t1(kVar, v0Var2) > this.S0) {
            i |= 64;
        }
        int i2 = i;
        return new ea0(kVar.f9554a, v0Var, v0Var2, i2 != 0 ? 0 : ea0VarF.d, i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean R0(long j, long j2, @Nullable com.google.android.exoplayer2.mediacodec.j jVar, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, v0 v0Var) throws ExoPlaybackException {
        mf.e(byteBuffer);
        if (this.U0 != null && (i2 & 2) != 0) {
            ((com.google.android.exoplayer2.mediacodec.j) mf.e(jVar)).m(i, false);
            return true;
        }
        if (z) {
            if (jVar != null) {
                jVar.m(i, false);
            }
            this.K0.f += i3;
            this.R0.q();
            return true;
        }
        try {
            if (!this.R0.j(byteBuffer, j3, i3)) {
                return false;
            }
            if (jVar != null) {
                jVar.m(i, false);
            }
            this.K0.e += i3;
            return true;
        } catch (AudioSink.InitializationException e) {
            throw y(e, e.format, e.isRecoverable, 5001);
        } catch (AudioSink.WriteException e2) {
            throw y(e2, v0Var, e2.isRecoverable, 5002);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void W0() throws ExoPlaybackException {
        try {
            this.R0.n();
        } catch (AudioSink.WriteException e) {
            throw y(e, e.format, e.isRecoverable, 5002);
        }
    }

    @Override // defpackage.i22
    public x1 b() {
        return this.R0.b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.c2
    public boolean c() {
        return super.c() && this.R0.c();
    }

    @Override // defpackage.i22
    public void d(x1 x1Var) {
        this.R0.d(x1Var);
    }

    @Override // com.google.android.exoplayer2.c2, defpackage.x53
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.c2
    public boolean isReady() {
        return this.R0.e() || super.isReady();
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.z1.b
    public void j(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.R0.setVolume(((Float) obj).floatValue());
        }
        if (i == 3) {
            this.R0.h((com.google.android.exoplayer2.audio.a) obj);
            return;
        }
        if (i == 6) {
            this.R0.i((gj) obj);
            return;
        }
        switch (i) {
            case 9:
                this.R0.u(((Boolean) obj).booleanValue());
                break;
            case 10:
                this.R0.f(((Integer) obj).intValue());
                break;
            case 11:
                this.a1 = (c2.a) obj;
                break;
            case 12:
                if (p54.f25124a >= 23) {
                    b.a(this.R0, obj);
                }
                break;
            default:
                super.j(i, obj);
                break;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean j1(v0 v0Var) {
        return this.R0.a(v0Var);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int k1(com.google.android.exoplayer2.mediacodec.l lVar, v0 v0Var) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        if (!eb2.o(v0Var.l)) {
            return w53.a(0);
        }
        int i = p54.f25124a >= 21 ? 32 : 0;
        boolean z2 = true;
        boolean z3 = v0Var.G != 0;
        boolean zL1 = MediaCodecRenderer.l1(v0Var);
        int i2 = 8;
        if (zL1 && this.R0.a(v0Var) && (!z3 || MediaCodecUtil.v() != null)) {
            return w53.b(4, 8, i);
        }
        if ("audio/raw".equals(v0Var.l) && !this.R0.a(v0Var)) {
            return w53.a(1);
        }
        if (!this.R0.a(p54.d0(2, v0Var.y, v0Var.z))) {
            return w53.a(1);
        }
        List<com.google.android.exoplayer2.mediacodec.k> listV1 = v1(lVar, v0Var, false, this.R0);
        if (listV1.isEmpty()) {
            return w53.a(1);
        }
        if (!zL1) {
            return w53.a(2);
        }
        com.google.android.exoplayer2.mediacodec.k kVar = listV1.get(0);
        boolean zO = kVar.o(v0Var);
        if (zO) {
            z2 = zO;
            z = true;
        } else {
            for (int i3 = 1; i3 < listV1.size(); i3++) {
                com.google.android.exoplayer2.mediacodec.k kVar2 = listV1.get(i3);
                if (kVar2.o(v0Var)) {
                    kVar = kVar2;
                    z = false;
                    break;
                }
            }
            z2 = zO;
            z = true;
        }
        int i4 = z2 ? 4 : 3;
        if (z2 && kVar.r(v0Var)) {
            i2 = 16;
        }
        return w53.c(i4, i2, i, kVar.h ? 64 : 0, z ? 128 : 0);
    }

    @Override // defpackage.i22
    public long o() {
        if (getState() == 2) {
            y1();
        }
        return this.V0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected float q0(float f, v0 v0Var, v0[] v0VarArr) {
        int iMax = -1;
        for (v0 v0Var2 : v0VarArr) {
            int i = v0Var2.z;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f * iMax;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected List<com.google.android.exoplayer2.mediacodec.k> s0(com.google.android.exoplayer2.mediacodec.l lVar, v0 v0Var, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.u(v1(lVar, v0Var, z, this.R0), v0Var);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected j.a u0(com.google.android.exoplayer2.mediacodec.k kVar, v0 v0Var, @Nullable MediaCrypto mediaCrypto, float f) {
        this.S0 = u1(kVar, v0Var, D());
        this.T0 = r1(kVar.f9554a);
        MediaFormat mediaFormatW1 = w1(v0Var, kVar.f9556c, this.S0, f);
        this.U0 = "audio/raw".equals(kVar.f9555b) && !"audio/raw".equals(v0Var.l) ? v0Var : null;
        return j.a.a(kVar, mediaFormatW1, v0Var, mediaCrypto);
    }

    protected int u1(com.google.android.exoplayer2.mediacodec.k kVar, v0 v0Var, v0[] v0VarArr) {
        int iT1 = t1(kVar, v0Var);
        if (v0VarArr.length == 1) {
            return iT1;
        }
        for (v0 v0Var2 : v0VarArr) {
            if (kVar.f(v0Var, v0Var2).d != 0) {
                iT1 = Math.max(iT1, t1(kVar, v0Var2));
            }
        }
        return iT1;
    }

    @Override // com.google.android.exoplayer2.f, com.google.android.exoplayer2.c2
    @Nullable
    public i22 w() {
        return this;
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat w1(v0 v0Var, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_CHANNEL_COUNT, v0Var.y);
        mediaFormat.setInteger(com.bykv.vk.component.ttvideo.player.MediaFormat.KEY_SAMPLE_RATE, v0Var.z);
        i32.e(mediaFormat, v0Var.n);
        i32.d(mediaFormat, "max-input-size", i);
        int i2 = p54.f25124a;
        if (i2 >= 23) {
            mediaFormat.setInteger(RemoteMessageConst.Notification.PRIORITY, 0);
            if (f != -1.0f && !s1()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(v0Var.l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.R0.l(p54.d0(4, v0Var.y, v0Var.z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    @CallSuper
    protected void x1() {
        this.X0 = true;
    }
}
