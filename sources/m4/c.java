package m4;

import android.graphics.Typeface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends d5.b {
    public final /* synthetic */ d9.k e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f6572f;

    public c(d9.k kVar, e0 e0Var) {
        this.e = kVar;
        this.f6572f = e0Var;
    }

    @Override // d5.b
    public final void g(int i10) {
        this.e.t(new IllegalStateException("Unable to load font " + this.f6572f + " (reason=" + i10 + ')'));
    }

    @Override // d5.b
    public final void h(Typeface typeface) {
        this.e.q(typeface);
    }
}
