package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class od4 implements uq3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<hd4> f24805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f24806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long[] f24807c;

    public od4(List<hd4> list) {
        this.f24805a = Collections.unmodifiableList(new ArrayList(list));
        this.f24806b = new long[list.size() * 2];
        for (int i = 0; i < list.size(); i++) {
            hd4 hd4Var = list.get(i);
            int i2 = i * 2;
            long[] jArr = this.f24806b;
            jArr[i2] = hd4Var.f21832b;
            jArr[i2 + 1] = hd4Var.f21833c;
        }
        long[] jArr2 = this.f24806b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f24807c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(hd4 hd4Var, hd4 hd4Var2) {
        return Long.compare(hd4Var.f21832b, hd4Var2.f21832b);
    }

    @Override // defpackage.uq3
    public int a(long j) {
        int iE = p54.e(this.f24807c, j, false, false);
        if (iE < this.f24807c.length) {
            return iE;
        }
        return -1;
    }

    @Override // defpackage.uq3
    public List<h60> c(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f24805a.size(); i++) {
            long[] jArr = this.f24806b;
            int i2 = i * 2;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                hd4 hd4Var = this.f24805a.get(i);
                h60 h60Var = hd4Var.f21831a;
                if (h60Var.e == -3.4028235E38f) {
                    arrayList2.add(hd4Var);
                } else {
                    arrayList.add(h60Var);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: nd4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return od4.f((hd4) obj, (hd4) obj2);
            }
        });
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            arrayList.add(((hd4) arrayList2.get(i3)).f21831a.b().h((-1) - i3, 1).a());
        }
        return arrayList;
    }

    @Override // defpackage.uq3
    public long d(int i) {
        mf.a(i >= 0);
        mf.a(i < this.f24807c.length);
        return this.f24807c[i];
    }

    @Override // defpackage.uq3
    public int e() {
        return this.f24807c.length;
    }
}
