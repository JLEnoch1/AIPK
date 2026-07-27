package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface eg5 {
    void j();

    void onDownloadActive(ji5 ji5Var, int i);

    void onDownloadFailed(ji5 ji5Var);

    void onDownloadFinished(ji5 ji5Var);

    void onDownloadPaused(ji5 ji5Var, int i);

    void onDownloadStart(@NonNull dz4 dz4Var, @Nullable w95 w95Var);

    void onInstalled(ji5 ji5Var);
}
