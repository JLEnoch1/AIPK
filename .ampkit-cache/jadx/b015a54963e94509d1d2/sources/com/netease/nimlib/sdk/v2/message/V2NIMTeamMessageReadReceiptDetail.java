package com.netease.nimlib.sdk.v2.message;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMTeamMessageReadReceiptDetail {
    List<String> getReadAccountList();

    V2NIMTeamMessageReadReceipt getReadReceipt();

    List<String> getUnreadAccountList();
}
