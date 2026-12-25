package v3;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements m0 {
    public final /* synthetic */ int P;
    public final m0 Q;
    public final Enum R;
    public final Enum S;

    public /* synthetic */ i(m0 m0Var, Enum r22, Enum r32, int i10) {
        this.P = i10;
        this.Q = m0Var;
        this.R = r22;
        this.S = r32;
    }

    @Override // v3.m0
    public final int O(int i10) {
        switch (this.P) {
            case 0:
                return this.Q.O(i10);
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.O(i10);
            default:
                return this.Q.O(i10);
        }
    }

    @Override // v3.m0
    public final int Z(int i10) {
        switch (this.P) {
            case 0:
                return this.Q.Z(i10);
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.Z(i10);
            default:
                return this.Q.Z(i10);
        }
    }

    @Override // v3.m0
    public final int a0(int i10) {
        switch (this.P) {
            case 0:
                return this.Q.a0(i10);
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.a0(i10);
            default:
                return this.Q.a0(i10);
        }
    }

    @Override // v3.m0
    public final c1 e(long j7) {
        int a02;
        int O;
        int a03;
        int O2;
        int a04;
        int O3;
        switch (this.P) {
            case 0:
                q qVar = (q) this.R;
                r rVar = (r) this.S;
                r rVar2 = r.P;
                int i10 = 32767;
                m0 m0Var = this.Q;
                if (rVar == rVar2) {
                    if (qVar == q.Q) {
                        O = m0Var.Z(u4.a.g(j7));
                    } else {
                        O = m0Var.O(u4.a.g(j7));
                    }
                    if (u4.a.c(j7)) {
                        i10 = u4.a.g(j7);
                    }
                    return new j(O, i10, 0);
                }
                if (qVar == q.Q) {
                    a02 = m0Var.f(u4.a.h(j7));
                } else {
                    a02 = m0Var.a0(u4.a.h(j7));
                }
                if (u4.a.d(j7)) {
                    i10 = u4.a.h(j7);
                }
                return new j(i10, a02, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                q0 q0Var = (q0) this.R;
                r0 r0Var = (r0) this.S;
                r0 r0Var2 = r0.P;
                int i11 = 32767;
                m0 m0Var2 = this.Q;
                if (r0Var == r0Var2) {
                    if (q0Var == q0.Q) {
                        O2 = m0Var2.Z(u4.a.g(j7));
                    } else {
                        O2 = m0Var2.O(u4.a.g(j7));
                    }
                    if (u4.a.c(j7)) {
                        i11 = u4.a.g(j7);
                    }
                    return new j(O2, i11, 1);
                }
                if (q0Var == q0.Q) {
                    a03 = m0Var2.f(u4.a.h(j7));
                } else {
                    a03 = m0Var2.a0(u4.a.h(j7));
                }
                if (u4.a.d(j7)) {
                    i11 = u4.a.h(j7);
                }
                return new j(i11, a03, 1);
            default:
                x3.e1 e1Var = (x3.e1) this.R;
                x3.f1 f1Var = (x3.f1) this.S;
                x3.f1 f1Var2 = x3.f1.P;
                int i12 = 32767;
                m0 m0Var3 = this.Q;
                if (f1Var == f1Var2) {
                    if (e1Var == x3.e1.Q) {
                        O3 = m0Var3.Z(u4.a.g(j7));
                    } else {
                        O3 = m0Var3.O(u4.a.g(j7));
                    }
                    if (u4.a.c(j7)) {
                        i12 = u4.a.g(j7);
                    }
                    return new j(O3, i12, 2);
                }
                if (e1Var == x3.e1.Q) {
                    a04 = m0Var3.f(u4.a.h(j7));
                } else {
                    a04 = m0Var3.a0(u4.a.h(j7));
                }
                if (u4.a.d(j7)) {
                    i12 = u4.a.h(j7);
                }
                return new j(i12, a04, 2);
        }
    }

    @Override // v3.m0
    public final int f(int i10) {
        switch (this.P) {
            case 0:
                return this.Q.f(i10);
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.f(i10);
            default:
                return this.Q.f(i10);
        }
    }

    @Override // v3.m0
    public final Object i() {
        switch (this.P) {
            case 0:
                return this.Q.i();
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.i();
            default:
                return this.Q.i();
        }
    }
}
