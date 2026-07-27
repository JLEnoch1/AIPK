package com.netease.nimlib.sdk.robot;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.i.e;
import com.netease.nimlib.sdk.Observer;
import com.netease.nimlib.sdk.robot.model.RobotChangedNotify;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("机器人服务观察者")
@e
public interface RobotServiceObserve {
    void observeRobotChangedNotify(Observer<RobotChangedNotify> observer, boolean z);
}
