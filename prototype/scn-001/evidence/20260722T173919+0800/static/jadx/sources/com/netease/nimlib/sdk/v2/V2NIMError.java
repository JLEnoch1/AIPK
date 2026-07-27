package com.netease.nimlib.sdk.v2;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface V2NIMError {
    int getCode();

    @NonNull
    String getDesc();

    @Nullable
    Map<String, Object> getDetail();
}
