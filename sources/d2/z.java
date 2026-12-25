package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final z f2802b = new z(0);

    /* renamed from: c, reason: collision with root package name */
    public static final z f2803c = new z(1);

    /* renamed from: d, reason: collision with root package name */
    public static final y f2804d = new y(0);
    public static final y e = new y(1);

    /* renamed from: f, reason: collision with root package name */
    public static final y f2805f = new y(2);

    /* renamed from: g, reason: collision with root package name */
    public static final y f2806g = new y(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2807a;

    public /* synthetic */ z(int i10) {
        this.f2807a = i10;
    }

    @Override // d2.g
    public long a(u uVar, int i10) {
        switch (this.f2807a) {
            case 0:
                String str = uVar.f2752f.f4761a.f4750a.Q;
                return i4.f0.b(s1.m0.t(str, i10), s1.m0.s(str, i10));
            default:
                return uVar.f2752f.k(i10);
        }
    }
}
