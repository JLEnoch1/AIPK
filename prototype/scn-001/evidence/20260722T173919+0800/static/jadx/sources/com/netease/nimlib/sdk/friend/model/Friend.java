package com.netease.nimlib.sdk.friend.model;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface Friend extends Serializable {
    String getAccount();

    String getAlias();

    Map<String, Object> getExtension();

    String getServerExtension();
}
