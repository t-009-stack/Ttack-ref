package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e0 f7721c = new v0(f0.f7724a);

    @Override // q9.a
    public final int h(Object obj) {
        int[] iArr = (int[]) obj;
        s8.j.f("<this>", iArr);
        return iArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        d0 d0Var = (d0) obj;
        s8.j.f("builder", d0Var);
        int z3 = aVar.z(this.f7805b, i10);
        d0Var.b(d0Var.d() + 1);
        int[] iArr = d0Var.f7715a;
        int i11 = d0Var.f7716b;
        d0Var.f7716b = i11 + 1;
        iArr[i11] = z3;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [q9.d0, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        int[] iArr = (int[]) obj;
        s8.j.f("<this>", iArr);
        ?? obj2 = new Object();
        obj2.f7715a = iArr;
        obj2.f7716b = iArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new int[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        int[] iArr = (int[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", iArr);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.m(i11, iArr[i11], this.f7805b);
        }
    }
}
