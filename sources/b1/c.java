package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends j8.i implements r8.c {
    public final /* synthetic */ d T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, Object obj, h8.c cVar) {
        super(1, cVar);
        this.T = dVar;
        this.U = obj;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        c cVar = new c(this.T, this.U, (h8.c) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        cVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        d dVar = this.T;
        d.b(dVar);
        Object a10 = d.a(dVar, this.U);
        dVar.f569c.Q.setValue(a10);
        dVar.e.setValue(a10);
        return c8.a0.f1343a;
    }
}
