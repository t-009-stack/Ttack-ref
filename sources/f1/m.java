package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements k2 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f3391a;

    /* renamed from: b, reason: collision with root package name */
    public final l f3392b = new l(this);

    /* renamed from: c, reason: collision with root package name */
    public final d1.k1 f3393c = new d1.k1();

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f3394d;
    public final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final k2.j1 f3395f;

    public m(r8.c cVar) {
        this.f3391a = cVar;
        Boolean bool = Boolean.FALSE;
        this.f3394d = k2.s.x(bool);
        this.e = k2.s.x(bool);
        this.f3395f = k2.s.x(bool);
    }

    @Override // f1.k2
    public final boolean b() {
        return ((Boolean) this.f3394d.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final Object d(d1.g1 g1Var, r8.e eVar, j8.c cVar) {
        Object f10 = d9.z.f(new a1.e0(this, g1Var, eVar, (h8.c) null, 13), cVar);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    @Override // f1.k2
    public final float e(float f10) {
        return ((Number) this.f3391a.g(Float.valueOf(f10))).floatValue();
    }
}
