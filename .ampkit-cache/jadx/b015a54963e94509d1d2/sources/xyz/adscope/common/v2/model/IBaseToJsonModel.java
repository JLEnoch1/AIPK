package xyz.adscope.common.v2.model;

import xyz.adscope.common.v2.tool.json.JsonUtil;

/* JADX INFO: loaded from: classes6.dex */
public class IBaseToJsonModel implements IJsonMappingModel {
    protected String parseToJsonString() {
        return JsonUtil.entry2JsonString(this);
    }

    @Override // xyz.adscope.common.v2.model.IJsonMappingModel
    public String toJsonString() {
        return parseToJsonString();
    }
}
