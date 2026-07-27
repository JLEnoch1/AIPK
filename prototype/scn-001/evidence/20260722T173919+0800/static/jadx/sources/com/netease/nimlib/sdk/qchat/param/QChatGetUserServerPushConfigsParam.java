package com.netease.nimlib.sdk.qchat.param;

import androidx.annotation.NonNull;
import com.netease.nimlib.o.f;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetUserServerPushConfigsParam {

    @NonNull
    private final List<Long> serverIdList;

    public QChatGetUserServerPushConfigsParam(@NonNull List<Long> list) {
        this.serverIdList = list;
    }

    @NonNull
    public List<Long> getServerIdList() {
        return this.serverIdList;
    }

    public boolean isValid() {
        if (f.c((Collection) this.serverIdList)) {
            return false;
        }
        for (Long l : this.serverIdList) {
            if (l == null || l.longValue() <= 0) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "QChatGetUserServerPushConfigsParam{serverIdList=" + this.serverIdList + '}';
    }
}
