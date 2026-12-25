package a1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ x R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(x xVar, long j7, int i10) {
        super(1);
        this.Q = i10;
        this.R = xVar;
        this.S = j7;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        long j7;
        b1.b0 b0Var;
        long j9;
        switch (this.Q) {
            case 0:
                b1.m1 m1Var = (b1.m1) obj;
                Object b10 = m1Var.b();
                x xVar = this.R;
                long j10 = 0;
                if (s8.j.b(b10, xVar.f97f0.b())) {
                    if (u4.l.a(xVar.f98g0, p.f70a)) {
                        j7 = this.S;
                    } else {
                        j7 = xVar.f98g0;
                    }
                } else {
                    u2 u2Var = (u2) xVar.f97f0.f101c.g(m1Var.b());
                    if (u2Var != null) {
                        j7 = ((u4.l) u2Var.getValue()).f8678a;
                    } else {
                        j7 = 0;
                    }
                }
                u2 u2Var2 = (u2) xVar.f97f0.f101c.g(m1Var.c());
                if (u2Var2 != null) {
                    j10 = ((u4.l) u2Var2.getValue()).f8678a;
                }
                n1 n1Var = (n1) xVar.f96e0.getValue();
                if (n1Var == null || (b0Var = (b1.b0) n1Var.f63a.e(new u4.l(j7), new u4.l(j10))) == null) {
                    return b1.e.o(0.0f, 400.0f, null, 5);
                }
                return b0Var;
            default:
                x xVar2 = this.R;
                if (s8.j.b(obj, xVar2.f97f0.b())) {
                    if (u4.l.a(xVar2.f98g0, p.f70a)) {
                        j9 = this.S;
                    } else {
                        j9 = xVar2.f98g0;
                    }
                } else {
                    u2 u2Var3 = (u2) xVar2.f97f0.f101c.g(obj);
                    if (u2Var3 != null) {
                        j9 = ((u4.l) u2Var3.getValue()).f8678a;
                    } else {
                        j9 = 0;
                    }
                }
                return new u4.l(j9);
        }
    }
}
