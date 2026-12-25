package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class jo implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;

    public /* synthetic */ jo(float f10, int i10, long j7) {
        this.P = i10;
        this.Q = f10;
        this.R = j7;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                h3.e eVar = (h3.e) obj;
                s8.j.f("$this$drawBehind", eVar);
                long c10 = eVar.c();
                float max = Math.max(Float.intBitsToFloat((int) ((c10 >> 32) & 2147483647L)), Float.intBitsToFloat((int) (c10 & 2147483647L)));
                float f10 = this.Q;
                float f11 = ((0.35f * f10) + 0.75f) * max;
                eVar.r(new f3.j0(z.c.K(new f3.s(f3.s.b((f10 * 0.42f) + 0.08f, this.R)), new f3.s(f3.s.f3585f)), eVar.V(), f11), f11, eVar.V(), h3.h.f4495a);
                break;
            default:
                h3.e eVar2 = (h3.e) obj;
                float f12 = this.Q;
                float z3 = eVar2.z(f12);
                float f13 = 2;
                float z10 = eVar2.z(f12) / f13;
                float intBitsToFloat = Float.intBitsToFloat((int) (eVar2.c() >> 32));
                float z11 = eVar2.z(f12) / f13;
                h3.e.X(eVar2, this.R, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(z10) & 4294967295L), (Float.floatToRawIntBits(z11) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), z3, null, 496);
                break;
        }
        return c8.a0.f1343a;
    }
}
