package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final q f7777c = new v0(r.f7782a);

    @Override // q9.a
    public final int h(Object obj) {
        double[] dArr = (double[]) obj;
        s8.j.f("<this>", dArr);
        return dArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        p pVar = (p) obj;
        s8.j.f("builder", pVar);
        double m10 = aVar.m(this.f7805b, i10);
        pVar.b(pVar.d() + 1);
        double[] dArr = pVar.f7772a;
        int i11 = pVar.f7773b;
        pVar.f7773b = i11 + 1;
        dArr[i11] = m10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, q9.p] */
    @Override // q9.a
    public final Object k(Object obj) {
        double[] dArr = (double[]) obj;
        s8.j.f("<this>", dArr);
        ?? obj2 = new Object();
        obj2.f7772a = dArr;
        obj2.f7773b = dArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new double[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        double[] dArr = (double[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", dArr);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.g(this.f7805b, i11, dArr[i11]);
        }
    }
}
