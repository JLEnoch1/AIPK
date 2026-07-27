package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.pdf417.decoder.i;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ep2 implements j43 {
    private static g83[] c(vl vlVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException, ChecksumException, FormatException {
        ArrayList arrayList = new ArrayList();
        dp2 dp2VarB = uh0.b(vlVar, map, z);
        for (q83[] q83VarArr : dp2VarB.b()) {
            ca0 ca0VarI = i.i(dp2VarB.a(), q83VarArr[4], q83VarArr[5], q83VarArr[6], q83VarArr[7], f(q83VarArr), d(q83VarArr));
            g83 g83Var = new g83(ca0VarI.h(), ca0VarI.e(), q83VarArr, BarcodeFormat.PDF_417);
            g83Var.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, ca0VarI.b());
            fp2 fp2Var = (fp2) ca0VarI.d();
            if (fp2Var != null) {
                g83Var.j(ResultMetadataType.PDF417_EXTRA_METADATA, fp2Var);
            }
            arrayList.add(g83Var);
        }
        return (g83[]) arrayList.toArray(new g83[arrayList.size()]);
    }

    private static int d(q83[] q83VarArr) {
        return Math.max(Math.max(e(q83VarArr[0], q83VarArr[4]), (e(q83VarArr[6], q83VarArr[2]) * 17) / 18), Math.max(e(q83VarArr[1], q83VarArr[5]), (e(q83VarArr[7], q83VarArr[3]) * 17) / 18));
    }

    private static int e(q83 q83Var, q83 q83Var2) {
        if (q83Var == null || q83Var2 == null) {
            return 0;
        }
        return (int) Math.abs(q83Var.c() - q83Var2.c());
    }

    private static int f(q83[] q83VarArr) {
        return Math.min(Math.min(g(q83VarArr[0], q83VarArr[4]), (g(q83VarArr[6], q83VarArr[2]) * 17) / 18), Math.min(g(q83VarArr[1], q83VarArr[5]), (g(q83VarArr[7], q83VarArr[3]) * 17) / 18));
    }

    private static int g(q83 q83Var, q83 q83Var2) {
        if (q83Var == null || q83Var2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(q83Var.c() - q83Var2.c());
    }

    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        g83 g83Var;
        g83[] g83VarArrC = c(vlVar, map, false);
        if (g83VarArrC == null || g83VarArrC.length == 0 || (g83Var = g83VarArrC[0]) == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        return g83Var;
    }

    @Override // defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException, ChecksumException, FormatException {
        return a(vlVar, null);
    }

    @Override // defpackage.j43
    public void reset() {
    }
}
