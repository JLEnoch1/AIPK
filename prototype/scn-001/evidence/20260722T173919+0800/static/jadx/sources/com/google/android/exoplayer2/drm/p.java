package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.m;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public interface p {
    byte[] a(UUID uuid, m.d dVar) throws MediaDrmCallbackException;

    byte[] b(UUID uuid, m.a aVar) throws MediaDrmCallbackException;
}
