package xyz.adscope.common.analyse2.db;

import org.android.agoo.common.AgooConstants;
import xyz.adscope.amps.report.AMPSReportConstants;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;
import xyz.adscope.common.v2.model.annotation.DataBaseNode;
import xyz.adscope.common.v2.persistent.db.IBaseDatabaseModel;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseEventDBModel extends IBaseDatabaseModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @DataBaseNode(column = HistoryDbModel.COLUMN_REPORT_URL)
    private String f27931a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @DataBaseNode(column = AMPSReportConstants.EVENT_TIME_KEY)
    private String f27932b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @DataBaseNode(column = "encrypt")
    private String f27933c = "";

    @DataBaseNode(column = AgooConstants.MESSAGE_BODY)
    private String d = "";
    private boolean e = false;

    public String a() {
        return this.d;
    }

    public void b(String str) {
        this.f27932b = str;
    }

    public String getEncrypt() {
        return this.f27933c;
    }

    public String getUrl() {
        return this.f27931a;
    }

    public void setEncrypt(String str) {
        this.f27933c = str;
    }

    public void setUrl(String str) {
        this.f27931a = str;
    }

    public void a(String str) {
        this.d = str;
    }

    public boolean b() {
        return this.e;
    }

    public void a(boolean z) {
        this.e = z;
    }
}
