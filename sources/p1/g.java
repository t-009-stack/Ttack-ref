package p1;

import a8.e1;
import c8.a0;
import com.oxprobabillity.hardtack.ee;
import d9.z;
import f1.i;
import v3.u;
import x3.c1;
import x3.l;
import x3.v;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends q implements c4.a, v {

    /* renamed from: d0, reason: collision with root package name */
    public i f7538d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f7539e0;

    public static final e3.c O0(g gVar, c1 c1Var, c3.b bVar) {
        e3.c cVar;
        if (gVar.f9666c0 && gVar.f7539e0) {
            c1 u10 = l.u(gVar);
            if (!c1Var.X0().f9666c0) {
                c1Var = null;
            }
            if (c1Var != null && (cVar = (e3.c) bVar.a()) != null) {
                return cVar.j(u10.K(c1Var, false).e());
            }
        }
        return null;
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // c4.a
    public final Object q(c1 c1Var, c3.b bVar, j8.c cVar) {
        Object f10 = z.f(new ee(this, c1Var, bVar, new e1(this, c1Var, bVar, 20), (h8.c) null, 3), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return a0.f1343a;
    }

    @Override // x3.v
    public final void w0(u uVar) {
        this.f7539e0 = true;
    }
}
