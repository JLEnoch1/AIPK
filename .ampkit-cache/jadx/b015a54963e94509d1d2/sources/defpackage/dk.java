package defpackage;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class dk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected g83 f20194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected jn3 f20195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20196c = 2;

    public dk(g83 g83Var, jn3 jn3Var) {
        this.f20194a = g83Var;
        this.f20195b = jn3Var;
    }

    public static List<q83> e(List<q83> list, jn3 jn3Var) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<q83> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(jn3Var.f(it.next()));
        }
        return arrayList;
    }

    public BarcodeFormat a() {
        return this.f20194a.b();
    }

    public Bitmap b() {
        return this.f20195b.b(null, 2);
    }

    public byte[] c() {
        return this.f20194a.d();
    }

    public Map<ResultMetadataType, Object> d() {
        return this.f20194a.e();
    }

    public String toString() {
        return this.f20194a.g();
    }
}
