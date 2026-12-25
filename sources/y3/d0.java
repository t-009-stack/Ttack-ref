package y3;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f9686a = new Object();

    public final void a(View view, r3.r rVar) {
        PointerIcon systemIcon;
        Context context = view.getContext();
        if (rVar instanceof r3.a) {
            systemIcon = PointerIcon.getSystemIcon(context, ((r3.a) rVar).f7870b);
        } else {
            systemIcon = PointerIcon.getSystemIcon(context, 1000);
        }
        if (!s8.j.b(view.getPointerIcon(), systemIcon)) {
            view.setPointerIcon(systemIcon);
        }
    }
}
