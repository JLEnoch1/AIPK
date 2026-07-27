package defpackage;

import com.google.android.exoplayer2.text.SubtitleDecoderException;
import defpackage.h60;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class kc2 extends bm3 {
    private final cq2 o;

    public kc2() {
        super("Mp4WebvttDecoder");
        this.o = new cq2();
    }

    private static h60 B(cq2 cq2Var, int i) throws SubtitleDecoderException {
        CharSequence charSequenceQ = null;
        h60.b bVarO = null;
        while (i > 0) {
            if (i < 8) {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
            int iO = cq2Var.o();
            int iO2 = cq2Var.o();
            int i2 = iO - 8;
            String strE = p54.E(cq2Var.e(), cq2Var.f(), i2);
            cq2Var.T(i2);
            i = (i - 8) - i2;
            if (iO2 == 1937011815) {
                bVarO = id4.o(strE);
            } else if (iO2 == 1885436268) {
                charSequenceQ = id4.q(null, strE.trim(), Collections.emptyList());
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return bVarO != null ? bVarO.o(charSequenceQ).a() : id4.l(charSequenceQ);
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.Q(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.o.a() > 0) {
            if (this.o.a() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iO = this.o.o();
            if (this.o.o() == 1987343459) {
                arrayList.add(B(this.o, iO - 8));
            } else {
                this.o.T(iO - 8);
            }
        }
        return new lc2(arrayList);
    }
}
