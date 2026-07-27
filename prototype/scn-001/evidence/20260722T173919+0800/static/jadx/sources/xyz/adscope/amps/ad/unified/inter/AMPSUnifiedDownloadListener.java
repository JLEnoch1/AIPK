package xyz.adscope.amps.ad.unified.inter;

/* JADX INFO: loaded from: classes6.dex */
public interface AMPSUnifiedDownloadListener {
    void onDownloadFailed();

    void onDownloadFinished();

    void onDownloadPaused(int i);

    void onDownloadProgressUpdate(int i);

    void onDownloadStarted();

    void onInstalled();
}
