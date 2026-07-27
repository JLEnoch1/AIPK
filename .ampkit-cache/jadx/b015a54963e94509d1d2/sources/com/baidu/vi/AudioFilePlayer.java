package com.baidu.vi;

import android.media.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class AudioFilePlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaPlayer f6151a = new MediaPlayer();

    private AudioFilePlayer() {
    }

    private native boolean onErrorOccured(long j, int i);

    private native void onPlayCompleted(long j);
}
