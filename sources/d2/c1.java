package d2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.oxprobabillity.hardtack.qd;
import f1.b3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2648a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2649b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2650c;

    public /* synthetic */ c1(int i10, Object obj, Object obj2) {
        this.f2648a = i10;
        this.f2649b = obj;
        this.f2650c = obj2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(r3.y yVar, h8.c cVar) {
        switch (this.f2648a) {
            case 0:
                Object f10 = b3.f(yVar, new a8.d((d1) this.f2649b, (b0) this.f2650c, null, 2), cVar);
                if (f10 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f10;
            default:
                Object f11 = d9.z.f(new qd(yVar, (s1.w0) this.f2649b, (v1) this.f2650c, null, 1), cVar);
                if (f11 != i8.a.P) {
                    return c8.a0.f1343a;
                }
                return f11;
        }
    }
}
