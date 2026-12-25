package h2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o6 implements r8.e {
    public final /* synthetic */ y2.r P;
    public final /* synthetic */ f3.o0 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ d1.u T;
    public final /* synthetic */ float U;
    public final /* synthetic */ s2.d V;

    public o6(y2.r rVar, f3.o0 o0Var, long j7, float f10, d1.u uVar, float f11, s2.d dVar) {
        this.P = rVar;
        this.Q = o0Var;
        this.R = j7;
        this.S = f10;
        this.T = uVar;
        this.U = f11;
        this.V = dVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean T = rVar.T(intValue & 1, z3);
        c8.a0 a0Var = c8.a0.f1343a;
        if (T) {
            y2.r c10 = r6.c(this.P, this.Q, r6.d(this.R, this.S, rVar), this.T, ((u4.c) rVar.k(y3.e1.f9699h)).z(this.U));
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new z(10);
                rVar.m0(Q);
            }
            y2.r b10 = f4.p.b(c10, false, (r8.c) Q);
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = n6.f4307a;
                rVar.m0(Q2);
            }
            y2.r b11 = r3.h0.b(b10, a0Var, (PointerInputEventHandler) Q2);
            v3.n0 d10 = j1.q.d(y2.c.P, true);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b11);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c11, rVar, x3.g.f9319d);
            this.V.e(rVar, 0);
            rVar.q(true);
            return a0Var;
        }
        rVar.W();
        return a0Var;
    }
}
