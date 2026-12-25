package h9;

import a9.v;
import c8.a0;
import d9.z;
import h2.z4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends j8.c implements g9.g {
    public final g9.g S;
    public final h8.h T;
    public final int U;
    public h8.h V;
    public h8.c W;

    public k(g9.g gVar, h8.h hVar) {
        super(i.P, h8.i.P);
        this.S = gVar;
        this.T = hVar;
        this.U = ((Number) hVar.n(0, new z4(6))).intValue();
    }

    @Override // j8.a, j8.d
    public final j8.d f() {
        h8.c cVar = this.W;
        if (cVar instanceof j8.d) {
            return (j8.d) cVar;
        }
        return null;
    }

    @Override // j8.c, h8.c
    public final h8.h h() {
        h8.h hVar = this.V;
        if (hVar == null) {
            return h8.i.P;
        }
        return hVar;
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        try {
            Object r4 = r(cVar, obj);
            if (r4 == i8.a.P) {
                return r4;
            }
            return a0.f1343a;
        } catch (Throwable th) {
            this.V = new h(cVar.h(), th);
            throw th;
        }
    }

    @Override // j8.a
    public final StackTraceElement n() {
        return null;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        Throwable a10 = c8.m.a(obj);
        if (a10 != null) {
            this.V = new h(h(), a10);
        }
        h8.c cVar = this.W;
        if (cVar != null) {
            cVar.q(obj);
        }
        return i8.a.P;
    }

    public final Object r(h8.c cVar, Object obj) {
        h8.h h6 = cVar.h();
        z.h(h6);
        h8.h hVar = this.V;
        if (hVar != h6) {
            if (!(hVar instanceof h)) {
                if (((Number) h6.n(0, new v(26, this))).intValue() == this.U) {
                    this.V = h6;
                } else {
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.T + ",\n\t\tbut emission happened in " + h6 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
                }
            } else {
                throw new IllegalStateException(a9.o.D("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((h) hVar).Q + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
        }
        this.W = cVar;
        r8.f fVar = m.f4504a;
        g9.g gVar = this.S;
        s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>", gVar);
        Object c10 = fVar.c(gVar, obj, this);
        if (!s8.j.b(c10, i8.a.P)) {
            this.W = null;
        }
        return c10;
    }
}
