package com.haoge.easyandroid.easy;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import defpackage.ce0;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.xr2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class PermissionFragment extends Fragment {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e31<? super Boolean, k34> f11957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private xr2 f11958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EasyPermissions f11959c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final PermissionFragment a(Activity activity) {
            pn1.g(activity, "activity");
            PermissionFragment permissionFragment = (PermissionFragment) activity.getFragmentManager().findFragmentByTag("EasyPermission:PermissionFragment");
            if (permissionFragment != null) {
                return permissionFragment;
            }
            PermissionFragment permissionFragment2 = new PermissionFragment();
            activity.getFragmentManager().beginTransaction().add(permissionFragment2, "EasyPermission:PermissionFragment").commitAllowingStateLoss();
            activity.getFragmentManager().executePendingTransactions();
            return permissionFragment2;
        }
    }

    public final void a() {
        e31<? super Boolean, k34> e31Var = this.f11957a;
        if (e31Var != null) {
            e31Var.invoke(Boolean.FALSE);
        }
    }

    public final void b(Intent intent) {
        pn1.g(intent, "intent");
        startActivityForResult(intent, 11432);
    }

    public final boolean c(String str) {
        pn1.g(str, "permission");
        if (Build.VERSION.SDK_INT >= 23 && getActivity().checkSelfPermission(str) != 0) {
            Activity activity = getActivity();
            pn1.b(activity, "activity");
            PackageManager packageManager = activity.getPackageManager();
            Activity activity2 = getActivity();
            pn1.b(activity2, "activity");
            if (!packageManager.isPermissionRevokedByPolicy(str, activity2.getPackageName())) {
                return false;
            }
        }
        return true;
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        EasyPermissions easyPermissions;
        super.onActivityResult(i, i2, intent);
        if (i == 11432 && (easyPermissions = this.f11959c) != null) {
            Activity activity = getActivity();
            pn1.b(activity, "activity");
            easyPermissions.i(activity);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EasyLog.k.b().g("PermissionFragment has destroy", new Object[0]);
    }

    @Override // android.app.Fragment
    @TargetApi(23)
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        pn1.g(strArr, "permissions");
        pn1.g(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 23742) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i3 + 1;
            if (iArr[i2] == -1) {
                arrayList.add(strArr[i3]);
            }
            i2++;
            i3 = i4;
        }
        if ((!arrayList.isEmpty()) && this.f11958b != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!shouldShowRequestPermissionRationale((String) it.next())) {
                    xr2 xr2Var = this.f11958b;
                    if (xr2Var != null) {
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array == null) {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        Activity activity = getActivity();
                        pn1.b(activity, "activity");
                        xr2Var.d((String[]) array, activity);
                        return;
                    }
                    return;
                }
            }
        }
        e31<? super Boolean, k34> e31Var = this.f11957a;
        if (e31Var != null) {
            e31Var.invoke(Boolean.valueOf(arrayList.isEmpty()));
        }
    }

    @TargetApi(23)
    public final void requestPermissions(List<String> list, e31<? super Boolean, k34> e31Var, xr2 xr2Var, EasyPermissions easyPermissions) {
        pn1.g(list, "denies");
        pn1.g(easyPermissions, AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST);
        this.f11957a = e31Var;
        this.f11958b = xr2Var;
        this.f11959c = easyPermissions;
        Object[] array = list.toArray(new String[0]);
        if (array == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        requestPermissions((String[]) array, 23742);
    }
}
