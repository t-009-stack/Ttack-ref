package d2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ v1 Q;

    public /* synthetic */ n1(v1 v1Var, int i10) {
        this.P = i10;
        this.Q = v1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        e3.c cVar;
        s1.q0 q0Var;
        v3.u c10;
        long j7;
        char c11;
        long j9;
        float f10;
        v3.u c12;
        float f11;
        v3.u c13;
        float f12;
        v3.u c14;
        v3.u c15;
        int i10 = this.P;
        v1 v1Var = this.Q;
        switch (i10) {
            case 0:
                v3.u uVar = (v3.u) obj;
                s1.q0 q0Var2 = v1Var.f2766d;
                if (q0Var2 != null) {
                    if (q0Var2.f8408p) {
                        q0Var2 = null;
                    }
                    if (q0Var2 != null) {
                        n4.p pVar = v1Var.f2764b;
                        long j10 = v1Var.n().f6872b;
                        int i11 = i4.o0.f4777c;
                        int y5 = pVar.y((int) (j10 >> 32));
                        int y10 = v1Var.f2764b.y((int) (v1Var.n().f6872b & 4294967295L));
                        s1.q0 q0Var3 = v1Var.f2766d;
                        long j11 = 0;
                        if (q0Var3 != null && (c15 = q0Var3.c()) != null) {
                            j7 = c15.N(v1Var.l(true));
                        } else {
                            j7 = 0;
                        }
                        s1.q0 q0Var4 = v1Var.f2766d;
                        if (q0Var4 != null && (c14 = q0Var4.c()) != null) {
                            j11 = c14.N(v1Var.l(false));
                        }
                        s1.q0 q0Var5 = v1Var.f2766d;
                        float f13 = 0.0f;
                        if (q0Var5 != null && (c13 = q0Var5.c()) != null) {
                            s1.h1 d10 = q0Var2.d();
                            if (d10 != null) {
                                f12 = d10.f8323a.c(y5).f3043b;
                            } else {
                                f12 = 0.0f;
                            }
                            c11 = ' ';
                            j9 = j11;
                            f10 = Float.intBitsToFloat((int) (c13.N((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L)) & 4294967295L));
                        } else {
                            c11 = ' ';
                            j9 = j11;
                            f10 = 0.0f;
                        }
                        s1.q0 q0Var6 = v1Var.f2766d;
                        if (q0Var6 != null && (c12 = q0Var6.c()) != null) {
                            s1.h1 d11 = q0Var2.d();
                            if (d11 != null) {
                                f11 = d11.f8323a.c(y10).f3043b;
                            } else {
                                f11 = 0.0f;
                            }
                            f13 = Float.intBitsToFloat((int) (c12.N((Float.floatToRawIntBits(0.0f) << c11) | (Float.floatToRawIntBits(f11) & 4294967295L)) & 4294967295L));
                        }
                        int i12 = (int) (j7 >> c11);
                        int i13 = (int) (j9 >> c11);
                        cVar = new e3.c(Math.min(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)), Math.min(f10, f13), Math.max(Float.intBitsToFloat(i12), Float.intBitsToFloat(i13)), (q0Var2.f8394a.f8436g.b() * 25) + Math.max(Float.intBitsToFloat((int) (j7 & 4294967295L)), Float.intBitsToFloat((int) (j9 & 4294967295L))));
                        q0Var = v1Var.f2766d;
                        if (q0Var == null && (c10 = q0Var.c()) != null) {
                            return y1.h.e(cVar, c10, uVar);
                        }
                        return null;
                    }
                }
                cVar = e3.c.e;
                q0Var = v1Var.f2766d;
                if (q0Var == null) {
                }
                return null;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new c.b(12, v1Var);
            default:
                v1Var.r();
                return c8.a0.f1343a;
        }
    }
}
