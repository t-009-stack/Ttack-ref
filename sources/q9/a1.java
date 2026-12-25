package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a1 f7704c = new v0(b1.f7706a);

    @Override // q9.a
    public final int h(Object obj) {
        short[] sArr = (short[]) obj;
        s8.j.f("<this>", sArr);
        return sArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        z0 z0Var = (z0) obj;
        s8.j.f("builder", z0Var);
        short s10 = aVar.s(this.f7805b, i10);
        z0Var.b(z0Var.d() + 1);
        short[] sArr = z0Var.f7817a;
        int i11 = z0Var.f7818b;
        z0Var.f7818b = i11 + 1;
        sArr[i11] = s10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, q9.z0] */
    @Override // q9.a
    public final Object k(Object obj) {
        short[] sArr = (short[]) obj;
        s8.j.f("<this>", sArr);
        ?? obj2 = new Object();
        obj2.f7817a = sArr;
        obj2.f7818b = sArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new short[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        short[] sArr = (short[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", sArr);
        for (int i11 = 0; i11 < i10; i11++) {
            short s10 = sArr[i11];
            u0 u0Var = this.f7805b;
            s8.j.f("descriptor", u0Var);
            oVar.h(u0Var, i11);
            oVar.t(s10);
        }
    }
}
