package r3;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7891a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7892b;

    /* renamed from: c, reason: collision with root package name */
    public final PointerInputEventHandler f7893c;

    public g0(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler, int i10) {
        obj2 = (i10 & 2) != 0 ? null : obj2;
        this.f7891a = obj;
        this.f7892b = obj2;
        this.f7893c = pointerInputEventHandler;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g0) {
                g0 g0Var = (g0) obj;
                if (s8.j.b(this.f7891a, g0Var.f7891a) && s8.j.b(this.f7892b, g0Var.f7892b) && this.f7893c == g0Var.f7893c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new l0(this.f7891a, this.f7892b, this.f7893c);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        l0 l0Var = (l0) qVar;
        Object obj = l0Var.f7916d0;
        Object obj2 = this.f7891a;
        boolean z3 = true;
        boolean z10 = !s8.j.b(obj, obj2);
        l0Var.f7916d0 = obj2;
        Object obj3 = l0Var.f7917e0;
        Object obj4 = this.f7892b;
        if (!s8.j.b(obj3, obj4)) {
            z10 = true;
        }
        l0Var.f7917e0 = obj4;
        Class<?> cls = l0Var.f7918f0.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.f7893c;
        if (cls == pointerInputEventHandler.getClass()) {
            z3 = z10;
        }
        if (z3) {
            l0Var.Q0();
        }
        l0Var.f7918f0 = pointerInputEventHandler;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        Object obj = this.f7891a;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Object obj2 = this.f7892b;
        if (obj2 != null) {
            i11 = obj2.hashCode();
        }
        return this.f7893c.hashCode() + ((i12 + i11) * 961);
    }
}
