package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class tc2 extends fn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z24[] f26457a;

    public tc2(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13)) {
                arrayList.add(new an0());
            } else if (collection.contains(BarcodeFormat.UPC_A)) {
                arrayList.add(new v24());
            }
            if (collection.contains(BarcodeFormat.EAN_8)) {
                arrayList.add(new bn0());
            }
            if (collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new a34());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new an0());
            arrayList.add(new bn0());
            arrayList.add(new a34());
        }
        this.f26457a = (z24[]) arrayList.toArray(new z24[arrayList.size()]);
    }

    @Override // defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        int[] iArrP = z24.p(omVar);
        for (z24 z24Var : this.f26457a) {
            try {
                g83 g83VarM = z24Var.m(i, omVar, iArrP, map);
                boolean z = g83VarM.b() == BarcodeFormat.EAN_13 && g83VarM.g().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(BarcodeFormat.UPC_A);
                if (!z || !z2) {
                    return g83VarM;
                }
                g83 g83Var = new g83(g83VarM.g().substring(1), g83VarM.d(), g83VarM.f(), BarcodeFormat.UPC_A);
                g83Var.i(g83VarM.e());
                return g83Var;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.fn2, defpackage.j43
    public void reset() {
        for (z24 z24Var : this.f26457a) {
            z24Var.reset();
        }
    }
}
