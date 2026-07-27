package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import defpackage.g73;
import defpackage.j73;
import defpackage.po2;
import defpackage.pz2;
import defpackage.q73;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class g<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<DataType> f7802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends j73<DataType, ResourceType>> f7803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q73<ResourceType, Transcode> f7804c;
    private final Pools.Pool<List<Throwable>> d;
    private final String e;

    interface a<ResourceType> {
        @NonNull
        g73<ResourceType> a(@NonNull g73<ResourceType> g73Var);
    }

    public g(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends j73<DataType, ResourceType>> list, q73<ResourceType, Transcode> q73Var, Pools.Pool<List<Throwable>> pool) {
        this.f7802a = cls;
        this.f7803b = list;
        this.f7804c = q73Var;
        this.d = pool;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    @NonNull
    private g73<ResourceType> b(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull po2 po2Var) throws GlideException {
        List<Throwable> list = (List) pz2.d(this.d.acquire());
        try {
            return c(aVar, i, i2, po2Var, list);
        } finally {
            this.d.release(list);
        }
    }

    @NonNull
    private g73<ResourceType> c(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull po2 po2Var, List<Throwable> list) throws GlideException {
        int size = this.f7803b.size();
        g73<ResourceType> g73VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            j73<DataType, ResourceType> j73Var = this.f7803b.get(i3);
            try {
                if (j73Var.a(aVar.a(), po2Var)) {
                    g73VarB = j73Var.b(aVar.a(), i, i2, po2Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + j73Var, e);
                }
                list.add(e);
            }
            if (g73VarB != null) {
                break;
            }
        }
        if (g73VarB != null) {
            return g73VarB;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public g73<Transcode> a(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @NonNull po2 po2Var, a<ResourceType> aVar2) throws GlideException {
        return this.f7804c.a(aVar2.a(b(aVar, i, i2, po2Var)), po2Var);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f7802a + ", decoders=" + this.f7803b + ", transcoder=" + this.f7804c + '}';
    }
}
