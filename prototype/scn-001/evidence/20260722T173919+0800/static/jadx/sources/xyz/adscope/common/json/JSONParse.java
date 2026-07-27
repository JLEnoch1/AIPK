package xyz.adscope.common.json;

import org.json.JSONObject;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.json.inter.IJSONParse;
import xyz.adscope.common.json.util.JsonResolver;
import xyz.adscope.common.json.util.JsonUtil;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class JSONParse implements IJSONParse {
    @Override // xyz.adscope.common.json.inter.IJSONParse
    public <T> T fromJson(String str, Class<T> cls) {
        try {
            return (T) JsonUtil.fromJson(new JSONObject(str), cls);
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    @Override // xyz.adscope.common.json.inter.IJSONParse
    public <T> T fromJsonAnnotation(String str, Class<T> cls) {
        try {
            return (T) JsonResolver.fromJson(str, (Class) cls);
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    @Override // xyz.adscope.common.json.inter.IJSONParse
    public String toJson(Object obj) {
        try {
            return obj.toString();
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }
}
