package y3;

import android.content.ClipboardManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final i f9741a;

    public h(i iVar) {
        this.f9741a = iVar;
    }

    public final void a(y0 y0Var) {
        ClipboardManager clipboardManager = this.f9741a.f9742a;
        if (y0Var == null) {
            clipboardManager.clearPrimaryClip();
        } else {
            clipboardManager.setPrimaryClip(y0Var.f9854a);
        }
    }
}
