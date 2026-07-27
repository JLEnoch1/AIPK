package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class tn5 implements n40 {
    tn5() {
    }

    @Override // defpackage.n40
    public final /* bridge */ /* synthetic */ Object a(@NonNull Task1 task1) throws Exception {
        if (((Boolean) task1.k()).booleanValue()) {
            return null;
        }
        throw new ApiException(new Status(13, "listener already unregistered"));
    }
}
