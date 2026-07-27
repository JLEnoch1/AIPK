package com.icinfo.hxcertcore.optionCertByApi.interfaceimp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.hxcertcore.activity.HXCertCoreActivity;
import com.icinfo.hxcertcore.bean.ConfigeInfo;
import com.icinfo.hxcertcore.netapi.ApiUtils;
import com.icinfo.hxcertcore.optionCertByApi.ICertOperateObserve;
import com.icinfo.hxcertcore.optionCertByApi.IEventOperateObserve;
import com.icinfo.hxcertcore.optionCertByApi.IFaceResultObserve;
import com.icinfo.hxcertcore.optionCertByApi.IHxLPCertificate;
import com.taobao.accs.utl.UtilityImpl;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class HXLPCertificate implements IHxLPCertificate {

    @SuppressLint({"StaticFieldLeak"})
    public static HXLPCertificate HXLPCertificateInstance;
    public IEventOperateObserve eventOperateObserve;
    private Context mContext;
    public IFaceResultObserve mIFaceResultObserve;
    public ICertOperateObserve operateObserve;

    private HXLPCertificate(Context context) {
        this.mContext = context;
    }

    private void callback(String str, String str2) {
        HashMap map = new HashMap();
        map.put("rslt", str);
        map.put(MediationConstant.KEY_ERROR_MSG, str2);
        map.put("data", "");
        this.operateObserve.operateResult(map);
    }

    public static HXLPCertificate getInstance(Context context) {
        if (HXLPCertificateInstance == null) {
            HXLPCertificateInstance = new HXLPCertificate(context);
        }
        return HXLPCertificateInstance;
    }

    private void permissionPermit(String str, String str2, String str3, String str4, JSONObject jSONObject, ConfigeInfo configeInfo) {
    }

    public static void requestPermission(Activity activity, String str) {
        if (ContextCompat.checkSelfPermission(activity, str) != 0) {
            ActivityCompat.requestPermissions(activity, new String[]{str}, 0);
        }
    }

    @Override // com.icinfo.hxcertcore.optionCertByApi.IHxLPCertificate
    public void certManage(String str) {
        JSONObject object = JSON.parseObject(str);
        ConfigeInfo configeInfo = new ConfigeInfo();
        configeInfo.setName(object.getString("name"));
        configeInfo.setIdNum(object.getString("idNum"));
        configeInfo.setMobile(object.getString(UtilityImpl.NET_TYPE_MOBILE));
        configeInfo.setUniscid(object.getString("uniscid"));
        configeInfo.setUuid(object.getString("uuid"));
        configeInfo.setThemeInfo(object.getString("themeInfo"));
        configeInfo.setOptionType("certManage");
        ApiUtils.f12944a = null;
        ApiUtils.f12944a = new ApiUtils(configeInfo);
        Bundle bundle = new Bundle();
        bundle.putSerializable("ConfigeInfo", configeInfo);
        Intent intent = new Intent(this.mContext, (Class<?>) HXCertCoreActivity.class);
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        this.mContext.startActivity(intent);
    }

    @Override // com.icinfo.hxcertcore.optionCertByApi.IHxLPCertificate
    public void certOperateObserve(ICertOperateObserve iCertOperateObserve) {
        this.operateObserve = iCertOperateObserve;
    }

    public void eventOperateObserve(IEventOperateObserve iEventOperateObserve) {
        this.eventOperateObserve = iEventOperateObserve;
    }

    public void faceResultObserve(IFaceResultObserve iFaceResultObserve) {
        this.mIFaceResultObserve = iFaceResultObserve;
    }

    @Override // com.icinfo.hxcertcore.optionCertByApi.IHxLPCertificate
    public void processDataWithCert(String str) {
        JSONObject object = JSON.parseObject(str);
        ConfigeInfo configeInfo = new ConfigeInfo();
        configeInfo.setName(object.getString("name"));
        configeInfo.setIdNum(object.getString("idNum"));
        configeInfo.setMobile(object.getString(UtilityImpl.NET_TYPE_MOBILE));
        configeInfo.setUniscid(object.getString("uniscid"));
        configeInfo.setUuid(object.getString("uuid"));
        configeInfo.setCorpid(object.getString("corpid"));
        configeInfo.setThemeInfo(object.getString("themeInfo"));
        String string = object.getString("businessType");
        configeInfo.setBusinessType(string);
        if (string.equals("1") || string.equals("2")) {
            configeInfo.setBusinessData(object.getString("businessData"));
        } else {
            configeInfo.setScanStr(object.getString("scanStr").replaceAll("\\s*", ""));
        }
        configeInfo.setOptionType("processDataWithCert");
        ApiUtils.f12944a = null;
        ApiUtils.f12944a = new ApiUtils(configeInfo);
        Bundle bundle = new Bundle();
        bundle.putSerializable("ConfigeInfo", configeInfo);
        Intent intent = new Intent(this.mContext, (Class<?>) HXCertCoreActivity.class);
        intent.addFlags(268435456);
        intent.putExtras(bundle);
        this.mContext.startActivity(intent);
    }
}
