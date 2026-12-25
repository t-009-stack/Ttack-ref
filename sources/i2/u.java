package i2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h2.j8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4624a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j8 f4625b;

    public /* synthetic */ u(j8 j8Var, int i10) {
        this.f4624a = i10;
        this.f4625b = j8Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f4624a) {
            case 0:
                Object f10 = d9.z.f(new t(yVar, this.f4625b, null, 0), cVar);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
            default:
                Object f11 = d9.z.f(new t(yVar, this.f4625b, null, 1), cVar);
                if (f11 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f11;
        }
    }
}
