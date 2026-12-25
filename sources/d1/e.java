package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ f U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(f fVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = fVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                e eVar = (e) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                eVar.o(a0Var);
                return a0Var;
            default:
                e eVar2 = (e) m(cVar, xVar);
                c8.a0 a0Var2 = c8.a0.f1343a;
                eVar2.o(a0Var2);
                return a0Var2;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new e(this.U, cVar, 0);
            default:
                return new e(this.U, cVar, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [h1.h, java.lang.Object] */
    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        h8.c cVar = null;
        f fVar = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                if (fVar.f2494r0 == null) {
                    ?? obj2 = new Object();
                    h1.k kVar = fVar.f2482f0;
                    if (kVar != null) {
                        d9.z.r(fVar.C0(), null, null, new b2.c(kVar, (Object) obj2, cVar, 15), 3);
                    }
                    fVar.f2494r0 = obj2;
                }
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                h1.h hVar = fVar.f2494r0;
                if (hVar != null) {
                    h1.i iVar = new h1.i(hVar);
                    h1.k kVar2 = fVar.f2482f0;
                    if (kVar2 != null) {
                        d9.z.r(fVar.C0(), null, null, new b2.c(kVar2, iVar, cVar, 16), 3);
                    }
                    fVar.f2494r0 = null;
                }
                return a0Var;
        }
    }
}
