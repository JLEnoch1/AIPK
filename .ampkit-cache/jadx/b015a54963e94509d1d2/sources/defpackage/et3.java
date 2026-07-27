package defpackage;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.a;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes3.dex */
public class et3 implements a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final et3 f20594b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f20595a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private String f20596a;

        /* synthetic */ a(nm5 nm5Var) {
        }

        @NonNull
        public et3 a() {
            return new et3(this.f20596a, null);
        }

        @NonNull
        @CanIgnoreReturnValue
        public a b(@Nullable String str) {
            this.f20596a = str;
            return this;
        }
    }

    /* synthetic */ et3(String str, om5 om5Var) {
        this.f20595a = str;
    }

    @NonNull
    public static a a() {
        return new a(null);
    }

    @NonNull
    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f20595a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof et3) {
            return rl2.a(this.f20595a, ((et3) obj).f20595a);
        }
        return false;
    }

    public final int hashCode() {
        return rl2.b(this.f20595a);
    }
}
