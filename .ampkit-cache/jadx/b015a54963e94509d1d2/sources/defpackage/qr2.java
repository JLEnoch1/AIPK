package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import defpackage.f83;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qr2<R extends f83> {

    public interface a {
        void a(@NonNull Status status);
    }

    public abstract void a(@NonNull a aVar);

    @NonNull
    @ResultIgnorabilityUnspecified
    public abstract R b(long j, @NonNull TimeUnit timeUnit);
}
