package com.netease.nimlib.v2.f;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.v2.V2NIMError;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a implements V2NIMError {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final String f17211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Map<String, Object> f17212c;

    public a(int i) {
        this(i, "", null);
    }

    private static Map<String, Object> a(String str) {
        HashMap map = new HashMap();
        map.put(MediationConstant.KEY_REASON, str);
        return map;
    }

    @Override // com.netease.nimlib.sdk.v2.V2NIMError
    public int getCode() {
        return this.f17210a;
    }

    @Override // com.netease.nimlib.sdk.v2.V2NIMError
    @NonNull
    public String getDesc() {
        return this.f17211b;
    }

    @Override // com.netease.nimlib.sdk.v2.V2NIMError
    @Nullable
    public Map<String, Object> getDetail() {
        return this.f17212c;
    }

    public String toString() {
        return "V2NIMError{, code=" + this.f17210a + ", desc='" + this.f17211b + "', detail=" + this.f17212c + '}';
    }

    public a(int i, @NonNull String str) {
        this(i, "", a(str));
    }

    public a(int i, @NonNull String str, @Nullable Map<String, Object> map) {
        this.f17210a = i;
        this.f17212c = map;
        if (TextUtils.isEmpty(str)) {
            V2NIMErrorCode v2NIMErrorCodeFromCode = V2NIMErrorCode.fromCode(i);
            if (v2NIMErrorCodeFromCode != null) {
                this.f17211b = v2NIMErrorCodeFromCode.getDescription();
                return;
            } else {
                this.f17211b = "";
                return;
            }
        }
        this.f17211b = str;
    }
}
