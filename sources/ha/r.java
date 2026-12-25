package ha;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends i {
    public final transient byte[][] T;
    public final transient int[] U;

    public r(byte[][] bArr, int[] iArr) {
        super(i.S.P);
        this.T = bArr;
        this.U = iArr;
    }

    @Override // ha.i
    public final int a() {
        return this.U[this.T.length - 1];
    }

    @Override // ha.i
    public final String b() {
        return new i(j()).b();
    }

    @Override // ha.i
    public final byte[] c() {
        return j();
    }

    @Override // ha.i
    public final byte d(int i10) {
        int i11;
        byte[][] bArr = this.T;
        int length = bArr.length - 1;
        int[] iArr = this.U;
        f2.g.o(iArr[length], i10, 1L);
        int b10 = ia.b.b(this, i10);
        if (b10 == 0) {
            i11 = 0;
        } else {
            i11 = iArr[b10 - 1];
        }
        return bArr[b10][(i10 - i11) + iArr[bArr.length + b10]];
    }

    @Override // ha.i
    public final boolean e(i iVar, int i10) {
        int i11;
        s8.j.f("other", iVar);
        if (a() - i10 >= 0) {
            int b10 = ia.b.b(this, 0);
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                int[] iArr = this.U;
                if (b10 == 0) {
                    i11 = 0;
                } else {
                    i11 = iArr[b10 - 1];
                }
                int i14 = iArr[b10] - i11;
                byte[][] bArr = this.T;
                int i15 = iArr[bArr.length + b10];
                int min = Math.min(i10, i14 + i11) - i12;
                if (iVar.f(bArr[b10], i13, (i12 - i11) + i15, min)) {
                    i13 += min;
                    i12 += min;
                    b10++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // ha.i
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (iVar.a() == a() && e(iVar, a())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // ha.i
    public final boolean f(byte[] bArr, int i10, int i11, int i12) {
        int i13;
        s8.j.f("other", bArr);
        if (i10 < 0 || i10 > a() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int b10 = ia.b.b(this, i10);
        while (i10 < i14) {
            int[] iArr = this.U;
            if (b10 == 0) {
                i13 = 0;
            } else {
                i13 = iArr[b10 - 1];
            }
            int i15 = iArr[b10] - i13;
            byte[][] bArr2 = this.T;
            int i16 = iArr[bArr2.length + b10];
            int min = Math.min(i14, i15 + i13) - i10;
            if (!f2.g.j((i10 - i13) + i16, i11, min, bArr2[b10], bArr)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    @Override // ha.i
    public final i g() {
        return new i(j()).g();
    }

    @Override // ha.i
    public final int hashCode() {
        int i10 = this.Q;
        if (i10 != 0) {
            return i10;
        }
        byte[][] bArr = this.T;
        int length = bArr.length;
        int i11 = 0;
        int i12 = 1;
        int i13 = 0;
        while (i11 < length) {
            int[] iArr = this.U;
            int i14 = iArr[length + i11];
            int i15 = iArr[i11];
            byte[] bArr2 = bArr[i11];
            int i16 = (i15 - i13) + i14;
            while (i14 < i16) {
                i12 = (i12 * 31) + bArr2[i14];
                i14++;
            }
            i11++;
            i13 = i15;
        }
        this.Q = i12;
        return i12;
    }

    @Override // ha.i
    public final void i(f fVar, int i10) {
        int i11;
        int b10 = ia.b.b(this, 0);
        int i12 = 0;
        while (i12 < i10) {
            int[] iArr = this.U;
            if (b10 == 0) {
                i11 = 0;
            } else {
                i11 = iArr[b10 - 1];
            }
            int i13 = iArr[b10] - i11;
            byte[][] bArr = this.T;
            int i14 = iArr[bArr.length + b10];
            int min = Math.min(i10, i13 + i11) - i12;
            int i15 = (i12 - i11) + i14;
            p pVar = new p(bArr[b10], i15, i15 + min, true);
            p pVar2 = fVar.P;
            if (pVar2 == null) {
                pVar.f4519g = pVar;
                pVar.f4518f = pVar;
                fVar.P = pVar;
            } else {
                p pVar3 = pVar2.f4519g;
                s8.j.c(pVar3);
                pVar3.b(pVar);
            }
            i12 += min;
            b10++;
        }
        fVar.Q += i10;
    }

    public final byte[] j() {
        byte[] bArr = new byte[a()];
        byte[][] bArr2 = this.T;
        int length = bArr2.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int[] iArr = this.U;
            int i13 = iArr[length + i10];
            int i14 = iArr[i10];
            int i15 = i14 - i11;
            d8.l.R(i12, i13, i13 + i15, bArr2[i10], bArr);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // ha.i
    public final String toString() {
        return new i(j()).toString();
    }
}
