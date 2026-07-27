package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class is5 implements g64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22851a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22852b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ev0 f22853c;
    private final vr5 d;

    is5(vr5 vr5Var) {
        this.d = vr5Var;
    }

    private final void c() {
        if (this.f22851a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f22851a = true;
    }

    final void a(ev0 ev0Var, boolean z) {
        this.f22851a = false;
        this.f22853c = ev0Var;
        this.f22852b = z;
    }

    @Override // defpackage.g64
    @NonNull
    public final g64 add(@Nullable String str) throws IOException {
        c();
        this.d.e(this.f22853c, str, this.f22852b);
        return this;
    }

    @Override // defpackage.g64
    @NonNull
    public final g64 b(boolean z) throws IOException {
        c();
        this.d.f(this.f22853c, z ? 1 : 0, this.f22852b);
        return this;
    }
}
