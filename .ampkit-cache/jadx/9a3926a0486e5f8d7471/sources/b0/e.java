package b0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import b0.f;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import w.i;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final l.e f2986a = new l.e(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f2987b = g.a("fonts-androidx", 10, 10000);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f2988c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final l.g f2989d = new l.g();

    class a implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0.d f2992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2993d;

        a(String str, Context context, b0.d dVar, int i6) {
            this.f2990a = str;
            this.f2991b = context;
            this.f2992c = dVar;
            this.f2993d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0029e call() {
            return e.c(this.f2990a, this.f2991b, this.f2992c, this.f2993d);
        }
    }

    class b implements d0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b0.a f2994a;

        b(b0.a aVar) {
            this.f2994a = aVar;
        }

        @Override // d0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C0029e c0029e) {
            this.f2994a.b(c0029e);
        }
    }

    class c implements Callable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0.d f2997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2998d;

        c(String str, Context context, b0.d dVar, int i6) {
            this.f2995a = str;
            this.f2996b = context;
            this.f2997c = dVar;
            this.f2998d = i6;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0029e call() {
            return e.c(this.f2995a, this.f2996b, this.f2997c, this.f2998d);
        }
    }

    class d implements d0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2999a;

        d(String str) {
            this.f2999a = str;
        }

        @Override // d0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C0029e c0029e) {
            synchronized (e.f2988c) {
                l.g gVar = e.f2989d;
                ArrayList arrayList = (ArrayList) gVar.get(this.f2999a);
                if (arrayList == null) {
                    return;
                }
                gVar.remove(this.f2999a);
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    ((d0.a) arrayList.get(i6)).a(c0029e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b0.e$e, reason: collision with other inner class name */
    static final class C0029e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Typeface f3000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f3001b;

        C0029e(int i6) {
            this.f3000a = null;
            this.f3001b = i6;
        }

        boolean a() {
            return this.f3001b == 0;
        }

        C0029e(Typeface typeface) {
            this.f3000a = typeface;
            this.f3001b = 0;
        }
    }

    private static String a(b0.d dVar, int i6) {
        return dVar.d() + "-" + i6;
    }

    private static int b(f.a aVar) {
        int i6 = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        f.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i6 = 0;
            for (f.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i6;
    }

    static C0029e c(String str, Context context, b0.d dVar, int i6) {
        l.e eVar = f2986a;
        Typeface typeface = (Typeface) eVar.c(str);
        if (typeface != null) {
            return new C0029e(typeface);
        }
        try {
            f.a aVarD = b0.c.d(context, dVar, null);
            int iB = b(aVarD);
            if (iB != 0) {
                return new C0029e(iB);
            }
            Typeface typefaceB = i.b(context, null, aVarD.b(), i6);
            if (typefaceB == null) {
                return new C0029e(-3);
            }
            eVar.d(str, typefaceB);
            return new C0029e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0029e(-1);
        }
    }

    static Typeface d(Context context, b0.d dVar, int i6, Executor executor, b0.a aVar) {
        String strA = a(dVar, i6);
        Typeface typeface = (Typeface) f2986a.c(strA);
        if (typeface != null) {
            aVar.b(new C0029e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f2988c) {
            l.g gVar = f2989d;
            ArrayList arrayList = (ArrayList) gVar.get(strA);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bVar);
            gVar.put(strA, arrayList2);
            c cVar = new c(strA, context, dVar, i6);
            if (executor == null) {
                executor = f2987b;
            }
            g.b(executor, cVar, new d(strA));
            return null;
        }
    }

    static Typeface e(Context context, b0.d dVar, b0.a aVar, int i6, int i7) {
        String strA = a(dVar, i6);
        Typeface typeface = (Typeface) f2986a.c(strA);
        if (typeface != null) {
            aVar.b(new C0029e(typeface));
            return typeface;
        }
        if (i7 == -1) {
            C0029e c0029eC = c(strA, context, dVar, i6);
            aVar.b(c0029eC);
            return c0029eC.f3000a;
        }
        try {
            C0029e c0029e = (C0029e) g.c(f2987b, new a(strA, context, dVar, i6), i7);
            aVar.b(c0029e);
            return c0029e.f3000a;
        } catch (InterruptedException unused) {
            aVar.b(new C0029e(-3));
            return null;
        }
    }
}
