package a1;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f21a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f22b;

    public a0(l0 l0Var) {
        this.f21a = l0Var;
    }

    @Override // v3.n0
    public final int a(v3.p pVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int f10 = ((v3.m0) list.get(0)).f(i10);
        int v10 = z.c.v(list);
        int i11 = 1;
        if (1 <= v10) {
            while (true) {
                int f11 = ((v3.m0) list.get(i11)).f(i10);
                if (f11 > f10) {
                    f10 = f11;
                }
                if (i11 == v10) {
                    break;
                }
                i11++;
            }
        }
        return f10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            v3.c1 e = ((v3.m0) list.get(i12)).e(j7);
            i10 = Math.max(i10, e.P);
            i11 = Math.max(i11, e.Q);
            arrayList.add(e);
        }
        boolean o10 = p0Var.o();
        l0 l0Var = this.f21a;
        if (o10) {
            this.f22b = true;
            l0Var.f54a.setValue(new u4.l((i11 & 4294967295L) | (i10 << 32)));
        } else if (!this.f22b) {
            l0Var.f54a.setValue(new u4.l((i11 & 4294967295L) | (i10 << 32)));
        }
        return p0Var.x0(i10, i11, d8.w.P, new z(0, arrayList));
    }

    @Override // v3.n0
    public final int g(v3.p pVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int O = ((v3.m0) list.get(0)).O(i10);
        int v10 = z.c.v(list);
        int i11 = 1;
        if (1 <= v10) {
            while (true) {
                int O2 = ((v3.m0) list.get(i11)).O(i10);
                if (O2 > O) {
                    O = O2;
                }
                if (i11 == v10) {
                    break;
                }
                i11++;
            }
        }
        return O;
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int Z = ((v3.m0) list.get(0)).Z(i10);
        int v10 = z.c.v(list);
        int i11 = 1;
        if (1 <= v10) {
            while (true) {
                int Z2 = ((v3.m0) list.get(i11)).Z(i10);
                if (Z2 > Z) {
                    Z = Z2;
                }
                if (i11 == v10) {
                    break;
                }
                i11++;
            }
        }
        return Z;
    }

    @Override // v3.n0
    public final int i(v3.p pVar, List list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int a02 = ((v3.m0) list.get(0)).a0(i10);
        int v10 = z.c.v(list);
        int i11 = 1;
        if (1 <= v10) {
            while (true) {
                int a03 = ((v3.m0) list.get(i11)).a0(i10);
                if (a03 > a02) {
                    a02 = a03;
                }
                if (i11 == v10) {
                    break;
                }
                i11++;
            }
        }
        return a02;
    }
}
