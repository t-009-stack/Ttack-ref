package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final j1.j1 f4397a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4398b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4399c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4400d;

    static {
        float f10 = j2.a.f5095a;
        float f11 = j2.a.f5096b;
        float f12 = 16;
        float f13 = j2.b.f5122a;
        float f14 = 8;
        new j1.j1(f10, f14, f11, f14);
        j1.d.e(f12, f14, f11, f14);
        float f15 = 12;
        f4397a = new j1.j1(f15, f14, f15, f14);
        j1.d.e(f15, f14, f12, f14);
        f4398b = 58;
        f4399c = j2.b.f5122a;
        f4400d = j2.b.f5124c;
    }

    public static u a(k0 k0Var) {
        u uVar = k0Var.W;
        if (uVar == null) {
            long j7 = f3.s.f3585f;
            u uVar2 = new u(j7, l0.b(k0Var, j2.f.f5271a0), j7, f3.s.b(j2.y.f5443b, l0.b(k0Var, j2.y.f5442a)));
            k0Var.W = uVar2;
            return uVar2;
        }
        return uVar;
    }

    public static u b(long j7, long j9, k2.r rVar, int i10) {
        long j10;
        long j11;
        long j12;
        if ((i10 & 1) != 0) {
            j10 = f3.s.f3586g;
        } else {
            j10 = j7;
        }
        long j13 = f3.s.f3586g;
        u a10 = a((k0) rVar.k(l0.f4279a));
        if (j10 == 16) {
            j10 = a10.f4384a;
        }
        long j14 = j10;
        if (j9 != 16) {
            j11 = j9;
        } else {
            j11 = a10.f4385b;
        }
        if (j13 != 16) {
            j12 = j13;
        } else {
            j12 = a10.f4386c;
        }
        if (j13 == 16) {
            j13 = a10.f4387d;
        }
        return new u(j14, j11, j12, j13);
    }
}
