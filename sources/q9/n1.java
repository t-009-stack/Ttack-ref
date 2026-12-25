package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final n1 f7766c = new v0(o1.f7770a);

    @Override // q9.a
    public final int h(Object obj) {
        short[] sArr = ((c8.z) obj).P;
        s8.j.f("$this$collectionSize", sArr);
        return sArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        m1 m1Var = (m1) obj;
        s8.j.f("builder", m1Var);
        short t3 = aVar.e(this.f7805b, i10).t();
        m1Var.b(m1Var.d() + 1);
        short[] sArr = m1Var.f7760a;
        int i11 = m1Var.f7761b;
        m1Var.f7761b = i11 + 1;
        sArr[i11] = t3;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [q9.m1, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        short[] sArr = ((c8.z) obj).P;
        s8.j.f("$this$toBuilder", sArr);
        ?? obj2 = new Object();
        obj2.f7760a = sArr;
        obj2.f7761b = sArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new c8.z(new short[0]);
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        short[] sArr = ((c8.z) obj).P;
        s8.j.f("encoder", oVar);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.k(this.f7805b, i11).t(sArr[i11]);
        }
    }
}
