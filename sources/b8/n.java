package b8;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final p f956a;

    /* renamed from: b, reason: collision with root package name */
    public final q f957b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[][] f958c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f959d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f960f;

    /* renamed from: g, reason: collision with root package name */
    public int f961g;

    /* renamed from: h, reason: collision with root package name */
    public int f962h;

    /* renamed from: i, reason: collision with root package name */
    public int f963i;

    public n(p pVar, q qVar) {
        s8.j.f("database", pVar);
        s8.j.f("table", qVar);
        this.f956a = pVar;
        this.f957b = qVar;
        int i10 = qVar.f981b;
        this.f958c = new byte[i10 + 1];
        this.f959d = new int[i10 + 1];
        this.f960f = new byte[0];
    }

    public static int b(byte[] bArr) {
        return (d1.a(9, bArr) - 11) / 2;
    }

    public static int d(byte[] bArr, int i10, int i11) {
        int i12 = i10 * 2;
        int i13 = i12 + 11;
        if (i10 >= 0 && i12 + 12 < bArr.length) {
            int a10 = d1.a(i13, bArr);
            if (i11 + a10 <= bArr.length) {
                return a10;
            }
            throw new a1("index block", (Exception) null);
        }
        throw new a1("index block", (Exception) null);
    }

    public final byte[] a(int i10) {
        byte[] bArr = this.f958c[i10];
        s8.j.c(bArr);
        int d10 = d(bArr, this.f959d[i10], 5);
        byte[] a10 = this.f956a.a(d1.a(d10 + 2, bArr) | (d1.a(d10, bArr) << 16), this.f957b, (r2.f981b - i10) - 1);
        if (b(a10) > 0) {
            return a10;
        }
        throw new a1("index block", (Exception) null);
    }

    public final void c(int i10, boolean z3, byte[] bArr) {
        int i11;
        int i12;
        int i13;
        if (z3) {
            i11 = 3;
        } else {
            i11 = 5;
        }
        int d10 = d(bArr, i10, i11);
        if (z3) {
            i12 = d10 + 2;
        } else {
            i12 = d10 + 4;
        }
        int i14 = i12 + 1;
        this.f961g = i14;
        int i15 = i14 + (bArr[i12] & 255);
        this.f962h = i15;
        if (i15 <= bArr.length) {
            this.f963i = 1;
            if (z3 && (bArr[d10] & 32) != 0) {
                return;
            }
            if (i15 + 2 <= bArr.length) {
                i13 = d1.a(i15, bArr);
            } else if (!z3) {
                i13 = 0;
            } else {
                throw new a1("index block", (Exception) null);
            }
            this.f963i = i13;
            return;
        }
        throw new a1("index block", (Exception) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    public final boolean e(byte[] bArr) {
        boolean z3;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        ?? r12;
        int i11;
        int i12;
        boolean z14 = false;
        byte[] bArr2 = bArr;
        int i13 = 0;
        while (i13 < 8) {
            this.e = z14;
            q qVar = this.f957b;
            boolean z15 = qVar.f982c;
            int i14 = qVar.f981b;
            if (z15) {
                z3 = z14;
                i10 = i13;
                z11 = z3;
                r12 = 1;
            } else {
                long j7 = qVar.f980a;
                int[] iArr = this.f959d;
                byte[][] bArr3 = this.f958c;
                if (i14 >= 0) {
                    int i15 = z14;
                    while (true) {
                        if (i15 == i14) {
                            z12 = true;
                        } else {
                            z12 = z14;
                        }
                        byte[] a10 = this.f956a.a(j7, qVar, i14 - i15);
                        bArr3[i15] = a10;
                        int i16 = !z12;
                        int b10 = b(a10);
                        while (i16 < b10) {
                            boolean z16 = z14;
                            int i17 = (i16 + b10) / 2;
                            c(i17, z12, a10);
                            int i18 = this.f962h - this.f961g;
                            boolean z17 = z16;
                            ?? r18 = z17;
                            ?? r13 = z17;
                            while (r18 == 0 && r13 < i18) {
                                i11 = i13;
                                if (r13 >= bArr2.length) {
                                    break;
                                }
                                int i19 = r13;
                                r18 = (a10[this.f961g + r13] & 255) - (bArr2[i19] & 255);
                                i13 = i11;
                                r13 = i19 + 1;
                            }
                            i11 = i13;
                            if (r18 == 0) {
                                i12 = i18 - bArr2.length;
                            } else {
                                i12 = r18;
                            }
                            if (i12 == 0) {
                                i12 = this.f963i - 1;
                            }
                            if (i12 <= 0) {
                                i16 = i17 + 1;
                            } else {
                                b10 = i17;
                            }
                            z14 = z16;
                            i13 = i11;
                        }
                        z3 = z14;
                        i10 = i13;
                        int i20 = i16 - 1;
                        iArr[i15] = i20;
                        if (!z12) {
                            int d10 = d(a10, i20, 5);
                            j7 = (d1.a(d10, a10) << 16) | d1.a(d10 + 2, a10);
                        } else if (i20 < 0) {
                            int i21 = i14 - 1;
                            while (i21 >= 0 && iArr[i21] <= 0) {
                                i21--;
                            }
                            if (i21 < 0) {
                                z13 = z3;
                            } else {
                                iArr[i21] = iArr[i21] - 1;
                                while (i21 < i14) {
                                    byte[] a11 = a(i21);
                                    i21++;
                                    bArr3[i21] = a11;
                                    iArr[i21] = b(a11) - 1;
                                }
                                z13 = true;
                            }
                            if (!z13) {
                                r12 = 1;
                                z11 = z3;
                                break;
                            }
                        }
                        if (i15 != i14) {
                            z14 = z3;
                            i13 = i10;
                            i15++;
                        } else {
                            z10 = true;
                            break;
                        }
                    }
                } else {
                    z3 = z14;
                    i10 = i13;
                    z10 = true;
                }
                this.e = z10;
                int i22 = qVar.f981b;
                int i23 = qVar.f981b;
                byte[] bArr4 = bArr3[i22];
                s8.j.c(bArr4);
                c(iArr[i23], z10, bArr4);
                byte[] bArr5 = bArr3[i23];
                s8.j.c(bArr5);
                this.f960f = d8.l.Z(bArr5, this.f961g, this.f962h);
                z11 = z10 ? 1 : 0;
                r12 = z10;
            }
            if (!z11) {
                return z3;
            }
            if (this.f963i > r12 && !Arrays.equals(this.f960f, bArr2)) {
                bArr2 = this.f960f;
                i13 = i10 + 1;
                z14 = z3;
            } else {
                return r12;
            }
        }
        throw new a1("index parts", (Exception) null);
    }

    public final boolean f() {
        if (!this.e) {
            return false;
        }
        q qVar = this.f957b;
        int i10 = qVar.f981b;
        while (true) {
            int[] iArr = this.f959d;
            int i11 = iArr[i10] + 1;
            byte[][] bArr = this.f958c;
            byte[] bArr2 = bArr[i10];
            s8.j.c(bArr2);
            if (i11 >= b(bArr2)) {
                if (i10 == 0) {
                    this.e = false;
                    return false;
                }
                i10--;
            } else {
                iArr[i10] = iArr[i10] + 1;
                while (i10 < qVar.f981b) {
                    byte[] a10 = a(i10);
                    i10++;
                    bArr[i10] = a10;
                    iArr[i10] = 0;
                }
                int i12 = qVar.f981b;
                int i13 = qVar.f981b;
                byte[] bArr3 = bArr[i12];
                s8.j.c(bArr3);
                c(iArr[i13], true, bArr3);
                byte[] bArr4 = bArr[i13];
                s8.j.c(bArr4);
                this.f960f = d8.l.Z(bArr4, this.f961g, this.f962h);
                return true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f7, code lost:
    
        throw new b8.a1("index value", (java.lang.Exception) null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] g() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.n.g():byte[]");
    }
}
