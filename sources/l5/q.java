package l5;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public y0 f6225a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6226b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f6227c;

    public q(View view, g gVar) {
        this.f6226b = view;
        this.f6227c = gVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        y0 c10 = y0.c(view, windowInsets);
        int i10 = Build.VERSION.SDK_INT;
        g gVar = this.f6227c;
        if (i10 < 30) {
            r.a(windowInsets, this.f6226b);
            if (c10.equals(this.f6225a)) {
                return gVar.h(view, c10).b();
            }
        }
        this.f6225a = c10;
        y0 h6 = gVar.h(view, c10);
        if (i10 >= 30) {
            return h6.b();
        }
        WeakHashMap weakHashMap = w.f6235a;
        p.a(view);
        return h6.b();
    }
}
