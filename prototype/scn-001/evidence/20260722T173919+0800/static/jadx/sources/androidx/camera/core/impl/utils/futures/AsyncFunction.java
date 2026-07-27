package androidx.camera.core.impl.utils.futures;

import androidx.annotation.Nullable;
import defpackage.gv1;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface AsyncFunction<I, O> {
    gv1<O> apply(@Nullable I i) throws Exception;
}
