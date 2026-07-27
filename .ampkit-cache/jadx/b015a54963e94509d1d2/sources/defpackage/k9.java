package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public class k9 {
    @NonNull
    public static ApiException a(@NonNull Status status) {
        return status.E() ? new ResolvableApiException(status) : new ApiException(status);
    }
}
