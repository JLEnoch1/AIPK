package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.v0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xq3 implements ns0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vq3 f27839a;
    private final v0 d;
    private ps0 g;
    private cz3 h;
    private int i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j60 f27840b = new j60();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f27841c = new cq2();
    private final List<Long> e = new ArrayList();
    private final List<cq2> f = new ArrayList();
    private int j = 0;
    private long k = -9223372036854775807L;

    public xq3(vq3 vq3Var, v0 v0Var) {
        this.f27839a = vq3Var;
        this.d = v0Var.b().g0("text/x-exoplayer-cues").K(v0Var.l).G();
    }

    private void b() throws IOException, DecoderException {
        try {
            yq3 yq3VarD = this.f27839a.d();
            while (yq3VarD == null) {
                Thread.sleep(5L);
                yq3VarD = this.f27839a.d();
            }
            yq3VarD.q(this.i);
            yq3VarD.f9360c.put(this.f27841c.e(), 0, this.i);
            yq3VarD.f9360c.limit(this.i);
            this.f27839a.c(yq3VarD);
            zq3 zq3VarB = this.f27839a.b();
            while (zq3VarB == null) {
                Thread.sleep(5L);
                zq3VarB = this.f27839a.b();
            }
            for (int i = 0; i < zq3VarB.e(); i++) {
                byte[] bArrA = this.f27840b.a(zq3VarB.c(zq3VarB.d(i)));
                this.e.add(Long.valueOf(zq3VarB.d(i)));
                this.f.add(new cq2(bArrA));
            }
            zq3VarB.p();
        } catch (SubtitleDecoderException e) {
            throw ParserException.createForMalformedContainer("SubtitleDecoder failed.", e);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    private boolean f(os0 os0Var) throws IOException {
        int iB = this.f27841c.b();
        int i = this.i;
        if (iB == i) {
            this.f27841c.c(i + 1024);
        }
        int i2 = os0Var.read(this.f27841c.e(), this.i, this.f27841c.b() - this.i);
        if (i2 != -1) {
            this.i += i2;
        }
        long length = os0Var.getLength();
        return (length != -1 && ((long) this.i) == length) || i2 == -1;
    }

    private boolean g(os0 os0Var) throws IOException {
        return os0Var.skip((os0Var.getLength() > (-1L) ? 1 : (os0Var.getLength() == (-1L) ? 0 : -1)) != 0 ? Ints.d(os0Var.getLength()) : 1024) == -1;
    }

    private void h() {
        mf.i(this.h);
        mf.g(this.e.size() == this.f.size());
        long j = this.k;
        for (int iG = j == -9223372036854775807L ? 0 : p54.g(this.e, Long.valueOf(j), true, true); iG < this.f.size(); iG++) {
            cq2 cq2Var = this.f.get(iG);
            cq2Var.S(0);
            int length = cq2Var.e().length;
            this.h.a(cq2Var, length);
            this.h.b(this.e.get(iG).longValue(), 1, length, 0, null);
        }
    }

    @Override // defpackage.ns0
    public void a(long j, long j2) {
        int i = this.j;
        mf.g((i == 0 || i == 5) ? false : true);
        this.k = j2;
        if (this.j == 2) {
            this.j = 1;
        }
        if (this.j == 4) {
            this.j = 3;
        }
    }

    @Override // defpackage.ns0
    public void c(ps0 ps0Var) {
        mf.g(this.j == 0);
        this.g = ps0Var;
        this.h = ps0Var.f(0, 3);
        this.g.s();
        this.g.p(new sk1(new long[]{0}, new long[]{0}, -9223372036854775807L));
        this.h.d(this.d);
        this.j = 1;
    }

    @Override // defpackage.ns0
    public int d(os0 os0Var, my2 my2Var) throws IOException, DecoderException {
        int i = this.j;
        mf.g((i == 0 || i == 5) ? false : true);
        if (this.j == 1) {
            this.f27841c.O(os0Var.getLength() != -1 ? Ints.d(os0Var.getLength()) : 1024);
            this.i = 0;
            this.j = 2;
        }
        if (this.j == 2 && f(os0Var)) {
            b();
            h();
            this.j = 4;
        }
        if (this.j == 3 && g(os0Var)) {
            h();
            this.j = 4;
        }
        return this.j == 4 ? -1 : 0;
    }

    @Override // defpackage.ns0
    public boolean e(os0 os0Var) throws IOException {
        return true;
    }

    @Override // defpackage.ns0
    public void release() {
        if (this.j == 5) {
            return;
        }
        this.f27839a.release();
        this.j = 5;
    }
}
