package j1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 implements v3.n0, l1 {

    /* renamed from: a, reason: collision with root package name */
    public final g f5043a;

    /* renamed from: b, reason: collision with root package name */
    public final y2.i f5044b;

    public p1(g gVar, y2.i iVar) {
        this.f5043a = gVar;
        this.f5044b = iVar;
    }

    @Override // v3.n0
    public final int a(v3.p pVar, List list, int i10) {
        int round;
        int i11;
        int i12;
        int P = pVar.P(this.f5043a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * P, i10);
        int size = list.size();
        int i13 = 0;
        float f10 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            v3.m0 m0Var = (v3.m0) list.get(i14);
            float r4 = d.r(d.q(m0Var));
            if (r4 == 0.0f) {
                if (i10 == Integer.MAX_VALUE) {
                    i12 = Integer.MAX_VALUE;
                } else {
                    i12 = i10 - min;
                }
                int min2 = Math.min(m0Var.Z(Integer.MAX_VALUE), i12);
                min += min2;
                i13 = Math.max(i13, m0Var.f(min2));
            } else if (r4 > 0.0f) {
                f10 += r4;
            }
        }
        if (f10 == 0.0f) {
            round = 0;
        } else if (i10 == Integer.MAX_VALUE) {
            round = Integer.MAX_VALUE;
        } else {
            round = Math.round(Math.max(i10 - min, 0) / f10);
        }
        int size2 = list.size();
        for (int i15 = 0; i15 < size2; i15++) {
            v3.m0 m0Var2 = (v3.m0) list.get(i15);
            float r10 = d.r(d.q(m0Var2));
            if (r10 > 0.0f) {
                if (round != Integer.MAX_VALUE) {
                    i11 = Math.round(round * r10);
                } else {
                    i11 = Integer.MAX_VALUE;
                }
                i13 = Math.max(i13, m0Var2.f(i11));
            }
        }
        return i13;
    }

    @Override // j1.l1
    public final int b(v3.c1 c1Var) {
        return c1Var.Q;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        return d.u(this, u4.a.j(j7), u4.a.i(j7), u4.a.h(j7), u4.a.g(j7), p0Var.P(this.f5043a.a()), p0Var, list, new v3.c1[list.size()], 0, list.size(), null, 0);
    }

    @Override // j1.l1
    public final long d(int i10, int i11, int i12, boolean z3) {
        if (!z3) {
            return u4.b.a(i10, i11, 0, i12);
        }
        return f2.e.w(i10, i11, 0, i12);
    }

    @Override // j1.l1
    public final void e(int i10, int[] iArr, int[] iArr2, v3.p0 p0Var) {
        this.f5043a.b(p0Var, i10, iArr, p0Var.getLayoutDirection(), iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        if (s8.j.b(this.f5043a, p1Var.f5043a) && s8.j.b(this.f5044b, p1Var.f5044b)) {
            return true;
        }
        return false;
    }

    @Override // j1.l1
    public final v3.o0 f(v3.c1[] c1VarArr, v3.p0 p0Var, int i10, int[] iArr, int i11, int i12, int[] iArr2, int i13, int i14, int i15) {
        return p0Var.x0(i11, i12, d8.w.P, new o1(c1VarArr, this, i12, i10, iArr));
    }

    @Override // v3.n0
    public final int g(v3.p pVar, List list, int i10) {
        int P = pVar.P(this.f5043a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            v3.m0 m0Var = (v3.m0) list.get(i13);
            float r4 = d.r(d.q(m0Var));
            int O = m0Var.O(i10);
            if (r4 == 0.0f) {
                i12 += O;
            } else if (r4 > 0.0f) {
                f10 += r4;
                i11 = Math.max(i11, Math.round(O / r4));
            }
        }
        return ((list.size() - 1) * P) + Math.round(i11 * f10) + i12;
    }

    @Override // v3.n0
    public final int h(v3.p pVar, List list, int i10) {
        int P = pVar.P(this.f5043a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            v3.m0 m0Var = (v3.m0) list.get(i13);
            float r4 = d.r(d.q(m0Var));
            int Z = m0Var.Z(i10);
            if (r4 == 0.0f) {
                i12 += Z;
            } else if (r4 > 0.0f) {
                f10 += r4;
                i11 = Math.max(i11, Math.round(Z / r4));
            }
        }
        return ((list.size() - 1) * P) + Math.round(i11 * f10) + i12;
    }

    public final int hashCode() {
        return this.f5044b.hashCode() + (this.f5043a.hashCode() * 31);
    }

    @Override // v3.n0
    public final int i(v3.p pVar, List list, int i10) {
        int round;
        int i11;
        int i12;
        int P = pVar.P(this.f5043a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * P, i10);
        int size = list.size();
        int i13 = 0;
        float f10 = 0.0f;
        for (int i14 = 0; i14 < size; i14++) {
            v3.m0 m0Var = (v3.m0) list.get(i14);
            float r4 = d.r(d.q(m0Var));
            if (r4 == 0.0f) {
                if (i10 == Integer.MAX_VALUE) {
                    i12 = Integer.MAX_VALUE;
                } else {
                    i12 = i10 - min;
                }
                int min2 = Math.min(m0Var.Z(Integer.MAX_VALUE), i12);
                min += min2;
                i13 = Math.max(i13, m0Var.a0(min2));
            } else if (r4 > 0.0f) {
                f10 += r4;
            }
        }
        if (f10 == 0.0f) {
            round = 0;
        } else if (i10 == Integer.MAX_VALUE) {
            round = Integer.MAX_VALUE;
        } else {
            round = Math.round(Math.max(i10 - min, 0) / f10);
        }
        int size2 = list.size();
        for (int i15 = 0; i15 < size2; i15++) {
            v3.m0 m0Var2 = (v3.m0) list.get(i15);
            float r10 = d.r(d.q(m0Var2));
            if (r10 > 0.0f) {
                if (round != Integer.MAX_VALUE) {
                    i11 = Math.round(round * r10);
                } else {
                    i11 = Integer.MAX_VALUE;
                }
                i13 = Math.max(i13, m0Var2.a0(i11));
            }
        }
        return i13;
    }

    @Override // j1.l1
    public final int j(v3.c1 c1Var) {
        return c1Var.P;
    }

    public final String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f5043a + ", verticalAlignment=" + this.f5044b + ')';
    }
}
