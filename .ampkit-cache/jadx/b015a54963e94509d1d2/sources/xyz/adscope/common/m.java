package xyz.adscope.common;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.common.analyse2.base.model.biz.AMPSExtraLog;
import xyz.adscope.common.analyse2.base.model.biz.ASNPExtraLog;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseSimpleLog;
import xyz.adscope.common.analyse2.base.model.init.AnalyseCrashModel;
import xyz.adscope.common.analyse2.base.model.init.AnalyseEventModel;
import xyz.adscope.common.analyse2.base.model.init.AnalyseInitConfigModel;
import xyz.adscope.common.analyse2.base.model.init.AnalyseLogStrategyModel;
import xyz.adscope.common.analyse2.publish.IScopeAnalyserUpdater;
import xyz.adscope.common.analyse2.publish.IScopeEventAnalyser;
import xyz.adscope.common.f;
import xyz.adscope.common.i;
import xyz.adscope.common.v2.crash.ScopeCrashLog;
import xyz.adscope.common.v2.encrypt.impl.Base64Util;
import xyz.adscope.common.v2.log.SDKLog;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;
import xyz.adscope.common.v2.thread.pool.IBaseThreadPool;
import xyz.adscope.common.v2.thread.pool.IRemoveAbleScheduledTask;
import xyz.adscope.common.v2.thread.pool.ScopeThreadPoolManager;
import xyz.adscope.common.v2.tool.json.JsonUtil;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
final class m implements IScopeEventAnalyser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f28034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, g> f28035b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, AnalyseInitConfigModel> f28036c = new HashMap();
    private final Context d;
    private final IBaseDBOperator e;
    private c f;
    private IScopeAnalyserUpdater g;

    private class a implements f.c {

        /* JADX INFO: renamed from: xyz.adscope.common.m$a$a, reason: collision with other inner class name */
        class C0735a implements i.b {
            C0735a() {
            }

            @Override // xyz.adscope.common.i.b
            public void a() {
                if (m.this.g != null) {
                    m.this.g.requireUpdate();
                }
            }
        }

        private a() {
        }

        @Override // xyz.adscope.common.f.c
        public void a(List<AnalyseSimpleLog> list, AnalyseEventModel analyseEventModel, String str, String str2) {
            IBaseThreadPool orCreateImplement = ScopeThreadPoolManager.getInstance().getOrCreateImplement(m.this.d);
            i iVar = new i(m.this.d, m.this.e, m.this.f28034a);
            iVar.a(analyseEventModel.g(), str2, analyseEventModel.c(), str);
            iVar.c(list);
            iVar.a(new C0735a());
            orCreateImplement.executeAnalyseAsyncTask(iVar);
        }
    }

    private static class c extends IRemoveAbleScheduledTask {
        public c(Runnable runnable) {
            super(runnable);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j, long j2, TimeUnit timeUnit) {
            startScheduled(j, j2, timeUnit);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            stopScheduled();
        }
    }

    m(Context context) {
        this.d = context;
        this.e = new e(context);
        this.f28034a = new h(context);
    }

    @Override // xyz.adscope.common.analyse2.publish.IScopeEventAnalyser
    public void initializeAnalyse(String str) {
        AnalyseLogStrategyModel analyseLogStrategyModelC;
        synchronized (m.class) {
            String strDecodeToString = Base64Util.decodeToString(str);
            if (!TextUtils.isEmpty(strDecodeToString)) {
                AnalyseInitConfigModel analyseInitConfigModel = new AnalyseInitConfigModel(JsonUtil.parseJSONObject(strDecodeToString));
                if (!analyseInitConfigModel.hasParseException() && (analyseLogStrategyModelC = analyseInitConfigModel.c()) != null) {
                    String strF = analyseLogStrategyModelC.f();
                    if (!TextUtils.isEmpty(strF)) {
                        this.f28036c.put(strF, analyseInitConfigModel);
                        List<AnalyseEventModel> listE = analyseLogStrategyModelC.e();
                        if (listE != null && !listE.isEmpty() && !this.f28035b.containsKey(strF)) {
                            g gVar = new g(strF, analyseLogStrategyModelC.b(), analyseInitConfigModel.b(), listE, new a());
                            SDKLog.d("EventLoggerImpl2", "记录上报队列 tag: " + strF);
                            this.f28035b.put(strF, gVar);
                        }
                    }
                }
            }
        }
    }

    @Override // xyz.adscope.common.analyse2.publish.IScopeEventAnalyser
    public void registerAnalyseUpdate(IScopeAnalyserUpdater iScopeAnalyserUpdater) {
        this.g = iScopeAnalyserUpdater;
    }

    @Override // xyz.adscope.common.analyse2.publish.IScopeEventAnalyser
    public void reportCrash(String str, String str2, String str3) {
        AnalyseInitConfigModel analyseInitConfigModel;
        AnalyseLogStrategyModel analyseLogStrategyModelC;
        AnalyseCrashModel analyseCrashModelC;
        synchronized (m.class) {
            JSONArray jSONArray = JsonUtil.parseJSONArray(Base64Util.decodeToString(str));
            if (jSONArray != null && jSONArray.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        arrayList.add(new ScopeCrashLog(JsonUtil.getStringFromJson(jSONObject, "affiliated"), JsonUtil.getStringFromJson(jSONObject, "exception"), StringUtil.parseLong(JsonUtil.getStringFromJson(jSONObject, "time"))));
                    } catch (JSONException e) {
                        SDKLog.stack(e);
                    }
                }
                if (this.f28036c.containsKey(str2) && (analyseInitConfigModel = this.f28036c.get(str2)) != null && (analyseLogStrategyModelC = analyseInitConfigModel.c()) != null && (analyseCrashModelC = analyseLogStrategyModelC.c()) != null) {
                    String strB = analyseCrashModelC.b();
                    String strB2 = analyseLogStrategyModelC.b();
                    if (!TextUtils.isEmpty(strB) && !TextUtils.isEmpty(strB2)) {
                        IBaseThreadPool orCreateImplement = ScopeThreadPoolManager.getInstance().getOrCreateImplement(this.d);
                        i iVar = new i(this.d, this.e, this.f28034a);
                        iVar.a(strB, strB2, null, str2);
                        iVar.a(arrayList);
                        orCreateImplement.executeAnalyseAsyncTask(iVar);
                    }
                }
            }
        }
    }

    @Override // xyz.adscope.common.analyse2.publish.IScopeEventAnalyser
    public void reportEvent(String str, String str2, String str3) {
        g gVar;
        synchronized (m.class) {
            JSONObject jSONObject = JsonUtil.parseJSONObject(Base64Util.decodeToString(str));
            AnalyseSimpleLog aMPSExtraLog = jSONObject != null ? jSONObject.has(AMPSConstants.RESOURCE_HEAD) ? new AMPSExtraLog(jSONObject) : jSONObject.has("asnp") ? new ASNPExtraLog(jSONObject) : new AnalyseSimpleLog(jSONObject) : null;
            if (aMPSExtraLog != null && this.f28035b.containsKey(str2) && (gVar = this.f28035b.get(str2)) != null) {
                gVar.a(aMPSExtraLog);
            }
        }
    }

    @Override // xyz.adscope.common.analyse2.publish.IScopeEventAnalyser
    public void scheduleHistoryEvent(long j, long j2, TimeUnit timeUnit, String str) {
        SDKLog.d("EventLoggerImpl2", "上报历史日志...");
        c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        } else {
            this.f = new c(new xyz.adscope.common.b(this.d, this.e, this.f28034a));
        }
        this.f.a(j, j2, timeUnit);
    }

    JSONObject a(String str) {
        AnalyseInitConfigModel analyseInitConfigModel;
        if (TextUtils.isEmpty(str) || !this.f28036c.containsKey(str) || (analyseInitConfigModel = this.f28036c.get(str)) == null) {
            return null;
        }
        return analyseInitConfigModel.a(this.d);
    }
}
