package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public class sg4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sg4 f26192b = new sg4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private qp2 f26193a = null;

    @NonNull
    public static qp2 a(@NonNull Context context) {
        return f26192b.b(context);
    }

    @NonNull
    @VisibleForTesting
    public final synchronized qp2 b(@NonNull Context context) {
        if (this.f26193a == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f26193a = new qp2(context);
        }
        return this.f26193a;
    }
}
