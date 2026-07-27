package xyz.adscope.common.analyse2.base.model.biz;

import org.json.JSONObject;
import xyz.adscope.amps.common.AMPSConstants;
import xyz.adscope.common.v2.model.annotation.JsonParseNode;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseAdEventLog extends AnalyseSimpleLog {

    @JsonParseNode(exclude = true, key = AMPSConstants.RESOURCE_HEAD)
    private AnalyseAdCommon amps;

    @JsonParseNode(exclude = true, key = "asnp")
    private AnalyseAdCommon asnp;

    public AnalyseAdEventLog(JSONObject jSONObject) {
        super(jSONObject);
    }

    public AnalyseAdCommon c() {
        AnalyseAdCommon analyseAdCommon = this.amps;
        if (analyseAdCommon != null) {
            return analyseAdCommon;
        }
        AnalyseAdCommon analyseAdCommon2 = this.asnp;
        if (analyseAdCommon2 != null) {
            return analyseAdCommon2;
        }
        return null;
    }
}
