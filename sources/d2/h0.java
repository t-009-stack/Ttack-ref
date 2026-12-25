package d2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2683a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1.w0 f2684b;

    public /* synthetic */ h0(s1.w0 w0Var, int i10) {
        this.f2683a = i10;
        this.f2684b = w0Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f2683a) {
            case 0:
                Object p5 = s1.m0.p(yVar, this.f2684b, cVar);
                if (p5 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return p5;
            default:
                Object p8 = s1.m0.p(yVar, this.f2684b, cVar);
                if (p8 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return p8;
        }
    }
}
