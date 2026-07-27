package xyz.adscope.common;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.analyse.model.IBaseEventReportModel;
import xyz.adscope.common.analyse.model.impl.HistoryDbModel;
import xyz.adscope.common.analyse.publish.IEventConfigModel;
import xyz.adscope.common.p;
import xyz.adscope.common.v2.tool.str.RegexUtil;

/* JADX INFO: loaded from: classes6.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IEventConfigModel f28039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f28040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p<HistoryDbModel> f28041c;
    private b d;
    private final c e = new c();

    interface b {
        void a(List<HistoryDbModel> list);

        void a(HistoryDbModel historyDbModel);
    }

    private class c implements p.a {
        private c() {
        }

        @Override // xyz.adscope.common.p.a
        public void a(List list) {
            n.this.a((List<HistoryDbModel>) list);
        }
    }

    n() {
    }

    private void b(IBaseEventReportModel iBaseEventReportModel) {
        n nVar = this.f28040b;
        if (nVar != null) {
            nVar.d(iBaseEventReportModel);
        }
    }

    private HistoryDbModel c(IBaseEventReportModel iBaseEventReportModel) {
        String macros = this.f28039a.getMacros();
        String uploadURL = this.f28039a.getUploadURL();
        String acceptEncrypt = this.f28039a.getAcceptEncrypt();
        if (TextUtils.isEmpty(macros) || TextUtils.isEmpty(uploadURL)) {
            return null;
        }
        HistoryDbModel historyDbModel = new HistoryDbModel();
        Map<String, String> macrosReplaceMap = iBaseEventReportModel.getMacrosReplaceMap();
        historyDbModel.setUrl(uploadURL);
        historyDbModel.setEncrypt(acceptEncrypt);
        historyDbModel.setApiKey("");
        historyDbModel.setStoreTime(System.currentTimeMillis());
        historyDbModel.setMacros(RegexUtil.replaceMacros(macros, macrosReplaceMap));
        return historyDbModel;
    }

    void d(IBaseEventReportModel iBaseEventReportModel) {
        this.f28041c.a(this.e);
        if (!a(iBaseEventReportModel)) {
            b(iBaseEventReportModel);
            return;
        }
        HistoryDbModel historyDbModelC = c(iBaseEventReportModel);
        if (historyDbModelC != null) {
            a(historyDbModelC);
            this.f28041c.add(historyDbModelC);
        }
    }

    void a(b bVar) {
        this.d = bVar;
    }

    void a(IEventConfigModel iEventConfigModel) {
        long j;
        this.f28039a = iEventConfigModel;
        try {
            j = Long.parseLong(iEventConfigModel.getTime());
        } catch (NumberFormatException unused) {
            j = 0;
        }
        this.f28041c = new p<>(iEventConfigModel.getCount(), j);
    }

    void a(n nVar) {
        this.f28040b = nVar;
    }

    private boolean a(IBaseEventReportModel iBaseEventReportModel) {
        IEventConfigModel iEventConfigModel = this.f28039a;
        if (iEventConfigModel == null || iEventConfigModel.getCodes() == null || this.f28039a.getCodes().isEmpty()) {
            return false;
        }
        return this.f28039a.getCodes().contains(iBaseEventReportModel.getEventCode());
    }

    private void a(HistoryDbModel historyDbModel) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(historyDbModel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<HistoryDbModel> list) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.a(list);
        }
    }
}
