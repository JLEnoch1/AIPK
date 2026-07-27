package com.netease.nimlib.sdk.qchat.param;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.c;
import com.netease.nimlib.e;
import com.netease.nimlib.sdk.qchat.enums.QChatAuthType;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class QChatLoginParam {
    private final QChatAuthType _authType;
    private final String account;
    private String appKey;
    private Integer customClientType;
    private String customPushContentType;
    private String customTag;
    private final QChatLoginCallback loginCallback;
    private String loginExt;
    private final String token;

    public interface QChatLoginCallback {
        List<String> getQChatLinkAddresses(String str);
    }

    public QChatLoginParam() {
        this.account = e.a() == null ? "" : e.a().getAccount();
        this.token = e.a() != null ? e.a().getToken() : "";
        this.appKey = c.d();
        int value = e.a() == null ? QChatAuthType.DEFAULT.getValue() : e.a().getAuthType();
        if (value > QChatAuthType.DYNAMIC.getValue()) {
            this._authType = QChatAuthType.DEFAULT;
        } else {
            this._authType = QChatAuthType.typeOfValue(value);
        }
        this.loginCallback = null;
    }

    public String getAccount() {
        return this.account;
    }

    public String getAppKey() {
        return this.appKey;
    }

    @NonNull
    public QChatAuthType getAuthType() {
        return this._authType;
    }

    public Integer getCustomClientType() {
        return this.customClientType;
    }

    public String getCustomPushContentType() {
        return this.customPushContentType;
    }

    public String getCustomTag() {
        return this.customTag;
    }

    public QChatLoginCallback getLoginCallback() {
        return this.loginCallback;
    }

    public String getLoginExt() {
        return this.loginExt;
    }

    public String getToken() {
        return this.token;
    }

    public boolean isValid() {
        QChatAuthType qChatAuthType = this._authType;
        return qChatAuthType == QChatAuthType.DEFAULT ? (TextUtils.isEmpty(this.account) || TextUtils.isEmpty(this.token) || TextUtils.isEmpty(this.appKey)) ? false : true : (qChatAuthType != QChatAuthType.DYNAMIC || TextUtils.isEmpty(this.account) || TextUtils.isEmpty(this.appKey)) ? false : true;
    }

    public void setCustomClientType(int i) {
        this.customClientType = Integer.valueOf(i);
    }

    public void setCustomPushContentType(String str) {
        this.customPushContentType = str;
    }

    public void setCustomTag(String str) {
        this.customTag = str;
    }

    public void setLoginExt(String str) {
        this.loginExt = str;
    }

    private QChatLoginParam(@NonNull String str, @NonNull String str2, @NonNull String str3, QChatAuthType qChatAuthType, QChatLoginCallback qChatLoginCallback) {
        this.loginCallback = qChatLoginCallback;
        this.account = str;
        this.token = str2;
        this.appKey = str3;
        this._authType = qChatAuthType;
    }
}
