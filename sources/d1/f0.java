package d1;

import android.view.KeyEvent;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends f {
    public r8.a B0;
    public boolean C0;
    public final y0.a0 D0;
    public final y0.a0 E0;

    public f0(f4.j jVar, h1.k kVar, String str, r8.a aVar, r8.a aVar2, boolean z3) {
        super(kVar, null, false, z3, str, jVar, aVar);
        this.B0 = aVar2;
        this.C0 = true;
        y0.a0 a0Var = y0.o.f9595a;
        this.D0 = new y0.a0();
        this.E0 = new y0.a0();
    }

    @Override // y2.q
    public final void I0() {
        d1();
    }

    @Override // d1.f
    public final void R0(f4.a0 a0Var) {
        if (this.B0 != null) {
            jp jpVar = new jp(1, this);
            y8.d[] dVarArr = f4.x.f3704a;
            a0Var.a(f4.m.f3639c, new f4.a(null, jpVar));
        }
    }

    @Override // d1.f
    public final r3.l0 S0() {
        return r3.h0.a(new a2.d(2, this));
    }

    @Override // d1.f
    public final void Z0() {
        d1();
    }

    @Override // d1.f
    public final boolean a1(KeyEvent keyEvent) {
        boolean z3;
        long b10 = p3.c.b(keyEvent);
        if (this.B0 != null) {
            y0.a0 a0Var = this.D0;
            if (a0Var.e(b10) == null) {
                a0Var.h(b10, d9.z.r(C0(), null, null, new xa(this, null, 7), 3));
                z3 = true;
                return z3;
            }
        }
        z3 = false;
        return z3;
    }

    @Override // d1.f
    public final void b1(KeyEvent keyEvent) {
        long b10 = p3.c.b(keyEvent);
        y0.a0 a0Var = this.D0;
        boolean z3 = false;
        if (a0Var.e(b10) != null) {
            d9.b1 b1Var = (d9.b1) a0Var.e(b10);
            if (b1Var != null) {
                if (b1Var.c()) {
                    b1Var.e(null);
                } else {
                    z3 = true;
                }
            }
            a0Var.g(b10);
        }
        if (!z3) {
            this.f2488l0.a();
        }
    }

    public final void d1() {
        char c10;
        long j7;
        long j9;
        long j10;
        char c11;
        long j11;
        y0.a0 a0Var = this.D0;
        Object[] objArr = a0Var.f9547c;
        long[] jArr = a0Var.f9545a;
        int length = jArr.length - 2;
        char c12 = 7;
        long j12 = -9187201950435737472L;
        if (length >= 0) {
            int i10 = 0;
            j9 = 128;
            while (true) {
                long j13 = jArr[i10];
                j10 = 255;
                if ((((~j13) << c12) & j13 & j12) != j12) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j13 & 255) < 128) {
                            c11 = c12;
                            j11 = j12;
                            ((d9.b1) objArr[(i10 << 3) + i12]).e(null);
                        } else {
                            c11 = c12;
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i12++;
                        c12 = c11;
                        j12 = j11;
                    }
                    c10 = c12;
                    j7 = j12;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    c10 = c12;
                    j7 = j12;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c12 = c10;
                j12 = j7;
            }
        } else {
            c10 = 7;
            j7 = -9187201950435737472L;
            j9 = 128;
            j10 = 255;
        }
        a0Var.a();
        y0.a0 a0Var2 = this.E0;
        Object[] objArr2 = a0Var2.f9547c;
        long[] jArr2 = a0Var2.f9545a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j14 = jArr2[i13];
                if ((((~j14) << c10) & j14 & j7) != j7) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j14 & j10) >= j9) {
                            j14 >>= 8;
                        } else {
                            ((c0) objArr2[(i13 << 3) + i15]).getClass();
                            throw null;
                        }
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        a0Var2.a();
    }
}
