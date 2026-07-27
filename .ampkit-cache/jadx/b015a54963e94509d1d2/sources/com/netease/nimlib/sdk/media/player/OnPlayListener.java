package com.netease.nimlib.sdk.media.player;

/* JADX INFO: loaded from: classes4.dex */
public interface OnPlayListener {
    void onCompletion();

    void onError(String str);

    void onInterrupt();

    void onPlaying(long j);

    void onPrepared();
}
