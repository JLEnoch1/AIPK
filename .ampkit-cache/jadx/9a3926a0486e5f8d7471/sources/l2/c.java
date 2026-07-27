package l2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import e2.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f12007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f12008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f12009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f12010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f12011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final HashMap f12012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final HashMap f12013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f12014m;

    private c(String str, String str2, long j6, long j7, f fVar, String[] strArr, String str3, String str4, c cVar) {
        this.f12002a = str;
        this.f12003b = str2;
        this.f12010i = str4;
        this.f12007f = fVar;
        this.f12008g = strArr;
        this.f12004c = str2 != null;
        this.f12005d = j6;
        this.f12006e = j7;
        this.f12009h = (String) com.google.android.exoplayer2.util.a.e(str3);
        this.f12011j = cVar;
        this.f12012k = new HashMap();
        this.f12013l = new HashMap();
    }

    private void b(Map map, b.C0158b c0158b, int i6, int i7) {
        f fVarF = e.f(this.f12007f, this.f12008g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) c0158b.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            c0158b.m(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (fVarF != null) {
            e.a(spannableStringBuilder2, i6, i7, fVarF, this.f12011j, map);
            c0158b.n(fVarF.k());
        }
    }

    public static c c(String str, long j6, long j7, f fVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j6, j7, fVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, e.b(str), -9223372036854775807L, -9223372036854775807L, null, null, HttpUrl.FRAGMENT_ENCODE_SET, null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), HttpUrl.FRAGMENT_ENCODE_SET);
        }
        for (int i6 = 0; i6 < spannableStringBuilder.length(); i6++) {
            if (spannableStringBuilder.charAt(i6) == ' ') {
                int i7 = i6 + 1;
                int i8 = i7;
                while (i8 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i8) == ' ') {
                    i8++;
                }
                int i9 = i8 - i7;
                if (i9 > 0) {
                    spannableStringBuilder.delete(i6, i9 + i6);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length() - 1; i10++) {
            if (spannableStringBuilder.charAt(i10) == '\n') {
                int i11 = i10 + 1;
                if (spannableStringBuilder.charAt(i11) == ' ') {
                    spannableStringBuilder.delete(i11, i10 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i12 = 0; i12 < spannableStringBuilder.length() - 1; i12++) {
            if (spannableStringBuilder.charAt(i12) == ' ') {
                int i13 = i12 + 1;
                if (spannableStringBuilder.charAt(i13) == '\n') {
                    spannableStringBuilder.delete(i12, i13);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet treeSet, boolean z5) {
        boolean zEquals = "p".equals(this.f12002a);
        boolean zEquals2 = "div".equals(this.f12002a);
        if (z5 || zEquals || (zEquals2 && this.f12010i != null)) {
            long j6 = this.f12005d;
            if (j6 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j6));
            }
            long j7 = this.f12006e;
            if (j7 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j7));
            }
        }
        if (this.f12014m == null) {
            return;
        }
        for (int i6 = 0; i6 < this.f12014m.size(); i6++) {
            ((c) this.f12014m.get(i6)).i(treeSet, z5 || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map map) {
        if (!map.containsKey(str)) {
            b.C0158b c0158b = new b.C0158b();
            c0158b.m(new SpannableStringBuilder());
            map.put(str, c0158b);
        }
        return (SpannableStringBuilder) com.google.android.exoplayer2.util.a.e(((b.C0158b) map.get(str)).e());
    }

    private void n(long j6, String str, List list) {
        if (!HttpUrl.FRAGMENT_ENCODE_SET.equals(this.f12009h)) {
            str = this.f12009h;
        }
        if (m(j6) && "div".equals(this.f12002a) && this.f12010i != null) {
            list.add(new Pair(str, this.f12010i));
            return;
        }
        for (int i6 = 0; i6 < g(); i6++) {
            f(i6).n(j6, str, list);
        }
    }

    private void o(long j6, Map map, Map map2) {
        int iIntValue;
        if (m(j6)) {
            Iterator it = this.f12013l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                iIntValue = this.f12012k.containsKey(str) ? ((Integer) this.f12012k.get(str)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (b.C0158b) com.google.android.exoplayer2.util.a.e((b.C0158b) map2.get(str)), iIntValue, iIntValue2);
                }
            }
            while (iIntValue < g()) {
                f(iIntValue).o(j6, map, map2);
                iIntValue++;
            }
        }
    }

    private void p(long j6, boolean z5, String str, Map map) {
        this.f12012k.clear();
        this.f12013l.clear();
        if ("metadata".equals(this.f12002a)) {
            return;
        }
        if (!HttpUrl.FRAGMENT_ENCODE_SET.equals(this.f12009h)) {
            str = this.f12009h;
        }
        if (this.f12004c && z5) {
            k(str, map).append((CharSequence) com.google.android.exoplayer2.util.a.e(this.f12003b));
            return;
        }
        if ("br".equals(this.f12002a) && z5) {
            k(str, map).append('\n');
            return;
        }
        if (m(j6)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f12012k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) com.google.android.exoplayer2.util.a.e(((b.C0158b) entry.getValue()).e())).length()));
            }
            boolean zEquals = "p".equals(this.f12002a);
            for (int i6 = 0; i6 < g(); i6++) {
                f(i6).p(j6, z5 || zEquals, str, map);
            }
            if (zEquals) {
                e.c(k(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f12013l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) com.google.android.exoplayer2.util.a.e(((b.C0158b) entry2.getValue()).e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f12014m == null) {
            this.f12014m = new ArrayList();
        }
        this.f12014m.add(cVar);
    }

    public c f(int i6) {
        List list = this.f12014m;
        if (list != null) {
            return (c) list.get(i6);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List list = this.f12014m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List h(long j6, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        n(j6, this.f12009h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j6, false, this.f12009h, treeMap);
        o(j6, map, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                d dVar = (d) com.google.android.exoplayer2.util.a.e((d) map2.get(pair.first));
                arrayList2.add(new b.C0158b().f(bitmapDecodeByteArray).j(dVar.f12016b).k(0).h(dVar.f12017c, 0).i(dVar.f12019e).l(dVar.f12020f).g(dVar.f12021g).p(dVar.f12024j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            d dVar2 = (d) com.google.android.exoplayer2.util.a.e((d) map2.get(entry.getKey()));
            b.C0158b c0158b = (b.C0158b) entry.getValue();
            e((SpannableStringBuilder) com.google.android.exoplayer2.util.a.e(c0158b.e()));
            c0158b.h(dVar2.f12017c, dVar2.f12018d);
            c0158b.i(dVar2.f12019e);
            c0158b.j(dVar2.f12016b);
            c0158b.l(dVar2.f12020f);
            c0158b.o(dVar2.f12023i, dVar2.f12022h);
            c0158b.p(dVar2.f12024j);
            arrayList2.add(c0158b.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet treeSet = new TreeSet();
        int i6 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i6] = ((Long) it.next()).longValue();
            i6++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f12008g;
    }

    public boolean m(long j6) {
        long j7 = this.f12005d;
        return (j7 == -9223372036854775807L && this.f12006e == -9223372036854775807L) || (j7 <= j6 && this.f12006e == -9223372036854775807L) || ((j7 == -9223372036854775807L && j6 < this.f12006e) || (j7 <= j6 && j6 < this.f12006e));
    }
}
