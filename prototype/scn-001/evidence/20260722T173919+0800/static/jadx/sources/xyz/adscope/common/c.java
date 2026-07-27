package xyz.adscope.common;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.AnalyseBasicReceiveLog;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseAdCommon;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseAdEventLog;
import xyz.adscope.common.analyse2.base.model.biz.AnalyseSimpleLog;
import xyz.adscope.common.analyse2.db.AnalyseEventDBModel;
import xyz.adscope.common.v2.crash.ScopeCrashLog;
import xyz.adscope.common.v2.encrypt.ILinkedEncrypt;
import xyz.adscope.common.v2.encrypt.LinkedEncryptManager;
import xyz.adscope.common.v2.tool.json.JsonUtil;
import xyz.adscope.common.v2.tool.str.StringUtil;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static AnalyseEventDBModel a(Context context, String str, String str2, JSONObject jSONObject, List<ScopeCrashLog> list) {
        if (jSONObject == null || list == null || list.isEmpty()) {
            return null;
        }
        return a(context, str, str2, a(jSONObject, list));
    }

    public static AnalyseEventDBModel b(Context context, String str, String str2, JSONObject jSONObject, List<AnalyseSimpleLog> list) {
        if (list.isEmpty()) {
            return null;
        }
        return a(context, str, str2, b(jSONObject, list));
    }

    private static AnalyseEventDBModel a(Context context, String str, String str2, JSONObject jSONObject) {
        AnalyseEventDBModel analyseEventDBModel = new AnalyseEventDBModel();
        analyseEventDBModel.setUrl(str);
        analyseEventDBModel.setEncrypt(str2);
        analyseEventDBModel.b(System.currentTimeMillis() + "");
        byte[] bArrEncrypt = LinkedEncryptManager.getInstance().getOrCreateImplement(context).encrypt(jSONObject.toString().getBytes(), str2, ILinkedEncrypt.B64Model.NOT_APPEND, false);
        if (bArrEncrypt == null) {
            return null;
        }
        analyseEventDBModel.a(StringUtil.bytesToHexString(bArrEncrypt));
        return analyseEventDBModel;
    }

    private static JSONObject b(JSONObject jSONObject, List<AnalyseSimpleLog> list) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AnalyseSimpleLog analyseSimpleLog : list) {
            if (analyseSimpleLog instanceof AnalyseAdEventLog) {
                AnalyseAdEventLog analyseAdEventLog = (AnalyseAdEventLog) analyseSimpleLog;
                AnalyseAdCommon analyseAdCommonC = analyseAdEventLog.c();
                if (analyseAdCommonC != null) {
                    String strB = analyseAdCommonC.b();
                    List list2 = (List) map.get(strB);
                    if (list2 != null) {
                        list2.add(analyseAdEventLog);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(analyseAdEventLog);
                        map.put(strB, arrayList2);
                    }
                }
            } else {
                arrayList.add(analyseSimpleLog);
            }
        }
        if (!arrayList.isEmpty()) {
            JSONArray jSONArrayEmptyJSONArray = JsonUtil.emptyJSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArrayEmptyJSONArray.put(((AnalyseBasicReceiveLog) it.next()).a());
            }
            JsonUtil.putObject(jSONObject, "event_list", jSONArrayEmptyJSONArray);
        }
        if (!map.isEmpty()) {
            JSONArray jSONArrayEmptyJSONArray2 = JsonUtil.emptyJSONArray();
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                jSONArrayEmptyJSONArray2.put(a((List) it2.next()));
            }
            JsonUtil.putObject(jSONObject, "session_list", jSONArrayEmptyJSONArray2);
        }
        return jSONObject;
    }

    private static JSONObject a(JSONObject jSONObject, List<ScopeCrashLog> list) {
        if (!list.isEmpty()) {
            JSONArray jSONArrayEmptyJSONArray = JsonUtil.emptyJSONArray();
            Iterator<ScopeCrashLog> it = list.iterator();
            while (it.hasNext()) {
                jSONArrayEmptyJSONArray.put(it.next().getAnalyseJsonObject());
            }
            JsonUtil.putObject(jSONObject, "crash", jSONArrayEmptyJSONArray);
        }
        return jSONObject;
    }

    private static JSONObject a(List<AnalyseAdEventLog> list) {
        if (!list.isEmpty()) {
            JSONArray jSONArrayEmptyJSONArray = JsonUtil.emptyJSONArray();
            JSONObject jSONObjectA = null;
            for (AnalyseAdEventLog analyseAdEventLog : list) {
                if (analyseAdEventLog != null) {
                    AnalyseAdCommon analyseAdCommonC = analyseAdEventLog.c();
                    if (analyseAdCommonC != null) {
                        jSONObjectA = analyseAdCommonC.a();
                    }
                    jSONArrayEmptyJSONArray.put(analyseAdEventLog.a());
                }
            }
            if (jSONObjectA != null) {
                JsonUtil.putObject(jSONObjectA, "event_list", jSONArrayEmptyJSONArray);
                return jSONObjectA;
            }
        }
        return null;
    }
}
