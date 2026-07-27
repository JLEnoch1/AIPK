package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes3.dex */
public class tc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26456a = 1;

    @NonNull
    @CanIgnoreReturnValue
    public tc1 a(@Nullable Object obj) {
        this.f26456a = (this.f26456a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f26456a;
    }

    @NonNull
    @CanIgnoreReturnValue
    public final tc1 c(boolean z) {
        this.f26456a = (this.f26456a * 31) + (z ? 1 : 0);
        return this;
    }
}
