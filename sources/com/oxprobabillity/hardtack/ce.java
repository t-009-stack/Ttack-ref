package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ce extends j8.i implements r8.e {
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ y7.g V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(long j7, long j9, y7.g gVar, boolean z3, h8.c cVar) {
        super(2, cVar);
        this.T = j7;
        this.U = j9;
        this.V = gVar;
        this.W = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        ce ceVar = (ce) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        ceVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new ce(this.T, this.U, this.V, this.W, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        sd sdVar;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        if (de.r(this.V, this.W)) {
            fe feVar = fe.f1630a;
            sd k10 = fe.k();
            if (k10 != null) {
                sdVar = sd.a(k10, this.T, this.U, null, 19);
            } else {
                sdVar = null;
            }
            fe.B(sdVar);
            x5.U();
        }
        return c8.a0.f1343a;
    }
}
