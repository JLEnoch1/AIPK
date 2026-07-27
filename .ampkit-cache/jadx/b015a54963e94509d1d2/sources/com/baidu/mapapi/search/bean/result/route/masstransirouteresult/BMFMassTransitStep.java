package com.baidu.mapapi.search.bean.result.route.masstransirouteresult;

import com.baidu.mapapi.search.route.MassTransitRouteLine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BMFMassTransitStep {
    boolean isSubStep;
    List<BMFMassTransitSubStep> steps = new ArrayList();

    public BMFMassTransitStep(List<MassTransitRouteLine.TransitStep> list, boolean z) {
        this.isSubStep = true;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.isSubStep = !z;
        Iterator<MassTransitRouteLine.TransitStep> it = list.iterator();
        while (it.hasNext()) {
            this.steps.add(new BMFMassTransitSubStep(it.next()));
        }
    }
}
