package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public final r1 f5667a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5668b;

    /* renamed from: c, reason: collision with root package name */
    public final p2 f5669c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5670d;
    public final Object e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5671f = true;

    public s1(r1 r1Var, Object obj, boolean z3, p2 p2Var, boolean z10) {
        this.f5667a = r1Var;
        this.f5668b = z3;
        this.f5669c = p2Var;
        this.f5670d = z10;
        this.e = obj;
    }

    public final Object a() {
        if (this.f5668b) {
            return null;
        }
        Object obj = this.e;
        if (obj != null) {
            return obj;
        }
        u.b("Unexpected form of a provided value");
        throw new RuntimeException();
    }
}
