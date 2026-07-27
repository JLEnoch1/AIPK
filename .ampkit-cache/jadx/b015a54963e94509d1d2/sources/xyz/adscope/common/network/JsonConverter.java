package xyz.adscope.common.network;

import android.content.Context;
import android.os.Build;
import java.lang.reflect.Type;
import xyz.adscope.common.R;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.network.simple.Converter;
import xyz.adscope.common.network.simple.SimpleResponse;
import xyz.adscope.common.tool.LogUtil;

/* JADX INFO: loaded from: classes6.dex */
public class JsonConverter implements Converter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f28057a;

    public JsonConverter(Context context) {
        this.f28057a = context;
    }

    @Override // xyz.adscope.common.network.simple.Converter
    public <S, F> SimpleResponse<S, F> convert(Type type, Type type2, Response response, boolean z) {
        String string;
        int iCode = response.code();
        String strString = response.body().string();
        LogUtil.i(CommonConstants.TAG, "JsonConverter response code : " + iCode + " , serverJson : " + strString);
        String str = null;
        if (iCode < 200 || iCode >= 300) {
            if (iCode == 302) {
                strString = response.toString();
            } else {
                if (iCode >= 400 && iCode < 500) {
                    string = this.f28057a.getString(R.string.adscope_server_unknown_exception);
                } else if (iCode >= 500) {
                    string = this.f28057a.getString(R.string.adscope_server_not_response);
                } else {
                    strString = null;
                }
                strString = null;
                str = string;
            }
        } else if (Build.VERSION.SDK_INT >= 28) {
            type.getTypeName().equals("java.lang.String");
        }
        return SimpleResponse.newBuilder().code(response.code()).headers(response.headers()).fromCache(z).succeed(strString).failed(str).build();
    }
}
