package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 extends j8.i implements r8.e {
    public /* synthetic */ float T;

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((i0) m((h8.c) obj2, Float.valueOf(((Number) obj).floatValue()))).o(c8.a0.f1343a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [h8.c, j8.i, b1.i0] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        ?? iVar = new j8.i(2, cVar);
        iVar.T = ((Number) obj).floatValue();
        return iVar;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        boolean z3;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        if (this.T > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        return Boolean.valueOf(z3);
    }
}
