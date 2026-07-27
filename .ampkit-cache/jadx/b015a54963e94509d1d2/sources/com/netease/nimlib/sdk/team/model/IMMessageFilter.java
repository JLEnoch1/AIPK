package com.netease.nimlib.sdk.team.model;

import com.netease.nimlib.sdk.msg.model.IMMessage;

/* JADX INFO: loaded from: classes4.dex */
public interface IMMessageFilter {
    boolean shouldIgnore(IMMessage iMMessage);
}
