package xyz.adscope.common.v2.model;

import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.tool.json.JsonUtil;

/* JADX INFO: loaded from: classes6.dex */
public class IBaseFromJsonModel implements IJsonMappingModel {
    private boolean hasParseException = false;
    protected JSONObject mJsonObject;

    public IBaseFromJsonModel(JSONObject jSONObject) {
        this.mJsonObject = jSONObject;
        parseFormJson(jSONObject);
    }

    public JSONObject asJsonObject() {
        return this.mJsonObject;
    }

    public boolean hasParseException() {
        return this.hasParseException;
    }

    protected void parseFormJson(JSONObject jSONObject) {
        try {
            if (jSONObject != null) {
                JsonUtil.parseJson2Entry(this, jSONObject);
            } else {
                this.hasParseException = true;
            }
        } catch (JSONException unused) {
            this.hasParseException = true;
        }
    }

    @Override // xyz.adscope.common.v2.model.IJsonMappingModel
    public String toJsonString() {
        JSONObject jSONObject = this.mJsonObject;
        return jSONObject != null ? jSONObject.toString() : "";
    }
}
