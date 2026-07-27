package com.baidu.mapapi.search.bean.result.route.walkingrouteresult;

import com.baidu.mapapi.search.bean.result.route.BMFRouteLine;
import com.baidu.mapapi.search.route.WalkingRouteLine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BMFWalkingRouteLine extends BMFRouteLine {
    List<BMFWalkingStep> steps;

    public BMFWalkingRouteLine(WalkingRouteLine walkingRouteLine) {
        List<WalkingRouteLine.WalkingStep> allStep;
        super(walkingRouteLine);
        this.steps = new ArrayList();
        if (walkingRouteLine == null || (allStep = walkingRouteLine.getAllStep()) == null || allStep.size() <= 0) {
            return;
        }
        Iterator<WalkingRouteLine.WalkingStep> it = allStep.iterator();
        while (it.hasNext()) {
            this.steps.add(new BMFWalkingStep(it.next()));
        }
    }
}
