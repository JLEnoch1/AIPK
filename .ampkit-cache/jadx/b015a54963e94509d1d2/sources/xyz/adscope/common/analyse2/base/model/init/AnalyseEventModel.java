package xyz.adscope.common.analyse2.base.model.init;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.List;
import org.json.JSONObject;
import xyz.adscope.common.analyse2.base.model.AnalyseBasicReceiveLog;
import xyz.adscope.common.v2.model.annotation.JsonParseNode;

/* JADX INFO: loaded from: classes6.dex */
public class AnalyseEventModel extends AnalyseBasicReceiveLog {

    @JsonParseNode(key = "count")
    private int count;

    @JsonParseNode(key = MapBundleKey.MapObjKey.OBJ_LEVEL)
    private List<String> exclude;

    @JsonParseNode(key = "codes")
    private List<String> handleCodes;

    @JsonParseNode(key = "sample")
    private int sample;

    @JsonParseNode(key = "time")
    private String time;

    @JsonParseNode(key = "uploadUrl")
    private String uploadUrl;

    public AnalyseEventModel(JSONObject jSONObject) {
        super(jSONObject);
    }

    public int b() {
        return this.count;
    }

    public List<String> c() {
        return this.exclude;
    }

    public List<String> d() {
        return this.handleCodes;
    }

    public int e() {
        return this.sample;
    }

    public String f() {
        return this.time;
    }

    public String g() {
        return this.uploadUrl;
    }
}
