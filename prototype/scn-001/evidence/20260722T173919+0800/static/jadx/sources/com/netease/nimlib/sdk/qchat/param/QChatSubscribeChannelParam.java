package com.netease.nimlib.sdk.qchat.param;

import android.util.Log;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeOperateType;
import com.netease.nimlib.sdk.qchat.enums.QChatSubscribeType;
import com.netease.nimlib.sdk.qchat.model.QChatChannelIdInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatSubscribeChannelParam {
    private static final String TAG = "SubscribeChannelParam";

    @NonNull
    private final List<QChatChannelIdInfo> channelIdInfos;

    @NonNull
    private final QChatSubscribeOperateType operateType;

    @NonNull
    private final QChatSubscribeType type;

    public QChatSubscribeChannelParam(@NonNull QChatSubscribeType qChatSubscribeType, @NonNull QChatSubscribeOperateType qChatSubscribeOperateType, @NonNull List<QChatChannelIdInfo> list) {
        if (!QChatSubscribeType.isIllegalChannelSubType(qChatSubscribeType.getValue())) {
            Log.e(TAG, String.format("QChatSubType(%s) is Illegal", qChatSubscribeType));
        }
        this.type = qChatSubscribeType;
        this.operateType = qChatSubscribeOperateType;
        this.channelIdInfos = new ArrayList(list);
    }

    @NonNull
    public List<QChatChannelIdInfo> getChannelIdInfos() {
        return this.channelIdInfos;
    }

    @NonNull
    public QChatSubscribeOperateType getOperateType() {
        return this.operateType;
    }

    @NonNull
    public QChatSubscribeType getType() {
        return this.type;
    }
}
