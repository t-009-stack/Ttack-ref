package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final f f7723c = new v0(g.f7728a);

    @Override // q9.a
    public final int h(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        s8.j.f("<this>", zArr);
        return zArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        e eVar = (e) obj;
        s8.j.f("builder", eVar);
        boolean f10 = aVar.f(this.f7805b, i10);
        eVar.b(eVar.d() + 1);
        boolean[] zArr = eVar.f7719a;
        int i11 = eVar.f7720b;
        eVar.f7720b = i11 + 1;
        zArr[i11] = f10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, q9.e] */
    @Override // q9.a
    public final Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        s8.j.f("<this>", zArr);
        ?? obj2 = new Object();
        obj2.f7719a = zArr;
        obj2.f7720b = zArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new boolean[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        boolean[] zArr = (boolean[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", zArr);
        for (int i11 = 0; i11 < i10; i11++) {
            oVar.c(this.f7805b, i11, zArr[i11]);
        }
    }
}
