package h2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.oxprobabillity.hardtack.jp;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4141a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f4142b;

    public /* synthetic */ g0(i0 i0Var, int i10) {
        this.f4141a = i10;
        this.f4142b = i0Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f4141a) {
            case 0:
                i0 i0Var = this.f4142b;
                Object f10 = f1.h0.f(yVar, new jp(7, i0Var), new a9.v(22, i0Var), cVar, 5);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
            default:
                i0 i0Var2 = this.f4142b;
                Object e = f1.a3.e(yVar, null, new h0(i0Var2, null, 0), new a8.m(29, i0Var2), cVar, 3);
                if (e != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return e;
        }
    }
}
