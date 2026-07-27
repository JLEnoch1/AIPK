package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public final class rn2<T> {
    private static final b<Object> e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f25958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f25959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25960c;
    private volatile byte[] d;

    class a implements b<Object> {
        a() {
        }

        @Override // rn2.b
        public void update(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }

    public interface b<T> {
        void update(@NonNull byte[] bArr, @NonNull T t, @NonNull MessageDigest messageDigest);
    }

    private rn2(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        this.f25960c = pz2.b(str);
        this.f25958a = t;
        this.f25959b = (b) pz2.d(bVar);
    }

    @NonNull
    public static <T> rn2<T> a(@NonNull String str, @Nullable T t, @NonNull b<T> bVar) {
        return new rn2<>(str, t, bVar);
    }

    @NonNull
    private static <T> b<T> b() {
        return (b<T>) e;
    }

    @NonNull
    private byte[] d() {
        if (this.d == null) {
            this.d = this.f25960c.getBytes(ct1.f19930a);
        }
        return this.d;
    }

    @NonNull
    public static <T> rn2<T> e(@NonNull String str) {
        return new rn2<>(str, null, b());
    }

    @NonNull
    public static <T> rn2<T> f(@NonNull String str, @NonNull T t) {
        return new rn2<>(str, t, b());
    }

    @Nullable
    public T c() {
        return this.f25958a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof rn2) {
            return this.f25960c.equals(((rn2) obj).f25960c);
        }
        return false;
    }

    public int hashCode() {
        return this.f25960c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f25960c + "'}";
    }

    public void update(@NonNull T t, @NonNull MessageDigest messageDigest) {
        this.f25959b.update(d(), t, messageDigest);
    }
}
