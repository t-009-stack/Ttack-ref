package n1;

import h2.a2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ y0 Q;

    public /* synthetic */ w0(y0 y0Var, int i10) {
        this.P = i10;
        this.Q = y0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                a0 a0Var = (a0) this.Q.f6805d0.a();
                int a10 = a0Var.a();
                int i10 = 0;
                while (true) {
                    if (i10 < a10) {
                        if (!a0Var.b(i10).equals(obj)) {
                            i10++;
                        }
                    } else {
                        i10 = -1;
                    }
                }
                return Integer.valueOf(i10);
            default:
                int intValue = ((Integer) obj).intValue();
                y0 y0Var = this.Q;
                a0 a0Var2 = (a0) y0Var.f6805d0.a();
                if (intValue < 0 || intValue >= a0Var2.a()) {
                    StringBuilder l10 = e2.a.l(intValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    l10.append(a0Var2.a());
                    l10.append(')');
                    i1.b.a(l10.toString());
                }
                d9.z.r(y0Var.C0(), null, null, new a2(y0Var, intValue, null, 1), 3);
                return Boolean.TRUE;
        }
    }
}
