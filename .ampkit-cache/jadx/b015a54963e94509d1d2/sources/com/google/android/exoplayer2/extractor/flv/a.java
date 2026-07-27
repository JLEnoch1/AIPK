package com.google.android.exoplayer2.extractor.flv;

import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.v0;
import defpackage.cq2;
import defpackage.cz3;
import defpackage.n;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
final class a extends TagPayloadReader {
    private static final int[] e = {AVMDLDataLoader.KeyIsIsMaxTlsVersion, 11025, 22050, 44100};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9427c;
    private int d;

    public a(cz3 cz3Var) {
        super(cz3Var);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean b(cq2 cq2Var) throws TagPayloadReader.UnsupportedFormatException {
        if (this.f9426b) {
            cq2Var.T(1);
        } else {
            int iF = cq2Var.F();
            int i = (iF >> 4) & 15;
            this.d = i;
            if (i == 2) {
                this.f9425a.d(new v0.b().g0("audio/mpeg").J(1).h0(e[(iF >> 2) & 3]).G());
                this.f9427c = true;
            } else if (i == 7 || i == 8) {
                this.f9425a.d(new v0.b().g0(i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").J(1).h0(8000).G());
                this.f9427c = true;
            } else if (i != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.d);
            }
            this.f9426b = true;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean c(cq2 cq2Var, long j) throws ParserException {
        if (this.d == 2) {
            int iA = cq2Var.a();
            this.f9425a.a(cq2Var, iA);
            this.f9425a.b(j, 1, iA, 0, null);
            return true;
        }
        int iF = cq2Var.F();
        if (iF != 0 || this.f9427c) {
            if (this.d == 10 && iF != 1) {
                return false;
            }
            int iA2 = cq2Var.a();
            this.f9425a.a(cq2Var, iA2);
            this.f9425a.b(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = cq2Var.a();
        byte[] bArr = new byte[iA3];
        cq2Var.j(bArr, 0, iA3);
        n.b bVarF = n.f(bArr);
        this.f9425a.d(new v0.b().g0("audio/mp4a-latm").K(bVarF.f24451c).J(bVarF.f24450b).h0(bVarF.f24449a).V(Collections.singletonList(bArr)).G());
        this.f9427c = true;
        return false;
    }
}
