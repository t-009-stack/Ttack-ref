package k2;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f5568a;

    /* renamed from: b, reason: collision with root package name */
    public int[] f5569b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f5570c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f5571d;
    public HashMap e;

    /* renamed from: f, reason: collision with root package name */
    public y0.w f5572f;

    /* renamed from: g, reason: collision with root package name */
    public int f5573g;

    /* renamed from: h, reason: collision with root package name */
    public int f5574h;

    /* renamed from: i, reason: collision with root package name */
    public int f5575i;

    /* renamed from: j, reason: collision with root package name */
    public int f5576j;

    /* renamed from: k, reason: collision with root package name */
    public int f5577k;

    /* renamed from: l, reason: collision with root package name */
    public int f5578l;

    /* renamed from: m, reason: collision with root package name */
    public int f5579m;

    /* renamed from: n, reason: collision with root package name */
    public int f5580n;

    /* renamed from: o, reason: collision with root package name */
    public int f5581o;

    /* renamed from: p, reason: collision with root package name */
    public final o0 f5582p;

    /* renamed from: q, reason: collision with root package name */
    public final o0 f5583q;

    /* renamed from: r, reason: collision with root package name */
    public final o0 f5584r;

    /* renamed from: s, reason: collision with root package name */
    public y0.w f5585s;

    /* renamed from: t, reason: collision with root package name */
    public int f5586t;

    /* renamed from: u, reason: collision with root package name */
    public int f5587u;

    /* renamed from: v, reason: collision with root package name */
    public int f5588v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5589w;

    /* renamed from: x, reason: collision with root package name */
    public y0.v f5590x;

    public j2(g2 g2Var) {
        this.f5568a = g2Var;
        int[] iArr = g2Var.P;
        this.f5569b = iArr;
        Object[] objArr = g2Var.R;
        this.f5570c = objArr;
        this.f5571d = g2Var.X;
        this.e = g2Var.Y;
        this.f5572f = g2Var.Z;
        int i10 = g2Var.Q;
        this.f5573g = i10;
        this.f5574h = (iArr.length / 5) - i10;
        int i11 = g2Var.S;
        this.f5577k = i11;
        this.f5578l = objArr.length - i11;
        this.f5579m = i10;
        this.f5582p = new o0(0, (byte) 0);
        this.f5583q = new o0(0, (byte) 0);
        this.f5584r = new o0(0, (byte) 0);
        this.f5587u = i10;
        this.f5588v = -1;
    }

    public static int i(int i10, int i11, int i12, int i13) {
        if (i10 > i11) {
            return -(((i13 - i12) - i10) + 1);
        }
        return i10;
    }

    public static void z(j2 j2Var) {
        int i10 = j2Var.f5588v;
        int r4 = j2Var.r(i10);
        int[] iArr = j2Var.f5569b;
        int i11 = (r4 * 5) + 1;
        int i12 = iArr[i11];
        if ((i12 & 134217728) == 0) {
            int i13 = (i12 & (-134217729)) | 134217728;
            iArr[i11] = i13;
            if ((67108864 & i13) != 0) {
                return;
            }
            j2Var.T(j2Var.E(i10, iArr));
        }
    }

    public final void A(g2 g2Var, int i10) {
        if (this.f5580n <= 0) {
            u.a("Check failed");
        }
        if (i10 == 0 && this.f5586t == 0 && this.f5568a.Q == 0) {
            int[] iArr = g2Var.P;
            int i11 = iArr[(i10 * 5) + 3];
            int i12 = g2Var.Q;
            if (i11 == i12) {
                int[] iArr2 = this.f5569b;
                Object[] objArr = this.f5570c;
                ArrayList arrayList = this.f5571d;
                HashMap hashMap = this.e;
                y0.w wVar = this.f5572f;
                Object[] objArr2 = g2Var.R;
                int i13 = g2Var.S;
                HashMap hashMap2 = g2Var.Y;
                y0.w wVar2 = g2Var.Z;
                this.f5569b = iArr;
                this.f5570c = objArr2;
                this.f5571d = g2Var.X;
                this.f5573g = i12;
                this.f5574h = (iArr.length / 5) - i12;
                this.f5577k = i13;
                this.f5578l = objArr2.length - i13;
                this.f5579m = i12;
                this.e = hashMap2;
                this.f5572f = wVar2;
                g2Var.P = iArr2;
                g2Var.Q = 0;
                g2Var.R = objArr;
                g2Var.S = 0;
                g2Var.X = arrayList;
                g2Var.Y = hashMap;
                g2Var.Z = wVar;
                return;
            }
        }
        j2 d10 = g2Var.d();
        try {
            s.v(d10, i10, this, true, true, false);
            d10.e(true);
        } catch (Throwable th) {
            d10.e(false);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r2 = r8.f5569b;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        d8.l.S(r4 + r3, r3, r5, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        d8.l.S(r5, r5 + r4, r3 + r4, r2, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B(int r9) {
        /*
            r8 = this;
            int r0 = r8.f5574h
            int r1 = r8.f5573g
            if (r1 == r9) goto Lad
            java.util.ArrayList r2 = r8.f5571d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            int r2 = r8.f5574h
            int r3 = r8.o()
            int r3 = r3 - r2
            if (r1 >= r9) goto L39
            java.util.ArrayList r2 = r8.f5571d
            int r2 = k2.i2.b(r2, r1, r3)
        L1d:
            java.util.ArrayList r4 = r8.f5571d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f5571d
            java.lang.Object r4 = r4.get(r2)
            k2.a r4 = (k2.a) r4
            int r5 = r4.f5535a
            if (r5 >= 0) goto L5b
            int r5 = r5 + r3
            if (r5 >= r9) goto L5b
            r4.f5535a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            java.util.ArrayList r2 = r8.f5571d
            int r2 = k2.i2.b(r2, r9, r3)
        L3f:
            java.util.ArrayList r4 = r8.f5571d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f5571d
            java.lang.Object r4 = r4.get(r2)
            k2.a r4 = (k2.a) r4
            int r5 = r4.f5535a
            if (r5 < 0) goto L5b
            int r5 = r3 - r5
            int r5 = -r5
            r4.f5535a = r5
            int r2 = r2 + 1
            goto L3f
        L5b:
            if (r0 <= 0) goto L72
            int[] r2 = r8.f5569b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6c
            int r4 = r4 + r3
            d8.l.S(r4, r3, r5, r2, r2)
            goto L72
        L6c:
            int r6 = r5 + r4
            int r3 = r3 + r4
            d8.l.S(r5, r6, r3, r2, r2)
        L72:
            if (r9 >= r1) goto L76
            int r1 = r9 + r0
        L76:
            int r2 = r8.o()
            if (r1 >= r2) goto L7d
            goto L82
        L7d:
            java.lang.String r3 = "Check failed"
            k2.u.a(r3)
        L82:
            if (r1 >= r2) goto Lad
            int[] r3 = r8.f5569b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L91
            r6 = r3
            goto L97
        L91:
            int r6 = r8.p()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L97:
            if (r6 >= r9) goto L9a
            goto La1
        L9a:
            int r7 = r8.p()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        La1:
            if (r6 == r3) goto La7
            int[] r3 = r8.f5569b
            r3[r4] = r6
        La7:
            int r1 = r1 + 1
            if (r1 != r9) goto L82
            int r1 = r1 + r0
            goto L82
        Lad:
            r8.f5573g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.j2.B(int):void");
    }

    public final void C(int i10, int i11) {
        boolean z3;
        boolean z10;
        int i12 = this.f5578l;
        int i13 = this.f5577k;
        int i14 = this.f5579m;
        if (i13 != i10) {
            Object[] objArr = this.f5570c;
            if (i10 < i13) {
                System.arraycopy(objArr, i10, objArr, i10 + i12, i13 - i10);
            } else {
                int i15 = i13 + i12;
                System.arraycopy(objArr, i15, objArr, i13, (i10 + i12) - i15);
            }
        }
        int min = Math.min(i11 + 1, p());
        if (i14 != min) {
            int length = this.f5570c.length - i12;
            if (min < i14) {
                int r4 = r(min);
                int r10 = r(i14);
                int i16 = this.f5573g;
                while (r4 < r10) {
                    int i17 = (r4 * 5) + 4;
                    int i18 = this.f5569b[i17];
                    if (i18 >= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        u.a("Unexpected anchor value, expected a positive anchor");
                    }
                    this.f5569b[i17] = -((length - i18) + 1);
                    r4++;
                    if (r4 == i16) {
                        r4 += this.f5574h;
                    }
                }
            } else {
                int r11 = r(i14);
                int r12 = r(min);
                while (r11 < r12) {
                    int i19 = (r11 * 5) + 4;
                    int i20 = this.f5569b[i19];
                    if (i20 < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        u.a("Unexpected anchor value, expected a negative anchor");
                    }
                    this.f5569b[i19] = i20 + length + 1;
                    r11++;
                    if (r11 == this.f5573g) {
                        r11 += this.f5574h;
                    }
                }
            }
            this.f5579m = min;
        }
        this.f5577k = i10;
    }

    public final Object D(int i10) {
        int r4 = r(i10);
        int[] iArr = this.f5569b;
        if ((iArr[(r4 * 5) + 1] & 1073741824) != 0) {
            return this.f5570c[h(g(r4, iArr))];
        }
        return null;
    }

    public final int E(int i10, int[] iArr) {
        int i11 = iArr[(r(i10) * 5) + 2];
        if (i11 > -2) {
            return i11;
        }
        return (p() + i11) - (-2);
    }

    public final Object F(Object obj) {
        if (this.f5580n > 0) {
            x(1, this.f5588v);
        }
        Object[] objArr = this.f5570c;
        int i10 = this.f5575i;
        this.f5575i = i10 + 1;
        Object obj2 = objArr[h(i10)];
        if (this.f5575i > this.f5576j) {
            u.a("Writing to an invalid slot");
        }
        this.f5570c[h(this.f5575i - 1)] = obj;
        return obj2;
    }

    public final void G() {
        int i10;
        int i11;
        y0.v vVar = this.f5590x;
        if (vVar != null) {
            while (vVar.f9613b != 0) {
                int F = s.F(vVar);
                int r4 = r(F);
                int i12 = F + 1;
                int u10 = u(F) + F;
                while (true) {
                    i10 = 0;
                    if (i12 < u10) {
                        if ((this.f5569b[(r(i12) * 5) + 1] & 201326592) != 0) {
                            i11 = 1;
                            break;
                        }
                        i12 += u(i12);
                    } else {
                        i11 = 0;
                        break;
                    }
                }
                int[] iArr = this.f5569b;
                int i13 = (r4 * 5) + 1;
                int i14 = iArr[i13];
                if ((67108864 & i14) != 0) {
                    i10 = 1;
                }
                if (i10 != i11) {
                    iArr[i13] = (i11 << 26) | ((-67108865) & i14);
                    int E = E(F, iArr);
                    if (E >= 0) {
                        s.k(vVar, E);
                    }
                }
            }
        }
    }

    public final boolean H() {
        boolean z3;
        if (this.f5580n == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot remove group while inserting");
        }
        int i10 = this.f5586t;
        int i11 = this.f5575i;
        int g5 = g(r(i10), this.f5569b);
        int L = L();
        O(this.f5588v);
        y0.v vVar = this.f5590x;
        if (vVar != null) {
            while (true) {
                int i12 = vVar.f9613b;
                if (i12 == 0) {
                    break;
                }
                if (i12 != 0) {
                    if (vVar.f9612a[0] < i10) {
                        break;
                    }
                    s.F(vVar);
                } else {
                    z0.a.e("IntList is empty.");
                    throw null;
                }
            }
        }
        boolean I = I(i10, this.f5586t - i10);
        J(g5, this.f5575i - g5, i10 - 1);
        this.f5586t = i10;
        this.f5575i = i11;
        this.f5581o -= L;
        return I;
    }

    public final boolean I(int i10, int i11) {
        boolean z3 = false;
        if (i11 > 0) {
            ArrayList arrayList = this.f5571d;
            B(i10);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.e;
                int i12 = i10 + i11;
                int b10 = i2.b(this.f5571d, i12, o() - this.f5574h);
                if (b10 >= this.f5571d.size()) {
                    b10--;
                }
                int i13 = b10 + 1;
                int i14 = 0;
                while (b10 >= 0) {
                    a aVar = (a) this.f5571d.get(b10);
                    int c10 = c(aVar);
                    if (c10 < i10) {
                        break;
                    }
                    if (c10 < i12) {
                        aVar.f5535a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i14 == 0) {
                            i14 = b10 + 1;
                        }
                        i13 = b10;
                    }
                    b10--;
                }
                if (i13 < i14) {
                    z3 = true;
                }
                if (z3) {
                    this.f5571d.subList(i13, i14).clear();
                }
            }
            this.f5573g = i10;
            this.f5574h += i11;
            int i15 = this.f5579m;
            if (i15 > i10) {
                this.f5579m = Math.max(i10, i15 - i11);
            }
            int i16 = this.f5587u;
            if (i16 >= this.f5573g) {
                this.f5587u = i16 - i11;
            }
            int i17 = this.f5588v;
            if (i17 >= 0 && (this.f5569b[(r(i17) * 5) + 1] & 67108864) != 0) {
                T(i17);
            }
        }
        return z3;
    }

    public final void J(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.f5578l;
            int i14 = i10 + i11;
            C(i14, i12);
            this.f5577k = i10;
            this.f5578l = i13 + i11;
            d8.l.b0(this.f5570c, i10, i14);
            int i15 = this.f5576j;
            if (i15 >= i10) {
                this.f5576j = i15 - i11;
            }
        }
    }

    public final Object K(int i10, Object obj, int i11) {
        int N = N(r(i10), this.f5569b);
        int g5 = g(r(i10 + 1), this.f5569b);
        int i12 = N + i11;
        if (i12 < N || i12 >= g5) {
            u.a("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        int h6 = h(i12);
        Object[] objArr = this.f5570c;
        Object obj2 = objArr[h6];
        objArr[h6] = obj;
        return obj2;
    }

    public final int L() {
        int r4 = r(this.f5586t);
        int a10 = i2.a(r4, this.f5569b) + this.f5586t;
        this.f5586t = a10;
        this.f5575i = g(r(a10), this.f5569b);
        int i10 = this.f5569b[(r4 * 5) + 1];
        if ((1073741824 & i10) != 0) {
            return 1;
        }
        return i10 & 67108863;
    }

    public final void M() {
        int i10 = this.f5587u;
        this.f5586t = i10;
        this.f5575i = g(r(i10), this.f5569b);
    }

    public final int N(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f5570c.length - this.f5578l;
        }
        int c10 = i2.c(i10, iArr);
        int i11 = this.f5578l;
        int length = this.f5570c.length;
        if (c10 < 0) {
            return (length - i11) + c10 + 1;
        }
        return c10;
    }

    public final n0 O(int i10) {
        a R;
        HashMap hashMap = this.e;
        if (hashMap == null || (R = R(i10)) == null) {
            return null;
        }
        return (n0) hashMap.get(R);
    }

    public final void P() {
        if (this.f5580n != 0) {
            u.a("Key must be supplied when inserting");
        }
        f fVar = m.f5607a;
        Q(0, fVar, fVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(int i10, Object obj, Object obj2, boolean z3) {
        Object[] objArr;
        int i11;
        int i12;
        int i13;
        int i14 = this.f5588v;
        if (this.f5580n > 0) {
            objArr = true;
        } else {
            objArr = false;
        }
        this.f5584r.d(this.f5581o);
        f fVar = m.f5607a;
        if (objArr != false) {
            int i15 = this.f5586t;
            int g5 = g(r(i15), this.f5569b);
            w(1);
            this.f5575i = g5;
            this.f5576j = g5;
            int r4 = r(i15);
            if (obj != fVar) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            if (!z3 && obj2 != fVar) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            int i16 = i(g5, this.f5577k, this.f5578l, this.f5570c.length);
            if (i16 >= 0 && this.f5579m < i15) {
                i16 = -(((this.f5570c.length - this.f5578l) - i16) + 1);
            }
            int[] iArr = this.f5569b;
            int i17 = this.f5588v;
            int i18 = r4 * 5;
            iArr[i18] = i10;
            iArr[i18 + 1] = ((z3 ? 1 : 0) << 30) | (i12 << 29) | (i13 << 28);
            iArr[i18 + 2] = i17;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = i16;
            int i19 = (z3 ? 1 : 0) + i12 + i13;
            if (i19 > 0) {
                x(i19, i15);
                Object[] objArr2 = this.f5570c;
                int i20 = this.f5575i;
                if (z3) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                if (i12 != 0) {
                    objArr2[i20] = obj;
                    i20++;
                }
                if (i13 != 0) {
                    objArr2[i20] = obj2;
                    i20++;
                }
                this.f5575i = i20;
            }
            this.f5581o = 0;
            i11 = i15 + 1;
            this.f5588v = i15;
            this.f5586t = i11;
            if (i14 >= 0) {
                O(i14);
            }
        } else {
            this.f5582p.d(i14);
            this.f5583q.d((o() - this.f5574h) - this.f5587u);
            int i21 = this.f5586t;
            int r10 = r(i21);
            if (!s8.j.b(obj2, fVar)) {
                if (z3) {
                    U(this.f5586t, obj2);
                } else {
                    S(obj2);
                }
            }
            this.f5575i = N(r10, this.f5569b);
            this.f5576j = g(r(this.f5586t + 1), this.f5569b);
            int[] iArr2 = this.f5569b;
            int i22 = r10 * 5;
            this.f5581o = iArr2[i22 + 1] & 67108863;
            this.f5588v = i21;
            this.f5586t = i21 + 1;
            i11 = i21 + iArr2[i22 + 3];
        }
        this.f5587u = i11;
    }

    public final a R(int i10) {
        ArrayList arrayList;
        int e;
        if (i10 < 0 || i10 >= p() || (e = i2.e((arrayList = this.f5571d), i10, p())) < 0) {
            return null;
        }
        return (a) arrayList.get(e);
    }

    public final void S(Object obj) {
        int r4 = r(this.f5586t);
        int i10 = (r4 * 5) + 1;
        if ((this.f5569b[i10] & 268435456) == 0) {
            u.a("Updating the data of a group that was not created with a data slot");
        }
        Object[] objArr = this.f5570c;
        int[] iArr = this.f5569b;
        objArr[h(Integer.bitCount(iArr[i10] >> 29) + g(r4, iArr))] = obj;
    }

    public final void T(int i10) {
        if (i10 >= 0) {
            y0.v vVar = this.f5590x;
            if (vVar == null) {
                vVar = new y0.v();
                this.f5590x = vVar;
            }
            s.k(vVar, i10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r1[(r0 * 5) + 1] & 1073741824) != 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.r(r5)
            int[] r1 = r4.f5569b
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            k2.u.a(r5)
        L2e:
            java.lang.Object[] r5 = r4.f5570c
            int[] r1 = r4.f5569b
            int r0 = r4.g(r0, r1)
            int r4 = r4.h(r0)
            r5[r4] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.j2.U(int, java.lang.Object):void");
    }

    public final void a(int i10) {
        boolean z3;
        boolean z10;
        boolean z11 = false;
        if (i10 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot seek backwards");
        }
        if (this.f5580n <= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            p1.b("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.f5586t + i10;
        if (i11 >= this.f5588v && i11 <= this.f5587u) {
            z11 = true;
        }
        if (!z11) {
            u.a("Cannot seek outside the current group (" + this.f5588v + '-' + this.f5587u + ')');
        }
        this.f5586t = i11;
        int g5 = g(r(i11), this.f5569b);
        this.f5575i = g5;
        this.f5576j = g5;
    }

    public final a b(int i10) {
        ArrayList arrayList = this.f5571d;
        int e = i2.e(arrayList, i10, p());
        if (e < 0) {
            if (i10 > this.f5573g) {
                i10 = -(p() - i10);
            }
            a aVar = new a(i10);
            arrayList.add(-(e + 1), aVar);
            return aVar;
        }
        return (a) arrayList.get(e);
    }

    public final int c(a aVar) {
        int i10 = aVar.f5535a;
        if (i10 < 0) {
            return p() + i10;
        }
        return i10;
    }

    public final void d() {
        int i10 = this.f5580n;
        this.f5580n = i10 + 1;
        if (i10 == 0) {
            this.f5583q.d((o() - this.f5574h) - this.f5587u);
        }
    }

    public final void e(boolean z3) {
        this.f5589w = true;
        if (z3 && this.f5582p.f5617b == 0) {
            B(p());
            C(this.f5570c.length - this.f5578l, this.f5573g);
            int i10 = this.f5577k;
            d8.l.b0(this.f5570c, i10, this.f5578l + i10);
            G();
        }
        int[] iArr = this.f5569b;
        int i11 = this.f5573g;
        Object[] objArr = this.f5570c;
        int i12 = this.f5577k;
        ArrayList arrayList = this.f5571d;
        HashMap hashMap = this.e;
        y0.w wVar = this.f5572f;
        g2 g2Var = this.f5568a;
        if (!g2Var.V) {
            p1.a("Unexpected writer close()");
        }
        g2Var.V = false;
        g2Var.P = iArr;
        g2Var.Q = i11;
        g2Var.R = objArr;
        g2Var.S = i12;
        g2Var.X = arrayList;
        g2Var.Y = hashMap;
        g2Var.Z = wVar;
    }

    public final int f(int i10) {
        return g(r(i10), this.f5569b);
    }

    public final int g(int i10, int[] iArr) {
        if (i10 >= o()) {
            return this.f5570c.length - this.f5578l;
        }
        int i11 = iArr[(i10 * 5) + 4];
        int i12 = this.f5578l;
        int length = this.f5570c.length;
        if (i11 < 0) {
            return (length - i12) + i11 + 1;
        }
        return i11;
    }

    public final int h(int i10) {
        int i11;
        int i12 = this.f5578l;
        if (i10 < this.f5577k) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        return (i12 * i11) + i10;
    }

    public final void j() {
        boolean z3;
        boolean z10;
        int i10;
        int r4;
        y0.d0 d0Var;
        int i11 = 0;
        if (this.f5580n > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i12 = this.f5586t;
        int i13 = this.f5587u;
        int i14 = this.f5588v;
        int r10 = r(i14);
        int i15 = this.f5581o;
        int i16 = i12 - i14;
        int i17 = r10 * 5;
        int i18 = i17 + 1;
        if ((this.f5569b[i18] & 1073741824) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        o0 o0Var = this.f5584r;
        if (z3) {
            y0.w wVar = this.f5585s;
            if (wVar != null && (d0Var = (y0.d0) wVar.b(i14)) != null) {
                Object[] objArr = d0Var.f9559a;
                int i19 = d0Var.f9560b;
                for (int i20 = 0; i20 < i19; i20++) {
                    F(objArr[i20]);
                }
            }
            int[] iArr = this.f5569b;
            iArr[i17 + 3] = i16;
            i2.d(r10, i15, iArr);
            int c10 = o0Var.c();
            if (z10) {
                i15 = 1;
            }
            this.f5581o = c10 + i15;
            int E = E(i14, this.f5569b);
            this.f5588v = E;
            if (E < 0) {
                r4 = p();
            } else {
                r4 = r(E + 1);
            }
            if (r4 >= 0) {
                i11 = g(r4, this.f5569b);
            }
            this.f5575i = i11;
            this.f5576j = i11;
            return;
        }
        if (i12 != i13) {
            u.a("Expected to be at the end of a group");
        }
        int[] iArr2 = this.f5569b;
        int i21 = i17 + 3;
        int i22 = iArr2[i21];
        int i23 = iArr2[i18] & 67108863;
        iArr2[i21] = i16;
        i2.d(r10, i15, iArr2);
        int c11 = this.f5582p.c();
        this.f5587u = (o() - this.f5574h) - this.f5583q.c();
        this.f5588v = c11;
        int E2 = E(i14, this.f5569b);
        int c12 = o0Var.c();
        this.f5581o = c12;
        if (E2 == c11) {
            if (!z10) {
                i11 = i15 - i23;
            }
            this.f5581o = c12 + i11;
            return;
        }
        int i24 = i16 - i22;
        if (z10) {
            i10 = 0;
        } else {
            i10 = i15 - i23;
        }
        if (i24 != 0 || i10 != 0) {
            while (E2 != 0 && E2 != c11 && (i10 != 0 || i24 != 0)) {
                int r11 = r(E2);
                if (i24 != 0) {
                    int[] iArr3 = this.f5569b;
                    int i25 = (r11 * 5) + 3;
                    iArr3[i25] = iArr3[i25] + i24;
                }
                if (i10 != 0) {
                    int[] iArr4 = this.f5569b;
                    i2.d(r11, (iArr4[(r11 * 5) + 1] & 67108863) + i10, iArr4);
                }
                int[] iArr5 = this.f5569b;
                if ((iArr5[(r11 * 5) + 1] & 1073741824) != 0) {
                    i10 = 0;
                }
                E2 = E(E2, iArr5);
            }
        }
        this.f5581o += i10;
    }

    public final void k() {
        if (this.f5580n <= 0) {
            p1.b("Unbalanced begin/end insert");
        }
        int i10 = this.f5580n - 1;
        this.f5580n = i10;
        if (i10 == 0) {
            if (this.f5584r.f5617b != this.f5582p.f5617b) {
                u.a("startGroup/endGroup mismatch while inserting");
            }
            this.f5587u = (o() - this.f5574h) - this.f5583q.c();
        }
    }

    public final void l(int i10) {
        boolean z3;
        boolean z10 = false;
        if (this.f5580n <= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u.a("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.f5588v;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.f5587u) {
                z10 = true;
            }
            if (!z10) {
                u.a("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.f5586t;
            int i13 = this.f5575i;
            int i14 = this.f5576j;
            this.f5586t = i10;
            P();
            this.f5586t = i12;
            this.f5575i = i13;
            this.f5576j = i14;
        }
    }

    public final void m(int i10, int i11, int i12) {
        if (i10 >= this.f5573g) {
            i10 = -((p() - i10) + 2);
        }
        while (i12 < i11) {
            this.f5569b[(r(i12) * 5) + 2] = i10;
            int i13 = this.f5569b[(r(i12) * 5) + 3] + i12;
            m(i12, i13, i12 + 1);
            i12 = i13;
        }
    }

    public final void n(int i10, r8.e eVar) {
        int i11;
        int i12;
        int i13;
        int i14;
        r8.e eVar2 = eVar;
        int E = E(i10, this.f5569b);
        int p5 = p();
        int u10 = u(i10) + i10;
        int i15 = i10;
        y0.x xVar = null;
        y0.v vVar = null;
        loop0: while (i15 < u10) {
            int f10 = f(i15);
            int i16 = i15 + 1;
            int f11 = f(i16);
            while (f10 < f11) {
                Object obj = this.f5570c[h(f10)];
                if ((obj instanceof b2) && (i14 = ((b2) obj).f5541b) >= 0) {
                    int u11 = u(i15) + i15;
                    int i17 = i16;
                    int i18 = 0;
                    while (i17 < u11 && i18 < i14) {
                        int r4 = r(i17);
                        int i19 = E;
                        int[] iArr = this.f5569b;
                        int i20 = r4 * 5;
                        i17 = iArr[i20 + 3] + i17;
                        if (i17 < u11 && (iArr[i20 + 1] & 536870912) == 0) {
                            i18++;
                        }
                        E = i19;
                    }
                    i13 = E;
                    if (xVar == null) {
                        int[] iArr2 = y0.m.f9590a;
                        xVar = new y0.x();
                    }
                    if (vVar == null) {
                        vVar = new y0.v();
                    }
                    xVar.a(i17);
                    vVar.a(i17);
                    vVar.a(f10);
                } else {
                    i13 = E;
                    eVar2.e(Integer.valueOf(f10), obj);
                }
                f10++;
                E = i13;
            }
            int i21 = E;
            if (i16 < p5) {
                E = E(i16, this.f5569b);
            } else {
                E = -1;
            }
            if (E != i15) {
                int i22 = i21;
                while (true) {
                    if (vVar != null && xVar != null && xVar.e(i15)) {
                        int i23 = vVar.f9613b;
                        int i24 = i23 / 2;
                        int i25 = 0;
                        int i26 = 0;
                        while (i25 < i24) {
                            int i27 = i25 * 2;
                            int i28 = p5;
                            int c10 = vVar.c(i27);
                            if (c10 == i15) {
                                int c11 = vVar.c(i27 + 1);
                                eVar2.e(Integer.valueOf(c11), this.f5570c[h(c11)]);
                            } else if (i27 != i26) {
                                int i29 = i26 + 1;
                                vVar.f(i26, c10);
                                i26 += 2;
                                vVar.f(i29, vVar.c(i27 + 1));
                            } else {
                                i26 += 2;
                            }
                            i25++;
                            eVar2 = eVar;
                            p5 = i28;
                        }
                        i11 = p5;
                        if (i26 != i23) {
                            if (i26 < 0 || i26 > (i12 = vVar.f9613b) || i23 < 0 || i23 > i12) {
                                break loop0;
                            }
                            if (i23 >= i26) {
                                if (i23 != i26) {
                                    if (i23 < i12) {
                                        int[] iArr3 = vVar.f9612a;
                                        d8.l.S(i26, i23, i12, iArr3, iArr3);
                                    }
                                    vVar.f9613b -= i23 - i26;
                                }
                            } else {
                                z0.a.c("The end index must be < start index");
                                throw null;
                            }
                        }
                    } else {
                        i11 = p5;
                    }
                    if (i15 != i10 && i22 != E) {
                        i15 = i22;
                        p5 = i11;
                        i22 = E(i22, this.f5569b);
                        eVar2 = eVar;
                    }
                }
                z0.a.d("Index must be between 0 and size");
                throw null;
            }
            i11 = p5;
            eVar2 = eVar;
            i15 = i16;
            p5 = i11;
        }
    }

    public final int o() {
        return this.f5569b.length / 5;
    }

    public final int p() {
        return o() - this.f5574h;
    }

    public final Object q(int i10) {
        int r4 = r(i10);
        int[] iArr = this.f5569b;
        int i11 = (r4 * 5) + 1;
        if ((iArr[i11] & 268435456) != 0) {
            return this.f5570c[Integer.bitCount(iArr[i11] >> 29) + g(r4, iArr)];
        }
        return m.f5607a;
    }

    public final int r(int i10) {
        int i11;
        int i12 = this.f5574h;
        if (i10 < this.f5573g) {
            i11 = 0;
        } else {
            i11 = 1;
        }
        return (i12 * i11) + i10;
    }

    public final int s(int i10) {
        return this.f5569b[r(i10) * 5];
    }

    public final Object t(int i10) {
        int r4 = r(i10);
        int[] iArr = this.f5569b;
        int i11 = r4 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) != 0) {
            return this.f5570c[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
        }
        return null;
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f5586t + " end=" + this.f5587u + " size = " + p() + " gap=" + this.f5573g + '-' + (this.f5573g + this.f5574h) + ')';
    }

    public final int u(int i10) {
        return i2.a(r(i10), this.f5569b);
    }

    public final boolean v(int i10, int i11) {
        int o10;
        int u10;
        if (i11 == this.f5588v) {
            o10 = this.f5587u;
        } else {
            o0 o0Var = this.f5582p;
            if (i11 > o0Var.b(0)) {
                u10 = u(i11);
            } else {
                int[] iArr = o0Var.f5616a;
                int min = Math.min(iArr.length, o0Var.f5617b);
                int i12 = 0;
                while (true) {
                    if (i12 < min) {
                        if (iArr[i12] == i11) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                if (i12 < 0) {
                    u10 = u(i11);
                } else {
                    o10 = (o() - this.f5574h) - this.f5583q.f5616a[i12];
                }
            }
            o10 = u10 + i11;
        }
        if (i10 <= i11 || i10 >= o10) {
            return false;
        }
        return true;
    }

    public final void w(int i10) {
        int i11;
        if (i10 > 0) {
            int i12 = this.f5586t;
            B(i12);
            int i13 = this.f5573g;
            int i14 = this.f5574h;
            int[] iArr = this.f5569b;
            int length = iArr.length / 5;
            int i15 = length - i14;
            int i16 = 0;
            if (i14 < i10) {
                int max = Math.max(Math.max(length * 2, i15 + i10), 32);
                int[] iArr2 = new int[max * 5];
                int i17 = max - i15;
                d8.l.S(0, 0, i13 * 5, iArr, iArr2);
                d8.l.S((i13 + i17) * 5, (i14 + i13) * 5, length * 5, iArr, iArr2);
                this.f5569b = iArr2;
                i14 = i17;
            }
            int i18 = this.f5587u;
            if (i18 >= i13) {
                this.f5587u = i18 + i10;
            }
            int i19 = i13 + i10;
            this.f5573g = i19;
            this.f5574h = i14 - i10;
            if (i15 > 0) {
                i11 = f(i12 + i10);
            } else {
                i11 = 0;
            }
            if (this.f5579m >= i13) {
                i16 = this.f5577k;
            }
            int i20 = i(i11, i16, this.f5578l, this.f5570c.length);
            for (int i21 = i13; i21 < i19; i21++) {
                this.f5569b[(i21 * 5) + 4] = i20;
            }
            int i22 = this.f5579m;
            if (i22 >= i13) {
                this.f5579m = i22 + i10;
            }
        }
    }

    public final void x(int i10, int i11) {
        if (i10 > 0) {
            C(this.f5575i, i11);
            int i12 = this.f5577k;
            int i13 = this.f5578l;
            if (i13 < i10) {
                Object[] objArr = this.f5570c;
                int length = objArr.length;
                int i14 = length - i13;
                int max = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[max];
                for (int i15 = 0; i15 < max; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = max - i14;
                int i17 = i13 + i12;
                System.arraycopy(objArr, 0, objArr2, 0, i12);
                System.arraycopy(objArr, i17, objArr2, i12 + i16, length - i17);
                this.f5570c = objArr2;
                i13 = i16;
            }
            int i18 = this.f5576j;
            if (i18 >= i12) {
                this.f5576j = i18 + i10;
            }
            this.f5577k = i12 + i10;
            this.f5578l = i13 - i10;
        }
    }

    public final boolean y(int i10) {
        if ((this.f5569b[(r(i10) * 5) + 1] & 1073741824) != 0) {
            return true;
        }
        return false;
    }
}
