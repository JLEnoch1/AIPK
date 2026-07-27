package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapController;
import com.beizi.fusion.widget.ScrollClickView;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.cj;
import defpackage.bk;
import defpackage.ik;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class hk implements MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, BarcodeScanner> f21917b = new HashMap();

    public hk(Context context) {
        this.f21916a = context;
    }

    private void c(Point[] pointArr, List<Map<String, Integer>> list) {
        for (Point point : pointArr) {
            HashMap map = new HashMap();
            map.put("x", Integer.valueOf(point.x));
            map.put("y", Integer.valueOf(point.y));
            list.add(map);
        }
    }

    private void d(MethodCall methodCall) {
        String str = (String) methodCall.argument("id");
        BarcodeScanner barcodeScanner = this.f21917b.get(str);
        if (barcodeScanner == null) {
            return;
        }
        barcodeScanner.close();
        this.f21917b.remove(str);
    }

    private Map<String, Integer> e(@Nullable Rect rect) {
        HashMap map = new HashMap();
        if (rect == null) {
            return map;
        }
        map.put(ScrollClickView.DIR_LEFT, Integer.valueOf(rect.left));
        map.put(ScrollClickView.DIR_RIGHT, Integer.valueOf(rect.right));
        map.put("top", Integer.valueOf(rect.top));
        map.put("bottom", Integer.valueOf(rect.bottom));
        return map;
    }

    private void f(MethodCall methodCall, final MethodChannel.Result result) {
        kl1 kl1VarA = ll1.a((Map) methodCall.argument("imageData"), this.f21916a, result);
        if (kl1VarA == null) {
            return;
        }
        String str = (String) methodCall.argument("id");
        BarcodeScanner barcodeScannerG = this.f21917b.get(str);
        if (barcodeScannerG == null) {
            barcodeScannerG = g(methodCall);
            this.f21917b.put(str, barcodeScannerG);
        }
        barcodeScannerG.j(kl1VarA).f(new bn2() { // from class: fk
            @Override // defpackage.bn2
            public final void onSuccess(Object obj) {
                this.f20851a.h(result, (List) obj);
            }
        }).d(new lm2() { // from class: gk
            @Override // defpackage.lm2
            public final void onFailure(Exception exc) {
                hk.i(result, exc);
            }
        });
    }

    private BarcodeScanner g(MethodCall methodCall) {
        ik ikVarA;
        List list = (List) methodCall.argument("formats");
        if (list.size() > 1) {
            int[] iArr = new int[list.size()];
            for (int i = 1; i < list.size(); i++) {
                iArr[i] = ((Integer) list.get(i)).intValue();
            }
            ikVarA = new ik.a().b(((Integer) list.get(0)).intValue(), iArr).a();
        } else {
            ikVarA = new ik.a().b(((Integer) list.get(0)).intValue(), new int[0]).a();
        }
        return jk.a(ikVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(MethodChannel.Result result, List list) {
        hk hkVar = this;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bk bkVar = (bk) it.next();
            HashMap map = new HashMap();
            int iO = bkVar.o();
            map.put("type", Integer.valueOf(iO));
            map.put("format", Integer.valueOf(bkVar.h()));
            map.put("rawValue", bkVar.l());
            map.put("rawBytes", bkVar.k());
            map.put("displayValue", bkVar.e());
            map.put("rect", hkVar.e(bkVar.a()));
            Point[] pointArrD = bkVar.d();
            ArrayList arrayList2 = new ArrayList();
            hkVar.c(pointArrD, arrayList2);
            map.put("points", arrayList2);
            if (iO == 1) {
                map.put("firstName", bkVar.c().c().a());
                map.put("lastName", bkVar.c().c().c());
                map.put("formattedName", bkVar.c().c().b());
                map.put("organization", bkVar.c().d());
                ArrayList arrayList3 = new ArrayList();
                for (bk.a aVar : bkVar.c().a()) {
                    HashMap map2 = new HashMap();
                    map2.put("addressType", Integer.valueOf(aVar.getType()));
                    ArrayList arrayList4 = new ArrayList();
                    Collections.addAll(arrayList4, aVar.a());
                    map2.put("addressLines", arrayList4);
                    arrayList3.add(map2);
                }
                map.put("addresses", arrayList3);
                ArrayList arrayList5 = new ArrayList();
                for (bk.i iVar : bkVar.c().e()) {
                    HashMap map3 = new HashMap();
                    map3.put("number", iVar.a());
                    map3.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Integer.valueOf(iVar.getType()));
                    arrayList5.add(map3);
                }
                map.put("phones", arrayList5);
                ArrayList arrayList6 = new ArrayList();
                for (bk.f fVar : bkVar.c().b()) {
                    HashMap map4 = new HashMap();
                    map4.put("address", fVar.a());
                    map4.put(AgooConstants.MESSAGE_BODY, fVar.b());
                    map4.put("subject", fVar.c());
                    map4.put("emailType", Integer.valueOf(fVar.getType()));
                    arrayList6.add(map4);
                }
                map.put("emails", arrayList6);
                map.put("urls", new ArrayList(bkVar.c().f()));
            } else if (iO == 2) {
                map.put("address", bkVar.g().a());
                map.put(AgooConstants.MESSAGE_BODY, bkVar.g().b());
                map.put("subject", bkVar.g().c());
                map.put("emailType", Integer.valueOf(bkVar.g().getType()));
            } else if (iO == 4) {
                map.put("number", bkVar.j().a());
                map.put(HiAnalyticsConstant.HaKey.BI_KEY_PHONETYPE, Integer.valueOf(bkVar.j().getType()));
            } else if (iO != 6) {
                switch (iO) {
                    case 8:
                        map.put("title", bkVar.n().a());
                        map.put("url", bkVar.n().b());
                        break;
                    case 9:
                        map.put("ssid", bkVar.p().c());
                        map.put("password", bkVar.p().b());
                        map.put("encryption", Integer.valueOf(bkVar.p().a()));
                        break;
                    case 10:
                        map.put("latitude", Double.valueOf(bkVar.i().a()));
                        map.put("longitude", Double.valueOf(bkVar.i().b()));
                        break;
                    case 11:
                        map.put("description", bkVar.b().a());
                        map.put(MapController.LOCATION_LAYER_TAG, bkVar.b().c());
                        map.put("status", bkVar.b().f());
                        map.put("summary", bkVar.b().g());
                        map.put("organizer", bkVar.b().d());
                        map.put(cj.r, bkVar.b().e().a());
                        map.put(cj.s, bkVar.b().b().a());
                        break;
                    case 12:
                        map.put("addressCity", bkVar.f().a());
                        map.put("addressState", bkVar.f().b());
                        map.put("addressZip", bkVar.f().d());
                        map.put("addressStreet", bkVar.f().c());
                        map.put("issueDate", bkVar.f().i());
                        map.put("birthDate", bkVar.f().e());
                        map.put("expiryDate", bkVar.f().f());
                        map.put("gender", bkVar.f().h());
                        map.put("licenseNumber", bkVar.f().l());
                        map.put("firstName", bkVar.f().g());
                        map.put("lastName", bkVar.f().k());
                        map.put(bt.O, bkVar.f().j());
                        break;
                }
            } else {
                map.put("message", bkVar.m().a());
                map.put("number", bkVar.m().b());
            }
            arrayList.add(map);
            hkVar = this;
        }
        result.success(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(MethodChannel.Result result, Exception exc) {
        result.error("BarcodeDetectorError", exc.toString(), null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        String str = methodCall.method;
        str.hashCode();
        if (str.equals("vision#startBarcodeScanner")) {
            f(methodCall, result);
        } else if (!str.equals("vision#closeBarcodeScanner")) {
            result.notImplemented();
        } else {
            d(methodCall);
            result.success(null);
        }
    }
}
