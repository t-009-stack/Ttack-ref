package h2;

import com.oxprobabillity.hardtack.jp;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m6 implements f1.s0 {
    public final int P;
    public final x8.a Q;
    public final k2.f1 R;
    public r8.c S;
    public final boolean T = true;
    public final float[] U;
    public final k2.g1 V;
    public final k2.g1 W;
    public boolean X;
    public final k2.g1 Y;
    public final k2.g1 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final f1.n1 f4299a0;

    /* renamed from: b0, reason: collision with root package name */
    public final k2.j1 f4300b0;

    /* renamed from: c0, reason: collision with root package name */
    public final jp f4301c0;

    /* renamed from: d0, reason: collision with root package name */
    public final k2.f1 f4302d0;

    /* renamed from: e0, reason: collision with root package name */
    public final k2.f1 f4303e0;

    /* renamed from: f0, reason: collision with root package name */
    public final l6 f4304f0;

    /* renamed from: g0, reason: collision with root package name */
    public final d1.k1 f4305g0;

    public m6(float f10, int i10, x8.a aVar) {
        float[] fArr;
        float f11;
        this.P = i10;
        this.Q = aVar;
        this.R = new k2.f1(f10);
        if (i10 == 0) {
            fArr = new float[0];
        } else {
            int i11 = i10 + 2;
            float[] fArr2 = new float[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                fArr2[i12] = i12 / (i10 + 1);
            }
            fArr = fArr2;
        }
        this.U = fArr;
        this.V = new k2.g1(0);
        this.W = new k2.g1(0);
        this.Y = new k2.g1(0);
        this.Z = new k2.g1(0);
        this.f4299a0 = f1.n1.Q;
        this.f4300b0 = k2.s.x(Boolean.FALSE);
        this.f4301c0 = new jp(11, this);
        x8.a aVar2 = this.Q;
        float f12 = aVar2.f9518a;
        float f13 = aVar2.f9519b - f12;
        if (f13 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (f10 - f12) / f13;
        }
        this.f4302d0 = new k2.f1(f2.e.I(0.0f, 0.0f, f2.e.k(f11, 0.0f, 1.0f)));
        this.f4303e0 = new k2.f1(0.0f);
        this.f4304f0 = new l6(0, this);
        this.f4305g0 = new d1.k1();
    }

    @Override // f1.s0
    public final Object a(a1.e0 e0Var, f1.m0 m0Var) {
        d1.g1 g1Var = d1.g1.P;
        Object f10 = d9.z.f(new b2.c(this, e0Var, (h8.c) null), m0Var);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    public final void b(float f10) {
        float max;
        float min;
        float f11;
        if (this.f4299a0 == f1.n1.P) {
            float h6 = this.W.h();
            k2.g1 g1Var = this.Z;
            max = Math.max(h6 - (g1Var.h() / 2.0f), 0.0f);
            min = Math.min(g1Var.h() / 2.0f, max);
        } else {
            float h10 = this.V.h();
            k2.g1 g1Var2 = this.Y;
            max = Math.max(h10 - (g1Var2.h() / 2.0f), 0.0f);
            min = Math.min(g1Var2.h() / 2.0f, max);
        }
        k2.f1 f1Var = this.f4302d0;
        float h11 = f1Var.h() + f10;
        k2.f1 f1Var2 = this.f4303e0;
        f1Var.i(f1Var2.h() + h11);
        f1Var2.i(0.0f);
        float e = k6.e(f1Var.h(), this.U, min, max);
        x8.a aVar = this.Q;
        float f12 = aVar.f9518a;
        float f13 = aVar.f9519b;
        float f14 = max - min;
        if (f14 == 0.0f) {
            f11 = 0.0f;
        } else {
            f11 = (e - min) / f14;
        }
        float I = f2.e.I(f12, f13, f2.e.k(f11, 0.0f, 1.0f));
        if (I == this.R.h()) {
            return;
        }
        r8.c cVar = this.S;
        if (cVar != null) {
            cVar.g(Float.valueOf(I));
        } else {
            d(I);
        }
    }

    public final float c() {
        float f10;
        x8.a aVar = this.Q;
        float f11 = aVar.f9518a;
        float f12 = aVar.f9519b;
        float k10 = f2.e.k(this.R.h(), f11, f12);
        float f13 = f12 - f11;
        if (f13 == 0.0f) {
            f10 = 0.0f;
        } else {
            f10 = (k10 - f11) / f13;
        }
        return f2.e.k(f10, 0.0f, 1.0f);
    }

    public final void d(float f10) {
        if (this.T) {
            x8.a aVar = this.Q;
            float f11 = aVar.f9518a;
            float f12 = aVar.f9519b;
            f10 = k6.e(f2.e.k(f10, f11, f12), this.U, f11, f12);
        }
        this.R.i(f10);
    }
}
