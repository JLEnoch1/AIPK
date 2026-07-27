package xyz.adscope.common;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseSimpleLog;
import xyz.adscope.common.analyse2.db.AnalyseEventDBModel;
import xyz.adscope.common.analyse2.publish.IScopeEventAnalyser;
import xyz.adscope.common.analyse2.publish.ScopeEventAnalyserManager;
import xyz.adscope.common.v2.conn.IBaseHttpResponse;
import xyz.adscope.common.v2.conn.IBaseHttpResponseCallback;
import xyz.adscope.common.v2.conn.IHttpRequestError;
import xyz.adscope.common.v2.crash.ScopeCrashLog;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;
import xyz.adscope.common.v2.tool.json.JsonUtil;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBaseDBOperator f27966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f27967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f27968c;
    private List<AnalyseSimpleLog> d;
    private List<AnalyseEventDBModel> e;
    private String f;
    private String g;
    private String h;
    private List<ScopeCrashLog> i;
    private b j;
    private List<String> k;

    interface b {
        void a();
    }

    private class c implements IBaseHttpResponseCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnalyseEventDBModel f27969a;

        private void a() {
            if (i.this.f27966a != null) {
                i.this.f27966a.insert(this.f27969a);
            }
        }

        private boolean b(IBaseHttpResponse iBaseHttpResponse) {
            JSONObject jSONObject;
            JSONObject jSONObject2;
            String responseResult = iBaseHttpResponse.getResponseResult();
            return (TextUtils.isEmpty(responseResult) || (jSONObject = JsonUtil.parseJSONObject(responseResult)) == null || JsonUtil.getInt(jSONObject, "code", 0) != 200 || (jSONObject2 = JsonUtil.getJSONObject(jSONObject, "data")) == null || 1 != JsonUtil.getInt(jSONObject2, "isUpdate", 0)) ? false : true;
        }

        @Override // xyz.adscope.common.v2.conn.IBaseHttpResponseCallback
        public void failCallback(IHttpRequestError iHttpRequestError) {
            a();
        }

        @Override // xyz.adscope.common.v2.conn.IBaseHttpResponseCallback
        public void successCallback(IBaseHttpResponse iBaseHttpResponse) {
            AnalyseEventDBModel analyseEventDBModel = this.f27969a;
            if (analyseEventDBModel != null && analyseEventDBModel.b()) {
                i.this.f27966a.deleteByPrimaryKey(AnalyseEventDBModel.class, this.f27969a.getPrimaryID());
            }
            a(iBaseHttpResponse);
        }

        private c(AnalyseEventDBModel analyseEventDBModel) {
            this.f27969a = analyseEventDBModel;
        }

        private void a(IBaseHttpResponse iBaseHttpResponse) {
            if (iBaseHttpResponse == null || iBaseHttpResponse.getResponseCode() != 200 || !b(iBaseHttpResponse) || i.this.j == null) {
                return;
            }
            i.this.j.a();
        }
    }

    i(Context context, IBaseDBOperator iBaseDBOperator, h hVar) {
        this.f27966a = iBaseDBOperator;
        this.f27967b = hVar;
        this.f27968c = context.getApplicationContext();
    }

    void c(List<AnalyseSimpleLog> list) {
        this.d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObjectA;
        AnalyseEventDBModel analyseEventDBModelB;
        List<AnalyseEventDBModel> list = this.e;
        if (list != null && !list.isEmpty()) {
            Iterator<AnalyseEventDBModel> it = this.e.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }
        IScopeEventAnalyser orCreateImplement = ScopeEventAnalyserManager.getInstance().getOrCreateImplement(this.f27968c);
        if (orCreateImplement instanceof m) {
            jSONObjectA = ((m) orCreateImplement).a(this.h);
            List<String> list2 = this.k;
            JsonUtil.removeJsonObjectKeys(jSONObjectA, list2 != null ? (String[]) list2.toArray(new String[0]) : new String[0]);
        } else {
            jSONObjectA = null;
        }
        if (jSONObjectA != null) {
            List<ScopeCrashLog> list3 = this.i;
            if (list3 != null && !list3.isEmpty()) {
                JsonUtil.updateJSONValue(jSONObjectA, "custom_id", "crash");
                AnalyseEventDBModel analyseEventDBModelA = xyz.adscope.common.c.a(this.f27968c, this.f, this.g, jSONObjectA, this.i);
                if (analyseEventDBModelA != null) {
                    a(analyseEventDBModelA);
                }
            }
            List<AnalyseSimpleLog> list4 = this.d;
            if (list4 == null || list4.isEmpty() || (analyseEventDBModelB = xyz.adscope.common.c.b(this.f27968c, this.f, this.g, jSONObjectA, this.d)) == null) {
                return;
            }
            a(analyseEventDBModelB);
        }
    }

    void a(String str, String str2, List<String> list, String str3) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.k = list;
    }

    void b(List<AnalyseEventDBModel> list) {
        this.e = list;
    }

    void a(List<ScopeCrashLog> list) {
        this.i = list;
    }

    void a(b bVar) {
        this.j = bVar;
    }

    private void a(AnalyseEventDBModel analyseEventDBModel) {
        if (analyseEventDBModel != null) {
            this.f27967b.a(analyseEventDBModel.getUrl(), analyseEventDBModel.getEncrypt(), StringUtil.hexStringToBytes(analyseEventDBModel.a()), new c(analyseEventDBModel));
        }
    }
}
