package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.v0;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.hj;
import defpackage.jd2;

/* JADX INFO: loaded from: classes3.dex */
final class d extends TagPayloadReader {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cq2 f9433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final cq2 f9434c;
    private int d;
    private boolean e;
    private boolean f;
    private int g;

    public d(cz3 cz3Var) {
        super(cz3Var);
        this.f9433b = new cq2(jd2.f23021a);
        this.f9434c = new cq2(4);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(cq2 cq2Var) throws TagPayloadReader.UnsupportedFormatException {
        int iF = cq2Var.F();
        int i = (iF >> 4) & 15;
        int i2 = iF & 15;
        if (i2 == 7) {
            this.g = i;
            return i != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i2);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(cq2 cq2Var, long j) throws ParserException {
        int iF = cq2Var.F();
        long jP = j + (((long) cq2Var.p()) * 1000);
        if (iF == 0 && !this.e) {
            cq2 cq2Var2 = new cq2(new byte[cq2Var.a()]);
            cq2Var.j(cq2Var2.e(), 0, cq2Var.a());
            hj hjVarB = hj.b(cq2Var2);
            this.d = hjVarB.f21908b;
            this.f9425a.d(new v0.b().g0("video/avc").K(hjVarB.f).n0(hjVarB.f21909c).S(hjVarB.d).c0(hjVarB.e).V(hjVarB.f21907a).G());
            this.e = true;
            return false;
        }
        if (iF != 1 || !this.e) {
            return false;
        }
        int i = this.g == 1 ? 1 : 0;
        if (!this.f && i == 0) {
            return false;
        }
        byte[] bArrE = this.f9434c.e();
        bArrE[0] = 0;
        bArrE[1] = 0;
        bArrE[2] = 0;
        int i2 = 4 - this.d;
        int i3 = 0;
        while (cq2Var.a() > 0) {
            cq2Var.j(this.f9434c.e(), i2, this.d);
            this.f9434c.S(0);
            int iJ = this.f9434c.J();
            this.f9433b.S(0);
            this.f9425a.a(this.f9433b, 4);
            this.f9425a.a(cq2Var, iJ);
            i3 = i3 + 4 + iJ;
        }
        this.f9425a.b(jP, i, i3, 0, null);
        this.f = true;
        return true;
    }
}
