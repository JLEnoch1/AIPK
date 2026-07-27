package com.netease.nimlib.v2.a.c.b;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.netease.nimlib.o.y;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginAuthType;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.sdk.v2.auth.option.V2NIMLoginOption;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.f;

/* JADX INFO: loaded from: classes4.dex */
public class b<T extends com.netease.nimlib.v2.a.f> extends a<T> {
    private final T d;
    private final boolean e;
    private final boolean f;
    private final long g;

    /* JADX INFO: renamed from: com.netease.nimlib.v2.a.c.b.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16878a;

        static {
            int[] iArr = new int[V2NIMLoginAuthType.values().length];
            f16878a = iArr;
            try {
                iArr[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16878a[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_DYNAMIC_TOKEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16878a[V2NIMLoginAuthType.V2NIM_LOGIN_AUTH_TYPE_THIRD_PARTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(com.netease.nimlib.v2.a.c.b<T> bVar, T t, boolean z, boolean z2) {
        super(bVar, V2NIMLoginStatus.V2NIM_LOGIN_STATUS_LOGINING, V2NIMConnectStatus.V2NIM_CONNECT_STATUS_CONNECTING);
        this.d = t;
        this.e = z;
        this.f = z2;
        this.g = y.a();
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected a<T> a(a.b bVar) {
        return a((com.netease.nimlib.v2.a.c.a.a) bVar, true, false);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    protected a<T> a(c.a aVar) {
        long jA = y.a();
        com.netease.nimlib.log.c.b.a.d("V2LoginStateConnecting", String.format("CONNECTED cost: %s = %s - %s", Long.valueOf(jA - this.g), Long.valueOf(jA), Long.valueOf(this.g)));
        return new e(this.f16875a, this.d, this.e, this.f);
    }

    @NonNull
    public static Pair<com.netease.nimlib.push.packet.b.c, V2NIMErrorCode> a(Context context, boolean z, com.netease.nimlib.v2.a.e eVar) {
        String token;
        String token2;
        if (eVar == null) {
            return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
        }
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        com.netease.nimlib.push.b.a(cVar, context, z);
        if (com.netease.nimlib.c.f().customClientType != null) {
            cVar.a(39, com.netease.nimlib.c.f().customClientType.intValue());
        }
        String strA = eVar.a();
        cVar.a(19, strA);
        cVar.a(1000, eVar.b());
        com.netease.nimlib.log.c.b.a.c("V2LoginStateConnecting", String.format("appAccount:%s", strA));
        V2NIMLoginOption v2NIMLoginOptionC = eVar.c();
        cVar.a(116, (v2NIMLoginOptionC == null || v2NIMLoginOptionC.getLoginExtensionProvider() == null) ? null : v2NIMLoginOptionC.getLoginExtensionProvider().getLoginExtension(strA));
        V2NIMLoginAuthType v2NIMLoginAuthTypeD = eVar.d();
        cVar.a(115, v2NIMLoginAuthTypeD.getValue());
        com.netease.nimlib.log.c.b.a.d("V2LoginStateConnecting", String.format("authType:%s", Integer.valueOf(v2NIMLoginAuthTypeD.getValue())));
        int i = AnonymousClass1.f16878a[v2NIMLoginAuthTypeD.ordinal()];
        if (i == 1) {
            if (eVar.b() == null) {
                return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
            }
            return new Pair<>(cVar, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS);
        }
        if (i == 2) {
            if (v2NIMLoginOptionC != null && v2NIMLoginOptionC.getTokenProvider() != null) {
                try {
                    token = v2NIMLoginOptionC.getTokenProvider().getToken(strA);
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.d("V2LoginStateConnecting", "getToken", e);
                    token = null;
                }
                if (token == null) {
                    return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED);
                }
                cVar.a(1000, token);
                return new Pair<>(cVar, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS);
            }
            return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
        }
        if (i != 3) {
            return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
        }
        if (v2NIMLoginOptionC != null && (v2NIMLoginOptionC.getTokenProvider() != null || v2NIMLoginOptionC.getLoginExtensionProvider() != null)) {
            if (v2NIMLoginOptionC.getTokenProvider() != null) {
                try {
                    token2 = v2NIMLoginOptionC.getTokenProvider().getToken(strA);
                } catch (Exception e2) {
                    com.netease.nimlib.log.c.b.a.d("V2LoginStateConnecting", "getToken", e2);
                    token2 = null;
                }
                if (token2 == null) {
                    return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED);
                }
                cVar.a(1000, token2);
            }
            if (v2NIMLoginOptionC.getLoginExtensionProvider() != null) {
                String loginExtension = v2NIMLoginOptionC.getLoginExtensionProvider().getLoginExtension(strA);
                if (loginExtension == null) {
                    return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_CALLBACK_FAILED);
                }
                cVar.a(116, loginExtension);
            }
            return new Pair<>(cVar, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS);
        }
        if (eVar.b() == null) {
            return new Pair<>(null, V2NIMErrorCode.V2NIM_ERROR_CODE_INVALID_PARAMETER);
        }
        return new Pair<>(cVar, V2NIMErrorCode.V2NIM_ERROR_CODE_SUCCESS);
    }

    @Override // com.netease.nimlib.v2.a.c.b.a
    public void a(a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2) {
        this.f16875a.a(aVar, aVar2, this);
    }
}
