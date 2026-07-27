package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.t;
import defpackage.x70;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public interface b extends x70 {

    public interface a {
        b a(int i) throws IOException;

        @Nullable
        a b();
    }

    String b();

    int getLocalPort();

    @Nullable
    t.b j();
}
