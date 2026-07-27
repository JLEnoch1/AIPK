package com.netease.nimlib.sdk;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public interface Observer<T> extends Serializable {
    void onEvent(T t);
}
