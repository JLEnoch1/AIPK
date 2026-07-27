package defpackage;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class kd4 extends bm3 {
    private final cq2 o;
    private final fd4 p;

    public kd4() {
        super("WebvttDecoder");
        this.o = new cq2();
        this.p = new fd4();
    }

    private static int B(cq2 cq2Var) {
        int i = -1;
        int iF = 0;
        while (i == -1) {
            iF = cq2Var.f();
            String strQ = cq2Var.q();
            i = strQ == null ? 0 : "STYLE".equals(strQ) ? 2 : strQ.startsWith("NOTE") ? 1 : 3;
        }
        cq2Var.S(iF);
        return i;
    }

    private static void C(cq2 cq2Var) {
        while (!TextUtils.isEmpty(cq2Var.q())) {
        }
    }

    @Override // defpackage.bm3
    protected uq3 z(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        hd4 hd4VarM;
        this.o.Q(bArr, i);
        ArrayList arrayList = new ArrayList();
        try {
            md4.e(this.o);
            while (!TextUtils.isEmpty(this.o.q())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iB = B(this.o);
                if (iB == 0) {
                    return new od4(arrayList2);
                }
                if (iB == 1) {
                    C(this.o);
                } else if (iB == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    this.o.q();
                    arrayList.addAll(this.p.d(this.o));
                } else if (iB == 3 && (hd4VarM = id4.m(this.o, arrayList)) != null) {
                    arrayList2.add(hd4VarM);
                }
            }
        } catch (ParserException e) {
            throw new SubtitleDecoderException(e);
        }
    }
}
