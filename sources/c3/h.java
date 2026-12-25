package c3;

import f3.o0;
import f3.y;
import f3.z;
import v3.t0;
import y2.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {
    public static final r a(r rVar, o0 o0Var) {
        return y.p(rVar, 0.0f, 0.0f, 0.0f, 0.0f, o0Var, 518143);
    }

    public static final r b(r rVar) {
        return y.p(rVar, 0.0f, 0.0f, 0.0f, 0.0f, null, 520191);
    }

    public static final r c(r rVar, r8.c cVar) {
        return rVar.e(new f(cVar));
    }

    public static final r d(r rVar, r8.c cVar) {
        return rVar.e(new i(cVar));
    }

    public static final r e(r rVar, r8.c cVar) {
        return rVar.e(new j(cVar));
    }

    public static r f(r rVar, j3.b bVar, y2.e eVar, t0 t0Var, float f10, f3.m mVar, int i10) {
        if ((i10 & 4) != 0) {
            eVar = y2.c.T;
        }
        y2.e eVar2 = eVar;
        if ((i10 & 16) != 0) {
            f10 = 1.0f;
        }
        return rVar.e(new m(bVar, eVar2, t0Var, f10, mVar));
    }

    public static final r g(r rVar, float f10) {
        if (f10 == 0.0f) {
            return rVar;
        }
        return y.p(rVar, 0.0f, 0.0f, 0.0f, f10, null, 524031);
    }

    public static final r h(r rVar, float f10, float f11) {
        if (f10 == 1.0f && f11 == 1.0f) {
            return rVar;
        }
        return y.p(rVar, f10, f11, 0.0f, 0.0f, null, 524284);
    }

    public static r i(r rVar, float f10, o0 o0Var) {
        boolean z3;
        if (u4.f.a(f10, 0) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j7 = z.f3603a;
        if (u4.f.a(f10, 0) <= 0 && !z3) {
            return rVar;
        }
        return rVar.e(new o(f10, o0Var, z3, j7, j7));
    }
}
