package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.aztec.decoder.Decoder;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class nj implements j43 {
    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        q83[] q83VarArrB;
        q83[] q83VarArrB2;
        FormatException formatException;
        r83 r83Var;
        th0 th0Var = new th0(vlVar.b());
        ca0 ca0VarC = null;
        try {
            mj mjVarA = th0Var.a(false);
            q83VarArrB = mjVarA.b();
            try {
                q83VarArrB2 = q83VarArrB;
                formatException = null;
                ca0VarC = new Decoder().c(mjVarA);
                e = null;
            } catch (FormatException e) {
                e = e;
                q83VarArrB2 = q83VarArrB;
                formatException = e;
                e = null;
            } catch (NotFoundException e2) {
                e = e2;
                q83VarArrB2 = q83VarArrB;
                formatException = null;
            }
        } catch (FormatException e3) {
            e = e3;
            q83VarArrB = null;
        } catch (NotFoundException e4) {
            e = e4;
            q83VarArrB = null;
        }
        if (ca0VarC == null) {
            try {
                mj mjVarA2 = th0Var.a(true);
                q83VarArrB2 = mjVarA2.b();
                ca0VarC = new Decoder().c(mjVarA2);
            } catch (FormatException | NotFoundException e5) {
                if (e != null) {
                    throw e;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e5;
            }
        }
        q83[] q83VarArr = q83VarArrB2;
        if (map != null && (r83Var = (r83) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (q83 q83Var : q83VarArr) {
                r83Var.a(q83Var);
            }
        }
        g83 g83Var = new g83(ca0VarC.h(), ca0VarC.e(), ca0VarC.c(), q83VarArr, BarcodeFormat.AZTEC, System.currentTimeMillis());
        List<byte[]> listA = ca0VarC.a();
        if (listA != null) {
            g83Var.j(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = ca0VarC.b();
        if (strB != null) {
            g83Var.j(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        return g83Var;
    }

    @Override // defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException, FormatException {
        return a(vlVar, null);
    }

    @Override // defpackage.j43
    public void reset() {
    }
}
