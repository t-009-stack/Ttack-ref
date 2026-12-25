package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final k0 f7750c = new v0(l0.f7754a);

    @Override // q9.a
    public final int h(Object obj) {
        long[] jArr = (long[]) obj;
        s8.j.f("<this>", jArr);
        return jArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        j0 j0Var = (j0) obj;
        s8.j.f("builder", j0Var);
        long d10 = aVar.d(this.f7805b, i10);
        j0Var.b(j0Var.d() + 1);
        long[] jArr = j0Var.f7746a;
        int i11 = j0Var.f7747b;
        j0Var.f7747b = i11 + 1;
        jArr[i11] = d10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, q9.j0] */
    @Override // q9.a
    public final Object k(Object obj) {
        long[] jArr = (long[]) obj;
        s8.j.f("<this>", jArr);
        ?? obj2 = new Object();
        obj2.f7746a = jArr;
        obj2.f7747b = jArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new long[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        long[] jArr = (long[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", jArr);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.o(this.f7805b, i11, jArr[i11]);
        }
    }
}
