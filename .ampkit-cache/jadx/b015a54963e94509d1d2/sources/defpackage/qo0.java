package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class qo0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25649a;

    private qo0(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f25649a = str;
    }

    public static qo0 b(@NonNull String str) {
        return new qo0(str);
    }

    public String a() {
        return this.f25649a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qo0) {
            return this.f25649a.equals(((qo0) obj).f25649a);
        }
        return false;
    }

    public int hashCode() {
        return this.f25649a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f25649a + "\"}";
    }
}
