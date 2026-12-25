package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d6 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ m6 Q;

    public /* synthetic */ d6(m6 m6Var, int i10) {
        this.P = i10;
        this.Q = m6Var;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // r8.c
    public final Object g(Object obj) {
        int i10;
        switch (this.P) {
            case 0:
                u4.l lVar = (u4.l) obj;
                int i11 = (int) (lVar.f8678a >> 32);
                m6 m6Var = this.Q;
                m6Var.Y.i(i11);
                m6Var.Z.i((int) (lVar.f8678a & 4294967295L));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                m6 m6Var2 = this.Q;
                k2.f1 f1Var = m6Var2.R;
                float floatValue = ((Float) obj).floatValue();
                x8.a aVar = m6Var2.Q;
                float f10 = aVar.f9518a;
                float f11 = aVar.f9519b;
                float k10 = f2.e.k(floatValue, f10, f11);
                int i12 = m6Var2.P;
                boolean z3 = false;
                if (i12 > 0 && (i10 = i12 + 1) >= 0) {
                    float f12 = k10;
                    float f13 = f12;
                    int i13 = 0;
                    while (true) {
                        float I = f2.e.I(f10, f11, i13 / i10);
                        float f14 = I - k10;
                        if (Math.abs(f14) <= f12) {
                            f12 = Math.abs(f14);
                            f13 = I;
                        }
                        if (i13 != i10) {
                            i13++;
                        } else {
                            k10 = f13;
                        }
                    }
                }
                if (k10 != f1Var.h()) {
                    if (k10 != f1Var.h()) {
                        r8.c cVar = m6Var2.S;
                        if (cVar != null) {
                            cVar.g(Float.valueOf(k10));
                        } else {
                            m6Var2.d(k10);
                        }
                    }
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            default:
                m6 m6Var3 = this.Q;
                m6Var3.b(0.0f);
                m6Var3.f4301c0.a();
                return c8.a0.f1343a;
        }
    }
}
