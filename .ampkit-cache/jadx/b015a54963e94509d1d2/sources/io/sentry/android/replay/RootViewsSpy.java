package io.sentry.android.replay;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import defpackage.ce0;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.ym2;
import io.sentry.android.replay.RootViewsSpy;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class RootViewsSpy implements Closeable {
    public static final Companion e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f22540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f22541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CopyOnWriteArrayList<ym2> f22542c;
    private final ArrayList<View> d;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(final RootViewsSpy rootViewsSpy) {
            pn1.f(rootViewsSpy, "$this_apply");
            if (rootViewsSpy.f22540a.get()) {
                return;
            }
            WindowManagerSpy.f22549a.e(new e31<ArrayList<View>, ArrayList<View>>() { // from class: io.sentry.android.replay.RootViewsSpy$Companion$install$1$1$1
                {
                    super(1);
                }

                @Override // defpackage.e31
                public final ArrayList<View> invoke(ArrayList<View> arrayList) {
                    ArrayList<View> arrayList2;
                    pn1.f(arrayList, "mViews");
                    Object obj = rootViewsSpy.f22541b;
                    RootViewsSpy rootViewsSpy2 = rootViewsSpy;
                    synchronized (obj) {
                        arrayList2 = rootViewsSpy2.d;
                        arrayList2.addAll(arrayList);
                    }
                    return arrayList2;
                }
            });
        }

        public final RootViewsSpy b() {
            final RootViewsSpy rootViewsSpy = new RootViewsSpy(null);
            new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Runnable() { // from class: i93
                @Override // java.lang.Runnable
                public final void run() {
                    RootViewsSpy.Companion.c(rootViewsSpy);
                }
            });
            return rootViewsSpy;
        }
    }

    private RootViewsSpy() {
        this.f22540a = new AtomicBoolean(false);
        this.f22541b = new Object();
        this.f22542c = new CopyOnWriteArrayList<ym2>() { // from class: io.sentry.android.replay.RootViewsSpy$listeners$1
            public /* bridge */ boolean contains(ym2 ym2Var) {
                return super.contains((Object) ym2Var);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ int indexOf(ym2 ym2Var) {
                return super.indexOf((Object) ym2Var);
            }

            public /* bridge */ int lastIndexOf(ym2 ym2Var) {
                return super.lastIndexOf((Object) ym2Var);
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
            public final /* bridge */ ym2 remove(int i) {
                return removeAt(i);
            }

            public /* bridge */ ym2 removeAt(int i) {
                return (ym2) super.remove(i);
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
            public boolean add(ym2 ym2Var) {
                Object obj = this.this$0.f22541b;
                RootViewsSpy rootViewsSpy = this.this$0;
                synchronized (obj) {
                    for (View view : rootViewsSpy.d) {
                        if (ym2Var != null) {
                            ym2Var.b(view, true);
                        }
                    }
                    k34 k34Var = k34.f23233a;
                }
                return super.add(ym2Var);
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
            public final /* bridge */ boolean contains(Object obj) {
                if (obj == null ? true : obj instanceof ym2) {
                    return contains((ym2) obj);
                }
                return false;
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj == null ? true : obj instanceof ym2) {
                    return indexOf((ym2) obj);
                }
                return -1;
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj == null ? true : obj instanceof ym2) {
                    return lastIndexOf((ym2) obj);
                }
                return -1;
            }

            public /* bridge */ boolean remove(ym2 ym2Var) {
                return super.remove((Object) ym2Var);
            }

            @Override // java.util.concurrent.CopyOnWriteArrayList, java.util.List, java.util.Collection
            public final /* bridge */ boolean remove(Object obj) {
                if (obj == null ? true : obj instanceof ym2) {
                    return remove((ym2) obj);
                }
                return false;
            }
        };
        this.d = new ArrayList<View>() { // from class: io.sentry.android.replay.RootViewsSpy$delegatingViewList$1
            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public boolean addAll(Collection<? extends View> collection) {
                pn1.f(collection, "elements");
                for (ym2 ym2Var : this.this$0.h()) {
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        ym2Var.b((View) it.next(), true);
                    }
                }
                return super.addAll(collection);
            }

            public /* bridge */ boolean contains(View view) {
                return super.contains((Object) view);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ int indexOf(View view) {
                return super.indexOf((Object) view);
            }

            public /* bridge */ int lastIndexOf(View view) {
                return super.lastIndexOf((Object) view);
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ View remove(int i) {
                return removeAt(i);
            }

            public View removeAt(int i) {
                Object objRemove = super.remove(i);
                pn1.e(objRemove, "super.removeAt(index)");
                View view = (View) objRemove;
                Iterator<T> it = this.this$0.h().iterator();
                while (it.hasNext()) {
                    ((ym2) it.next()).b(view, false);
                }
                return view;
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public boolean add(View view) {
                pn1.f(view, "element");
                Iterator<T> it = this.this$0.h().iterator();
                while (it.hasNext()) {
                    ((ym2) it.next()).b(view, true);
                }
                return super.add(view);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean contains(Object obj) {
                if (obj instanceof View) {
                    return contains((View) obj);
                }
                return false;
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (obj instanceof View) {
                    return indexOf((View) obj);
                }
                return -1;
            }

            @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (obj instanceof View) {
                    return lastIndexOf((View) obj);
                }
                return -1;
            }

            public /* bridge */ boolean remove(View view) {
                return super.remove((Object) view);
            }

            @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ boolean remove(Object obj) {
                if (obj instanceof View) {
                    return remove((View) obj);
                }
                return false;
            }
        };
    }

    public /* synthetic */ RootViewsSpy(ce0 ce0Var) {
        this();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22540a.set(true);
        this.f22542c.clear();
    }

    public final CopyOnWriteArrayList<ym2> h() {
        return this.f22542c;
    }
}
