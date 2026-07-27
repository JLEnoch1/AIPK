package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rc2 extends fn2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fn2[] f25873a;

    public rc2(Map<DecodeHintType, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(DecodeHintType.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(BarcodeFormat.EAN_13) || collection.contains(BarcodeFormat.UPC_A) || collection.contains(BarcodeFormat.EAN_8) || collection.contains(BarcodeFormat.UPC_E)) {
                arrayList.add(new tc2(map));
            }
            if (collection.contains(BarcodeFormat.CODE_39)) {
                arrayList.add(new iy(z));
            }
            if (collection.contains(BarcodeFormat.CODE_93)) {
                arrayList.add(new jy());
            }
            if (collection.contains(BarcodeFormat.CODE_128)) {
                arrayList.add(new hy());
            }
            if (collection.contains(BarcodeFormat.ITF)) {
                arrayList.add(new kg1());
            }
            if (collection.contains(BarcodeFormat.CODABAR)) {
                arrayList.add(new gy());
            }
            if (collection.contains(BarcodeFormat.RSS_14)) {
                arrayList.add(new p33());
            }
            if (collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                arrayList.add(new q33());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new tc2(map));
            arrayList.add(new iy());
            arrayList.add(new gy());
            arrayList.add(new jy());
            arrayList.add(new hy());
            arrayList.add(new kg1());
            arrayList.add(new p33());
            arrayList.add(new q33());
        }
        this.f25873a = (fn2[]) arrayList.toArray(new fn2[arrayList.size()]);
    }

    @Override // defpackage.fn2
    public g83 c(int i, om omVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        for (fn2 fn2Var : this.f25873a) {
            try {
                return fn2Var.c(i, omVar, map);
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.fn2, defpackage.j43
    public void reset() {
        for (fn2 fn2Var : this.f25873a) {
            fn2Var.reset();
        }
    }
}
