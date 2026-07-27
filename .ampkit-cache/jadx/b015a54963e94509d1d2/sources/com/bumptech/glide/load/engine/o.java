package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.load.engine.g;
import defpackage.g73;
import defpackage.po2;
import defpackage.pz2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class o<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<Data> f7838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool<List<Throwable>> f7839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<? extends g<Data, ResourceType, Transcode>> f7840c;
    private final String d;

    public o(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<g<Data, ResourceType, Transcode>> list, Pools.Pool<List<Throwable>> pool) {
        this.f7838a = cls;
        this.f7839b = pool;
        this.f7840c = (List) pz2.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private g73<Transcode> b(com.bumptech.glide.load.data.a<Data> aVar, @NonNull po2 po2Var, int i, int i2, g.a<ResourceType> aVar2, List<Throwable> list) throws GlideException {
        int size = this.f7840c.size();
        g73<Transcode> g73VarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                g73VarA = this.f7840c.get(i3).a(aVar, i, i2, po2Var, aVar2);
            } catch (GlideException e) {
                list.add(e);
            }
            if (g73VarA != null) {
                break;
            }
        }
        if (g73VarA != null) {
            return g73VarA;
        }
        throw new GlideException(this.d, new ArrayList(list));
    }

    public g73<Transcode> a(com.bumptech.glide.load.data.a<Data> aVar, @NonNull po2 po2Var, int i, int i2, g.a<ResourceType> aVar2) throws GlideException {
        List<Throwable> list = (List) pz2.d(this.f7839b.acquire());
        try {
            return b(aVar, po2Var, i, i2, aVar2, list);
        } finally {
            this.f7839b.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f7840c.toArray()) + '}';
    }
}
