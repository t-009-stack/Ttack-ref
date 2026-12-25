package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final e1 f7722c = new v0(f1.f7726a);

    @Override // q9.a
    public final int h(Object obj) {
        byte[] bArr = ((c8.s) obj).P;
        s8.j.f("$this$collectionSize", bArr);
        return bArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        d1 d1Var = (d1) obj;
        s8.j.f("builder", d1Var);
        byte q8 = aVar.e(this.f7805b, i10).q();
        d1Var.b(d1Var.d() + 1);
        byte[] bArr = d1Var.f7717a;
        int i11 = d1Var.f7718b;
        d1Var.f7718b = i11 + 1;
        bArr[i11] = q8;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [q9.d1, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        byte[] bArr = ((c8.s) obj).P;
        s8.j.f("$this$toBuilder", bArr);
        ?? obj2 = new Object();
        obj2.f7717a = bArr;
        obj2.f7718b = bArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new c8.s(new byte[0]);
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        byte[] bArr = ((c8.s) obj).P;
        s8.j.f("encoder", oVar);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.k(this.f7805b, i11).d(bArr[i11]);
        }
    }
}
