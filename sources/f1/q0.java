package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public static final p0 f3432a = new p0(3, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final p0 f3433b = new p0(3, null, 1);

    public static y2.r a(y2.r rVar, s0 s0Var, n1 n1Var, boolean z3, h1.k kVar, boolean z10, r8.f fVar, boolean z11, int i10) {
        boolean z12;
        if ((i10 & 8) != 0) {
            kVar = null;
        }
        h1.k kVar2 = kVar;
        if ((i10 & 128) != 0) {
            z12 = false;
        } else {
            z12 = z11;
        }
        return rVar.e(new o0(s0Var, n1Var, z3, kVar2, z10, f3432a, fVar, z12));
    }

    public static final long b(long j7) {
        float b10;
        float f10 = 0.0f;
        if (Float.isNaN(u4.q.b(j7))) {
            b10 = 0.0f;
        } else {
            b10 = u4.q.b(j7);
        }
        if (!Float.isNaN(u4.q.c(j7))) {
            f10 = u4.q.c(j7);
        }
        return f2.d.g(b10, f10);
    }
}
