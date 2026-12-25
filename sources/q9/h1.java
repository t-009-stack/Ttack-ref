package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final h1 f7739c = new v0(i1.f7742a);

    @Override // q9.a
    public final int h(Object obj) {
        int[] iArr = ((c8.u) obj).P;
        s8.j.f("$this$collectionSize", iArr);
        return iArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        g1 g1Var = (g1) obj;
        s8.j.f("builder", g1Var);
        int o10 = aVar.e(this.f7805b, i10).o();
        g1Var.b(g1Var.d() + 1);
        int[] iArr = g1Var.f7732a;
        int i11 = g1Var.f7733b;
        g1Var.f7733b = i11 + 1;
        iArr[i11] = o10;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [q9.g1, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        int[] iArr = ((c8.u) obj).P;
        s8.j.f("$this$toBuilder", iArr);
        ?? obj2 = new Object();
        obj2.f7732a = iArr;
        obj2.f7733b = iArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new c8.u(new int[0]);
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        int[] iArr = ((c8.u) obj).P;
        s8.j.f("encoder", oVar);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.k(this.f7805b, i11).l(iArr[i11]);
        }
    }
}
