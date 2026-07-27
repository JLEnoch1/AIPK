package com.taobao.accs;

/* JADX INFO: loaded from: classes5.dex */
public interface ConnectionListener {
    void onConnect();

    void onDisconnect(int i, String str);
}
