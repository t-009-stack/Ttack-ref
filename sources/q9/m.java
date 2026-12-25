package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final m f7758c = new v0(n.f7762a);

    @Override // q9.a
    public final int h(Object obj) {
        char[] cArr = (char[]) obj;
        s8.j.f("<this>", cArr);
        return cArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        l lVar = (l) obj;
        s8.j.f("builder", lVar);
        char r4 = aVar.r(this.f7805b, i10);
        lVar.b(lVar.d() + 1);
        char[] cArr = lVar.f7752a;
        int i11 = lVar.f7753b;
        lVar.f7753b = i11 + 1;
        cArr[i11] = r4;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [q9.l, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        char[] cArr = (char[]) obj;
        s8.j.f("<this>", cArr);
        ?? obj2 = new Object();
        obj2.f7752a = cArr;
        obj2.f7753b = cArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new char[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        char[] cArr = (char[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", cArr);
        for (int i11 = 0; i11 < i10; i11++) {
            char c10 = cArr[i11];
            u0 u0Var = this.f7805b;
            s8.j.f("descriptor", u0Var);
            oVar.h(u0Var, i11);
            oVar.e(c10);
        }
    }
}
