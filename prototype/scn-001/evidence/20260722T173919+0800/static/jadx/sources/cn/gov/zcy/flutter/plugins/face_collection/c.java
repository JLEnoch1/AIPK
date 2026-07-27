package cn.gov.zcy.flutter.plugins.face_collection;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.baidu.idl.face.platform.utils.DensityUtils;

/* JADX INFO: loaded from: classes.dex */
public class c extends Dialog implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f2549b;

    public interface a {
        void a();

        void b();
    }

    public c(@NonNull Context context) {
        super(context, R.style.DefaultDialog);
        this.f2548a = context;
    }

    private void a() {
        View viewInflate = LayoutInflater.from(this.f2548a).inflate(R.layout.dialog_time_out, (ViewGroup) null);
        setContentView(viewInflate);
        Window window = getWindow();
        window.setGravity(1);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = DensityUtils.dip2px(getContext(), DensityUtils.px2dip(getContext(), DensityUtils.getDisplayWidth(getContext())) - 40);
        attributes.height = -2;
        window.setAttributes(attributes);
        ((Button) viewInflate.findViewById(R.id.btn_dialog_recollect)).setOnClickListener(this);
        ((Button) viewInflate.findViewById(R.id.btn_dialog_return)).setOnClickListener(this);
    }

    public void b(a aVar) {
        this.f2549b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        if (id == R.id.btn_dialog_recollect) {
            a aVar2 = this.f2549b;
            if (aVar2 != null) {
                aVar2.a();
                return;
            }
            return;
        }
        if (id != R.id.btn_dialog_return || (aVar = this.f2549b) == null) {
            return;
        }
        aVar.b();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
    }
}
