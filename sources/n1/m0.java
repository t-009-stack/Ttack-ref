package n1;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6762a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f6763b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f6764c;

    public m0(o0 o0Var, int i10) {
        this.f6764c = o0Var;
        this.f6762a = i10;
    }

    public final void a(int i10) {
        o0 o0Var = this.f6764c;
        k2.t0 t0Var = o0Var.f6770c;
        if (t0Var == null) {
            return;
        }
        this.f6763b.add(new b1(t0Var, i10, o0Var.f6769b, null));
    }
}
