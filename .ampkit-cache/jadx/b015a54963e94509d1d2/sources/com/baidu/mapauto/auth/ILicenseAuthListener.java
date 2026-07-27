package com.baidu.mapauto.auth;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ILicenseAuthListener {
    void onError(int i, String str);

    void onSuccess(Map<String, Integer> map);
}
