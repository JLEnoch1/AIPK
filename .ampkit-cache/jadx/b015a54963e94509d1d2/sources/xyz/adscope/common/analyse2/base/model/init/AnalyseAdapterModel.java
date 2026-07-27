package xyz.adscope.common.analyse2.base.model.init;

import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.AnalyseBasicReceiveLog;
import xyz.adscope.common.v2.model.annotation.JsonParseNode;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseAdapterModel extends AnalyseBasicReceiveLog {

    @JsonParseNode(key = "version")
    private String code;

    @JsonParseNode(key = "adapter")
    private String name;

    public AnalyseAdapterModel(JSONObject jSONObject) {
        super(jSONObject);
    }
}
