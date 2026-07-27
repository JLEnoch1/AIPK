package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.ap;
import com.efs.sdk.memleaksdk.monitor.internal.bi;
import com.efs.sdk.memleaksdk.monitor.internal.bk;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.e31;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.s31;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class bg implements Serializable {
    public static final a d = new a(0);
    private static final long serialVersionUID = -6315725584154386429L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f8604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<bk> f8605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bi f8606c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(bg bgVar, bk bkVar, int i, boolean z) {
            String str = "    ↓" + (bkVar.f8625b == bk.b.STATIC_FIELD ? " static" : "") + ' ' + bkVar.a() + '.' + bkVar.b();
            if (!z || !bgVar.a(i)) {
                return "\n│" + str;
            }
            int iQ = StringsKt__StringsKt.Q(str, '.', 0, false, 6, null) + 1;
            int length = str.length() - iQ;
            return "\n│" + str + "\n│" + kotlin.text.p.r(" ", iQ) + kotlin.text.p.r(Constants.WAVE_SEPARATOR, length);
        }
    }

    public enum b {
        JNI_GLOBAL("Global variable in native code"),
        JNI_LOCAL("Local variable in native code"),
        JAVA_FRAME("Java local variable"),
        NATIVE_STACK("Input or output parameters in native code"),
        STICKY_CLASS("System class"),
        THREAD_BLOCK("Thread block"),
        MONITOR_USED("Monitor (anything that called the wait() or notify() methods, or that is synchronized.)"),
        THREAD_OBJECT("Thread object"),
        JNI_MONITOR("Root JNI monitor");

        public static final a k = new a(0);
        public final String j;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(byte b2) {
                this();
            }

            public final b a(ap apVar) {
                pn1.f(apVar, "gcRoot");
                if (apVar instanceof ap.e) {
                    return b.JNI_GLOBAL;
                }
                if (apVar instanceof ap.f) {
                    return b.JNI_LOCAL;
                }
                if (apVar instanceof ap.d) {
                    return b.JAVA_FRAME;
                }
                if (apVar instanceof ap.i) {
                    return b.NATIVE_STACK;
                }
                if (apVar instanceof ap.k) {
                    return b.STICKY_CLASS;
                }
                if (apVar instanceof ap.l) {
                    return b.THREAD_BLOCK;
                }
                if (apVar instanceof ap.h) {
                    return b.MONITOR_USED;
                }
                if (apVar instanceof ap.m) {
                    return b.THREAD_OBJECT;
                }
                if (apVar instanceof ap.g) {
                    return b.JNI_MONITOR;
                }
                throw new IllegalStateException("Unexpected gc root " + apVar);
            }
        }

        b(String str) {
            this.j = str;
        }
    }

    static final class c extends Lambda implements e31<bk, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8610a = new c();

        c() {
            super(1);
        }

        @Override // defpackage.e31
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(bk bkVar) {
            pn1.f(bkVar, "element");
            return bkVar.f8624a.f8614b + bkVar.c();
        }
    }

    static final class d extends Lambda implements s31<Integer, bk, Boolean> {
        d() {
            super(2);
        }

        public final boolean a(int i, bk bkVar) {
            pn1.f(bkVar, "<anonymous parameter 1>");
            return bg.this.a(i);
        }

        @Override // defpackage.s31
        public /* synthetic */ Boolean invoke(Integer num, bk bkVar) {
            return Boolean.valueOf(a(num.intValue(), bkVar));
        }
    }

    public bg(b bVar, List<bk> list, bi biVar) {
        pn1.f(bVar, "gcRootType");
        pn1.f(list, "referencePath");
        pn1.f(biVar, "leakingObject");
        this.f8604a = bVar;
        this.f8605b = list;
        this.f8606c = biVar;
    }

    public final Integer a() {
        List listE = kotlin.collections.n.e(this.f8606c);
        List<bk> list = this.f8605b;
        ArrayList arrayList = new ArrayList(kotlin.collections.p.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((bk) it.next()).f8624a);
        }
        List listA0 = CollectionsKt___CollectionsKt.a0(listE, arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listA0) {
            if (((bi) obj).d == bi.b.LEAKING) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Integer num = ((bi) it2.next()).f;
            if (num != null) {
                arrayList3.add(num);
            }
        }
        return (Integer) kotlin.collections.v.G(arrayList3);
    }

    public final nh3<bk> b() {
        return SequencesKt___SequencesKt.m(CollectionsKt___CollectionsKt.H(this.f8605b), new d());
    }

    public final String c() {
        return ct.a(SequencesKt___SequencesKt.s(b(), "", null, null, 0, null, c.f8610a, 30, null));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg)) {
            return false;
        }
        bg bgVar = (bg) obj;
        return pn1.a(this.f8604a, bgVar.f8604a) && pn1.a(this.f8605b, bgVar.f8605b) && pn1.a(this.f8606c, bgVar.f8606c);
    }

    public int hashCode() {
        b bVar = this.f8604a;
        int iHashCode = (bVar != null ? bVar.hashCode() : 0) * 31;
        List<bk> list = this.f8605b;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        bi biVar = this.f8606c;
        return iHashCode2 + (biVar != null ? biVar.hashCode() : 0);
    }

    public String toString() {
        return a(true);
    }

    public final boolean a(int i) {
        int i2 = bh.f8612a[this.f8605b.get(i).f8624a.d.ordinal()];
        if (i2 != 1) {
            return i2 == 2 && (i == kotlin.collections.o.l(this.f8605b) || this.f8605b.get(i + 1).f8624a.d != bi.b.NOT_LEAKING);
        }
        return true;
    }

    private final String a(boolean z) {
        String strF = StringsKt__IndentKt.f("\n        ┬───\n        │ GC Root: " + this.f8604a.j + "\n        │\n      ");
        int i = 0;
        for (Object obj : this.f8605b) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.o.r();
            }
            bk bkVar = (bk) obj;
            bi biVar = bkVar.f8624a;
            StringBuilder sb = new StringBuilder();
            sb.append(strF + "\n");
            sb.append(biVar.a("├─ ", "│    ", z, (i == 0 && this.f8604a == b.JAVA_FRAME) ? "thread" : biVar.b()));
            strF = sb.toString() + d.a(this, bkVar, i, z);
            i = i2;
        }
        return (strF + "\n") + bi.a(this.f8606c, "╰→ ", "\u200b     ", z, null, 8);
    }
}
