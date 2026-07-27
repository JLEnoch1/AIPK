package xyz.adscope.common;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.amps.report.AMPSReportConstants;
import xyz.adscope.common.analyse2.db.AnalyseEventDBModel;
import xyz.adscope.common.v2.log.SDKLog;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;
import xyz.adscope.common.v2.tool.date.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBaseDBOperator f27934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f27935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f27936c;

    b(Context context, IBaseDBOperator iBaseDBOperator, h hVar) {
        this.f27936c = context.getApplicationContext();
        this.f27935b = hVar;
        this.f27934a = iBaseDBOperator;
    }

    private void a() {
        if (this.f27934a != null) {
            long timeMillisBeforeDay = DateUtil.getTimeMillisBeforeDay(3);
            SDKLog.d("AnalyseDBHistoryTask", "删除过期的日志... 共计: " + this.f27934a.deleteLessThenWhere(AnalyseEventDBModel.class, AMPSReportConstants.EVENT_TIME_KEY, timeMillisBeforeDay + ""));
        }
    }

    private List<AnalyseEventDBModel> b() {
        IBaseDBOperator iBaseDBOperator = this.f27934a;
        if (iBaseDBOperator == null) {
            return null;
        }
        List<AnalyseEventDBModel> listQuery = iBaseDBOperator.query(AnalyseEventDBModel.class, iBaseDBOperator.getOrderByAsc(AMPSReportConstants.EVENT_TIME_KEY));
        StringBuilder sb = new StringBuilder();
        sb.append("从数据库查询数据...");
        sb.append(listQuery != null ? Integer.valueOf(listQuery.size()) : " 历史数据为空...");
        SDKLog.d("AnalyseDBHistoryTask", sb.toString());
        return listQuery;
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
        List<AnalyseEventDBModel> listB = b();
        if (listB == null || listB.isEmpty()) {
            return;
        }
        Iterator<AnalyseEventDBModel> it = listB.iterator();
        while (it.hasNext()) {
            it.next().a(true);
        }
        i iVar = new i(this.f27936c, this.f27934a, this.f27935b);
        iVar.b(listB);
        iVar.run();
    }
}
