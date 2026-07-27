package defpackage;

import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.common.collect.b0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public final class ml {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Long> f24260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, Long> f24261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<List<Pair<String, Integer>>, kl> f24262c;
    private final Random d;

    public ml() {
        this(new Random());
    }

    private static <T> void b(T t, long j, Map<T, Long> map) {
        if (map.containsKey(t)) {
            j = Math.max(j, ((Long) p54.j(map.get(t))).longValue());
        }
        map.put(t, Long.valueOf(j));
    }

    private List<kl> c(List<kl> list) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        h(jElapsedRealtime, this.f24260a);
        h(jElapsedRealtime, this.f24261b);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            kl klVar = list.get(i);
            if (!this.f24260a.containsKey(klVar.f23393b) && !this.f24261b.containsKey(Integer.valueOf(klVar.f23394c))) {
                arrayList.add(klVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(kl klVar, kl klVar2) {
        int iCompare = Integer.compare(klVar.f23394c, klVar2.f23394c);
        return iCompare != 0 ? iCompare : klVar.f23393b.compareTo(klVar2.f23393b);
    }

    public static int f(List<kl> list) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            hashSet.add(Integer.valueOf(list.get(i).f23394c));
        }
        return hashSet.size();
    }

    private static <T> void h(long j, Map<T, Long> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<T, Long> entry : map.entrySet()) {
            if (entry.getValue().longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            map.remove(arrayList.get(i));
        }
    }

    private kl k(List<kl> list) {
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            i += list.get(i2).d;
        }
        int iNextInt = this.d.nextInt(i);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            kl klVar = list.get(i4);
            i3 += klVar.d;
            if (iNextInt < i3) {
                return klVar;
            }
        }
        return (kl) b0.g(list);
    }

    public void e(kl klVar, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        b(klVar.f23393b, jElapsedRealtime, this.f24260a);
        int i = klVar.f23394c;
        if (i != Integer.MIN_VALUE) {
            b(Integer.valueOf(i), jElapsedRealtime, this.f24261b);
        }
    }

    public int g(List<kl> list) {
        HashSet hashSet = new HashSet();
        List<kl> listC = c(list);
        for (int i = 0; i < listC.size(); i++) {
            hashSet.add(Integer.valueOf(listC.get(i).f23394c));
        }
        return hashSet.size();
    }

    public void i() {
        this.f24260a.clear();
        this.f24261b.clear();
        this.f24262c.clear();
    }

    @Nullable
    public kl j(List<kl> list) {
        List<kl> listC = c(list);
        if (listC.size() < 2) {
            return (kl) b0.f(listC, null);
        }
        Collections.sort(listC, new Comparator() { // from class: ll
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ml.d((kl) obj, (kl) obj2);
            }
        });
        ArrayList arrayList = new ArrayList();
        int i = listC.get(0).f23394c;
        int i2 = 0;
        while (true) {
            if (i2 >= listC.size()) {
                break;
            }
            kl klVar = listC.get(i2);
            if (i == klVar.f23394c) {
                arrayList.add(new Pair(klVar.f23393b, Integer.valueOf(klVar.d)));
                i2++;
            } else if (arrayList.size() == 1) {
                return listC.get(0);
            }
        }
        kl klVar2 = this.f24262c.get(arrayList);
        if (klVar2 != null) {
            return klVar2;
        }
        kl klVarK = k(listC.subList(0, arrayList.size()));
        this.f24262c.put(arrayList, klVarK);
        return klVarK;
    }

    @VisibleForTesting
    ml(Random random) {
        this.f24262c = new HashMap();
        this.d = random;
        this.f24260a = new HashMap();
        this.f24261b = new HashMap();
    }
}
