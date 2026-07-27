package com.netease.nimlib.sdk.msg.model;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public interface CollectInfoPage extends Serializable {
    ArrayList<CollectInfo> getCollectList();

    long getTotal();
}
