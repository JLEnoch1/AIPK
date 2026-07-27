package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSubscribeServerAsVisitorParam {
    private static final String TAG = "QChatSubscribeServerAsVisitorParam";

    @NonNull
    private final QChatSubscribeOperateType operateType;

    @NonNull
    private final List<Long> serverIds;

    public QChatSubscribeServerAsVisitorParam(@NonNull QChatSubscribeOperateType qChatSubscribeOperateType, @NonNull List<Long> list) {
        this.operateType = qChatSubscribeOperateType;
        this.serverIds = new ArrayList(list);
    }

    @NonNull
    public QChatSubscribeOperateType getOperateType() {
        return this.operateType;
    }

    @NonNull
    public List<Long> getServerIds() {
        return this.serverIds;
    }

    public boolean isValid() {
        return (this.operateType == null || f.c((Collection) this.serverIds)) ? false : true;
    }

    public String toString() {
        return "QChatSubscribeServerAsVisitorParam{operateType=" + this.operateType + ", serverIds=" + this.serverIds + '}';
    }
}
