package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9554a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f9555b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f9556c;

    /* renamed from: d, reason: collision with root package name */
    public int f9557d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9558f;

    public c0(int i10) {
        this.f9554a = o0.f9596a;
        this.f9555b = z0.a.f10574c;
        this.f9556c = m.f9590a;
        if (i10 >= 0) {
            e(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.f9554a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9554a;
            int i10 = this.f9557d;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9555b, 0, this.f9557d);
        this.f9558f = o0.a(this.f9557d) - this.e;
    }

    public final int b(int i10) {
        int i11 = this.f9557d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9554a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j7 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = j7 & ((~j7) << 7) & (-9187201950435737472L);
            if (j9 != 0) {
                return (i12 + (Long.numberOfTrailingZeros(j9) >> 3)) & i11;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
    }

    public final int c(Object obj) {
        int i10;
        long j7;
        long j9;
        long j10;
        long[] jArr;
        long[] jArr2;
        int i11;
        int i12;
        int i13;
        Object[] objArr;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i14 = -862048943;
        int i15 = i10 * (-862048943);
        int i16 = i15 ^ (i15 << 16);
        int i17 = i16 >>> 7;
        int i18 = i16 & 127;
        int i19 = this.f9557d;
        int i20 = i17 & i19;
        int i21 = 0;
        while (true) {
            long[] jArr3 = this.f9554a;
            int i22 = i20 >> 3;
            int i23 = (i20 & 7) << 3;
            long j11 = ((jArr3[i22 + 1] << (64 - i23)) & ((-i23) >> 63)) | (jArr3[i22] >>> i23);
            long j12 = i18;
            int i24 = i18;
            int i25 = 0;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L);
            while (j14 != 0) {
                int numberOfTrailingZeros = (i20 + (Long.numberOfTrailingZeros(j14) >> 3)) & i19;
                int i26 = i14;
                if (s8.j.b(this.f9555b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                i14 = i26;
            }
            int i27 = i14;
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int b10 = b(i17);
                long j15 = 255;
                if (this.f9558f != 0 || ((this.f9554a[b10 >> 3] >> ((b10 & 7) << 3)) & 255) == 254) {
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                } else {
                    int i28 = this.f9557d;
                    if (i28 > 8) {
                        int i29 = 8;
                        if (Long.compareUnsigned(this.e * 32, i28 * 25) <= 0) {
                            long[] jArr4 = this.f9554a;
                            int i30 = this.f9557d;
                            Object[] objArr2 = this.f9555b;
                            int[] iArr = this.f9556c;
                            j10 = 128;
                            int i31 = (i30 + 7) >> 3;
                            int i32 = 0;
                            while (i32 < i31) {
                                long j16 = j15;
                                long j17 = jArr4[i32] & (-9187201950435737472L);
                                jArr4[i32] = (-72340172838076674L) & ((~j17) + (j17 >>> 7));
                                i32++;
                                i29 = i29;
                                j12 = j12;
                                j15 = j16;
                            }
                            j7 = j15;
                            j9 = j12;
                            int i33 = i29;
                            int i02 = d8.l.i0(jArr4);
                            int i34 = i02 - 1;
                            long j18 = 72057594037927935L;
                            jArr4[i34] = (jArr4[i34] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[i02] = jArr4[0];
                            int i35 = 0;
                            while (i35 != i30) {
                                int i36 = i35 >> 3;
                                int i37 = (i35 & 7) << 3;
                                long j19 = (jArr4[i36] >> i37) & j7;
                                if (j19 == 128 || j19 != 254) {
                                    i35++;
                                } else {
                                    Object obj2 = objArr2[i35];
                                    if (obj2 != null) {
                                        i12 = obj2.hashCode();
                                    } else {
                                        i12 = 0;
                                    }
                                    int i38 = i12 * i27;
                                    int i39 = (i38 ^ (i38 << 16)) >>> 7;
                                    int b11 = b(i39);
                                    int i40 = i39 & i30;
                                    long j20 = j18;
                                    if (((b11 - i40) & i30) / 8 == ((i35 - i40) & i30) / i33) {
                                        jArr4[i36] = ((r8 & 127) << i37) | (jArr4[i36] & (~(j7 << i37)));
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j20) | Long.MIN_VALUE;
                                        i35++;
                                        i33 = i33;
                                        j18 = j20;
                                    } else {
                                        int i41 = i33;
                                        int i42 = b11 >> 3;
                                        long j21 = jArr4[i42];
                                        int i43 = (b11 & 7) << 3;
                                        if (((j21 >> i43) & j7) == 128) {
                                            i13 = i30;
                                            objArr = objArr2;
                                            jArr4[i42] = ((~(j7 << i43)) & j21) | ((r8 & 127) << i43);
                                            jArr4[i36] = (jArr4[i36] & (~(j7 << i37))) | (128 << i37);
                                            objArr[b11] = objArr[i35];
                                            objArr[i35] = null;
                                            iArr[b11] = iArr[i35];
                                            iArr[i35] = 0;
                                        } else {
                                            i13 = i30;
                                            objArr = objArr2;
                                            jArr4[i42] = ((r8 & 127) << i43) | ((~(j7 << i43)) & j21);
                                            Object obj3 = objArr[b11];
                                            objArr[b11] = objArr[i35];
                                            objArr[i35] = obj3;
                                            int i44 = iArr[b11];
                                            iArr[b11] = iArr[i35];
                                            iArr[i35] = i44;
                                            i35--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j20) | Long.MIN_VALUE;
                                        i35++;
                                        i30 = i13;
                                        i33 = i41;
                                        j18 = j20;
                                        objArr2 = objArr;
                                    }
                                }
                            }
                            this.f9558f = o0.a(this.f9557d) - this.e;
                            b10 = b(i17);
                        }
                    }
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                    int b12 = o0.b(this.f9557d);
                    long[] jArr5 = this.f9554a;
                    Object[] objArr3 = this.f9555b;
                    int[] iArr2 = this.f9556c;
                    int i45 = this.f9557d;
                    e(b12);
                    long[] jArr6 = this.f9554a;
                    Object[] objArr4 = this.f9555b;
                    int[] iArr3 = this.f9556c;
                    int i46 = this.f9557d;
                    int i47 = 0;
                    while (i47 < i45) {
                        if (((jArr5[i47 >> 3] >> ((i47 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i47];
                            if (obj4 != null) {
                                i11 = obj4.hashCode();
                            } else {
                                i11 = 0;
                            }
                            int i48 = i11 * i27;
                            int i49 = i48 ^ (i48 << 16);
                            int b13 = b(i49 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j22 = i49 & 127;
                            int i50 = b13 >> 3;
                            int i51 = (b13 & 7) << 3;
                            long j23 = (jArr[i50] & (~(255 << i51))) | (j22 << i51);
                            jArr[i50] = j23;
                            jArr[(((b13 - 7) & i46) + (i46 & 7)) >> 3] = j23;
                            objArr4[b13] = obj4;
                            iArr3[b13] = iArr2[i47];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i47++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    b10 = b(i17);
                }
                this.e++;
                int i52 = this.f9558f;
                long[] jArr7 = this.f9554a;
                int i53 = b10 >> 3;
                long j24 = jArr7[i53];
                int i54 = (b10 & 7) << 3;
                if (((j24 >> i54) & j7) == j10) {
                    i25 = 1;
                }
                this.f9558f = i52 - i25;
                int i55 = this.f9557d;
                long j25 = (j24 & (~(j7 << i54))) | (j9 << i54);
                jArr7[i53] = j25;
                jArr7[(((b10 - 7) & i55) + (i55 & 7)) >> 3] = j25;
                return ~b10;
            }
            i21 += 8;
            i20 = (i20 + i21) & i19;
            i18 = i24;
            i14 = i27;
        }
    }

    public final int d(Object obj) {
        int i10;
        int i11 = 0;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * (-862048943);
        int i13 = i12 ^ (i12 << 16);
        int i14 = i13 & 127;
        int i15 = this.f9557d;
        int i16 = i13 >>> 7;
        while (true) {
            int i17 = i16 & i15;
            long[] jArr = this.f9554a;
            int i18 = i17 >> 3;
            int i19 = (i17 & 7) << 3;
            long j7 = ((jArr[i18 + 1] << (64 - i19)) & ((-i19) >> 63)) | (jArr[i18] >>> i19);
            long j9 = (i14 * 72340172838076673L) ^ j7;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i17) & i15;
                if (s8.j.b(this.f9555b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
            }
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i11 += 8;
            i16 = i17 + i11;
        }
    }

    public final void e(int i10) {
        int i11;
        long[] jArr;
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9557d = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
        }
        this.f9554a = jArr;
        int i12 = i11 >> 3;
        long j7 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j7)) | j7;
        this.f9558f = o0.a(this.f9557d) - this.e;
        this.f9555b = new Object[i11];
        this.f9556c = new int[i11];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (c0Var.e != this.e) {
            return false;
        }
        Object[] objArr = this.f9555b;
        int[] iArr = this.f9556c;
        long[] jArr = this.f9554a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            loop0: while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj2 = objArr[i13];
                            int i14 = iArr[i13];
                            int d10 = c0Var.d(obj2);
                            if (d10 < 0 || i14 != c0Var.f9556c[d10]) {
                                break loop0;
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
            return false;
        }
        return true;
    }

    public final void f(int i10) {
        this.e--;
        long[] jArr = this.f9554a;
        int i11 = this.f9557d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j7 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j7;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j7;
        this.f9555b[i10] = null;
    }

    public final void g(int i10, Object obj) {
        int c10 = c(obj);
        if (c10 < 0) {
            c10 = ~c10;
        }
        this.f9555b[c10] = obj;
        this.f9556c[c10] = i10;
    }

    public final int hashCode() {
        int i10;
        Object[] objArr = this.f9555b;
        int[] iArr = this.f9556c;
        long[] jArr = this.f9554a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long j7 = jArr[i11];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j7) < 128) {
                        int i15 = (i11 << 3) + i14;
                        Object obj = objArr[i15];
                        int i16 = iArr[i15];
                        if (obj != null) {
                            i10 = obj.hashCode();
                        } else {
                            i10 = 0;
                        }
                        i12 += Integer.hashCode(i16) ^ i10;
                    }
                    j7 >>= 8;
                }
                if (i13 != 8) {
                    return i12;
                }
            }
            if (i11 != length) {
                i11++;
            } else {
                return i12;
            }
        }
    }

    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f9555b;
        int[] iArr = this.f9556c;
        long[] jArr = this.f9554a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j7) < 128) {
                            int i14 = (i10 << 3) + i13;
                            Object obj = objArr[i14];
                            int i15 = iArr[i14];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            sb2.append(i15);
                            i11++;
                            if (i11 < this.e) {
                                sb2.append(", ");
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public /* synthetic */ c0() {
        this(6);
    }
}
