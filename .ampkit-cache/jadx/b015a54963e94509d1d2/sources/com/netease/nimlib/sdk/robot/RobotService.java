package com.netease.nimlib.sdk.robot;

import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.robot.model.NimRobotInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("机器人服务")
public interface RobotService {
    List<NimRobotInfo> getAllRobots();

    NimRobotInfo getRobotInfo(String str);

    List<NimRobotInfo> getRobotInfoList(List<String> list);

    boolean isRobot(String str);

    InvocationFuture<List<NimRobotInfo>> pullAllRobots();
}
