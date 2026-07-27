package com.netease.nimlib.sdk.qchat.param;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSystemNotificationType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMarkSystemNotificationsReadParam {

    @NonNull
    private final List<Pair<Long, QChatSystemNotificationType>> pairs;

    public QChatMarkSystemNotificationsReadParam(@NonNull List<Pair<Long, QChatSystemNotificationType>> list) {
        this.pairs = list;
    }

    @NonNull
    public List<Pair<Long, QChatSystemNotificationType>> getIdTypePairs() {
        return this.pairs;
    }
}
