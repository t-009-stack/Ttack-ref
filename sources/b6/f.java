package b6;

import b.b0;
import b.y;
import b1.e2;
import g9.d0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public e2 f834a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f835b;

    public final void a() {
        e2 e2Var = this.f834a;
        if (e2Var != null) {
            if (!this.f835b) {
                e2Var.h(this, null);
            }
            g gVar = (g) e2Var.Q;
            y yVar = (y) e2Var.P;
            gVar.getClass();
            if (equals(gVar.f842h) && -1 == gVar.f841g) {
                d dVar = gVar.f840f;
                if (dVar == null) {
                    dVar = gVar.c(-1);
                }
                gVar.f840f = null;
                gVar.f841g = 0;
                gVar.f842h = null;
                if (dVar == null) {
                    ((b0) yVar.Q).f522a.run();
                } else {
                    dVar.b();
                }
                d0 d0Var = gVar.f836a;
                d0Var.getClass();
                d0Var.h(null, h.f849x);
            }
            this.f835b = false;
            return;
        }
        throw new IllegalStateException("This input is not added to any dispatcher.");
    }

    public void b(boolean z3) {
    }
}
