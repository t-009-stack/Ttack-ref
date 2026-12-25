package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final k1 f7751c = new v0(l1.f7756a);

    @Override // q9.a
    public final int h(Object obj) {
        long[] jArr = ((c8.w) obj).P;
        s8.j.f("$this$collectionSize", jArr);
        return jArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        j1 j1Var = (j1) obj;
        s8.j.f("builder", j1Var);
        long b10 = aVar.e(this.f7805b, i10).b();
        j1Var.b(j1Var.d() + 1);
        long[] jArr = j1Var.f7748a;
        int i11 = j1Var.f7749b;
        j1Var.f7749b = i11 + 1;
        jArr[i11] = b10;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, q9.j1] */
    @Override // q9.a
    public final Object k(Object obj) {
        long[] jArr = ((c8.w) obj).P;
        s8.j.f("$this$toBuilder", jArr);
        ?? obj2 = new Object();
        obj2.f7748a = jArr;
        obj2.f7749b = jArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new c8.w(new long[0]);
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        long[] jArr = ((c8.w) obj).P;
        s8.j.f("encoder", oVar);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.k(this.f7805b, i11).n(jArr[i11]);
        }
    }
}
