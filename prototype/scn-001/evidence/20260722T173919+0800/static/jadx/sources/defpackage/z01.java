package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.pdf.PdfRenderer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.ParcelFileDescriptor;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class z01 implements MethodChannel.MethodCallHandler {
    private static PluginRegistry.Registrar d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HandlerThread f28573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f28574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f28575c = new Object();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodCall f28576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f28577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ MethodChannel.Result f28578c;

        /* JADX INFO: renamed from: z01$a$a, reason: collision with other inner class name */
        class RunnableC0737a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f28579a;

            RunnableC0737a(String str) {
                this.f28579a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f28578c.success(this.f28579a);
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f28581a;

            b(String str) {
                this.f28581a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f28578c.success(this.f28581a);
            }
        }

        a(MethodCall methodCall, Handler handler, MethodChannel.Result result) {
            this.f28576a = methodCall;
            this.f28577b = handler;
            this.f28578c = result;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str = this.f28576a.method;
            str.hashCode();
            if (str.equals("getPage")) {
                this.f28577b.post(new b(z01.this.e((String) this.f28576a.argument("filePath"), ((Integer) this.f28576a.argument("pageNumber")).intValue())));
            } else if (!str.equals("getNumberOfPages")) {
                this.f28578c.notImplemented();
            } else {
                this.f28577b.post(new RunnableC0737a(z01.this.d((String) this.f28576a.argument("filePath"))));
            }
        }
    }

    private String c(Bitmap bitmap, String str, int i) {
        str.substring(str.lastIndexOf(47) + 1);
        try {
            File fileCreateTempFile = File.createTempFile(String.format("%s-%d.png", str.substring(str.lastIndexOf(46)), Integer.valueOf(i)), null, d.context().getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return fileCreateTempFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(String str) {
        try {
            return String.format("%d", Integer.valueOf(new PdfRenderer(ParcelFileDescriptor.open(new File(str), 268435456)).getPageCount()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String e(String str, int i) {
        try {
            PdfRenderer pdfRenderer = new PdfRenderer(ParcelFileDescriptor.open(new File(str), 268435456));
            int pageCount = pdfRenderer.getPageCount();
            if (i > pageCount) {
                i = pageCount;
            }
            int i2 = i - 1;
            PdfRenderer.Page pageOpenPage = pdfRenderer.openPage(i2);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) 2048.0d, (int) (2048.0d / (((double) (d.activity().getResources().getDisplayMetrics().densityDpi * pageOpenPage.getWidth())) / ((double) (d.activity().getResources().getDisplayMetrics().densityDpi * pageOpenPage.getHeight())))), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap).drawColor(-1);
            pageOpenPage.render(bitmapCreateBitmap, null, null, 1);
            try {
                return c(bitmapCreateBitmap, str, i2);
            } finally {
                pageOpenPage.close();
                pdfRenderer.close();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    public static void f(PluginRegistry.Registrar registrar) {
        MethodChannel methodChannel = new MethodChannel(registrar.messenger(), "flutter_pdf_viewer");
        d = registrar;
        methodChannel.setMethodCallHandler(new z01());
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        synchronized (this.f28575c) {
            if (this.f28574b == null) {
                HandlerThread handlerThread = new HandlerThread("flutterPdfViewer", 10);
                this.f28573a = handlerThread;
                handlerThread.start();
                this.f28574b = new Handler(this.f28573a.getLooper());
            }
        }
        this.f28574b.post(new a(methodCall, new Handler(), result));
    }
}
