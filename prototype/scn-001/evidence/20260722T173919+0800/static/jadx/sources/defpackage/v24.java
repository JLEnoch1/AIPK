package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class v24 extends z24 {
    private final z24 i = new an0();

    private static g83 r(g83 g83Var) throws FormatException {
        String strG = g83Var.g();
        if (strG.charAt(0) == '0') {
            return new g83(strG.substring(1), null, g83Var.f(), BarcodeFormat.UPC_A);
        }
        throw FormatException.getFormatInstance();
    }

    @Override // defpackage.fn2, defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return r(this.i.a(vlVar, map));
    }

    @Override // defpackage.fn2, defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException, FormatException {
        return r(this.i.b(vlVar));
    }

    @Override // defpackage.z24, defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return r(this.i.c(i, omVar, map));
    }

    @Override // defpackage.z24
    protected int l(om omVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.i.l(omVar, iArr, sb);
    }

    @Override // defpackage.z24
    public g83 m(int i, om omVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return r(this.i.m(i, omVar, iArr, map));
    }

    @Override // defpackage.z24
    BarcodeFormat q() {
        return BarcodeFormat.UPC_A;
    }
}
