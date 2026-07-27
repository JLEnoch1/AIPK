package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class l26 implements g64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f23793a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23794b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ev0 f23795c;
    private final d26 d;

    l26(d26 d26Var) {
        this.d = d26Var;
    }

    private final void c() {
        if (this.f23793a) {
            throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f23793a = true;
    }

    final void a(ev0 ev0Var, boolean z) {
        this.f23793a = false;
        this.f23795c = ev0Var;
        this.f23794b = z;
    }

    @Override // defpackage.g64
    @NonNull
    public final g64 add(@Nullable String str) throws IOException {
        c();
        this.d.e(this.f23795c, str, this.f23794b);
        return this;
    }

    @Override // defpackage.g64
    @NonNull
    public final g64 b(boolean z) throws IOException {
        c();
        this.d.f(this.f23795c, z ? 1 : 0, this.f23794b);
        return this;
    }
}
