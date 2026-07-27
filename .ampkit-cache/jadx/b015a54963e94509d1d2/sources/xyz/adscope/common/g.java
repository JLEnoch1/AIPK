package xyz.adscope.common;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseSimpleLog;
import xyz.adscope.common.analyse2.base.model.init.AnalyseEventModel;
import xyz.adscope.common.f;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedList<f> f27964a = new LinkedList<>();

    g(String str, String str2, String str3, List<AnalyseEventModel> list, f.c cVar) {
        Collections.reverse(list);
        f fVar = null;
        for (AnalyseEventModel analyseEventModel : list) {
            f fVar2 = new f(str, str2, str3);
            fVar2.a(cVar);
            fVar2.a(analyseEventModel);
            if (fVar != null) {
                fVar2.d(fVar);
            }
            this.f27964a.addFirst(fVar2);
            fVar = fVar2;
        }
    }

    void a(AnalyseSimpleLog analyseSimpleLog) {
        LinkedList<f> linkedList = this.f27964a;
        if (linkedList == null || linkedList.getFirst() == null) {
            return;
        }
        this.f27964a.getFirst().c(analyseSimpleLog);
    }
}
