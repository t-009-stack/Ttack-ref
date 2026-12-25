package j1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements l1 {

    /* renamed from: a, reason: collision with root package name */
    public final g f5027a;

    /* renamed from: b, reason: collision with root package name */
    public final i f5028b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5029c;

    /* renamed from: d, reason: collision with root package name */
    public final b0 f5030d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final k0 f5031f;

    public m0(g gVar, i iVar, float f10, b0 b0Var, float f11, k0 k0Var) {
        this.f5027a = gVar;
        this.f5028b = iVar;
        this.f5029c = f10;
        this.f5030d = b0Var;
        this.e = f11;
        this.f5031f = k0Var;
    }

    public static int a(List list, int i10, int i11, int i12, k0 k0Var) {
        int i13;
        int i14;
        boolean z3;
        y0.i iVar;
        int i15;
        boolean z10;
        y0.i iVar2;
        boolean z11;
        long a10 = y0.i.a(0, 0);
        if (!list.isEmpty()) {
            int i16 = Integer.MAX_VALUE;
            b8.w0 w0Var = new b8.w0(k0Var, u4.b.a(0, i10, 0, Integer.MAX_VALUE), i11, i12);
            v3.m0 m0Var = (v3.m0) d8.o.k0(list, 0);
            if (m0Var != null) {
                i13 = m0Var.a0(i10);
            } else {
                i13 = 0;
            }
            if (m0Var != null) {
                i14 = m0Var.O(i13);
            } else {
                i14 = 0;
            }
            boolean z12 = true;
            if (list.size() > 1) {
                z3 = true;
            } else {
                z3 = true;
                z12 = false;
            }
            long a11 = y0.i.a(i10, Integer.MAX_VALUE);
            if (m0Var == null) {
                iVar = null;
            } else {
                iVar = new y0.i(y0.i.a(i14, i13));
            }
            int i17 = 0;
            if (w0Var.b(z12, 0, a11, iVar, 0, 0, 0, false, false).f4992b) {
                k0Var.getClass();
                i0 i0Var = i0.P;
                a10 = a10;
            } else {
                int size = list.size();
                int i18 = i10;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (true) {
                    if (i21 >= size) {
                        break;
                    }
                    int i24 = i18 - i14;
                    int i25 = i21 + 1;
                    int max = Math.max(i20, i13);
                    v3.m0 m0Var2 = (v3.m0) d8.o.k0(list, i25);
                    if (m0Var2 != null) {
                        i13 = m0Var2.a0(i10);
                    } else {
                        i13 = 0;
                    }
                    if (m0Var2 != null) {
                        i15 = m0Var2.O(i13) + i11;
                    } else {
                        i15 = 0;
                    }
                    if (i21 + 2 < list.size()) {
                        i21 = i25;
                        z10 = z3;
                    } else {
                        i21 = i25;
                        z10 = false;
                    }
                    int i26 = i21 - i23;
                    int i27 = i19;
                    long a12 = y0.i.a(i24, i16);
                    if (m0Var2 == null) {
                        iVar2 = null;
                    } else {
                        iVar2 = new y0.i(y0.i.a(i15, i13));
                    }
                    int i28 = i15;
                    g0 b10 = w0Var.b(z10, i26, a12, iVar2, i27, i17, max, false, false);
                    if (b10.f4991a) {
                        int i29 = max + i12 + i17;
                        if (m0Var2 != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        w0Var.a(b10, z11, i27, i29, i24, i26);
                        int i30 = i28 - i11;
                        i19 = i27 + 1;
                        if (b10.f4992b) {
                            i22 = i21;
                            i17 = i29;
                            break;
                        }
                        i18 = i10;
                        i23 = i21;
                        i14 = i30;
                        i17 = i29;
                        i20 = 0;
                    } else {
                        i14 = i28;
                        i18 = i24;
                        i19 = i27;
                        i20 = max;
                    }
                    i22 = i21;
                    i16 = Integer.MAX_VALUE;
                    z3 = true;
                }
                a10 = y0.i.a(i17 - i12, i22);
            }
        }
        return (int) (a10 >> 32);
    }

    @Override // j1.l1
    public final int b(v3.c1 c1Var) {
        return c1Var.e0();
    }

    @Override // j1.l1
    public final long d(int i10, int i11, int i12, boolean z3) {
        p1 p1Var = n1.f5037a;
        if (!z3) {
            return u4.b.a(i10, i11, 0, i12);
        }
        return f2.e.w(i10, i11, 0, i12);
    }

    @Override // j1.l1
    public final void e(int i10, int[] iArr, int[] iArr2, v3.p0 p0Var) {
        this.f5027a.b(p0Var, i10, iArr, p0Var.getLayoutDirection(), iArr2);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m0) {
                m0 m0Var = (m0) obj;
                if (!this.f5027a.equals(m0Var.f5027a) || !this.f5028b.equals(m0Var.f5028b) || !u4.f.b(this.f5029c, m0Var.f5029c) || !this.f5030d.equals(m0Var.f5030d) || !u4.f.b(this.e, m0Var.e) || !s8.j.b(this.f5031f, m0Var.f5031f)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // j1.l1
    public final v3.o0 f(final v3.c1[] c1VarArr, v3.p0 p0Var, final int i10, final int[] iArr, int i11, final int i12, final int[] iArr2, final int i13, final int i14, final int i15) {
        final u4.m mVar = u4.m.P;
        return p0Var.x0(i11, i12, d8.w.P, new r8.c() { // from class: j1.l0
            @Override // r8.c
            public final Object g(Object obj) {
                int i16;
                m1 m1Var;
                d dVar;
                v3.b1 b1Var = (v3.b1) obj;
                int[] iArr3 = iArr2;
                if (iArr3 != null) {
                    i16 = iArr3[i13];
                } else {
                    i16 = 0;
                }
                int i17 = i14;
                for (int i18 = i17; i18 < i15; i18++) {
                    v3.c1 c1Var = c1VarArr[i18];
                    s8.j.c(c1Var);
                    Object i19 = c1Var.i();
                    if (i19 instanceof m1) {
                        m1Var = (m1) i19;
                    } else {
                        m1Var = null;
                    }
                    if (m1Var == null || (dVar = m1Var.f5034c) == null) {
                        dVar = this.f5030d;
                    }
                    b1Var.g(c1Var, iArr[i18 - i17], dVar.i(i12, c1Var.e0(), mVar, c1Var, i10) + i16, 0.0f);
                }
                return c8.a0.f1343a;
            }
        });
    }

    public final int hashCode() {
        return this.f5031f.hashCode() + a1.a.c(Integer.MAX_VALUE, a1.a.c(Integer.MAX_VALUE, a1.a.b(this.e, a1.a.b(-1.0f, a1.a.b(this.f5029c, (this.f5028b.hashCode() + ((this.f5027a.hashCode() + (Boolean.hashCode(true) * 31)) * 31)) * 31, 31), 31), 31), 31), 31);
    }

    @Override // j1.l1
    public final int j(v3.c1 c1Var) {
        return c1Var.h0();
    }

    public final String toString() {
        return "FlowMeasurePolicy(isHorizontal=true, horizontalArrangement=" + this.f5027a + ", verticalArrangement=" + this.f5028b + ", mainAxisSpacing=" + ((Object) u4.f.c(this.f5029c)) + ", crossAxisAlignment=" + this.f5030d + ", crossAxisArrangementSpacing=" + ((Object) u4.f.c(this.e)) + ", maxItemsInMainAxis=2147483647, maxLines=2147483647, overflow=" + this.f5031f + ')';
    }
}
