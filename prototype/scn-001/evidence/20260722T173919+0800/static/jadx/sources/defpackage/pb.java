package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;

/* JADX INFO: loaded from: classes3.dex */
public final class pb<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f25200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final a.d f25201c;

    @Nullable
    private final String d;

    private pb(a aVar, @Nullable a.d dVar, @Nullable String str) {
        this.f25200b = aVar;
        this.f25201c = dVar;
        this.d = str;
        this.f25199a = rl2.b(aVar, dVar, str);
    }

    @NonNull
    public static <O extends a.d> pb<O> a(@NonNull a<O> aVar, @Nullable O o, @Nullable String str) {
        return new pb<>(aVar, o, str);
    }

    @NonNull
    public final String b() {
        return this.f25200b.c();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) obj;
        return rl2.a(this.f25200b, pbVar.f25200b) && rl2.a(this.f25201c, pbVar.f25201c) && rl2.a(this.d, pbVar.d);
    }

    public final int hashCode() {
        return this.f25199a;
    }
}
