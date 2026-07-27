package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import defpackage.h60;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
final class f14 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final String f20674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f20675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f20676c;
    public final long d;
    public final long e;

    @Nullable
    public final i14 f;

    @Nullable
    private final String[] g;
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final f14 j;
    private final HashMap<String, Integer> k;
    private final HashMap<String, Integer> l;
    private List<f14> m;

    private f14(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable i14 i14Var, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable f14 f14Var) {
        this.f20674a = str;
        this.f20675b = str2;
        this.i = str4;
        this.f = i14Var;
        this.g = strArr;
        this.f20676c = str2 != null;
        this.d = j;
        this.e = j2;
        this.h = (String) mf.e(str3);
        this.j = f14Var;
        this.k = new HashMap<>();
        this.l = new HashMap<>();
    }

    private void b(Map<String, i14> map, h60.b bVar, int i, int i2, int i3) {
        i14 i14VarF = h14.f(this.f, this.g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (i14VarF != null) {
            h14.a(spannableStringBuilder2, i, i2, i14VarF, this.j, map, i3);
            if ("p".equals(this.f20674a)) {
                if (i14VarF.k() != Float.MAX_VALUE) {
                    bVar.m((i14VarF.k() * (-90.0f)) / 100.0f);
                }
                if (i14VarF.m() != null) {
                    bVar.p(i14VarF.m());
                }
                if (i14VarF.h() != null) {
                    bVar.j(i14VarF.h());
                }
            }
        }
    }

    public static f14 c(@Nullable String str, long j, long j2, @Nullable i14 i14Var, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable f14 f14Var) {
        return new f14(str, null, j, j2, i14Var, strArr, str2, str3, f14Var);
    }

    public static f14 d(String str) {
        return new f14(null, h14.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (ph0 ph0Var : (ph0[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ph0.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(ph0Var), spannableStringBuilder.getSpanEnd(ph0Var), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet<Long> treeSet, boolean z) {
        boolean zEquals = "p".equals(this.f20674a);
        boolean zEquals2 = "div".equals(this.f20674a);
        if (z || zEquals || (zEquals2 && this.i != null)) {
            long j = this.d;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.e;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.m == null) {
            return;
        }
        for (int i = 0; i < this.m.size(); i++) {
            this.m.get(i).i(treeSet, z || zEquals);
        }
    }

    private static SpannableStringBuilder k(String str, Map<String, h60.b> map) {
        if (!map.containsKey(str)) {
            h60.b bVar = new h60.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) mf.e(map.get(str).e());
    }

    private void n(long j, String str, List<Pair<String, String>> list) {
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (m(j) && "div".equals(this.f20674a) && this.i != null) {
            list.add(new Pair<>(str, this.i));
            return;
        }
        for (int i = 0; i < g(); i++) {
            f(i).n(j, str, list);
        }
    }

    private void o(long j, Map<String, i14> map, Map<String, g14> map2, String str, Map<String, h60.b> map3) {
        int i;
        if (m(j)) {
            String str2 = "".equals(this.h) ? str : this.h;
            Iterator<Map.Entry<String, Integer>> it = this.l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                String key = next.getKey();
                int iIntValue = this.k.containsKey(key) ? this.k.get(key).intValue() : 0;
                int iIntValue2 = next.getValue().intValue();
                if (iIntValue != iIntValue2) {
                    b(map, (h60.b) mf.e(map3.get(key)), iIntValue, iIntValue2, ((g14) mf.e(map2.get(str2))).j);
                }
            }
            for (i = 0; i < g(); i++) {
                f(i).o(j, map, map2, str2, map3);
            }
        }
    }

    private void p(long j, boolean z, String str, Map<String, h60.b> map) {
        this.k.clear();
        this.l.clear();
        if ("metadata".equals(this.f20674a)) {
            return;
        }
        if (!"".equals(this.h)) {
            str = this.h;
        }
        if (this.f20676c && z) {
            k(str, map).append((CharSequence) mf.e(this.f20675b));
            return;
        }
        if ("br".equals(this.f20674a) && z) {
            k(str, map).append('\n');
            return;
        }
        if (m(j)) {
            for (Map.Entry<String, h60.b> entry : map.entrySet()) {
                this.k.put(entry.getKey(), Integer.valueOf(((CharSequence) mf.e(entry.getValue().e())).length()));
            }
            boolean zEquals = "p".equals(this.f20674a);
            for (int i = 0; i < g(); i++) {
                f(i).p(j, z || zEquals, str, map);
            }
            if (zEquals) {
                h14.c(k(str, map));
            }
            for (Map.Entry<String, h60.b> entry2 : map.entrySet()) {
                this.l.put(entry2.getKey(), Integer.valueOf(((CharSequence) mf.e(entry2.getValue().e())).length()));
            }
        }
    }

    public void a(f14 f14Var) {
        if (this.m == null) {
            this.m = new ArrayList();
        }
        this.m.add(f14Var);
    }

    public f14 f(int i) {
        List<f14> list = this.m;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List<f14> list = this.m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<h60> h(long j, Map<String, i14> map, Map<String, g14> map2, Map<String, String> map3) {
        List<Pair<String, String>> arrayList = new ArrayList<>();
        n(j, this.h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j, false, this.h, treeMap);
        o(j, map, map2, this.h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair<String, String> pair : arrayList) {
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                g14 g14Var = (g14) mf.e(map2.get(pair.first));
                arrayList2.add(new h60.b().f(bitmapDecodeByteArray).k(g14Var.f21422b).l(0).h(g14Var.f21423c, 0).i(g14Var.e).n(g14Var.f).g(g14Var.g).r(g14Var.j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            g14 g14Var2 = (g14) mf.e(map2.get(entry.getKey()));
            h60.b bVar = (h60.b) entry.getValue();
            e((SpannableStringBuilder) mf.e(bVar.e()));
            bVar.h(g14Var2.f21423c, g14Var2.d);
            bVar.i(g14Var2.e);
            bVar.k(g14Var2.f21422b);
            bVar.n(g14Var2.f);
            bVar.q(g14Var2.i, g14Var2.h);
            bVar.r(g14Var2.j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet<Long> treeSet = new TreeSet<>();
        int i = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator<Long> it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    @Nullable
    public String[] l() {
        return this.g;
    }

    public boolean m(long j) {
        long j2 = this.d;
        return (j2 == -9223372036854775807L && this.e == -9223372036854775807L) || (j2 <= j && this.e == -9223372036854775807L) || ((j2 == -9223372036854775807L && j < this.e) || (j2 <= j && j < this.e));
    }
}
