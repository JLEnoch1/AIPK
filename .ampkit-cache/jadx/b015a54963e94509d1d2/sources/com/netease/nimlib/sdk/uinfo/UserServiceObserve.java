package com.netease.nimlib.sdk.uinfo;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.uinfo.model.NimUserInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("用户资料服务观察者")
@e
public interface UserServiceObserve {
    void observeUserInfoUpdate(Observer<List<NimUserInfo>> observer, boolean z);
}
