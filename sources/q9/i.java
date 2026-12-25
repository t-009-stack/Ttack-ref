package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final i f7740c = new v0(j.f7744a);

    @Override // q9.a
    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        s8.j.f("<this>", bArr);
        return bArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        h hVar = (h) obj;
        s8.j.f("builder", hVar);
        byte j7 = aVar.j(this.f7805b, i10);
        hVar.b(hVar.d() + 1);
        byte[] bArr = hVar.f7734a;
        int i11 = hVar.f7735b;
        hVar.f7735b = i11 + 1;
        bArr[i11] = j7;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [q9.h, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        s8.j.f("<this>", bArr);
        ?? obj2 = new Object();
        obj2.f7734a = bArr;
        obj2.f7735b = bArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new byte[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        byte[] bArr = (byte[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", bArr);
        for (int i11 = 0; i11 < i10; i11++) {
            byte b10 = bArr[i11];
            u0 u0Var = this.f7805b;
            s8.j.f("descriptor", u0Var);
            oVar.h(u0Var, i11);
            oVar.d(b10);
        }
    }
}
