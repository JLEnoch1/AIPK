package defpackage;

import android.net.Uri;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.flv.b;
import com.google.android.exoplayer2.v0;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class we0 implements ts0 {
    private static final int[] o = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14};
    private static final a p = new a(new a.InterfaceC0725a() { // from class: ue0
        @Override // we0.a.InterfaceC0725a
        public final Constructor a() {
            return we0.f();
        }
    });
    private static final a q = new a(new a.InterfaceC0725a() { // from class: ve0
        @Override // we0.a.InterfaceC0725a
        public final Constructor a() {
            return we0.g();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f27394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f27395c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int l;
    private int k = 1;
    private int n = 112800;
    private ImmutableList<v0> m = ImmutableList.of();

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0725a f27396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicBoolean f27397b = new AtomicBoolean(false);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        @GuardedBy("extensionLoaded")
        private Constructor<? extends ns0> f27398c;

        /* JADX INFO: renamed from: we0$a$a, reason: collision with other inner class name */
        public interface InterfaceC0725a {
            @Nullable
            Constructor<? extends ns0> a() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0725a interfaceC0725a) {
            this.f27396a = interfaceC0725a;
        }

        @Nullable
        private Constructor<? extends ns0> b() {
            synchronized (this.f27397b) {
                if (this.f27397b.get()) {
                    return this.f27398c;
                }
                try {
                    return this.f27396a.a();
                } catch (ClassNotFoundException unused) {
                    this.f27397b.set(true);
                    return this.f27398c;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }

        @Nullable
        public ns0 a(Object... objArr) {
            Constructor<? extends ns0> constructorB = b();
            if (constructorB == null) {
                return null;
            }
            try {
                return constructorB.newInstance(objArr);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating extractor", e);
            }
        }
    }

    private void e(int i, List<ns0> list) {
        switch (i) {
            case 0:
                list.add(new s0());
                break;
            case 1:
                list.add(new w0());
                break;
            case 2:
                list.add(new m5((this.f27395c ? 2 : 0) | this.d | (this.f27394b ? 1 : 0)));
                break;
            case 3:
                list.add(new y5((this.f27395c ? 2 : 0) | this.e | (this.f27394b ? 1 : 0)));
                break;
            case 4:
                ns0 ns0VarA = p.a(Integer.valueOf(this.f));
                if (ns0VarA == null) {
                    list.add(new ay0(this.f));
                } else {
                    list.add(ns0VarA);
                }
                break;
            case 5:
                list.add(new b());
                break;
            case 6:
                list.add(new u12(this.g));
                break;
            case 7:
                list.add(new gc2((this.f27395c ? 2 : 0) | this.j | (this.f27394b ? 1 : 0)));
                break;
            case 8:
                list.add(new k21(this.i));
                list.add(new jc2(this.h));
                break;
            case 9:
                list.add(new vl2());
                break;
            case 10:
                list.add(new l23());
                break;
            case 11:
                list.add(new b14(this.k, new wx3(0L), new ch0(this.l, this.m), this.n));
                break;
            case 12:
                list.add(new fb4());
                break;
            case 14:
                list.add(new mq1());
                break;
            case 15:
                ns0 ns0VarA2 = q.a(new Object[0]);
                if (ns0VarA2 != null) {
                    list.add(ns0VarA2);
                }
                break;
            case 16:
                list.add(new jj());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static Constructor<? extends ns0> f() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod("isAvailable", new Class[0]).invoke(null, new Object[0]))) {
            return Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(ns0.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends ns0> g() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("com.google.android.exoplayer2.decoder.midi.MidiExtractor").asSubclass(ns0.class).getConstructor(new Class[0]);
    }

    @Override // defpackage.ts0
    public synchronized ns0[] a(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        int[] iArr = o;
        arrayList = new ArrayList(iArr.length);
        int iB = bw0.b(map);
        if (iB != -1) {
            e(iB, arrayList);
        }
        int iC = bw0.c(uri);
        if (iC != -1 && iC != iB) {
            e(iC, arrayList);
        }
        for (int i : iArr) {
            if (i != iB && i != iC) {
                e(i, arrayList);
            }
        }
        return (ns0[]) arrayList.toArray(new ns0[arrayList.size()]);
    }

    @Override // defpackage.ts0
    public synchronized ns0[] b() {
        return a(Uri.EMPTY, new HashMap());
    }
}
