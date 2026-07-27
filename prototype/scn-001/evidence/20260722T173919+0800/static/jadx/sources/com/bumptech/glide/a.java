package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.manager.i;
import defpackage.ef;
import defpackage.ik1;
import defpackage.is3;
import defpackage.o54;
import defpackage.p20;
import defpackage.pz2;
import defpackage.qa1;
import defpackage.s62;
import defpackage.t63;
import defpackage.v63;
import defpackage.yd;
import defpackage.z02;
import defpackage.zn;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class a implements ComponentCallbacks2 {

    @GuardedBy("Glide.class")
    private static volatile a k;
    private static volatile boolean l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.h f7724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zn f7725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s62 f7726c;
    private final c d;
    private final ef e;
    private final i f;
    private final p20 g;
    private final InterfaceC0166a i;

    @GuardedBy("managers")
    private final List<g> h = new ArrayList();
    private MemoryCategory j = MemoryCategory.NORMAL;

    /* JADX INFO: renamed from: com.bumptech.glide.a$a, reason: collision with other inner class name */
    public interface InterfaceC0166a {
        @NonNull
        v63 build();
    }

    a(@NonNull Context context, @NonNull com.bumptech.glide.load.engine.h hVar, @NonNull s62 s62Var, @NonNull zn znVar, @NonNull ef efVar, @NonNull i iVar, @NonNull p20 p20Var, int i, @NonNull InterfaceC0166a interfaceC0166a, @NonNull Map<Class<?>, h<?, ?>> map, @NonNull List<t63<Object>> list, @NonNull List<qa1> list2, @Nullable yd ydVar, @NonNull d dVar) {
        this.f7724a = hVar;
        this.f7725b = znVar;
        this.e = efVar;
        this.f7726c = s62Var;
        this.f = iVar;
        this.g = p20Var;
        this.i = interfaceC0166a;
        this.d = new c(context, efVar, e.d(this, list2, ydVar), new ik1(), interfaceC0166a, map, list, hVar, dVar, i);
    }

    @GuardedBy("Glide.class")
    @VisibleForTesting
    static void a(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        if (l) {
            throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
        }
        l = true;
        try {
            m(context, generatedAppGlideModule);
        } finally {
            l = false;
        }
    }

    @NonNull
    public static a d(@NonNull Context context) {
        if (k == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (a.class) {
                if (k == null) {
                    a(context, generatedAppGlideModuleE);
                }
            }
        }
        return k;
    }

    @Nullable
    private static GeneratedAppGlideModule e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            return null;
        } catch (IllegalAccessException e) {
            q(e);
            return null;
        } catch (InstantiationException e2) {
            q(e2);
            return null;
        } catch (NoSuchMethodException e3) {
            q(e3);
            return null;
        } catch (InvocationTargetException e4) {
            q(e4);
            return null;
        }
    }

    @NonNull
    private static i l(@Nullable Context context) {
        pz2.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).k();
    }

    @GuardedBy("Glide.class")
    private static void m(@NonNull Context context, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        n(context, new b(), generatedAppGlideModule);
    }

    @GuardedBy("Glide.class")
    private static void n(@NonNull Context context, @NonNull b bVar, @Nullable GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<qa1> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.c()) {
            listEmptyList = new z02(applicationContext).b();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set<Class<?>> setD = generatedAppGlideModule.d();
            Iterator<qa1> it = listEmptyList.iterator();
            while (it.hasNext()) {
                qa1 next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<qa1> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        bVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.e() : null);
        Iterator<qa1> it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, bVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.b(applicationContext, bVar);
        }
        a aVarA = bVar.a(applicationContext, listEmptyList, generatedAppGlideModule);
        applicationContext.registerComponentCallbacks(aVarA);
        k = aVarA;
    }

    private static void q(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @NonNull
    public static g t(@NonNull Context context) {
        return l(context).f(context);
    }

    public void b() {
        o54.a();
        this.f7724a.e();
    }

    public void c() {
        o54.b();
        this.f7726c.b();
        this.f7725b.b();
        this.e.b();
    }

    @NonNull
    public ef f() {
        return this.e;
    }

    @NonNull
    public zn g() {
        return this.f7725b;
    }

    @NonNull
    public Context getContext() {
        return this.d.getBaseContext();
    }

    p20 h() {
        return this.g;
    }

    @NonNull
    c i() {
        return this.d;
    }

    @NonNull
    public Registry j() {
        return this.d.i();
    }

    @NonNull
    public i k() {
        return this.f;
    }

    void o(g gVar) {
        synchronized (this.h) {
            if (this.h.contains(gVar)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.h.add(gVar);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        r(i);
    }

    boolean p(@NonNull is3<?> is3Var) {
        synchronized (this.h) {
            Iterator<g> it = this.h.iterator();
            while (it.hasNext()) {
                if (it.next().x(is3Var)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void r(int i) {
        o54.b();
        synchronized (this.h) {
            Iterator<g> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i);
            }
        }
        this.f7726c.a(i);
        this.f7725b.a(i);
        this.e.a(i);
    }

    void s(g gVar) {
        synchronized (this.h) {
            if (!this.h.contains(gVar)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.h.remove(gVar);
        }
    }
}
