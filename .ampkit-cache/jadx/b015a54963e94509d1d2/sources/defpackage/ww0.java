package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.k;
import kotlin.collections.p;

/* JADX INFO: loaded from: classes3.dex */
public final class ww0 {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f27573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f27574c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f27575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f27576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f27577c;

        public final boolean a() {
            return this.f27577c;
        }

        public final long b() {
            return this.f27576b;
        }

        public final long c() {
            return this.f27575a;
        }

        public final void d(boolean z) {
            this.f27577c = z;
        }

        public final void e(long j) {
            this.f27576b = j;
        }

        public final void f(long j) {
            this.f27575a = j;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f27578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f27579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f27580c;
        private int d;
        private boolean e;

        public final boolean a() {
            return this.e;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.f27579b;
        }

        public final int d() {
            return this.f27580c;
        }

        public final int e() {
            return this.f27578a;
        }

        public final void f(boolean z) {
            this.e = z;
        }

        public final void g(int i) {
            this.d = i;
        }

        public final void h(int i) {
            this.f27579b = i;
        }

        public final void i(int i) {
            this.f27580c = i;
        }

        public final void j(int i) {
            this.f27578a = i;
        }
    }

    public final String[] a() {
        Long[] lArr = {Long.valueOf(c().c()), Long.valueOf(c().b())};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            arrayList.add(String.valueOf(lArr[i].longValue()));
        }
        Object[] array = arrayList.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    public final String b() {
        if (!c().a()) {
            return "duration >=? AND duration <=?";
        }
        return "( duration IS NULL OR ( duration >=? AND duration <=? ) )";
    }

    public final b c() {
        b bVar = this.f27574c;
        if (bVar != null) {
            return bVar;
        }
        pn1.x("durationConstraint");
        return null;
    }

    public final c d() {
        c cVar = this.f27573b;
        if (cVar != null) {
            return cVar;
        }
        pn1.x("sizeConstraint");
        return null;
    }

    public final void e(b bVar) {
        pn1.f(bVar, "<set-?>");
        this.f27574c = bVar;
    }

    public final void f(boolean z) {
        this.f27572a = z;
    }

    public final void g(c cVar) {
        pn1.f(cVar, "<set-?>");
        this.f27573b = cVar;
    }

    public final String[] h() {
        List listC = k.C(new Integer[]{Integer.valueOf(d().e()), Integer.valueOf(d().c()), Integer.valueOf(d().d()), Integer.valueOf(d().b())});
        ArrayList arrayList = new ArrayList(p.s(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        Object[] array = arrayList.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    public final String i() {
        return "width >= ? AND width <= ? AND height >= ? AND height <=?";
    }
}
