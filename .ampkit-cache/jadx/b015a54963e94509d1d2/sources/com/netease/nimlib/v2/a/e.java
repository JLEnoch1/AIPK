package com.netease.nimlib.v2.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.auth.option.V2NIMLoginOption;

/* JADX INFO: loaded from: classes4.dex */
public class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    private final String f16887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final V2NIMLoginOption f16888c;

    public e(@NonNull String str, @NonNull String str2, V2NIMLoginOption v2NIMLoginOption) {
        this.f16886a = str;
        this.f16887b = str2;
        this.f16888c = v2NIMLoginOption;
    }

    @NonNull
    public String a() {
        return this.f16886a;
    }

    @NonNull
    public String b() {
        return this.f16887b;
    }

    public V2NIMLoginOption c() {
        return this.f16888c;
    }

    @NonNull
    public V2NIMLoginAuthType d() {
        V2NIMLoginOption v2NIMLoginOption = this.f16888c;
        return v2NIMLoginOption == null ? V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT : v2NIMLoginOption.getAuthType() == null ? V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT : this.f16888c.getAuthType();
    }

    @Override // com.netease.nimlib.v2.a.f
    public long e() {
        V2NIMLoginOption v2NIMLoginOption = this.f16888c;
        if (v2NIMLoginOption == null || v2NIMLoginOption.getTimeout() == null) {
            return 60000L;
        }
        return this.f16888c.getTimeout().longValue();
    }

    @Override // com.netease.nimlib.v2.a.f
    public int f() {
        V2NIMLoginOption v2NIMLoginOption = this.f16888c;
        if (v2NIMLoginOption == null || v2NIMLoginOption.getRetryCount() == null) {
            return 3;
        }
        return this.f16888c.getRetryCount().intValue();
    }

    @Override // com.netease.nimlib.v2.a.f
    public boolean a(f fVar) {
        if (fVar == null) {
            return false;
        }
        if (!(fVar instanceof e)) {
            return true;
        }
        e eVar = (e) fVar;
        return (TextUtils.equals(eVar.a(), a()) && TextUtils.equals(eVar.b(), b()) && eVar.d() == d()) ? false : true;
    }
}
