package n2;

import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import e2.b;
import java.util.ArrayList;
import java.util.Collections;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e2.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y f12412o;

    public b() {
        super("Mp4WebvttDecoder");
        this.f12412o = new y();
    }

    private static e2.b C(y yVar, int i6) throws e2.h {
        CharSequence charSequenceQ = null;
        b.C0158b c0158bO = null;
        while (i6 > 0) {
            if (i6 < 8) {
                throw new e2.h("Incomplete vtt cue box header found.");
            }
            int iK = yVar.k();
            int iK2 = yVar.k();
            int i7 = iK - 8;
            String strF = s0.F(yVar.c(), yVar.d(), i7);
            yVar.N(i7);
            i6 = (i6 - 8) - i7;
            if (iK2 == 1937011815) {
                c0158bO = f.o(strF);
            } else if (iK2 == 1885436268) {
                charSequenceQ = f.q(null, strF.trim(), Collections.emptyList());
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        return c0158bO != null ? c0158bO.m(charSequenceQ).a() : f.l(charSequenceQ);
    }

    @Override // e2.d
    protected e2.f A(byte[] bArr, int i6, boolean z5) throws e2.h {
        this.f12412o.K(bArr, i6);
        ArrayList arrayList = new ArrayList();
        while (this.f12412o.a() > 0) {
            if (this.f12412o.a() < 8) {
                throw new e2.h("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iK = this.f12412o.k();
            if (this.f12412o.k() == 1987343459) {
                arrayList.add(C(this.f12412o, iK - 8));
            } else {
                this.f12412o.N(iK - 8);
            }
        }
        return new c(arrayList);
    }
}
