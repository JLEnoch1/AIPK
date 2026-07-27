package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;
import com.bumptech.glide.util.CachedHashCodeArrayMap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class po2 implements ct1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap<rn2<?>, Object> f25295b = new CachedHashCodeArrayMap();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void g(@NonNull rn2<T> rn2Var, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        rn2Var.update(obj, messageDigest);
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        for (int i = 0; i < this.f25295b.size(); i++) {
            g(this.f25295b.keyAt(i), this.f25295b.valueAt(i), messageDigest);
        }
    }

    @Nullable
    public <T> T c(@NonNull rn2<T> rn2Var) {
        return this.f25295b.containsKey(rn2Var) ? (T) this.f25295b.get(rn2Var) : rn2Var.c();
    }

    public void d(@NonNull po2 po2Var) {
        this.f25295b.putAll((SimpleArrayMap<? extends rn2<?>, ? extends Object>) po2Var.f25295b);
    }

    public po2 e(@NonNull rn2<?> rn2Var) {
        this.f25295b.remove(rn2Var);
        return this;
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (obj instanceof po2) {
            return this.f25295b.equals(((po2) obj).f25295b);
        }
        return false;
    }

    @NonNull
    public <T> po2 f(@NonNull rn2<T> rn2Var, @NonNull T t) {
        this.f25295b.put(rn2Var, t);
        return this;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return this.f25295b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f25295b + '}';
    }
}
