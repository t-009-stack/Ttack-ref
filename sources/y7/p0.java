package y7;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: k, reason: collision with root package name */
    public static final byte[] f10130k;

    /* renamed from: l, reason: collision with root package name */
    public static final byte[] f10131l;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10132a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10133b;

    /* renamed from: c, reason: collision with root package name */
    public final l f10134c;

    /* renamed from: d, reason: collision with root package name */
    public final l f10135d;
    public final l e;

    /* renamed from: f, reason: collision with root package name */
    public final q0 f10136f;

    /* renamed from: g, reason: collision with root package name */
    public double f10137g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10138h;

    /* renamed from: i, reason: collision with root package name */
    public int f10139i;

    /* renamed from: j, reason: collision with root package name */
    public int f10140j;

    static {
        Charset charset = a9.b.f263a;
        byte[] bytes = "yes".getBytes(charset);
        s8.j.e("getBytes(...)", bytes);
        f10130k = bytes;
        byte[] bytes2 = "true".getBytes(charset);
        s8.j.e("getBytes(...)", bytes2);
        f10131l = bytes2;
    }

    public p0(byte[] bArr, int i10, int i11) {
        s8.j.f("data", bArr);
        this.f10132a = bArr;
        this.f10133b = 4096;
        this.f10134c = new l();
        this.f10135d = new l();
        this.e = new l();
        q0 q0Var = new q0();
        this.f10136f = q0Var;
        q0Var.d(bArr, i10, i11);
        while (this.f10136f.c()) {
            long f10 = this.f10136f.f();
            if (f10 == 18) {
                this.f10136f.a();
                l lVar = this.f10134c;
                q0 q0Var2 = this.f10136f;
                int i12 = q0Var2.e;
                int i13 = q0Var2.f10151f;
                k2.o0 o0Var = (k2.o0) lVar.f10067a;
                o0Var.a(i12);
                o0Var.a(i13);
            } else if (f10 == 26) {
                this.f10136f.a();
                l lVar2 = this.f10135d;
                q0 q0Var3 = this.f10136f;
                int i14 = q0Var3.e;
                int i15 = q0Var3.f10151f;
                k2.o0 o0Var2 = (k2.o0) lVar2.f10067a;
                o0Var2.a(i14);
                o0Var2.a(i15);
            } else if (f10 == 34) {
                this.f10136f.a();
                l lVar3 = this.e;
                q0 q0Var4 = this.f10136f;
                int i16 = q0Var4.e;
                int i17 = q0Var4.f10151f;
                k2.o0 o0Var3 = (k2.o0) lVar3.f10067a;
                o0Var3.a(i16);
                o0Var3.a(i17);
            } else if (f10 == 40) {
                this.f10133b = (int) f2.e.m(this.f10136f.f(), 256L, 65536L);
            } else {
                this.f10136f.e((int) (f10 & 7));
            }
        }
    }

    public final boolean a(int i10, byte[] bArr) {
        s8.j.f("text", bArr);
        if (c(i10) == 1) {
            if (j.j(this.f10132a, this.f10139i, this.f10140j, bArr)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean b(int i10) {
        int c10 = c(i10);
        if (c10 != 1) {
            if (c10 != 2) {
                if (c10 != 3) {
                    return false;
                }
                return this.f10138h;
            }
            if (this.f10137g == 0.0d) {
                return false;
            }
            return true;
        }
        int i11 = this.f10139i;
        int i12 = this.f10140j;
        byte[] bArr = f10130k;
        byte[] bArr2 = this.f10132a;
        if (!j.j(bArr2, i11, i12, bArr) && !j.j(bArr2, this.f10139i, this.f10140j, f10131l)) {
            return false;
        }
        return true;
    }

    public final int c(int i10) {
        boolean z3;
        if (i10 >= 0) {
            l lVar = this.e;
            if (i10 < lVar.b()) {
                int i11 = i10 * 2;
                int[] iArr = ((k2.o0) lVar.f10067a).f5616a;
                int i12 = iArr[i11];
                int i13 = iArr[i11 + 1];
                q0 q0Var = this.f10136f;
                q0Var.d(this.f10132a, i12, i13);
                int i14 = 0;
                while (q0Var.c()) {
                    long f10 = q0Var.f();
                    long j7 = f10 >>> 3;
                    if (j7 == 1) {
                        q0Var.a();
                        this.f10139i = q0Var.e;
                        this.f10140j = q0Var.f10151f;
                        i14 = 1;
                    } else {
                        if (j7 == 2) {
                            this.f10137g = Float.intBitsToFloat((int) q0Var.b(4));
                        } else if (j7 == 3) {
                            this.f10137g = Double.longBitsToDouble(q0Var.b(8));
                        } else if (j7 == 4) {
                            this.f10137g = q0Var.f();
                        } else if (j7 == 5) {
                            this.f10137g = a.a.C(q0Var.f());
                        } else if (j7 == 6) {
                            long f11 = q0Var.f();
                            this.f10137g = (-(f11 & 1)) ^ (f11 >>> 1);
                        } else if (j7 == 7) {
                            if (q0Var.f() != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            this.f10138h = z3;
                            i14 = 3;
                        } else {
                            q0Var.e((int) (f10 & 7));
                        }
                        i14 = 2;
                    }
                }
                return i14;
            }
        }
        return 0;
    }

    public final Double d(int i10) {
        int c10 = c(i10);
        if (c10 != 1) {
            if (c10 == 2) {
                return Double.valueOf(this.f10137g);
            }
        } else {
            int i11 = this.f10139i;
            String str = new String(this.f10132a, i11, this.f10140j - i11, a9.b.f263a);
            int i12 = 0;
            while (true) {
                if (i12 >= str.length()) {
                    break;
                }
                if (!a9.n.W("0123456789+-.eE", str.charAt(i12))) {
                    str = null;
                    break;
                }
                i12++;
            }
            if (str != null) {
                return a9.t.G(str);
            }
        }
        return null;
    }

    public final void e(int i10, o0 o0Var) {
        s8.j.f("into", o0Var);
        int i11 = i10 * 2;
        int[] iArr = ((k2.o0) this.f10134c.f10067a).f5616a;
        int i12 = iArr[i11];
        int i13 = iArr[i11 + 1];
        byte[] bArr = this.f10132a;
        s8.j.f("data", bArr);
        o0Var.f10113b = bArr;
        o0Var.f10112a = 0;
        o0Var.f10114c = 0;
        o0Var.f10115d = 0;
        o0Var.e = 0;
        o0Var.f10116f = 0;
        q0 q0Var = o0Var.f10117g;
        q0Var.d(bArr, i12, i13);
        while (q0Var.c()) {
            long f10 = q0Var.f();
            if (f10 == 18) {
                q0Var.a();
                o0Var.f10114c = q0Var.e;
                o0Var.f10115d = q0Var.f10151f;
            } else if (f10 == 24) {
                o0Var.f10112a = (int) q0Var.f();
            } else if (f10 == 34) {
                q0Var.a();
                o0Var.e = q0Var.e;
                o0Var.f10116f = q0Var.f10151f;
            } else {
                q0Var.e((int) (f10 & 7));
            }
        }
    }

    public final int[] f(byte[][] bArr) {
        s8.j.f("wanted", bArr);
        l lVar = this.f10135d;
        int b10 = lVar.b();
        int[] iArr = new int[b10];
        for (int i10 = 0; i10 < b10; i10++) {
            int length = bArr.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    byte[] bArr2 = bArr[i11];
                    int i12 = i10 * 2;
                    int[] iArr2 = ((k2.o0) lVar.f10067a).f5616a;
                    if (j.j(this.f10132a, iArr2[i12], iArr2[i12 + 1], bArr2)) {
                        break;
                    }
                    i11++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            iArr[i10] = i11;
        }
        return iArr;
    }

    public final String g(int i10) {
        int c10 = c(i10);
        if (c10 != 1) {
            if (c10 != 2) {
                if (c10 != 3) {
                    return null;
                }
                if (this.f10138h) {
                    return "yes";
                }
                return "no";
            }
            double d10 = this.f10137g;
            if (d10 == j.h(d10) && Math.abs(this.f10137g) < 1.0E15d) {
                return String.valueOf((long) this.f10137g);
            }
            return String.valueOf(this.f10137g);
        }
        int i11 = this.f10139i;
        int i12 = this.f10140j;
        if (i11 == i12) {
            return null;
        }
        Charset charset = a9.b.f263a;
        return new String(this.f10132a, i11, i12 - i11, charset);
    }
}
