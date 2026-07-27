package androidx.camera.view.video;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalVideo
public abstract class OutputFileResults {
    OutputFileResults() {
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static OutputFileResults create(@Nullable Uri uri) {
        return new AutoValue_OutputFileResults(uri);
    }

    @Nullable
    public abstract Uri getSavedUri();
}
