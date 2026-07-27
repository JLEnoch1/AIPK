package cn.sharesdk.framework.loopshare.watermark;

/* JADX INFO: loaded from: classes.dex */
public interface WaterMarkListener {
    void onCancel();

    void onEnd(int i);

    void onFailed(String str, int i);

    void onProgress(int i);

    void onStart();
}
