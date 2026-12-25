package l5;

import android.os.Build;
import androidx.core.widget.NestedScrollView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final j f6205a;

    public k(NestedScrollView nestedScrollView) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f6205a = new i(nestedScrollView);
        } else {
            this.f6205a = new e0.g(16);
        }
    }
}
