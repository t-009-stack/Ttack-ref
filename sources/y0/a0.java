package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9545a;

    /* renamed from: b, reason: collision with root package name */
    public long[] f9546b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f9547c;

    /* renamed from: d, reason: collision with root package name */
    public int f9548d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9549f;

    public a0(int i10) {
        this.f9545a = o0.f9596a;
        this.f9546b = p.f9597a;
        this.f9547c = z0.a.f10574c;
        if (i10 >= 0) {
            f(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.f9545a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9545a;
            int i10 = this.f9548d;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9547c, 0, this.f9548d);
        this.f9549f = o0.a(this.f9548d) - this.e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0065, code lost:
    
        if (((r6 & ((~r6) << 6)) & (-9187201950435737472L)) == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0067, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(long r17) {
        /*
            r16 = this;
            r0 = r16
            int r1 = java.lang.Long.hashCode(r17)
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r0.f9548d
            int r1 = r1 >>> 7
            r1 = r1 & r3
            r4 = 0
            r5 = r4
        L16:
            long[] r6 = r0.f9545a
            int r7 = r1 >> 3
            r8 = r1 & 7
            int r8 = r8 << 3
            r9 = r6[r7]
            long r9 = r9 >>> r8
            r11 = 1
            int r7 = r7 + r11
            r6 = r6[r7]
            int r12 = 64 - r8
            long r6 = r6 << r12
            long r12 = (long) r8
            long r12 = -r12
            r8 = 63
            long r12 = r12 >> r8
            long r6 = r6 & r12
            long r6 = r6 | r9
            long r8 = (long) r2
            r12 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r8 = r8 * r12
            long r8 = r8 ^ r6
            long r12 = r8 - r12
            long r8 = ~r8
            long r8 = r8 & r12
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
        L41:
            r14 = 0
            int r10 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r10 == 0) goto L5e
            int r10 = java.lang.Long.numberOfTrailingZeros(r8)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            long[] r14 = r0.f9546b
            r14 = r14[r10]
            int r14 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r14 != 0) goto L58
            goto L68
        L58:
            r14 = 1
            long r14 = r8 - r14
            long r8 = r8 & r14
            goto L41
        L5e:
            long r8 = ~r6
            r10 = 6
            long r8 = r8 << r10
            long r6 = r6 & r8
            long r6 = r6 & r12
            int r6 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1))
            if (r6 == 0) goto L6c
            r10 = -1
        L68:
            if (r10 < 0) goto L6b
            return r11
        L6b:
            return r4
        L6c:
            int r5 = r5 + 8
            int r1 = r1 + r5
            r1 = r1 & r3
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.a0.b(long):boolean");
    }

    public final int c(long j7) {
        long j9;
        long j10;
        int i10;
        int i11;
        long j11;
        long[] jArr;
        long[] jArr2;
        long j12;
        Object[] objArr;
        int i12;
        long[] jArr3;
        int i13 = -862048943;
        int hashCode = Long.hashCode(j7) * (-862048943);
        int i14 = hashCode ^ (hashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f9548d;
        int i18 = i15 & i17;
        int i19 = 0;
        while (true) {
            long[] jArr4 = this.f9545a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            int i22 = 1;
            long j13 = ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63)) | (jArr4[i20] >>> i21);
            long j14 = i16;
            int i23 = i19;
            int i24 = 0;
            long j15 = j13 ^ (j14 * 72340172838076673L);
            long j16 = (~j15) & (j15 - 72340172838076673L) & (-9187201950435737472L);
            while (j16 != 0) {
                int numberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j16) >> 3)) & i17;
                int i25 = i13;
                if (this.f9546b[numberOfTrailingZeros] == j7) {
                    return numberOfTrailingZeros;
                }
                j16 &= j16 - 1;
                i13 = i25;
            }
            int i26 = i13;
            if ((((~j13) << 6) & j13 & (-9187201950435737472L)) != 0) {
                int d10 = d(i15);
                if (this.f9549f != 0 || ((this.f9545a[d10 >> 3] >> ((d10 & 7) << 3)) & 255) == 254) {
                    j9 = 255;
                    j10 = j14;
                    i10 = 0;
                    i11 = 1;
                    j11 = 128;
                } else {
                    int i27 = this.f9548d;
                    if (i27 > 8) {
                        j11 = 128;
                        if (Long.compareUnsigned(this.e * 32, i27 * 25) <= 0) {
                            long[] jArr5 = this.f9545a;
                            int i28 = this.f9548d;
                            long[] jArr6 = this.f9546b;
                            Object[] objArr2 = this.f9547c;
                            int i29 = (i28 + 7) >> 3;
                            j9 = 255;
                            int i30 = 0;
                            while (i30 < i29) {
                                long j17 = jArr5[i30] & (-9187201950435737472L);
                                jArr5[i30] = (-72340172838076674L) & ((~j17) + (j17 >>> 7));
                                i30++;
                                i22 = i22;
                                i24 = i24;
                                j14 = j14;
                            }
                            j10 = j14;
                            i10 = i24;
                            int i31 = i22;
                            char c10 = 7;
                            int i02 = d8.l.i0(jArr5);
                            int i32 = i02 - 1;
                            long j18 = 72057594037927935L;
                            jArr5[i32] = (jArr5[i32] & 72057594037927935L) | (-72057594037927936L);
                            jArr5[i02] = jArr5[i10];
                            int i33 = i10;
                            while (i33 != i28) {
                                int i34 = i33 >> 3;
                                int i35 = (i33 & 7) << 3;
                                long j19 = (jArr5[i34] >> i35) & 255;
                                if (j19 == 128 || j19 != 254) {
                                    i33++;
                                } else {
                                    int hashCode2 = Long.hashCode(jArr6[i33]) * i26;
                                    int i36 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int d11 = d(i36);
                                    int i37 = i36 & i28;
                                    char c11 = c10;
                                    if (((d11 - i37) & i28) / 8 == ((i33 - i37) & i28) / 8) {
                                        int i38 = i31;
                                        j12 = j18;
                                        jArr5[i34] = ((r9 & 127) << i35) | (jArr5[i34] & (~(255 << i35)));
                                        jArr5[jArr5.length - i38] = (jArr5[i10] & j12) | Long.MIN_VALUE;
                                        i33++;
                                        i31 = i38;
                                        c10 = c11;
                                    } else {
                                        int i39 = i31;
                                        j12 = j18;
                                        int i40 = d11 >> 3;
                                        long j20 = jArr5[i40];
                                        int i41 = (d11 & 7) << 3;
                                        if (((j20 >> i41) & 255) == 128) {
                                            i12 = i39;
                                            jArr3 = jArr6;
                                            objArr = objArr2;
                                            jArr5[i40] = (j20 & (~(255 << i41))) | ((r9 & 127) << i41);
                                            jArr5[i34] = (jArr5[i34] & (~(255 << i35))) | (128 << i35);
                                            jArr3[d11] = jArr3[i33];
                                            jArr3[i33] = 0;
                                            objArr[d11] = objArr[i33];
                                            objArr[i33] = null;
                                        } else {
                                            objArr = objArr2;
                                            i12 = i39;
                                            jArr3 = jArr6;
                                            jArr5[i40] = ((r9 & 127) << i41) | (j20 & (~(255 << i41)));
                                            long j21 = jArr3[d11];
                                            jArr3[d11] = jArr3[i33];
                                            jArr3[i33] = j21;
                                            Object obj = objArr[d11];
                                            objArr[d11] = objArr[i33];
                                            objArr[i33] = obj;
                                            i33--;
                                        }
                                        jArr5[jArr5.length - 1] = (jArr5[i10] & j12) | Long.MIN_VALUE;
                                        i33++;
                                        jArr6 = jArr3;
                                        i31 = i12;
                                        c10 = c11;
                                        objArr2 = objArr;
                                    }
                                    j18 = j12;
                                }
                            }
                            i11 = i31;
                            this.f9549f = o0.a(this.f9548d) - this.e;
                            d10 = d(i15);
                        }
                    } else {
                        j11 = 128;
                    }
                    j9 = 255;
                    j10 = j14;
                    i10 = 0;
                    i11 = 1;
                    int b10 = o0.b(this.f9548d);
                    long[] jArr7 = this.f9545a;
                    long[] jArr8 = this.f9546b;
                    Object[] objArr3 = this.f9547c;
                    int i42 = this.f9548d;
                    f(b10);
                    long[] jArr9 = this.f9545a;
                    long[] jArr10 = this.f9546b;
                    Object[] objArr4 = this.f9547c;
                    int i43 = this.f9548d;
                    int i44 = 0;
                    while (i44 < i42) {
                        if (((jArr7[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < j11) {
                            long j22 = jArr8[i44];
                            int hashCode3 = Long.hashCode(j22) * i26;
                            int i45 = hashCode3 ^ (hashCode3 << 16);
                            int d12 = d(i45 >>> 7);
                            jArr = jArr9;
                            jArr2 = jArr7;
                            long j23 = i45 & 127;
                            int i46 = d12 >> 3;
                            int i47 = (d12 & 7) << 3;
                            long j24 = (jArr[i46] & (~(255 << i47))) | (j23 << i47);
                            jArr[i46] = j24;
                            jArr[(((d12 - 7) & i43) + (i43 & 7)) >> 3] = j24;
                            jArr10[d12] = j22;
                            objArr4[d12] = objArr3[i44];
                        } else {
                            jArr = jArr9;
                            jArr2 = jArr7;
                        }
                        i44++;
                        jArr7 = jArr2;
                        jArr9 = jArr;
                    }
                    d10 = d(i15);
                }
                this.e++;
                int i48 = this.f9549f;
                long[] jArr11 = this.f9545a;
                int i49 = d10 >> 3;
                long j25 = jArr11[i49];
                int i50 = (d10 & 7) << 3;
                if (((j25 >> i50) & j9) != j11) {
                    i11 = i10;
                }
                this.f9549f = i48 - i11;
                int i51 = this.f9548d;
                long j26 = (j25 & (~(j9 << i50))) | (j10 << i50);
                jArr11[i49] = j26;
                jArr11[(((d10 - 7) & i51) + (i51 & 7)) >> 3] = j26;
                return d10;
            }
            i19 = i23 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i26;
        }
    }

    public final int d(int i10) {
        int i11 = this.f9548d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9545a;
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0062, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(long r14) {
        /*
            r13 = this;
            int r0 = java.lang.Long.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f9548d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f9545a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5b
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            long[] r11 = r13.f9546b
            r11 = r11[r10]
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 != 0) goto L55
            goto L65
        L55:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L5b:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6e
            r10 = -1
        L65:
            if (r10 < 0) goto L6c
            java.lang.Object[] r13 = r13.f9547c
            r13 = r13[r10]
            return r13
        L6c:
            r13 = 0
            return r13
        L6e:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.a0.e(long):java.lang.Object");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (a0Var.e != this.e) {
            return false;
        }
        long[] jArr = this.f9546b;
        Object[] objArr = this.f9547c;
        long[] jArr2 = this.f9545a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            loop0: while (true) {
                long j7 = jArr2[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            long j9 = jArr[i13];
                            Object obj2 = objArr[i13];
                            if (obj2 == null) {
                                if (a0Var.e(j9) != null || !a0Var.b(j9)) {
                                    break loop0;
                                }
                            } else if (!obj2.equals(a0Var.e(j9))) {
                                return false;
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
        int i11;
        long[] jArr;
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9548d = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
        }
        this.f9545a = jArr;
        int i12 = i11 >> 3;
        long j7 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j7)) | j7;
        this.f9549f = o0.a(this.f9548d) - this.e;
        this.f9546b = new long[i11];
        this.f9547c = new Object[i11];
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(long r14) {
        /*
            r13 = this;
            int r0 = java.lang.Long.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f9548d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f9545a
            int r5 = r0 >> 3
            r6 = r0 & 7
            int r6 = r6 << 3
            r7 = r4[r5]
            long r7 = r7 >>> r6
            int r5 = r5 + 1
            r4 = r4[r5]
            int r9 = 64 - r6
            long r4 = r4 << r9
            long r9 = (long) r6
            long r9 = -r9
            r6 = 63
            long r9 = r9 >> r6
            long r4 = r4 & r9
            long r4 = r4 | r7
            long r6 = (long) r1
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L3e:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L5b
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            long[] r11 = r13.f9546b
            r11 = r11[r10]
            int r11 = (r11 > r14 ? 1 : (r11 == r14 ? 0 : -1))
            if (r11 != 0) goto L55
            goto L65
        L55:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L5b:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L98
            r10 = -1
        L65:
            r14 = 0
            if (r10 < 0) goto L97
            int r15 = r13.e
            int r15 = r15 + (-1)
            r13.e = r15
            long[] r15 = r13.f9545a
            int r0 = r13.f9548d
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r15[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r5 = ~r5
            long r3 = r3 & r5
            r5 = 254(0xfe, double:1.255E-321)
            long r5 = r5 << r2
            long r2 = r3 | r5
            r15[r1] = r2
            int r1 = r10 + (-7)
            r1 = r1 & r0
            r0 = r0 & 7
            int r1 = r1 + r0
            int r0 = r1 >> 3
            r15[r0] = r2
            java.lang.Object[] r13 = r13.f9547c
            r15 = r13[r10]
            r13[r10] = r14
            return r15
        L97:
            return r14
        L98:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.a0.g(long):java.lang.Object");
    }

    public final void h(long j7, Object obj) {
        int c10 = c(j7);
        this.f9546b[c10] = j7;
        this.f9547c[c10] = obj;
    }

    public final int hashCode() {
        int i10;
        long[] jArr = this.f9546b;
        Object[] objArr = this.f9547c;
        long[] jArr2 = this.f9545a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (true) {
            long j7 = jArr2[i11];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j7) < 128) {
                        int i15 = (i11 << 3) + i14;
                        long j9 = jArr[i15];
                        Object obj = objArr[i15];
                        int hashCode = Long.hashCode(j9);
                        if (obj != null) {
                            i10 = obj.hashCode();
                        } else {
                            i10 = 0;
                        }
                        i12 += i10 ^ hashCode;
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
        int i10;
        int i11;
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        long[] jArr = this.f9546b;
        Object[] objArr = this.f9547c;
        long[] jArr2 = this.f9545a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                long j7 = jArr2[i12];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((255 & j7) < 128) {
                            int i16 = (i12 << 3) + i15;
                            i11 = i12;
                            long j9 = jArr[i16];
                            Object obj = objArr[i16];
                            sb2.append(j9);
                            sb2.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            i13++;
                            if (i13 < this.e) {
                                sb2.append(", ");
                            }
                        } else {
                            i11 = i12;
                        }
                        j7 >>= 8;
                        i15++;
                        i12 = i11;
                    }
                    int i17 = i12;
                    if (i14 != 8) {
                        break;
                    }
                    i10 = i17;
                } else {
                    i10 = i12;
                }
                if (i10 == length) {
                    break;
                }
                i12 = i10 + 1;
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public /* synthetic */ a0() {
        this(6);
    }
}
