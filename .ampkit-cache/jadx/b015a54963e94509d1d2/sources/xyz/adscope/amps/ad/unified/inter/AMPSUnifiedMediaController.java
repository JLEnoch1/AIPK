package xyz.adscope.amps.ad.unified.inter;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSUnifiedMediaController {
    long getVideoCurrentPosition();

    long getVideoDuration();

    void pauseVideo();

    void resumeVideo();

    void setVideoMute(boolean z);

    void startVideo();

    void stopVideo();
}
