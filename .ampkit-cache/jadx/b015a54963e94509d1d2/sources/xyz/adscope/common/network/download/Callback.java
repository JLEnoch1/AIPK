package xyz.adscope.common.network.download;

/* JADX INFO: loaded from: classes6.dex */
public interface Callback {
    void onCancel();

    void onEnd();

    void onException(Exception exc);

    void onFinish(String str);

    void onStart();
}
