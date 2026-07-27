package com.netease.nimflutter;

import defpackage.ce0;
import defpackage.e31;
import defpackage.k14;
import defpackage.pn1;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes4.dex */
public final class NimResult<T> {
    public static final Companion Companion = new Companion(null);
    private static final NimResult FAILURE = new NimResult(-1, null, null, null, 14, null);
    private static final NimResult SUCCESS = new NimResult(0, null, null, null, 14, null);
    private final int code;
    private final e31<T, Map<String, Object>> convert;
    private final T data;
    private final String errorDetails;
    private final boolean isSuccess;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(ce0 ce0Var) {
            this();
        }

        public final <T> NimResult<T> failure(Throwable th) {
            return new NimResult<>(-1, null, th != null ? th.getMessage() : null, null, 10, null);
        }

        public final NimResult getFAILURE() {
            return NimResult.FAILURE;
        }

        public final NimResult getSUCCESS() {
            return NimResult.SUCCESS;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NimResult(int i, T t, String str, e31<? super T, ? extends Map<String, ? extends Object>> e31Var) {
        this.code = i;
        this.data = t;
        this.errorDetails = str;
        this.convert = e31Var;
        this.isSuccess = i == 0 || i == 200;
    }

    private final int component1() {
        return this.code;
    }

    private final T component2() {
        return this.data;
    }

    private final String component3() {
        return this.errorDetails;
    }

    private final e31<T, Map<String, Object>> component4() {
        return this.convert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NimResult copy$default(NimResult nimResult, int i, Object obj, String str, e31 e31Var, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = nimResult.code;
        }
        if ((i2 & 2) != 0) {
            obj = nimResult.data;
        }
        if ((i2 & 4) != 0) {
            str = nimResult.errorDetails;
        }
        if ((i2 & 8) != 0) {
            e31Var = nimResult.convert;
        }
        return nimResult.copy(i, obj, str, e31Var);
    }

    public final NimResult<T> copy(int i, T t, String str, e31<? super T, ? extends Map<String, ? extends Object>> e31Var) {
        return new NimResult<>(i, t, str, e31Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NimResult)) {
            return false;
        }
        NimResult nimResult = (NimResult) obj;
        return this.code == nimResult.code && pn1.a(this.data, nimResult.data) && pn1.a(this.errorDetails, nimResult.errorDetails) && pn1.a(this.convert, nimResult.convert);
    }

    public int hashCode() {
        int i = this.code * 31;
        T t = this.data;
        int iHashCode = (i + (t == null ? 0 : t.hashCode())) * 31;
        String str = this.errorDetails;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        e31<T, Map<String, Object>> e31Var = this.convert;
        return iHashCode2 + (e31Var != null ? e31Var.hashCode() : 0);
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public final Map<String, Object> toMap() {
        e31<T, Map<String, Object>> e31Var;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = k14.a("code", Integer.valueOf(this.code));
        pairArr[1] = k14.a("errorDetails", this.errorDetails);
        Object objInvoke = this.data;
        if (objInvoke != null && (e31Var = this.convert) != null) {
            objInvoke = e31Var.invoke((T) objInvoke);
        }
        pairArr[2] = k14.a("data", objInvoke);
        return b0.k(pairArr);
    }

    public String toString() {
        return "NimResult(code=" + this.code + ", data=" + this.data + ", errorDetails=" + this.errorDetails + ", convert=" + this.convert + ')';
    }

    public /* synthetic */ NimResult(int i, Object obj, String str, e31 e31Var, int i2, ce0 ce0Var) {
        this(i, (i2 & 2) != 0 ? null : obj, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : e31Var);
    }
}
