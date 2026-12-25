package k2;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f5554a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f5555b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5556c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f5557d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5558f;

    /* renamed from: g, reason: collision with root package name */
    public int f5559g;

    /* renamed from: h, reason: collision with root package name */
    public int f5560h;

    /* renamed from: i, reason: collision with root package name */
    public int f5561i;

    /* renamed from: j, reason: collision with root package name */
    public final o0 f5562j;

    /* renamed from: k, reason: collision with root package name */
    public int f5563k;

    /* renamed from: l, reason: collision with root package name */
    public int f5564l;

    /* renamed from: m, reason: collision with root package name */
    public int f5565m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5566n;

    public f2(g2 g2Var) {
        this.f5554a = g2Var;
        this.f5555b = g2Var.P;
        int i10 = g2Var.Q;
        this.f5556c = i10;
        this.f5557d = g2Var.R;
        this.e = g2Var.S;
        this.f5560h = i10;
        this.f5561i = -1;
        this.f5562j = new o0(0, (byte) 0);
    }

    public final a a(int i10) {
        ArrayList arrayList = this.f5554a.X;
        int e = i2.e(arrayList, i10, this.f5556c);
        if (e < 0) {
            a aVar = new a(i10);
            arrayList.add(-(e + 1), aVar);
            return aVar;
        }
        return (a) arrayList.get(e);
    }

    public final Object b(int i10, int[] iArr) {
        int bitCount;
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((268435456 & i12) != 0) {
            Object[] objArr = this.f5557d;
            if (i11 >= iArr.length) {
                bitCount = iArr.length;
            } else {
                bitCount = iArr[i11 + 4] + Integer.bitCount(i12 >> 29);
            }
            return objArr[bitCount];
        }
        return m.f5607a;
    }

    public final void c() {
        this.f5558f = true;
        g2 g2Var = this.f5554a;
        g2Var.getClass();
        if (this.f5554a != g2Var || g2Var.T <= 0) {
            u.a("Unexpected reader close()");
        }
        g2Var.T--;
        this.f5557d = new Object[0];
    }

    public final boolean d(int i10) {
        if ((this.f5555b[(i10 * 5) + 1] & 67108864) != 0) {
            return true;
        }
        return false;
    }

    public final void e() {
        boolean z3;
        int a10;
        int i10;
        if (this.f5563k == 0) {
            if (this.f5559g == this.f5560h) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                u.a("endGroup() not called at the end of a group");
            }
            int i11 = (this.f5561i * 5) + 2;
            int[] iArr = this.f5555b;
            int i12 = iArr[i11];
            this.f5561i = i12;
            int i13 = this.f5556c;
            if (i12 < 0) {
                a10 = i13;
            } else {
                a10 = i2.a(i12, iArr) + i12;
            }
            this.f5560h = a10;
            int c10 = this.f5562j.c();
            if (c10 < 0) {
                this.f5564l = 0;
                this.f5565m = 0;
                return;
            }
            this.f5564l = c10;
            if (i12 >= i13 - 1) {
                i10 = this.e;
            } else {
                i10 = iArr[((i12 + 1) * 5) + 4];
            }
            this.f5565m = i10;
        }
    }

    public final Object f() {
        int i10 = this.f5559g;
        if (i10 < this.f5560h) {
            return b(i10, this.f5555b);
        }
        return 0;
    }

    public final int g() {
        int i10 = this.f5559g;
        if (i10 < this.f5560h) {
            return this.f5555b[i10 * 5];
        }
        return 0;
    }

    public final Object h(int i10, int i11) {
        int i12;
        int[] iArr = this.f5555b;
        int c10 = i2.c(i10, iArr);
        int i13 = i10 + 1;
        if (i13 < this.f5556c) {
            i12 = iArr[(i13 * 5) + 4];
        } else {
            i12 = this.e;
        }
        int i14 = c10 + i11;
        if (i14 < i12) {
            return this.f5557d[i14];
        }
        return m.f5607a;
    }

    public final int i(int i10) {
        return this.f5555b[i10 * 5];
    }

    public final boolean j(int i10) {
        if ((this.f5555b[(i10 * 5) + 1] & 134217728) != 0) {
            return true;
        }
        return false;
    }

    public final boolean k(int i10) {
        if ((this.f5555b[(i10 * 5) + 1] & 536870912) != 0) {
            return true;
        }
        return false;
    }

    public final boolean l(int i10) {
        if ((this.f5555b[(i10 * 5) + 1] & 1073741824) != 0) {
            return true;
        }
        return false;
    }

    public final Object m() {
        int i10;
        if (this.f5563k <= 0 && (i10 = this.f5564l) < this.f5565m) {
            this.f5566n = true;
            Object[] objArr = this.f5557d;
            this.f5564l = i10 + 1;
            return objArr[i10];
        }
        this.f5566n = false;
        return m.f5607a;
    }

    public final Object n(int i10) {
        int i11 = i10 * 5;
        int[] iArr = this.f5555b;
        int i12 = iArr[i11 + 1] & 1073741824;
        if (i12 != 0) {
            if (i12 != 0) {
                return this.f5557d[iArr[i11 + 4]];
            }
            return m.f5607a;
        }
        return null;
    }

    public final int o(int i10) {
        return this.f5555b[(i10 * 5) + 1] & 67108863;
    }

    public final Object p(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) != 0) {
            return this.f5557d[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
        }
        return null;
    }

    public final int q(int i10) {
        return this.f5555b[(i10 * 5) + 2];
    }

    public final void r(int i10) {
        boolean z3;
        int i11;
        if (this.f5563k == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot reposition while in an empty region");
        }
        this.f5559g = i10;
        int[] iArr = this.f5555b;
        int i12 = this.f5556c;
        if (i10 < i12) {
            i11 = iArr[(i10 * 5) + 2];
        } else {
            i11 = -1;
        }
        if (i11 != this.f5561i) {
            this.f5561i = i11;
            if (i11 < 0) {
                this.f5560h = i12;
            } else {
                this.f5560h = i2.a(i11, iArr) + i11;
            }
            this.f5564l = 0;
            this.f5565m = 0;
        }
    }

    public final int s() {
        boolean z3;
        int i10 = 1;
        if (this.f5563k == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot skip while in an empty region");
        }
        int i11 = this.f5559g;
        int[] iArr = this.f5555b;
        if ((iArr[(i11 * 5) + 1] & 1073741824) == 0) {
            i10 = iArr[(i11 * 5) + 1] & 67108863;
        }
        this.f5559g = i2.a(i11, iArr) + i11;
        return i10;
    }

    public final void t() {
        boolean z3;
        if (this.f5563k == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot skip the enclosing group while in an empty region");
        }
        this.f5559g = this.f5560h;
        this.f5564l = 0;
        this.f5565m = 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f5559g);
        sb2.append(", key=");
        sb2.append(g());
        sb2.append(", parent=");
        sb2.append(this.f5561i);
        sb2.append(", end=");
        return a1.a.o(sb2, this.f5560h, ')');
    }

    public final void u() {
        boolean z3;
        int i10;
        if (this.f5563k <= 0) {
            int i11 = this.f5561i;
            int i12 = this.f5559g;
            int[] iArr = this.f5555b;
            if (iArr[(i12 * 5) + 2] == i11) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                p1.a("Invalid slot table detected");
            }
            int i13 = this.f5564l;
            int i14 = this.f5565m;
            o0 o0Var = this.f5562j;
            if (i13 == 0 && i14 == 0) {
                o0Var.d(-1);
            } else {
                o0Var.d(i13);
            }
            this.f5561i = i12;
            this.f5560h = i2.a(i12, iArr) + i12;
            int i15 = i12 + 1;
            this.f5559g = i15;
            this.f5564l = i2.c(i12, iArr);
            if (i12 >= this.f5556c - 1) {
                i10 = this.e;
            } else {
                i10 = iArr[(i15 * 5) + 4];
            }
            this.f5565m = i10;
        }
    }
}
