package y1;

import a8.b1;
import d2.p1;
import h2.k1;
import v3.u;
import v3.x;
import x3.j1;
import x3.l;
import y0.d0;
import y2.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {
    public static final r a(r rVar, r8.e eVar) {
        return rVar.e(new b(eVar));
    }

    public static final v1.c b(x3.j jVar) {
        v1.f fVar;
        u1.a aVar = new u1.a();
        l.y(jVar, d.f9629a, new k1(28, new k1(27, aVar), new b1(1, aVar, u1.a.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, 0, 7)));
        d0 d0Var = new d0();
        d0 d0Var2 = aVar.f8667a;
        Object[] objArr = d0Var2.f9559a;
        int i10 = d0Var2.f9560b;
        Object obj = null;
        int i11 = 0;
        boolean z3 = true;
        v1.b bVar = null;
        while (true) {
            fVar = v1.f.f8993b;
            if (i11 >= i10) {
                break;
            }
            v1.b bVar2 = (v1.b) objArr[i11];
            if (!z3 || bVar2 != fVar) {
                if (bVar2 != fVar || bVar != fVar) {
                    if (bVar2 != fVar) {
                        d0 d0Var3 = aVar.f8668b;
                        Object[] objArr2 = d0Var3.f9559a;
                        int i12 = d0Var3.f9560b;
                        for (int i13 = 0; i13 < i12; i13++) {
                            if (((Boolean) ((r8.c) objArr2[i13]).g(bVar2)).booleanValue()) {
                            }
                        }
                    }
                    d0Var.a(bVar2);
                    z3 = false;
                    bVar = bVar2;
                }
                z3 = false;
                break;
            }
            i11++;
        }
        if (!d0Var.h()) {
            obj = d0Var.f9559a[d0Var.f9560b - 1];
        }
        if (((v1.b) obj) == fVar) {
            d0Var.k(d0Var.f9560b - 1);
        }
        m2.b bVar3 = d0Var.f9561c;
        if (bVar3 == null) {
            bVar3 = new m2.b(1, d0Var);
            d0Var.f9561c = bVar3;
        }
        return new v1.c(bVar3);
    }

    public static final r c(r8.e eVar) {
        return new e(eVar);
    }

    public static final r d(r rVar, j1 j1Var, r8.c cVar, p1 p1Var, r8.c cVar2) {
        return rVar.e(new i(j1Var, cVar, p1Var, cVar2));
    }

    public static final e3.c e(e3.c cVar, u uVar, u uVar2) {
        if (uVar.F() && uVar2.F()) {
            return g0.d.a(uVar2.t(x.h(uVar), cVar.e()), cVar.d());
        }
        return e3.c.e;
    }
}
