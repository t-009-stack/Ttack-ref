package f0;

import android.util.Size;
import android.view.Surface;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends w0 {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f3199o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final Object f3200p;

    public h1(Surface surface, Size size, int i10) {
        super(size, i10);
        this.f3200p = surface;
    }

    @Override // f0.w0
    public final q6.a f() {
        switch (this.f3199o) {
            case 0:
                return i0.i.c((Surface) this.f3200p);
            default:
                return ((z.n1) this.f3200p).f10505f;
        }
    }

    public h1(Surface surface) {
        super(w0.f3295k, 0);
        this.f3200p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(z.n1 n1Var, Size size) {
        super(size, 34);
        this.f3200p = n1Var;
    }
}
