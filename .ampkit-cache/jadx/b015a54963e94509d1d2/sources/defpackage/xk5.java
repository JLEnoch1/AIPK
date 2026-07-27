package defpackage;

import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;

/* JADX INFO: loaded from: classes2.dex */
public class xk5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f27788a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f27789b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f27790c = null;
    private ValueSet d = null;

    private static final class b implements Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f27791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f27792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f27793c;
        private final ValueSet d;

        @Override // com.bykv.vk.openvk.api.proto.Result
        public int code() {
            return this.f27792b;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public boolean isSuccess() {
            return this.f27791a;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public String message() {
            return this.f27793c;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public ValueSet values() {
            return this.d;
        }

        private b(boolean z, int i, String str, ValueSet valueSet) {
            this.f27791a = z;
            this.f27792b = i;
            this.f27793c = str;
            this.d = valueSet;
        }
    }

    private xk5() {
    }

    public static final xk5 a() {
        return new xk5();
    }

    public xk5 b(int i) {
        this.f27789b = i;
        return this;
    }

    public xk5 c(ValueSet valueSet) {
        this.d = valueSet;
        return this;
    }

    public xk5 d(String str) {
        this.f27790c = str;
        return this;
    }

    public xk5 e(boolean z) {
        this.f27788a = z;
        return this;
    }

    public Result f() {
        boolean z = this.f27788a;
        int i = this.f27789b;
        String str = this.f27790c;
        ValueSet valueSetK = this.d;
        if (valueSetK == null) {
            valueSetK = xy4.a().k();
        }
        return new b(z, i, str, valueSetK);
    }
}
