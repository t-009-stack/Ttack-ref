package s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ s(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                b0 b0Var = (b0) this.R;
                boolean z3 = this.Q;
                b0Var.v0 = z3;
                if (z3) {
                    if (b0Var.A0 == 4 || b0Var.A0 == 5) {
                        b0Var.K(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                y.c cVar = (y.c) this.R;
                boolean z10 = this.Q;
                if (cVar.f9538a != z10) {
                    cVar.f9538a = z10;
                    if (z10) {
                        if (cVar.f9539b) {
                            l lVar = cVar.f9540c;
                            lVar.getClass();
                            i0.i.d(f2.a.o(new b.y(8, lVar))).a(new t0.c(4, cVar), cVar.f9541d);
                            cVar.f9539b = false;
                            return;
                        }
                        return;
                    }
                    a7.q qVar = new a7.q("The camera control has became inactive.", 4);
                    z4.i iVar = cVar.f9543g;
                    if (iVar != null) {
                        iVar.b(qVar);
                        cVar.f9543g = null;
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
