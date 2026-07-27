package xyz.adscope.common.analyse2.base.model.biz;

import com.baidu.mapapi.SDKInitializer;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.AnalyseBasicReceiveLog;
import xyz.adscope.common.v2.model.annotation.JsonParseNode;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseSimpleLog extends AnalyseBasicReceiveLog {

    @JsonParseNode(key = SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE)
    private String error_code;

    @JsonParseNode(key = "error_info")
    private String error_info;

    @JsonParseNode(key = HiAnalyticsConstant.BI_KEY_COST_TIME)
    private String mCostTime;

    @JsonParseNode(key = "event_code")
    private String mEventCode;

    @JsonParseNode(key = "event_id")
    private String mEventID;

    @JsonParseNode(key = "event_time")
    private String mEventTime;

    @JsonParseNode(key = "sample")
    private String mSample;

    public AnalyseSimpleLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    public void a(String str) {
        this.mSample = str;
    }

    public String b() {
        return this.mEventCode;
    }
}
