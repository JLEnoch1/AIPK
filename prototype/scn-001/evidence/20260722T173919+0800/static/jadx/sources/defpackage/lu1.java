package defpackage;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes3.dex */
public interface lu1 {
    void a(@NonNull String str, @NonNull LifecycleCallback lifecycleCallback);

    @Nullable
    <T extends LifecycleCallback> T b(@NonNull String str, @NonNull Class<T> cls);

    @Nullable
    Activity c();

    void startActivityForResult(@NonNull Intent intent, int i);
}
