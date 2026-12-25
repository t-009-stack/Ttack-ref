package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9576a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f9577b;

    /* renamed from: c, reason: collision with root package name */
    public int f9578c;

    /* renamed from: d, reason: collision with root package name */
    public int f9579d;
    public int e;

    public i0(int i10) {
        this.f9576a = o0.f9596a;
        this.f9577b = z0.a.f10574c;
        if (i10 >= 0) {
            f(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(Object obj) {
        int i10 = this.f9579d;
        this.f9577b[d(obj)] = obj;
        if (this.f9579d != i10) {
            return true;
        }
        return false;
    }

    public final void b() {
        this.f9579d = 0;
        long[] jArr = this.f9576a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9576a;
            int i10 = this.f9578c;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9577b, 0, this.f9578c);
        this.e = o0.a(this.f9578c) - this.f9579d;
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
            int r5 = r0.f9578c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9576a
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
            java.lang.Object[] r15 = r0.f9577b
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
        throw new UnsupportedOperationException("Method not decompiled: y0.i0.c(java.lang.Object):boolean");
    }

    public final int d(Object obj) {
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
        int i14;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i15 = -862048943;
        int i16 = i10 * (-862048943);
        int i17 = i16 ^ (i16 << 16);
        int i18 = i17 >>> 7;
        int i19 = i17 & 127;
        int i20 = this.f9578c;
        int i21 = i18 & i20;
        int i22 = 0;
        while (true) {
            long[] jArr3 = this.f9576a;
            int i23 = i21 >> 3;
            int i24 = (i21 & 7) << 3;
            long j11 = ((jArr3[i23 + 1] << (64 - i24)) & ((-i24) >> 63)) | (jArr3[i23] >>> i24);
            long j12 = i19;
            int i25 = i19;
            int i26 = 0;
            long j13 = j11 ^ (j12 * 72340172838076673L);
            long j14 = (~j13) & (j13 - 72340172838076673L) & (-9187201950435737472L);
            while (j14 != 0) {
                int numberOfTrailingZeros = (i21 + (Long.numberOfTrailingZeros(j14) >> 3)) & i20;
                int i27 = i15;
                if (s8.j.b(this.f9577b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                i15 = i27;
            }
            int i28 = i15;
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int e = e(i18);
                long j15 = 255;
                if (this.e != 0 || ((this.f9576a[e >> 3] >> ((e & 7) << 3)) & 255) == 254) {
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                } else {
                    int i29 = this.f9578c;
                    if (i29 > 8) {
                        int i30 = 8;
                        if (Long.compareUnsigned(this.f9579d * 32, i29 * 25) <= 0) {
                            long[] jArr4 = this.f9576a;
                            int i31 = this.f9578c;
                            Object[] objArr2 = this.f9577b;
                            int i32 = (i31 + 7) >> 3;
                            int i33 = 0;
                            j10 = 128;
                            while (i33 < i32) {
                                long j16 = j15;
                                long j17 = jArr4[i33] & (-9187201950435737472L);
                                jArr4[i33] = (-72340172838076674L) & ((~j17) + (j17 >>> 7));
                                i33++;
                                i30 = i30;
                                j12 = j12;
                                j15 = j16;
                            }
                            j7 = j15;
                            j9 = j12;
                            int i34 = i30;
                            int i02 = d8.l.i0(jArr4);
                            int i35 = i02 - 1;
                            long j18 = 72057594037927935L;
                            jArr4[i35] = (jArr4[i35] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[i02] = jArr4[0];
                            int i36 = 0;
                            while (i36 != i31) {
                                int i37 = i36 >> 3;
                                int i38 = (i36 & 7) << 3;
                                long j19 = (jArr4[i37] >> i38) & j7;
                                if (j19 == 128 || j19 != 254) {
                                    i36++;
                                } else {
                                    Object obj2 = objArr2[i36];
                                    if (obj2 != null) {
                                        i12 = obj2.hashCode();
                                    } else {
                                        i12 = 0;
                                    }
                                    int i39 = i12 * i28;
                                    int i40 = (i39 ^ (i39 << 16)) >>> 7;
                                    int e10 = e(i40);
                                    int i41 = i40 & i31;
                                    if (((e10 - i41) & i31) / i34 == ((i36 - i41) & i31) / i34) {
                                        long j20 = j18;
                                        jArr4[i37] = ((r7 & 127) << i38) | ((~(j7 << i38)) & jArr4[i37]);
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j20) | Long.MIN_VALUE;
                                        i36++;
                                        j18 = j20;
                                    } else {
                                        long j21 = j18;
                                        int i42 = e10 >> 3;
                                        long j22 = jArr4[i42];
                                        int i43 = (e10 & 7) << 3;
                                        if (((j22 >> i43) & j7) == 128) {
                                            i14 = i34;
                                            i13 = i31;
                                            objArr = objArr2;
                                            jArr4[i42] = ((~(j7 << i43)) & j22) | ((r7 & 127) << i43);
                                            jArr4[i37] = (jArr4[i37] & (~(j7 << i38))) | (128 << i38);
                                            objArr[e10] = objArr[i36];
                                            objArr[i36] = null;
                                        } else {
                                            i13 = i31;
                                            objArr = objArr2;
                                            i14 = i34;
                                            jArr4[i42] = ((r7 & 127) << i43) | ((~(j7 << i43)) & j22);
                                            Object obj3 = objArr[e10];
                                            objArr[e10] = objArr[i36];
                                            objArr[i36] = obj3;
                                            i36--;
                                        }
                                        jArr4[jArr4.length - 1] = (jArr4[0] & j21) | Long.MIN_VALUE;
                                        i36++;
                                        j18 = j21;
                                        i34 = i14;
                                        i31 = i13;
                                        objArr2 = objArr;
                                    }
                                }
                            }
                            this.e = o0.a(this.f9578c) - this.f9579d;
                            e = e(i18);
                        }
                    }
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                    int b10 = o0.b(this.f9578c);
                    long[] jArr5 = this.f9576a;
                    Object[] objArr3 = this.f9577b;
                    int i44 = this.f9578c;
                    f(b10);
                    long[] jArr6 = this.f9576a;
                    Object[] objArr4 = this.f9577b;
                    int i45 = this.f9578c;
                    int i46 = 0;
                    while (i46 < i44) {
                        if (((jArr5[i46 >> 3] >> ((i46 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i46];
                            if (obj4 != null) {
                                i11 = obj4.hashCode();
                            } else {
                                i11 = 0;
                            }
                            int i47 = i11 * i28;
                            int i48 = i47 ^ (i47 << 16);
                            int e11 = e(i48 >>> 7);
                            long j23 = i48 & 127;
                            int i49 = e11 >> 3;
                            int i50 = (e11 & 7) << 3;
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j24 = (jArr6[i49] & (~(255 << i50))) | (j23 << i50);
                            jArr[i49] = j24;
                            jArr[(((e11 - 7) & i45) + (i45 & 7)) >> 3] = j24;
                            objArr4[e11] = obj4;
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i46++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    e = e(i18);
                }
                this.f9579d++;
                int i51 = this.e;
                long[] jArr7 = this.f9576a;
                int i52 = e >> 3;
                long j25 = jArr7[i52];
                int i53 = (e & 7) << 3;
                if (((j25 >> i53) & j7) == j10) {
                    i26 = 1;
                }
                this.e = i51 - i26;
                int i54 = this.f9578c;
                long j26 = (j25 & (~(j7 << i53))) | (j9 << i53);
                jArr7[i52] = j26;
                jArr7[(((e - 7) & i54) + (i54 & 7)) >> 3] = j26;
                return e;
            }
            i22 += 8;
            i21 = (i21 + i22) & i20;
            i19 = i25;
            i15 = i28;
        }
    }

    public final int e(int i10) {
        int i11 = this.f9578c;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9576a;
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
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        if (i0Var.f9579d != this.f9579d) {
            return false;
        }
        Object[] objArr = this.f9577b;
        long[] jArr = this.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128 && !i0Var.c(objArr[(i10 << 3) + i12])) {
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
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9578c = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
        }
        this.f9576a = jArr;
        int i12 = i11 >> 3;
        long j7 = 255 << ((i11 & 7) << 3);
        jArr[i12] = (jArr[i12] & (~j7)) | j7;
        this.e = o0.a(this.f9578c) - this.f9579d;
        if (i11 == 0) {
            objArr = z0.a.f10574c;
        } else {
            objArr = new Object[i11];
        }
        this.f9577b = objArr;
    }

    public final boolean g() {
        if (this.f9579d == 0) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (this.f9579d != 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = (this.f9578c * 31) + this.f9579d;
        Object[] objArr = this.f9577b;
        long[] jArr = this.f9576a;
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

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto L8
            int r1 = r14.hashCode()
            goto L9
        L8:
            r1 = r0
        L9:
            r2 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r1 = r1 * r2
            int r2 = r1 << 16
            r1 = r1 ^ r2
            r2 = r1 & 127(0x7f, float:1.78E-43)
            int r3 = r13.f9578c
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f9576a
            int r5 = r1 >> 3
            r6 = r1 & 7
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
            long r6 = (long) r2
            r8 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r6 = r6 * r8
            long r6 = r6 ^ r4
            long r8 = r6 - r8
            long r6 = ~r6
            long r6 = r6 & r8
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
        L42:
            r10 = 0
            int r12 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r12 == 0) goto L61
            int r10 = java.lang.Long.numberOfTrailingZeros(r6)
            int r10 = r10 >> 3
            int r10 = r10 + r1
            r10 = r10 & r3
            java.lang.Object[] r11 = r13.f9577b
            r11 = r11[r10]
            boolean r11 = s8.j.b(r11, r14)
            if (r11 == 0) goto L5b
            goto L6b
        L5b:
            r10 = 1
            long r10 = r6 - r10
            long r6 = r6 & r10
            goto L42
        L61:
            long r6 = ~r4
            r12 = 6
            long r6 = r6 << r12
            long r4 = r4 & r6
            long r4 = r4 & r8
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 == 0) goto L71
            r10 = -1
        L6b:
            if (r10 < 0) goto L70
            r13.m(r10)
        L70:
            return
        L71:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.i0.i(java.lang.Object):void");
    }

    public final void j(Object obj) {
        this.f9577b[d(obj)] = obj;
    }

    public final void k(i0 i0Var) {
        s8.j.f("elements", i0Var);
        Object[] objArr = i0Var.f9577b;
        long[] jArr = i0Var.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            j(objArr[(i10 << 3) + i12]);
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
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
    public final boolean l(java.lang.Object r18) {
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
            int r5 = r0.f9578c
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9576a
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
            java.lang.Object[] r15 = r0.f9577b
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
            r0.m(r11)
        L78:
            return r2
        L79:
            int r6 = r6 + 8
            int r3 = r3 + r6
            r3 = r3 & r5
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.i0.l(java.lang.Object):boolean");
    }

    public final void m(int i10) {
        this.f9579d--;
        long[] jArr = this.f9576a;
        int i11 = this.f9578c;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j7 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j7;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j7;
        this.f9577b[i10] = null;
    }

    public final String toString() {
        String valueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        Object[] objArr = this.f9577b;
        long[] jArr = this.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            int i11 = 0;
            loop0: while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j7) < 128) {
                            Object obj = objArr[(i10 << 3) + i13];
                            if (i11 == -1) {
                                sb2.append((CharSequence) "...");
                                break loop0;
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
        sb2.append((CharSequence) "]");
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public /* synthetic */ i0() {
        this(6);
    }
}
