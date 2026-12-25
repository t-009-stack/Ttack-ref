package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class pc extends j8.i implements r8.e {
    public final /* synthetic */ rc T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;
    public final /* synthetic */ f9.q W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc(rc rcVar, String str, int i10, f9.q qVar, h8.c cVar) {
        super(2, cVar);
        this.T = rcVar;
        this.U = str;
        this.V = i10;
        this.W = qVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        pc pcVar = (pc) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        pcVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new pc(this.T, this.U, this.V, this.W, cVar);
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object, com.oxprobabillity.hardtack.ap] */
    @Override // j8.a
    public final Object o(Object obj) {
        int i10;
        f9.p pVar;
        bj bjVar;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        ?? obj2 = new Object();
        obj2.f1459a = new byte[0];
        if (this.T.f2108b != 0 && !this.T.f2110d) {
            i10 = LlamaNative.INSTANCE.generate(this.T.f2108b, a9.u.I(this.U), this.V, 0.1f, new oc(obj2, this.W, this.T));
        } else {
            i10 = 0;
        }
        if (i10 != 1) {
            pVar = (f9.p) this.W;
            pVar.getClass();
            if (i10 != 2) {
                pVar.m0(null);
                return c8.a0.f1343a;
            }
            bjVar = new bj(e9.F1("The AI stopped by itself. Ask again.", new Object[0], null, null, 28));
        } else {
            pVar = (f9.p) this.W;
            pVar.getClass();
            bjVar = new bj(e9.F1("That is too long for this AI. Make it shorter.", new Object[0], null, null, 28));
        }
        pVar.m0(bjVar);
        return c8.a0.f1343a;
    }
}
