package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends v0 {

    /* renamed from: c, reason: collision with root package name */
    public static final x f7810c = new v0(y.f7812a);

    @Override // q9.a
    public final int h(Object obj) {
        float[] fArr = (float[]) obj;
        s8.j.f("<this>", fArr);
        return fArr.length;
    }

    @Override // q9.o, q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        w wVar = (w) obj;
        s8.j.f("builder", wVar);
        float k10 = aVar.k(this.f7805b, i10);
        wVar.b(wVar.d() + 1);
        float[] fArr = wVar.f7806a;
        int i11 = wVar.f7807b;
        wVar.f7807b = i11 + 1;
        fArr[i11] = k10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [q9.w, java.lang.Object] */
    @Override // q9.a
    public final Object k(Object obj) {
        float[] fArr = (float[]) obj;
        s8.j.f("<this>", fArr);
        ?? obj2 = new Object();
        obj2.f7806a = fArr;
        obj2.f7807b = fArr.length;
        obj2.b(10);
        return obj2;
    }

    @Override // q9.v0
    public final Object n() {
        return new float[0];
    }

    @Override // q9.v0
    public final void o(s9.o oVar, Object obj, int i10) {
        float[] fArr = (float[]) obj;
        s8.j.f("encoder", oVar);
        s8.j.f("content", fArr);
        for (int i11 = 0; i11 < i10; i11++) {
            float f10 = fArr[i11];
            u0 u0Var = this.f7805b;
            s8.j.f("descriptor", u0Var);
            oVar.h(u0Var, i11);
            oVar.i(f10);
        }
    }
}
