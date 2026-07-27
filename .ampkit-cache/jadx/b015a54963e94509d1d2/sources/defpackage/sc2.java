package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class sc2 implements j43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<DecodeHintType, ?> f26146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j43[] f26147b;

    private g83 c(vl vlVar) throws NotFoundException {
        j43[] j43VarArr = this.f26147b;
        if (j43VarArr != null) {
            for (j43 j43Var : j43VarArr) {
                try {
                    return j43Var.a(vlVar, this.f26146a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // defpackage.j43
    public g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        e(map);
        return c(vlVar);
    }

    @Override // defpackage.j43
    public g83 b(vl vlVar) throws NotFoundException {
        e(null);
        return c(vlVar);
    }

    public g83 d(vl vlVar) throws NotFoundException {
        if (this.f26147b == null) {
            e(null);
        }
        return c(vlVar);
    }

    public void e(Map<DecodeHintType, ?> map) {
        this.f26146a = map;
        boolean z = true;
        boolean z2 = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(DecodeHintType.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (!collection.contains(BarcodeFormat.UPC_A) && !collection.contains(BarcodeFormat.UPC_E) && !collection.contains(BarcodeFormat.EAN_13) && !collection.contains(BarcodeFormat.EAN_8) && !collection.contains(BarcodeFormat.CODABAR) && !collection.contains(BarcodeFormat.CODE_39) && !collection.contains(BarcodeFormat.CODE_93) && !collection.contains(BarcodeFormat.CODE_128) && !collection.contains(BarcodeFormat.ITF) && !collection.contains(BarcodeFormat.RSS_14) && !collection.contains(BarcodeFormat.RSS_EXPANDED)) {
                z = false;
            }
            if (z && !z2) {
                arrayList.add(new rc2(map));
            }
            if (collection.contains(BarcodeFormat.QR_CODE)) {
                arrayList.add(new z23());
            }
            if (collection.contains(BarcodeFormat.DATA_MATRIX)) {
                arrayList.add(new r70());
            }
            if (collection.contains(BarcodeFormat.AZTEC)) {
                arrayList.add(new nj());
            }
            if (collection.contains(BarcodeFormat.PDF_417)) {
                arrayList.add(new ep2());
            }
            if (collection.contains(BarcodeFormat.MAXICODE)) {
                arrayList.add(new v12());
            }
            if (z && z2) {
                arrayList.add(new rc2(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z2) {
                arrayList.add(new rc2(map));
            }
            arrayList.add(new z23());
            arrayList.add(new r70());
            arrayList.add(new nj());
            arrayList.add(new ep2());
            arrayList.add(new v12());
            if (z2) {
                arrayList.add(new rc2(map));
            }
        }
        this.f26147b = (j43[]) arrayList.toArray(new j43[arrayList.size()]);
    }

    @Override // defpackage.j43
    public void reset() {
        j43[] j43VarArr = this.f26147b;
        if (j43VarArr != null) {
            for (j43 j43Var : j43VarArr) {
                j43Var.reset();
            }
        }
    }
}
