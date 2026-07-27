package io.flutter.embedding.engine.plugins.contentprovider;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ContentProviderAware {
    void onAttachedToContentProvider(@NonNull ContentProviderPluginBinding contentProviderPluginBinding);

    void onDetachedFromContentProvider();
}
