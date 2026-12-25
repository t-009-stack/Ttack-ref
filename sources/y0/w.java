package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends k {

    /* renamed from: f, reason: collision with root package name */
    public int f9614f;

    public w(int i10) {
        this.f9584a = o0.f9596a;
        this.f9585b = m.f9590a;
        this.f9586c = z0.a.f10574c;
        if (i10 >= 0) {
            f(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void c() {
        this.e = 0;
        long[] jArr = this.f9584a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9584a;
            int i10 = this.f9587d;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9586c, 0, this.f9587d);
        this.f9614f = o0.a(this.f9587d) - this.e;
    }

    public final int d(int i10) {
        long j7;
        long j9;
        int i11;
        long j10;
        long[] jArr;
        long[] jArr2;
        int[] iArr;
        Object[] objArr;
        int i12;
        int i13 = -862048943;
        int hashCode = Integer.hashCode(i10) * (-862048943);
        int i14 = hashCode ^ (hashCode << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = this.f9587d;
        int i18 = i15 & i17;
        int i19 = 0;
        while (true) {
            long[] jArr3 = this.f9584a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            int i22 = 1;
            long j11 = ((jArr3[i20 + 1] << (64 - i21)) & ((-i21) >> 63)) | (jArr3[i20] >>> i21);
            long j12 = i16;
            int i23 = i19;
            int i24 = 0;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L);
            while (j14 != 0) {
                int numberOfTrailingZeros = (i18 + (Long.numberOfTrailingZeros(j14) >> 3)) & i17;
                int i25 = i13;
                int i26 = i24;
                if (this.f9585b[numberOfTrailingZeros] == i10) {
                    return numberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                i13 = i25;
                i24 = i26;
            }
            int i27 = i13;
            int i28 = i24;
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int e = e(i15);
                long j15 = 255;
                if (this.f9614f != 0 || ((this.f9584a[e >> 3] >> ((e & 7) << 3)) & 255) == 254) {
                    j7 = 255;
                    j9 = j12;
                    i11 = 1;
                    j10 = 128;
                } else {
                    int i29 = this.f9587d;
                    if (i29 > 8) {
                        j10 = 128;
                        if (Long.compareUnsigned(this.e * 32, i29 * 25) <= 0) {
                            long[] jArr4 = this.f9584a;
                            int i30 = this.f9587d;
                            int[] iArr2 = this.f9585b;
                            Object[] objArr2 = this.f9586c;
                            int i31 = (i30 + 7) >> 3;
                            int i32 = i28;
                            while (i32 < i31) {
                                long j16 = j15;
                                long j17 = jArr4[i32] & (-9187201950435737472L);
                                jArr4[i32] = (-72340172838076674L) & ((~j17) + (j17 >>> 7));
                                i32++;
                                j12 = j12;
                                j15 = j16;
                            }
                            j7 = j15;
                            j9 = j12;
                            int i02 = d8.l.i0(jArr4);
                            int i33 = i02 - 1;
                            long j18 = 72057594037927935L;
                            jArr4[i33] = (jArr4[i33] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[i02] = jArr4[i28];
                            int i34 = i28;
                            while (i34 != i30) {
                                int i35 = i34 >> 3;
                                int i36 = (i34 & 7) << 3;
                                long j19 = (jArr4[i35] >> i36) & j7;
                                if (j19 == 128 || j19 != 254) {
                                    i34++;
                                } else {
                                    int hashCode2 = Integer.hashCode(iArr2[i34]) * i27;
                                    int i37 = (hashCode2 ^ (hashCode2 << 16)) >>> 7;
                                    int e10 = e(i37);
                                    int i38 = i37 & i30;
                                    if (((e10 - i38) & i30) / 8 == ((i34 - i38) & i30) / 8) {
                                        long j20 = j18;
                                        jArr4[i35] = ((r8 & 127) << i36) | ((~(j7 << i36)) & jArr4[i35]);
                                        jArr4[jArr4.length - i22] = (jArr4[i28] & j20) | Long.MIN_VALUE;
                                        i34++;
                                        j18 = j20;
                                    } else {
                                        long j21 = j18;
                                        int i39 = e10 >> 3;
                                        long j22 = jArr4[i39];
                                        int i40 = (e10 & 7) << 3;
                                        if (((j22 >> i40) & j7) == 128) {
                                            i12 = i22;
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            jArr4[i39] = ((~(j7 << i40)) & j22) | ((r8 & 127) << i40);
                                            jArr4[i35] = (jArr4[i35] & (~(j7 << i36))) | (128 << i36);
                                            iArr[e10] = iArr[i34];
                                            iArr[i34] = i28;
                                            objArr[e10] = objArr[i34];
                                            objArr[i34] = null;
                                        } else {
                                            iArr = iArr2;
                                            objArr = objArr2;
                                            i12 = i22;
                                            jArr4[i39] = ((r8 & 127) << i40) | ((~(j7 << i40)) & j22);
                                            int i41 = iArr[e10];
                                            iArr[e10] = iArr[i34];
                                            iArr[i34] = i41;
                                            Object obj = objArr[e10];
                                            objArr[e10] = objArr[i34];
                                            objArr[i34] = obj;
                                            i34--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[i28] & j21) | Long.MIN_VALUE;
                                        i34++;
                                        j18 = j21;
                                        i22 = i12;
                                        iArr2 = iArr;
                                        objArr2 = objArr;
                                    }
                                }
                            }
                            i11 = i22;
                            this.f9614f = o0.a(this.f9587d) - this.e;
                            e = e(i15);
                        }
                    } else {
                        j10 = 128;
                    }
                    j7 = 255;
                    j9 = j12;
                    i11 = 1;
                    int b10 = o0.b(this.f9587d);
                    long[] jArr5 = this.f9584a;
                    int[] iArr3 = this.f9585b;
                    Object[] objArr3 = this.f9586c;
                    int i42 = this.f9587d;
                    f(b10);
                    long[] jArr6 = this.f9584a;
                    int[] iArr4 = this.f9585b;
                    Object[] objArr4 = this.f9586c;
                    int i43 = this.f9587d;
                    int i44 = i28;
                    while (i44 < i42) {
                        if (((jArr5[i44 >> 3] >> ((i44 & 7) << 3)) & 255) < j10) {
                            int i45 = iArr3[i44];
                            int hashCode3 = Integer.hashCode(i45) * i27;
                            int i46 = hashCode3 ^ (hashCode3 << 16);
                            int e11 = e(i46 >>> 7);
                            long j23 = i46 & 127;
                            int i47 = e11 >> 3;
                            int i48 = (e11 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j24 = (jArr6[i47] & (~(255 << i48))) | (j23 << i48);
                            jArr[i47] = j24;
                            jArr[(((e11 - 7) & i43) + (i43 & 7)) >> 3] = j24;
                            iArr4[e11] = i45;
                            objArr4[e11] = objArr3[i44];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i44++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    e = e(i15);
                }
                this.e++;
                int i49 = this.f9614f;
                long[] jArr7 = this.f9584a;
                int i50 = e >> 3;
                long j25 = jArr7[i50];
                int i51 = (e & 7) << 3;
                if (((j25 >> i51) & j7) != j10) {
                    i11 = i28;
                }
                this.f9614f = i49 - i11;
                int i52 = this.f9587d;
                long j26 = (j25 & (~(j7 << i51))) | (j9 << i51);
                jArr7[i50] = j26;
                jArr7[(((e - 7) & i52) + (i52 & 7)) >> 3] = j26;
                return e;
            }
            i19 = i23 + 8;
            i18 = (i18 + i19) & i17;
            i13 = i27;
        }
    }

    public final int e(int i10) {
        int i11 = this.f9587d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9584a;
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

    public final void f(int i10) {
        int i11;
        long[] jArr;
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9587d = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
        }
        this.f9584a = jArr;
        int i12 = i11 >> 3;
        long j7 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j7)) | j7;
        this.f9614f = o0.a(this.f9587d) - this.e;
        this.f9585b = new int[i11];
        this.f9586c = new Object[i11];
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(int r14) {
        /*
            r13 = this;
            int r0 = java.lang.Integer.hashCode(r14)
            r1 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r0 = r0 * r1
            int r1 = r0 << 16
            r0 = r0 ^ r1
            r1 = r0 & 127(0x7f, float:1.78E-43)
            int r2 = r13.f9587d
            int r0 = r0 >>> 7
            r0 = r0 & r2
            r3 = 0
        L13:
            long[] r4 = r13.f9584a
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
            if (r12 == 0) goto L59
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r0
            r10 = r10 & r2
            int[] r11 = r13.f9585b
            r11 = r11[r10]
            if (r11 != r14) goto L53
            goto L63
        L53:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L3e
        L59:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L6c
            r10 = -1
        L63:
            if (r10 < 0) goto L6a
            java.lang.Object r13 = r13.h(r10)
            return r13
        L6a:
            r13 = 0
            return r13
        L6c:
            int r3 = r3 + 8
            int r0 = r0 + r3
            r0 = r0 & r2
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.w.g(int):java.lang.Object");
    }

    public final Object h(int i10) {
        this.e--;
        long[] jArr = this.f9584a;
        int i11 = this.f9587d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j7 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j7;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j7;
        Object[] objArr = this.f9586c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void i(int i10, Object obj) {
        int d10 = d(i10);
        this.f9585b[d10] = i10;
        this.f9586c[d10] = obj;
    }

    public /* synthetic */ w() {
        this(6);
    }
}
