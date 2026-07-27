package c1;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l1.h0;

/* JADX INFO: loaded from: classes.dex */
public final class g implements o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f3333m = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Constructor f3334n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3341h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f3342i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f3344k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3343j = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f3345l = 112800;

    static {
        Constructor constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(i.class).getConstructor(Integer.TYPE);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e6) {
            throw new RuntimeException("Error instantiating FLAC extension", e6);
        }
        f3334n = constructor;
    }

    private void c(int i6, List list) {
        Object bVar;
        switch (i6) {
            case 0:
                bVar = new l1.b();
                break;
            case 1:
                bVar = new l1.e();
                break;
            case 2:
                bVar = new l1.h(this.f3336c | (this.f3335b ? 1 : 0));
                break;
            case 3:
                bVar = new d1.b(this.f3337d | (this.f3335b ? 1 : 0));
                break;
            case 4:
                Constructor constructor = f3334n;
                if (constructor == null) {
                    bVar = new e1.d(this.f3338e);
                    break;
                } else {
                    try {
                        list.add((i) constructor.newInstance(Integer.valueOf(this.f3338e)));
                        return;
                    } catch (Exception e6) {
                        throw new IllegalStateException("Unexpected error creating FLAC extractor", e6);
                    }
                }
                break;
            case 5:
                bVar = new f1.c();
                break;
            case 6:
                bVar = new g1.e(this.f3339f);
                break;
            case 7:
                bVar = new h1.f(this.f3342i | (this.f3335b ? 1 : 0));
                break;
            case 8:
                list.add(new i1.g(this.f3341h));
                bVar = new i1.l(this.f3340g);
                break;
            case 9:
                bVar = new j1.d();
                break;
            case 10:
                bVar = new l1.a0();
                break;
            case 11:
                bVar = new h0(this.f3343j, this.f3344k, this.f3345l);
                break;
            case 12:
                bVar = new m1.b();
                break;
            default:
                return;
        }
        list.add(bVar);
    }

    @Override // c1.o
    public synchronized i[] a() {
        return b(Uri.EMPTY, new HashMap());
    }

    @Override // c1.o
    public synchronized i[] b(Uri uri, Map map) {
        ArrayList arrayList;
        arrayList = new ArrayList(14);
        int iB = com.google.android.exoplayer2.util.j.b(map);
        if (iB != -1) {
            c(iB, arrayList);
        }
        int iC = com.google.android.exoplayer2.util.j.c(uri);
        if (iC != -1 && iC != iB) {
            c(iC, arrayList);
        }
        for (int i6 : f3333m) {
            if (i6 != iB && i6 != iC) {
                c(i6, arrayList);
            }
        }
        return (i[]) arrayList.toArray(new i[arrayList.size()]);
    }
}
