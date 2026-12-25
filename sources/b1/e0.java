package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f594a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f595b;

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, b1.x0] */
    public e0(float f10, float f11, float f12) {
        this.f594a = f12;
        ?? obj = new Object();
        obj.f704a = 1.0f;
        obj.f705b = Math.sqrt(50.0d);
        obj.f706c = 1.0f;
        if (f10 < 0.0f) {
            u0.a("Damping ratio must be non-negative");
        }
        obj.f706c = f10;
        double d10 = obj.f705b;
        if (((float) (d10 * d10)) <= 0.0f) {
            u0.a("Spring stiffness constant must be positive.");
        }
        obj.f705b = Math.sqrt(f11);
        this.f595b = obj;
    }

    @Override // b1.c0
    public final float b(long j7, float f10, float f11, float f12) {
        x0 x0Var = this.f595b;
        x0Var.f704a = f11;
        return Float.intBitsToFloat((int) (x0Var.a(f10, f12, j7 / 1000000) >> 32));
    }

    @Override // b1.c0
    public final float c(long j7, float f10, float f11, float f12) {
        x0 x0Var = this.f595b;
        x0Var.f704a = f11;
        return Float.intBitsToFloat((int) (x0Var.a(f10, f12, j7 / 1000000) & 4294967295L));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0130  */
    @Override // b1.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long d(float r32, float r33, float r34) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e0.d(float, float, float):long");
    }

    @Override // b1.c0
    public final float e(float f10, float f11, float f12) {
        return 0.0f;
    }
}
