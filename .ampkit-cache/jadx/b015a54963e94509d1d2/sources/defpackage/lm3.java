package defpackage;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(19)
public class lm3 implements j02 {
    private static final Bitmap.Config[] d;
    private static final Bitmap.Config[] e;
    private static final Bitmap.Config[] f;
    private static final Bitmap.Config[] g;
    private static final Bitmap.Config[] h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f23955a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rb1<b, Bitmap> f23956b = new rb1<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> f23957c = new HashMap();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23958a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f23958a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23958a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23958a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23958a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @VisibleForTesting
    static final class b implements by2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f23959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f23960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bitmap.Config f23961c;

        public b(c cVar) {
            this.f23959a = cVar;
        }

        @Override // defpackage.by2
        public void a() {
            this.f23959a.c(this);
        }

        public void b(int i, Bitmap.Config config) {
            this.f23960b = i;
            this.f23961c = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f23960b == bVar.f23960b && o54.d(this.f23961c, bVar.f23961c);
        }

        public int hashCode() {
            int i = this.f23960b * 31;
            Bitmap.Config config = this.f23961c;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return lm3.h(this.f23960b, this.f23961c);
        }
    }

    @VisibleForTesting
    static class c extends vk<b> {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.vk
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this);
        }

        public b e(int i, Bitmap.Config config) {
            b bVarB = b();
            bVarB.b(i, config);
            return bVarB;
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    private void f(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num2 = navigableMapJ.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapJ.remove(num);
                return;
            } else {
                navigableMapJ.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + a(bitmap) + ", this: " + this);
    }

    private b g(int i, Bitmap.Config config) {
        b bVarE = this.f23955a.e(i, config);
        for (Bitmap.Config config2 : i(config)) {
            Integer numCeilingKey = j(config2).ceilingKey(Integer.valueOf(i));
            if (numCeilingKey != null && numCeilingKey.intValue() <= i * 8) {
                if (numCeilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return bVarE;
                        }
                    } else if (config2.equals(config)) {
                        return bVarE;
                    }
                }
                this.f23955a.c(bVarE);
                return this.f23955a.e(numCeilingKey.intValue(), config2);
            }
        }
        return bVarE;
    }

    static String h(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    private static Bitmap.Config[] i(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && Bitmap.Config.RGBA_F16.equals(config)) {
            return e;
        }
        int i = a.f23958a[config.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : h : g : f : d;
    }

    private NavigableMap<Integer, Integer> j(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.f23957c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f23957c.put(config, treeMap);
        return treeMap;
    }

    @Override // defpackage.j02
    public String a(Bitmap bitmap) {
        return h(o54.h(bitmap), bitmap.getConfig());
    }

    @Override // defpackage.j02
    public String b(int i, int i2, Bitmap.Config config) {
        return h(o54.g(i, i2, config), config);
    }

    @Override // defpackage.j02
    public void c(Bitmap bitmap) {
        b bVarE = this.f23955a.e(o54.h(bitmap), bitmap.getConfig());
        this.f23956b.d(bVarE, bitmap);
        NavigableMap<Integer, Integer> navigableMapJ = j(bitmap.getConfig());
        Integer num = navigableMapJ.get(Integer.valueOf(bVarE.f23960b));
        navigableMapJ.put(Integer.valueOf(bVarE.f23960b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    @Override // defpackage.j02
    @Nullable
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        b bVarG = g(o54.g(i, i2, config), config);
        Bitmap bitmapA = this.f23956b.a(bVarG);
        if (bitmapA != null) {
            f(Integer.valueOf(bVarG.f23960b), bitmapA);
            bitmapA.reconfigure(i, i2, config);
        }
        return bitmapA;
    }

    @Override // defpackage.j02
    public int e(Bitmap bitmap) {
        return o54.h(bitmap);
    }

    @Override // defpackage.j02
    @Nullable
    public Bitmap removeLast() {
        Bitmap bitmapF = this.f23956b.f();
        if (bitmapF != null) {
            f(Integer.valueOf(o54.h(bitmapF)), bitmapF);
        }
        return bitmapF;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f23956b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.f23957c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.f23957c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
