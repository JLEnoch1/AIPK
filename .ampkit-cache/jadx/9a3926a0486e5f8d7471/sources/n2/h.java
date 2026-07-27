package n2;

import android.text.TextUtils;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.y;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends e2.d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final y f12458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a f12459p;

    public h() {
        super("WebvttDecoder");
        this.f12458o = new y();
        this.f12459p = new a();
    }

    private static int C(y yVar) {
        int i6 = -1;
        int iD = 0;
        while (i6 == -1) {
            iD = yVar.d();
            String strM = yVar.m();
            i6 = strM == null ? 0 : "STYLE".equals(strM) ? 2 : strM.startsWith("NOTE") ? 1 : 3;
        }
        yVar.M(iD);
        return i6;
    }

    private static void D(y yVar) {
        while (!TextUtils.isEmpty(yVar.m())) {
        }
    }

    @Override // e2.d
    protected e2.f A(byte[] bArr, int i6, boolean z5) throws e2.h {
        e eVarM;
        this.f12458o.K(bArr, i6);
        ArrayList arrayList = new ArrayList();
        try {
            i.e(this.f12458o);
            while (!TextUtils.isEmpty(this.f12458o.m())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iC = C(this.f12458o);
                if (iC == 0) {
                    return new k(arrayList2);
                }
                if (iC == 1) {
                    D(this.f12458o);
                } else if (iC == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new e2.h("A style block was found after the first cue.");
                    }
                    this.f12458o.m();
                    arrayList.addAll(this.f12459p.d(this.f12458o));
                } else if (iC == 3 && (eVarM = f.m(this.f12458o, arrayList)) != null) {
                    arrayList2.add(eVarM);
                }
            }
        } catch (f1 e6) {
            throw new e2.h(e6);
        }
    }
}
