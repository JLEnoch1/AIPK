package cn.sharesdk.framework.authorize;

import android.content.Context;
import android.content.Intent;
import com.mob.MobSDK;
import com.mob.tools.FakeActivity;

/* JADX INFO: loaded from: classes.dex */
public class a extends FakeActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AuthorizeHelper f2664a;

    public void a(AuthorizeHelper authorizeHelper) {
        this.f2664a = authorizeHelper;
        super.show(MobSDK.getContext(), null);
    }

    @Override // com.mob.tools.FakeActivity
    public void show(Context context, Intent intent) {
        throw new RuntimeException("This method is deprecated, use show(AuthorizeHelper, Intent) instead");
    }

    public AuthorizeHelper a() {
        return this.f2664a;
    }
}
