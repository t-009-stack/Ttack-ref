package y0;

import java.util.Arrays;
import java.util.Collection;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9562a = o0.f9596a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f9563b = z0.a.f10574c;

    /* renamed from: c, reason: collision with root package name */
    public long[] f9564c = r.f9600b;

    /* renamed from: d, reason: collision with root package name */
    public int f9565d = Integer.MAX_VALUE;
    public int e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public int f9566f;

    /* renamed from: g, reason: collision with root package name */
    public int f9567g;

    /* renamed from: h, reason: collision with root package name */
    public int f9568h;

    public e0(int i10) {
        if (i10 >= 0) {
            f(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i10 = this.f9567g;
        int d10 = d(obj);
        this.f9563b[d10] = obj;
        long[] jArr = this.f9564c;
        int i11 = this.f9565d;
        jArr[d10] = (i11 & 2147483647L) | 4611686016279904256L;
        if (i11 != Integer.MAX_VALUE) {
            jArr[i11] = ((d10 & 2147483647L) << 31) | (jArr[i11] & (-4611686016279904257L));
        }
        this.f9565d = d10;
        if (this.e == Integer.MAX_VALUE) {
            this.e = d10;
        }
        if (this.f9567g != i10) {
            return true;
        }
        return false;
    }

    public final void b() {
        this.f9567g = 0;
        long[] jArr = this.f9562a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9562a;
            int i10 = this.f9566f;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9563b, 0, this.f9566f);
        d8.l.d0(this.f9564c, 4611686018427387903L);
        this.f9565d = Integer.MAX_VALUE;
        this.e = Integer.MAX_VALUE;
        this.f9568h = o0.a(this.f9566f) - this.f9567g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f9566f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9562a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L47:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f9563b
            r15 = r15[r11]
            boolean r15 = s8.j.b(r15, r1)
            if (r15 == 0) goto L60
            goto L70
        L60:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L47
        L66:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L74
            r11 = -1
        L70:
            if (r11 < 0) goto L73
            return r12
        L73:
            return r2
        L74:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.e0.c(java.lang.Object):boolean");
    }

    public final int d(Object obj) {
        int i10;
        int i11;
        long j7;
        long j9;
        long j10;
        char c10;
        int i12;
        int i13;
        long[] jArr;
        long[] jArr2;
        int i14;
        int i15;
        int i16;
        int i17;
        long j11;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i18 = -862048943;
        int i19 = i10 * (-862048943);
        int i20 = i19 ^ (i19 << 16);
        int i21 = i20 >>> 7;
        int i22 = i20 & 127;
        int i23 = this.f9566f;
        int i24 = i21 & i23;
        int i25 = 0;
        while (true) {
            long[] jArr3 = this.f9562a;
            int i26 = i24 >> 3;
            int i27 = (i24 & 7) << 3;
            long j12 = ((jArr3[i26 + 1] << (64 - i27)) & ((-i27) >> 63)) | (jArr3[i26] >>> i27);
            long j13 = i22;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            long j15 = (j14 - 72340172838076673L) & (~j14) & (-9187201950435737472L);
            while (j15 != 0) {
                int numberOfTrailingZeros = ((Long.numberOfTrailingZeros(j15) >> 3) + i24) & i23;
                int i28 = i18;
                if (s8.j.b(this.f9563b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j15 &= j15 - 1;
                i18 = i28;
            }
            int i29 = i18;
            if ((j12 & ((~j12) << 6) & (-9187201950435737472L)) != 0) {
                int e = e(i21);
                long j16 = 255;
                if (this.f9568h != 0 || ((this.f9562a[e >> 3] >> ((e & 7) << 3)) & 255) == 254) {
                    i11 = 0;
                    j7 = j13;
                    j9 = 255;
                    j10 = 128;
                } else {
                    int i30 = this.f9566f;
                    if (i30 > 8) {
                        c10 = 31;
                        j10 = 128;
                        if (Long.compareUnsigned(this.f9567g * 32, i30 * 25) <= 0) {
                            long[] jArr4 = this.f9562a;
                            if (jArr4 == null) {
                                i11 = 0;
                                j7 = j13;
                                j9 = 255;
                            } else {
                                int i31 = this.f9566f;
                                Object[] objArr = this.f9563b;
                                long[] jArr5 = this.f9564c;
                                long[] jArr6 = new long[i31];
                                Arrays.fill(jArr6, 0, i31, 9223372034707292159L);
                                i11 = 0;
                                int i32 = (i31 + 7) >> 3;
                                int i33 = 0;
                                while (i33 < i32) {
                                    long j17 = j16;
                                    long j18 = jArr4[i33] & (-9187201950435737472L);
                                    int i34 = i33;
                                    jArr4[i34] = ((~j18) + (j18 >>> 7)) & (-72340172838076674L);
                                    i33 = i34 + 1;
                                    j16 = j17;
                                }
                                j9 = j16;
                                int length = jArr4.length;
                                int i35 = length - 1;
                                int i36 = length - 2;
                                jArr4[i36] = (jArr4[i36] & 72057594037927935L) | (-72057594037927936L);
                                jArr4[i35] = jArr4[0];
                                int i37 = 0;
                                while (i37 != i31) {
                                    int i38 = i37 >> 3;
                                    int i39 = (i37 & 7) << 3;
                                    long j19 = (jArr4[i38] >> i39) & j9;
                                    if (j19 == 128 || j19 != 254) {
                                        i37++;
                                    } else {
                                        Object obj2 = objArr[i37];
                                        if (obj2 != null) {
                                            i17 = obj2.hashCode();
                                        } else {
                                            i17 = 0;
                                        }
                                        int i40 = i17 * i29;
                                        int i41 = (i40 ^ (i40 << 16)) >>> 7;
                                        int e10 = e(i41);
                                        int i42 = i41 & i31;
                                        if (((e10 - i42) & i31) / 8 == ((i37 - i42) & i31) / 8) {
                                            int i43 = i31;
                                            Object[] objArr2 = objArr;
                                            jArr4[i38] = (jArr4[i38] & (~(j9 << i39))) | ((r17 & 127) << i39);
                                            if (jArr6[i37] == 9223372034707292159L) {
                                                long j20 = i37;
                                                jArr6[i37] = j20 | (j20 << 32);
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i37++;
                                            i31 = i43;
                                            objArr = objArr2;
                                        } else {
                                            int i44 = i31;
                                            Object[] objArr3 = objArr;
                                            int i45 = e10 >> 3;
                                            long j21 = jArr4[i45];
                                            int i46 = (e10 & 7) << 3;
                                            if (((j21 >> i46) & j9) == 128) {
                                                jArr4[i45] = (j21 & (~(j9 << i46))) | ((r17 & 127) << i46);
                                                jArr4[i38] = (jArr4[i38] & (~(j9 << i39))) | (128 << i39);
                                                objArr3[e10] = objArr3[i37];
                                                objArr3[i37] = null;
                                                jArr5[e10] = jArr5[i37];
                                                jArr5[i37] = 4611686018427387903L;
                                                int i47 = (int) ((jArr6[i37] >> 32) & 4294967295L);
                                                int i48 = Integer.MAX_VALUE;
                                                if (i47 != Integer.MAX_VALUE) {
                                                    j11 = j13;
                                                    jArr6[i47] = e10 | (jArr6[i47] & (-4294967296L));
                                                    jArr6[i37] = (jArr6[i37] & 4294967295L) | (-4294967296L);
                                                    i48 = Integer.MAX_VALUE;
                                                } else {
                                                    j11 = j13;
                                                    jArr6[i37] = (Integer.MAX_VALUE << 32) | e10;
                                                }
                                                jArr6[e10] = (i37 << 32) | i48;
                                            } else {
                                                j11 = j13;
                                                jArr4[i45] = ((r17 & 127) << i46) | (j21 & (~(j9 << i46)));
                                                Object obj3 = objArr3[e10];
                                                objArr3[e10] = objArr3[i37];
                                                objArr3[i37] = obj3;
                                                long j22 = jArr5[e10];
                                                jArr5[e10] = jArr5[i37];
                                                jArr5[i37] = j22;
                                                int i49 = (int) ((jArr6[i37] >> 32) & 4294967295L);
                                                if (i49 != Integer.MAX_VALUE) {
                                                    long j23 = e10;
                                                    jArr6[i49] = (jArr6[i49] & (-4294967296L)) | j23;
                                                    jArr6[i37] = (jArr6[i37] & 4294967295L) | (j23 << 32);
                                                } else {
                                                    long j24 = e10;
                                                    jArr6[i37] = j24 | (j24 << 32);
                                                    i49 = i37;
                                                }
                                                jArr6[e10] = (i49 << 32) | i37;
                                                i37--;
                                            }
                                            jArr4[jArr4.length - 1] = jArr4[0];
                                            i37++;
                                            i31 = i44;
                                            objArr = objArr3;
                                            j13 = j11;
                                        }
                                    }
                                }
                                j7 = j13;
                                this.f9568h = o0.a(this.f9566f) - this.f9567g;
                                long[] jArr7 = this.f9564c;
                                int length2 = jArr7.length;
                                for (int i50 = 0; i50 < length2; i50++) {
                                    long j25 = jArr7[i50];
                                    int i51 = (int) ((j25 >> 31) & 2147483647L);
                                    int i52 = (int) (j25 & 2147483647L);
                                    long j26 = j25 & (-4611686018427387904L);
                                    if (i51 == Integer.MAX_VALUE) {
                                        i15 = Integer.MAX_VALUE;
                                    } else {
                                        i15 = (int) (jArr6[i51] & 4294967295L);
                                    }
                                    long j27 = (j26 | i15) << 31;
                                    if (i52 == Integer.MAX_VALUE) {
                                        i16 = Integer.MAX_VALUE;
                                    } else {
                                        i16 = (int) (jArr6[i52] & 4294967295L);
                                    }
                                    jArr7[i50] = j27 | i16;
                                }
                                int i53 = this.f9565d;
                                if (i53 != Integer.MAX_VALUE) {
                                    this.f9565d = (int) (jArr6[i53] & 4294967295L);
                                }
                                int i54 = this.e;
                                if (i54 != Integer.MAX_VALUE) {
                                    this.e = (int) (jArr6[i54] & 4294967295L);
                                }
                            }
                            e = e(i21);
                        }
                    } else {
                        c10 = 31;
                        j10 = 128;
                    }
                    i11 = 0;
                    j7 = j13;
                    j9 = 255;
                    int b10 = o0.b(this.f9566f);
                    long[] jArr8 = this.f9562a;
                    Object[] objArr4 = this.f9563b;
                    long[] jArr9 = this.f9564c;
                    int i55 = this.f9566f;
                    int[] iArr = new int[i55];
                    f(b10);
                    long[] jArr10 = this.f9562a;
                    Object[] objArr5 = this.f9563b;
                    long[] jArr11 = this.f9564c;
                    int i56 = this.f9566f;
                    int i57 = 0;
                    while (i57 < i55) {
                        if (((jArr8[i57 >> 3] >> ((i57 & 7) << 3)) & 255) < j10) {
                            Object obj4 = objArr4[i57];
                            if (obj4 != null) {
                                i14 = obj4.hashCode();
                            } else {
                                i14 = 0;
                            }
                            int i58 = i14 * i29;
                            int i59 = i58 ^ (i58 << 16);
                            int e11 = e(i59 >>> 7);
                            jArr = jArr10;
                            jArr2 = jArr8;
                            long j28 = i59 & 127;
                            int i60 = e11 >> 3;
                            int i61 = (e11 & 7) << 3;
                            long j29 = (jArr[i60] & (~(255 << i61))) | (j28 << i61);
                            jArr[i60] = j29;
                            jArr[(((e11 - 7) & i56) + (i56 & 7)) >> 3] = j29;
                            objArr5[e11] = obj4;
                            jArr11[e11] = jArr9[i57];
                            iArr[i57] = e11;
                        } else {
                            jArr = jArr10;
                            jArr2 = jArr8;
                        }
                        i57++;
                        jArr8 = jArr2;
                        jArr10 = jArr;
                    }
                    long[] jArr12 = this.f9564c;
                    int length3 = jArr12.length;
                    for (int i62 = 0; i62 < length3; i62++) {
                        long j30 = jArr12[i62];
                        int i63 = (int) ((j30 >> c10) & 2147483647L);
                        int i64 = (int) (j30 & 2147483647L);
                        long j31 = j30 & (-4611686018427387904L);
                        if (i63 == Integer.MAX_VALUE) {
                            i12 = Integer.MAX_VALUE;
                        } else {
                            i12 = iArr[i63];
                        }
                        long j32 = (j31 | i12) << c10;
                        if (i64 == Integer.MAX_VALUE) {
                            i13 = Integer.MAX_VALUE;
                        } else {
                            i13 = iArr[i64];
                        }
                        jArr12[i62] = j32 | i13;
                    }
                    int i65 = this.f9565d;
                    if (i65 != Integer.MAX_VALUE) {
                        this.f9565d = iArr[i65];
                    }
                    int i66 = this.e;
                    if (i66 != Integer.MAX_VALUE) {
                        this.e = iArr[i66];
                    }
                    e = e(i21);
                }
                this.f9567g++;
                int i67 = this.f9568h;
                long[] jArr13 = this.f9562a;
                int i68 = e >> 3;
                long j33 = jArr13[i68];
                int i69 = (e & 7) << 3;
                if (((j33 >> i69) & j9) == j10) {
                    i11 = 1;
                }
                this.f9568h = i67 - i11;
                int i70 = this.f9566f;
                long j34 = (j33 & (~(j9 << i69))) | (j7 << i69);
                jArr13[i68] = j34;
                jArr13[(((e - 7) & i70) + (i70 & 7)) >> 3] = j34;
                return e;
            }
            i25 += 8;
            i24 = (i24 + i25) & i23;
            i18 = i29;
        }
    }

    public final int e(int i10) {
        int i11 = this.f9566f;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9562a;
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

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (e0Var.f9567g != this.f9567g) {
            return false;
        }
        Object[] objArr = this.f9563b;
        long[] jArr = this.f9562a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128 && !e0Var.c(objArr[(i10 << 3) + i12])) {
                            return false;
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
        }
        return true;
    }

    public final void f(int i10) {
        int i11;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9566f = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
        }
        this.f9562a = jArr;
        int i12 = i11 >> 3;
        long j7 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j7)) | j7;
        this.f9568h = o0.a(this.f9566f) - this.f9567g;
        if (i11 == 0) {
            objArr = z0.a.f10574c;
        } else {
            objArr = new Object[i11];
        }
        this.f9563b = objArr;
        if (i11 == 0) {
            jArr2 = r.f9600b;
        } else {
            jArr2 = new long[i11];
            d8.l.d0(jArr2, 4611686018427387903L);
        }
        this.f9564c = jArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = 0
            if (r1 == 0) goto Lc
            int r3 = r1.hashCode()
            goto Ld
        Lc:
            r3 = r2
        Ld:
            r4 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r3 = r3 * r4
            int r4 = r3 << 16
            r3 = r3 ^ r4
            r4 = r3 & 127(0x7f, float:1.78E-43)
            int r5 = r0.f9566f
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9562a
            int r8 = r3 >> 3
            r9 = r3 & 7
            int r9 = r9 << 3
            r10 = r7[r8]
            long r10 = r10 >>> r9
            r12 = 1
            int r8 = r8 + r12
            r7 = r7[r8]
            int r13 = 64 - r9
            long r7 = r7 << r13
            long r13 = (long) r9
            long r13 = -r13
            r9 = 63
            long r13 = r13 >> r9
            long r7 = r7 & r13
            long r7 = r7 | r10
            long r9 = (long) r4
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r9 = r9 * r13
            long r9 = r9 ^ r7
            long r13 = r9 - r13
            long r9 = ~r9
            long r9 = r9 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r13
        L47:
            r15 = 0
            int r11 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = java.lang.Long.numberOfTrailingZeros(r9)
            int r11 = r11 >> 3
            int r11 = r11 + r3
            r11 = r11 & r5
            java.lang.Object[] r15 = r0.f9563b
            r15 = r15[r11]
            boolean r15 = s8.j.b(r15, r1)
            if (r15 == 0) goto L60
            goto L70
        L60:
            r15 = 1
            long r15 = r9 - r15
            long r9 = r9 & r15
            goto L47
        L66:
            long r9 = ~r7
            r11 = 6
            long r9 = r9 << r11
            long r7 = r7 & r9
            long r7 = r7 & r13
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 == 0) goto L79
            r11 = -1
        L70:
            if (r11 < 0) goto L73
            r2 = r12
        L73:
            if (r2 == 0) goto L78
            r0.h(r11)
        L78:
            return r2
        L79:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.e0.g(java.lang.Object):boolean");
    }

    public final void h(int i10) {
        this.f9567g--;
        long[] jArr = this.f9562a;
        int i11 = this.f9566f;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j7 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j7;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j7;
        this.f9563b[i10] = null;
        long[] jArr2 = this.f9564c;
        long j9 = jArr2[i10];
        int i14 = (int) ((j9 >> 31) & 2147483647L);
        int i15 = (int) (j9 & 2147483647L);
        if (i14 != Integer.MAX_VALUE) {
            jArr2[i14] = (jArr2[i14] & (-2147483648L)) | (i15 & 2147483647L);
        } else {
            this.f9565d = i15;
        }
        if (i15 != Integer.MAX_VALUE) {
            jArr2[i15] = ((i14 & 2147483647L) << 31) | (jArr2[i15] & (-4611686016279904257L));
        } else {
            this.e = i14;
        }
        jArr2[i10] = 4611686018427387903L;
    }

    public final int hashCode() {
        int i10;
        int i11 = (this.f9566f * 31) + this.f9567g;
        Object[] objArr = this.f9563b;
        long[] jArr = this.f9562a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j7 = jArr[i12];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    for (int i14 = 0; i14 < i13; i14++) {
                        if ((255 & j7) < 128) {
                            Object obj = objArr[(i12 << 3) + i14];
                            if (!s8.j.b(obj, this)) {
                                if (obj != null) {
                                    i10 = obj.hashCode();
                                } else {
                                    i10 = 0;
                                }
                                i11 += i10;
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i13 != 8) {
                        return i11;
                    }
                }
                if (i12 == length) {
                    break;
                }
                i12++;
            }
        }
        return i11;
    }

    public final boolean i(Collection collection) {
        s8.j.f("elements", collection);
        Object[] objArr = this.f9563b;
        int i10 = this.f9567g;
        long[] jArr = this.f9562a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j7 = jArr[i11];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j7) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!d8.o.d0(collection, objArr[i14])) {
                                h(i14);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        if (i10 == this.f9567g) {
            return false;
        }
        return true;
    }

    public final String toString() {
        String valueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        Object[] objArr = this.f9563b;
        long[] jArr = this.f9564c;
        int i10 = this.e;
        int i11 = 0;
        while (true) {
            if (i10 != Integer.MAX_VALUE) {
                int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
                Object obj = objArr[i10];
                if (i11 == -1) {
                    sb2.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb2.append((CharSequence) ", ");
                }
                if (obj == this) {
                    valueOf = "(this)";
                } else {
                    valueOf = String.valueOf(obj);
                }
                sb2.append((CharSequence) valueOf);
                i11++;
                i10 = i12;
            } else {
                sb2.append((CharSequence) "]");
                break;
            }
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }
}
