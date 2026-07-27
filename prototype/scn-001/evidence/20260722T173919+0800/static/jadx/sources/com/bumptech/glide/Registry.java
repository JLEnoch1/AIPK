package com.bumptech.glide;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.engine.o;
import defpackage.g73;
import defpackage.j73;
import defpackage.k73;
import defpackage.m73;
import defpackage.n73;
import defpackage.no0;
import defpackage.pb2;
import defpackage.po0;
import defpackage.q73;
import defpackage.qb2;
import defpackage.rb2;
import defpackage.tb2;
import defpackage.tv1;
import defpackage.vu0;
import defpackage.wi1;
import defpackage.wz3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Registry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rb2 f7721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final po0 f7722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k73 f7723c;
    private final n73 d;
    private final com.bumptech.glide.load.data.b e;
    private final wz3 f;
    private final wi1 g;
    private final tb2 h = new tb2();
    private final tv1 i = new tv1();
    private final Pools.Pool<List<Throwable>> j;

    public static class MissingComponentException extends RuntimeException {
        public MissingComponentException(@NonNull String str) {
            super(str);
        }
    }

    public static final class NoImageHeaderParserException extends MissingComponentException {
        public NoImageHeaderParserException() {
            super("Failed to find image header parser.");
        }
    }

    public static class NoModelLoaderAvailableException extends MissingComponentException {
        public NoModelLoaderAvailableException(@NonNull Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> NoModelLoaderAvailableException(@NonNull M m, @NonNull List<pb2<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public NoModelLoaderAvailableException(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class NoResultEncoderAvailableException extends MissingComponentException {
        public NoResultEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class NoSourceEncoderAvailableException extends MissingComponentException {
        public NoSourceEncoderAvailableException(@NonNull Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public Registry() {
        Pools.Pool<List<Throwable>> poolE = vu0.e();
        this.j = poolE;
        this.f7721a = new rb2(poolE);
        this.f7722b = new po0();
        this.f7723c = new k73();
        this.d = new n73();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new wz3();
        this.g = new wi1();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    @NonNull
    private <Data, TResource, Transcode> List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> f(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f7723c.d(cls, cls2)) {
            for (Class cls5 : this.f.b(cls4, cls3)) {
                arrayList.add(new com.bumptech.glide.load.engine.g(cls, cls4, cls5, this.f7723c.b(cls, cls4), this.f.a(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    @NonNull
    public <Data> Registry a(@NonNull Class<Data> cls, @NonNull no0<Data> no0Var) {
        this.f7722b.a(cls, no0Var);
        return this;
    }

    @NonNull
    public <TResource> Registry b(@NonNull Class<TResource> cls, @NonNull m73<TResource> m73Var) {
        this.d.a(cls, m73Var);
        return this;
    }

    @NonNull
    public <Model, Data> Registry c(@NonNull Class<Model> cls, @NonNull Class<Data> cls2, @NonNull qb2<Model, Data> qb2Var) {
        this.f7721a.a(cls, cls2, qb2Var);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry d(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull j73<Data, TResource> j73Var) {
        e("legacy_append", cls, cls2, j73Var);
        return this;
    }

    @NonNull
    public <Data, TResource> Registry e(@NonNull String str, @NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull j73<Data, TResource> j73Var) {
        this.f7723c.a(str, j73Var, cls, cls2);
        return this;
    }

    @NonNull
    public List<ImageHeaderParser> g() {
        List<ImageHeaderParser> listB = this.g.b();
        if (listB.isEmpty()) {
            throw new NoImageHeaderParserException();
        }
        return listB;
    }

    @Nullable
    public <Data, TResource, Transcode> o<Data, TResource, Transcode> h(@NonNull Class<Data> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        o<Data, TResource, Transcode> oVarA = this.i.a(cls, cls2, cls3);
        if (this.i.c(oVarA)) {
            return null;
        }
        if (oVarA == null) {
            List<com.bumptech.glide.load.engine.g<Data, TResource, Transcode>> listF = f(cls, cls2, cls3);
            oVarA = listF.isEmpty() ? null : new o<>(cls, cls2, cls3, listF, this.j);
            this.i.d(cls, cls2, cls3, oVarA);
        }
        return oVarA;
    }

    @NonNull
    public <Model> List<pb2<Model, ?>> i(@NonNull Model model) {
        return this.f7721a.d(model);
    }

    @NonNull
    public <Model, TResource, Transcode> List<Class<?>> j(@NonNull Class<Model> cls, @NonNull Class<TResource> cls2, @NonNull Class<Transcode> cls3) {
        List<Class<?>> listA = this.h.a(cls, cls2, cls3);
        if (listA == null) {
            listA = new ArrayList<>();
            Iterator<Class<?>> it = this.f7721a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.f7723c.d(it.next(), cls2)) {
                    if (!this.f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.h.b(cls, cls2, cls3, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    @NonNull
    public <X> m73<X> k(@NonNull g73<X> g73Var) throws NoResultEncoderAvailableException {
        m73<X> m73VarB = this.d.b(g73Var.b());
        if (m73VarB != null) {
            return m73VarB;
        }
        throw new NoResultEncoderAvailableException(g73Var.b());
    }

    @NonNull
    public <X> com.bumptech.glide.load.data.a<X> l(@NonNull X x) {
        return this.e.a(x);
    }

    @NonNull
    public <X> no0<X> m(@NonNull X x) throws NoSourceEncoderAvailableException {
        no0<X> no0VarB = this.f7722b.b(x.getClass());
        if (no0VarB != null) {
            return no0VarB;
        }
        throw new NoSourceEncoderAvailableException(x.getClass());
    }

    public boolean n(@NonNull g73<?> g73Var) {
        return this.d.b(g73Var.b()) != null;
    }

    @NonNull
    public Registry o(@NonNull ImageHeaderParser imageHeaderParser) {
        this.g.a(imageHeaderParser);
        return this;
    }

    @NonNull
    public Registry p(@NonNull a.InterfaceC0169a<?> interfaceC0169a) {
        this.e.b(interfaceC0169a);
        return this;
    }

    @NonNull
    public <TResource, Transcode> Registry q(@NonNull Class<TResource> cls, @NonNull Class<Transcode> cls2, @NonNull q73<TResource, Transcode> q73Var) {
        this.f.c(cls, cls2, q73Var);
        return this;
    }

    @NonNull
    public final Registry r(@NonNull List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add("legacy_append");
        this.f7723c.e(arrayList);
        return this;
    }
}
