package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f4 extends j8.i implements r8.f {
    public /* synthetic */ float T;
    public final /* synthetic */ r8.c U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(r8.c cVar, h8.c cVar2) {
        super(3, cVar2);
        this.U = cVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        f4 f4Var = new f4(this.U, (h8.c) obj3);
        f4Var.T = floatValue;
        c8.a0 a0Var = c8.a0.f1343a;
        f4Var.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        this.U.g(new Float(this.T));
        return c8.a0.f1343a;
    }
}
