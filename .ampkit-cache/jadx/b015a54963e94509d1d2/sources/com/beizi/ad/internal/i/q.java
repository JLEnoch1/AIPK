package com.beizi.ad.internal.i;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
final class q {
    public static File a(Context context) {
        return new File(a(context, true), "video-cache");
    }

    private static File a(Context context, boolean z) {
        return com.beizi.ad.lance.a.h.c(context);
    }
}
