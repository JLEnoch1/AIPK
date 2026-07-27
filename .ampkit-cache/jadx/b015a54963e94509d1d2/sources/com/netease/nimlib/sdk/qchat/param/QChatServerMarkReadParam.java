package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.o.f;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatServerMarkReadParam {
    private static final String TAG = "QChatServerMarkReadParam";

    @NonNull
    private final List<Long> serverIds;

    public QChatServerMarkReadParam(@NonNull List<Long> list) {
        this.serverIds = list;
    }

    @NonNull
    public List<Long> getServerIds() {
        return this.serverIds;
    }

    public boolean isValid() {
        return f.d((Collection) this.serverIds);
    }

    public String toString() {
        return "QChatServerMarkReadParam{serverIds=" + this.serverIds + '}';
    }
}
