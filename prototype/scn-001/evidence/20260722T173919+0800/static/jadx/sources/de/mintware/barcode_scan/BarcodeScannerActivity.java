package de.mintware.barcode_scan;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.WindowManager;
import com.baidu.platform.comapi.map.MapController;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.zxing.BarcodeFormat;
import defpackage.ce0;
import defpackage.d23;
import defpackage.e23;
import defpackage.g83;
import defpackage.k14;
import defpackage.pn1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import me.dm7.barcodescanner.zxing.ZXingScannerView;

/* JADX INFO: loaded from: classes5.dex */
public final class BarcodeScannerActivity extends Activity implements ZXingScannerView.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f20106c = new a(null);
    private static final Map<Protos$BarcodeFormat, BarcodeFormat> d = b0.k(k14.a(Protos$BarcodeFormat.aztec, BarcodeFormat.AZTEC), k14.a(Protos$BarcodeFormat.code39, BarcodeFormat.CODE_39), k14.a(Protos$BarcodeFormat.code93, BarcodeFormat.CODE_93), k14.a(Protos$BarcodeFormat.code128, BarcodeFormat.CODE_128), k14.a(Protos$BarcodeFormat.dataMatrix, BarcodeFormat.DATA_MATRIX), k14.a(Protos$BarcodeFormat.ean8, BarcodeFormat.EAN_8), k14.a(Protos$BarcodeFormat.ean13, BarcodeFormat.EAN_13), k14.a(Protos$BarcodeFormat.interleaved2of5, BarcodeFormat.ITF), k14.a(Protos$BarcodeFormat.pdf417, BarcodeFormat.PDF_417), k14.a(Protos$BarcodeFormat.qr, BarcodeFormat.QR_CODE), k14.a(Protos$BarcodeFormat.upce, BarcodeFormat.UPC_E));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d23 f20107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ZXingScannerView f20108b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public BarcodeScannerActivity() {
        setTitle("");
    }

    private final List<BarcodeFormat> b() {
        ArrayList arrayList = new ArrayList();
        d23 d23Var = this.f20107a;
        if (d23Var == null) {
            pn1.x("config");
            d23Var = null;
        }
        List<Protos$BarcodeFormat> listS = d23Var.S();
        pn1.e(listS, "this.config.restrictFormatList");
        for (Protos$BarcodeFormat protos$BarcodeFormat : CollectionsKt___CollectionsKt.J(listS)) {
            Map<Protos$BarcodeFormat, BarcodeFormat> map = d;
            if (map.containsKey(protos$BarcodeFormat)) {
                arrayList.add(b0.i(map, protos$BarcodeFormat));
            } else {
                System.out.print((Object) "Unrecognized");
            }
        }
        return arrayList;
    }

    private final void c() {
        if (this.f20108b != null) {
            return;
        }
        ZXingAutofocusScannerView zXingAutofocusScannerView = new ZXingAutofocusScannerView(this);
        d23 d23Var = this.f20107a;
        d23 d23Var2 = null;
        if (d23Var == null) {
            pn1.x("config");
            d23Var = null;
        }
        zXingAutofocusScannerView.setAutoFocus(d23Var.P().N());
        List<BarcodeFormat> listB = b();
        if (!listB.isEmpty()) {
            zXingAutofocusScannerView.setFormats(listB);
        }
        d23 d23Var3 = this.f20107a;
        if (d23Var3 == null) {
            pn1.x("config");
            d23Var3 = null;
        }
        zXingAutofocusScannerView.setAspectTolerance((float) d23Var3.P().L());
        d23 d23Var4 = this.f20107a;
        if (d23Var4 == null) {
            pn1.x("config");
            d23Var4 = null;
        }
        if (d23Var4.Q()) {
            d23 d23Var5 = this.f20107a;
            if (d23Var5 == null) {
                pn1.x("config");
            } else {
                d23Var2 = d23Var5;
            }
            zXingAutofocusScannerView.setFlash(d23Var2.Q());
            invalidateOptionsMenu();
        }
        this.f20108b = zXingAutofocusScannerView;
        setContentView(zXingAutofocusScannerView);
    }

    @Override // me.dm7.barcodescanner.zxing.ZXingScannerView.b
    public void a(g83 g83Var) {
        Intent intent = new Intent();
        setRequestedOrientation(-1);
        e23.a aVarN = e23.N();
        if (g83Var == null) {
            aVarN.A(Protos$BarcodeFormat.unknown);
            aVarN.C("No data was scanned");
            aVarN.D(Protos$ResultType.Error);
        } else {
            Map<Protos$BarcodeFormat, BarcodeFormat> map = d;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Protos$BarcodeFormat, BarcodeFormat> entry : map.entrySet()) {
                if (entry.getValue() == g83Var.b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Protos$BarcodeFormat protos$BarcodeFormat = (Protos$BarcodeFormat) CollectionsKt___CollectionsKt.N(linkedHashMap.keySet());
            if (protos$BarcodeFormat == null) {
                protos$BarcodeFormat = Protos$BarcodeFormat.unknown;
            }
            String string = protos$BarcodeFormat == Protos$BarcodeFormat.unknown ? g83Var.b().toString() : "";
            aVarN.A(protos$BarcodeFormat);
            aVarN.B(string);
            aVarN.C(g83Var.g());
            aVarN.D(Protos$ResultType.Barcode);
        }
        intent.putExtra("scan_result", aVarN.build().c());
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws InvalidProtocolBufferException {
        super.onCreate(bundle);
        Object systemService = getSystemService("window");
        pn1.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        setRequestedOrientation(rotation != 0 ? rotation != 1 ? rotation != 2 ? 8 : 9 : 0 : 1);
        Bundle extras = getIntent().getExtras();
        pn1.c(extras);
        d23 d23VarZ = d23.Z(extras.getByteArray("config"));
        pn1.e(d23VarZ, "parseFrom(intent.extras!…tByteArray(EXTRA_CONFIG))");
        this.f20107a = d23VarZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onCreateOptionsMenu(android.view.Menu r7) {
        /*
            r6 = this;
            java.lang.String r0 = "menu"
            defpackage.pn1.f(r7, r0)
            d23 r0 = r6.f20107a
            r1 = 0
            java.lang.String r2 = "config"
            if (r0 != 0) goto L10
            defpackage.pn1.x(r2)
            r0 = r1
        L10:
            java.util.Map r0 = r0.U()
            java.lang.String r3 = "flash_on"
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
            me.dm7.barcodescanner.zxing.ZXingScannerView r3 = r6.f20108b
            r4 = 0
            if (r3 == 0) goto L29
            boolean r3 = r3.getFlash()
            r5 = 1
            if (r3 != r5) goto L29
            goto L2a
        L29:
            r5 = 0
        L2a:
            if (r5 == 0) goto L40
            d23 r0 = r6.f20107a
            if (r0 != 0) goto L34
            defpackage.pn1.x(r2)
            r0 = r1
        L34:
            java.util.Map r0 = r0.U()
            java.lang.String r3 = "flash_off"
            java.lang.Object r0 = r0.get(r3)
            java.lang.String r0 = (java.lang.String) r0
        L40:
            r3 = 200(0xc8, float:2.8E-43)
            android.view.MenuItem r0 = r7.add(r4, r3, r4, r0)
            r3 = 2
            r0.setShowAsAction(r3)
            d23 r0 = r6.f20107a
            if (r0 != 0) goto L52
            defpackage.pn1.x(r2)
            goto L53
        L52:
            r1 = r0
        L53:
            java.util.Map r0 = r1.U()
            java.lang.String r1 = "cancel"
            java.lang.Object r0 = r0.get(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 300(0x12c, float:4.2E-43)
            android.view.MenuItem r0 = r7.add(r4, r1, r4, r0)
            r0.setShowAsAction(r3)
            boolean r7 = super.onCreateOptionsMenu(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: de.mintware.barcode_scan.BarcodeScannerActivity.onCreateOptionsMenu(android.view.Menu):boolean");
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        pn1.f(menuItem, MapController.ITEM_LAYER_TAG);
        if (menuItem.getItemId() == 200) {
            ZXingScannerView zXingScannerView = this.f20108b;
            if (zXingScannerView != null) {
                zXingScannerView.i();
            }
            invalidateOptionsMenu();
            return true;
        }
        if (menuItem.getItemId() != 300) {
            return super.onOptionsItemSelected(menuItem);
        }
        setResult(0);
        finish();
        return true;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        ZXingScannerView zXingScannerView = this.f20108b;
        if (zXingScannerView != null) {
            zXingScannerView.g();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        c();
        ZXingScannerView zXingScannerView = this.f20108b;
        if (zXingScannerView != null) {
            zXingScannerView.setResultHandler(this);
        }
        d23 d23Var = this.f20107a;
        d23 d23Var2 = null;
        if (d23Var == null) {
            pn1.x("config");
            d23Var = null;
        }
        if (d23Var.V() <= -1) {
            ZXingScannerView zXingScannerView2 = this.f20108b;
            if (zXingScannerView2 != null) {
                zXingScannerView2.e();
                return;
            }
            return;
        }
        ZXingScannerView zXingScannerView3 = this.f20108b;
        if (zXingScannerView3 != null) {
            d23 d23Var3 = this.f20107a;
            if (d23Var3 == null) {
                pn1.x("config");
            } else {
                d23Var2 = d23Var3;
            }
            zXingScannerView3.f(d23Var2.V());
        }
    }
}
