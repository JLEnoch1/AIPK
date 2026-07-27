package defpackage;

import android.content.Context;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.AnrV2Integration;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class c9 {
    public static gm1 a(Context context, iq iqVar) {
        return iqVar.d() >= 30 ? new AnrV2Integration(context) : new AnrIntegration(context);
    }
}
