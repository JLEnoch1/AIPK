package defpackage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ke0 implements aa0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Collection<BarcodeFormat> f23323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<DecodeHintType, ?> f23324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f23325c;
    private int d;

    public ke0() {
    }

    @Override // defpackage.aa0
    public w90 a(Map<DecodeHintType, ?> map) {
        EnumMap enumMap = new EnumMap(DecodeHintType.class);
        enumMap.putAll(map);
        Map<DecodeHintType, ?> map2 = this.f23324b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<BarcodeFormat> collection = this.f23323a;
        if (collection != null) {
            enumMap.put(DecodeHintType.POSSIBLE_FORMATS, collection);
        }
        String str = this.f23325c;
        if (str != null) {
            enumMap.put(DecodeHintType.CHARACTER_SET, str);
        }
        sc2 sc2Var = new sc2();
        sc2Var.e(enumMap);
        int i = this.d;
        return i != 0 ? i != 1 ? i != 2 ? new w90(sc2Var) : new gb2(sc2Var) : new rn1(sc2Var) : new w90(sc2Var);
    }

    public ke0(Collection<BarcodeFormat> collection, Map<DecodeHintType, ?> map, String str, int i) {
        this.f23323a = collection;
        this.f23324b = map;
        this.f23325c = str;
        this.d = i;
    }
}
