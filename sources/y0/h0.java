package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f9570a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f9571b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f9572c;

    /* renamed from: d, reason: collision with root package name */
    public int f9573d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9574f;

    public h0(int i10) {
        this.f9570a = o0.f9596a;
        Object[] objArr = z0.a.f10574c;
        this.f9571b = objArr;
        this.f9572c = objArr;
        if (i10 >= 0) {
            h(o0.d(i10));
        } else {
            z0.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.e = 0;
        long[] jArr = this.f9570a;
        if (jArr != o0.f9596a) {
            d8.l.d0(jArr, -9187201950435737472L);
            long[] jArr2 = this.f9570a;
            int i10 = this.f9573d;
            int i11 = i10 >> 3;
            long j7 = 255 << ((i10 & 7) << 3);
            jArr2[i11] = (jArr2[i11] & (~j7)) | j7;
        }
        d8.l.b0(this.f9572c, 0, this.f9573d);
        d8.l.b0(this.f9571b, 0, this.f9573d);
        this.f9574f = o0.a(this.f9573d) - this.e;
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
    public final boolean b(java.lang.Object r18) {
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
            int r5 = r0.f9573d
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9570a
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
            java.lang.Object[] r15 = r0.f9571b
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
        throw new UnsupportedOperationException("Method not decompiled: y0.h0.b(java.lang.Object):boolean");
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
            int r5 = r0.f9573d
            int r3 = r3 >>> 7
            r3 = r3 & r5
            r6 = r2
        L1c:
            long[] r7 = r0.f9570a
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
            java.lang.Object[] r15 = r0.f9571b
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
        throw new UnsupportedOperationException("Method not decompiled: y0.h0.c(java.lang.Object):boolean");
    }

    public final boolean d(Object obj) {
        Object[] objArr = this.f9572c;
        long[] jArr = this.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128 && s8.j.b(obj, objArr[(i10 << 3) + i12])) {
                            return true;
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
        return false;
    }

    public final int e(int i10) {
        int i11 = this.f9573d;
        int i12 = i10 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f9570a;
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
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (h0Var.e != this.e) {
            return false;
        }
        Object[] objArr = this.f9571b;
        Object[] objArr2 = this.f9572c;
        long[] jArr = this.f9570a;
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
                            Object obj3 = objArr2[i13];
                            if (obj3 == null) {
                                if (h0Var.g(obj2) != null || !h0Var.c(obj2)) {
                                    break loop0;
                                }
                            } else if (!obj3.equals(h0Var.g(obj2))) {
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

    public final int f(Object obj) {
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
        int i19 = this.f9573d;
        int i20 = i17 & i19;
        int i21 = 0;
        while (true) {
            long[] jArr3 = this.f9570a;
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
                if (s8.j.b(this.f9571b[numberOfTrailingZeros], obj)) {
                    return numberOfTrailingZeros;
                }
                j14 &= j14 - 1;
                i14 = i26;
            }
            int i27 = i14;
            if ((((~j11) << 6) & j11 & (-9187201950435737472L)) != 0) {
                int e = e(i17);
                long j15 = 255;
                if (this.f9574f != 0 || ((this.f9570a[e >> 3] >> ((e & 7) << 3)) & 255) == 254) {
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                } else {
                    int i28 = this.f9573d;
                    if (i28 > 8) {
                        int i29 = 8;
                        if (Long.compareUnsigned(this.e * 32, i28 * 25) <= 0) {
                            long[] jArr4 = this.f9570a;
                            int i30 = this.f9573d;
                            Object[] objArr2 = this.f9571b;
                            Object[] objArr3 = this.f9572c;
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
                            jArr4[i34] = (jArr4[i34] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[i02] = jArr4[0];
                            int i35 = 0;
                            while (i35 != i30) {
                                int i36 = i35 >> 3;
                                int i37 = (i35 & 7) << 3;
                                long j18 = (jArr4[i36] >> i37) & j7;
                                if (j18 == 128 || j18 != 254) {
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
                                    int e10 = e(i39);
                                    int i40 = i39 & i30;
                                    if (((e10 - i40) & i30) / i33 == ((i35 - i40) & i30) / i33) {
                                        jArr4[i36] = ((r8 & 127) << i37) | (jArr4[i36] & (~(j7 << i37)));
                                        jArr4[jArr4.length - 1] = jArr4[0];
                                        i35++;
                                        i33 = i33;
                                    } else {
                                        int i41 = i33;
                                        int i42 = e10 >> 3;
                                        long j19 = jArr4[i42];
                                        int i43 = (e10 & 7) << 3;
                                        if (((j19 >> i43) & j7) == 128) {
                                            i13 = i30;
                                            objArr = objArr2;
                                            jArr4[i42] = ((~(j7 << i43)) & j19) | ((r8 & 127) << i43);
                                            jArr4[i36] = (jArr4[i36] & (~(j7 << i37))) | (128 << i37);
                                            objArr[e10] = objArr[i35];
                                            objArr[i35] = null;
                                            objArr3[e10] = objArr3[i35];
                                            objArr3[i35] = null;
                                        } else {
                                            i13 = i30;
                                            objArr = objArr2;
                                            jArr4[i42] = ((r8 & 127) << i43) | ((~(j7 << i43)) & j19);
                                            Object obj3 = objArr[e10];
                                            objArr[e10] = objArr[i35];
                                            objArr[i35] = obj3;
                                            Object obj4 = objArr3[e10];
                                            objArr3[e10] = objArr3[i35];
                                            objArr3[i35] = obj4;
                                            i35--;
                                        }
                                        jArr4[jArr4.length - 1] = jArr4[0];
                                        i35++;
                                        i33 = i41;
                                        i30 = i13;
                                        objArr2 = objArr;
                                    }
                                }
                            }
                            this.f9574f = o0.a(this.f9573d) - this.e;
                            e = e(i17);
                        }
                    }
                    j7 = 255;
                    j9 = j12;
                    j10 = 128;
                    int b10 = o0.b(this.f9573d);
                    long[] jArr5 = this.f9570a;
                    Object[] objArr4 = this.f9571b;
                    Object[] objArr5 = this.f9572c;
                    int i44 = this.f9573d;
                    h(b10);
                    long[] jArr6 = this.f9570a;
                    Object[] objArr6 = this.f9571b;
                    Object[] objArr7 = this.f9572c;
                    int i45 = this.f9573d;
                    int i46 = 0;
                    while (i46 < i44) {
                        if (((jArr5[i46 >> 3] >> ((i46 & 7) << 3)) & 255) < 128) {
                            Object obj5 = objArr4[i46];
                            if (obj5 != null) {
                                i11 = obj5.hashCode();
                            } else {
                                i11 = 0;
                            }
                            int i47 = i11 * i27;
                            int i48 = i47 ^ (i47 << 16);
                            int e11 = e(i48 >>> 7);
                            jArr = jArr6;
                            jArr2 = jArr5;
                            long j20 = i48 & 127;
                            int i49 = e11 >> 3;
                            int i50 = (e11 & 7) << 3;
                            long j21 = (jArr[i49] & (~(255 << i50))) | (j20 << i50);
                            jArr[i49] = j21;
                            jArr[(((e11 - 7) & i45) + (i45 & 7)) >> 3] = j21;
                            objArr6[e11] = obj5;
                            objArr7[e11] = objArr5[i46];
                        } else {
                            jArr = jArr6;
                            jArr2 = jArr5;
                        }
                        i46++;
                        jArr5 = jArr2;
                        jArr6 = jArr;
                    }
                    e = e(i17);
                }
                this.e++;
                int i51 = this.f9574f;
                long[] jArr7 = this.f9570a;
                int i52 = e >> 3;
                long j22 = jArr7[i52];
                int i53 = (e & 7) << 3;
                if (((j22 >> i53) & j7) == j10) {
                    i25 = 1;
                }
                this.f9574f = i51 - i25;
                int i54 = this.f9573d;
                long j23 = (j22 & (~(j7 << i53))) | (j9 << i53);
                jArr7[i52] = j23;
                jArr7[(((e - 7) & i54) + (i54 & 7)) >> 3] = j23;
                return ~e;
            }
            i21 += 8;
            i20 = (i20 + i21) & i19;
            i18 = i24;
            i14 = i27;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.Object r14) {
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
            int r3 = r13.f9573d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f9570a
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
            java.lang.Object[] r11 = r13.f9571b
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
            if (r4 == 0) goto L74
            r10 = -1
        L6b:
            if (r10 < 0) goto L72
            java.lang.Object[] r13 = r13.f9572c
            r13 = r13[r10]
            return r13
        L72:
            r13 = 0
            return r13
        L74:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.h0.g(java.lang.Object):java.lang.Object");
    }

    public final void h(int i10) {
        int i11;
        long[] jArr;
        Object[] objArr;
        if (i10 > 0) {
            i11 = Math.max(7, o0.c(i10));
        } else {
            i11 = 0;
        }
        this.f9573d = i11;
        if (i11 == 0) {
            jArr = o0.f9596a;
        } else {
            jArr = new long[((i11 + 15) & (-8)) >> 3];
            d8.l.d0(jArr, -9187201950435737472L);
            int i12 = i11 >> 3;
            long j7 = 255 << ((i11 & 7) << 3);
            jArr[i12] = (jArr[i12] & (~j7)) | j7;
        }
        this.f9570a = jArr;
        this.f9574f = o0.a(this.f9573d) - this.e;
        Object[] objArr2 = z0.a.f10574c;
        if (i11 == 0) {
            objArr = objArr2;
        } else {
            objArr = new Object[i11];
        }
        this.f9571b = objArr;
        if (i11 != 0) {
            objArr2 = new Object[i11];
        }
        this.f9572c = objArr2;
    }

    public final int hashCode() {
        int i10;
        int i11;
        Object[] objArr = this.f9571b;
        Object[] objArr2 = this.f9572c;
        long[] jArr = this.f9570a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i12 = 0;
        int i13 = 0;
        while (true) {
            long j7 = jArr[i12];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i14 = 8 - ((~(i12 - length)) >>> 31);
                for (int i15 = 0; i15 < i14; i15++) {
                    if ((255 & j7) < 128) {
                        int i16 = (i12 << 3) + i15;
                        Object obj = objArr[i16];
                        Object obj2 = objArr2[i16];
                        if (obj != null) {
                            i10 = obj.hashCode();
                        } else {
                            i10 = 0;
                        }
                        if (obj2 != null) {
                            i11 = obj2.hashCode();
                        } else {
                            i11 = 0;
                        }
                        i13 += i11 ^ i10;
                    }
                    j7 >>= 8;
                }
                if (i14 != 8) {
                    return i13;
                }
            }
            if (i12 != length) {
                i12++;
            } else {
                return i13;
            }
        }
    }

    public final boolean i() {
        if (this.e == 0) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (this.e != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.Object r14) {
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
            int r3 = r13.f9573d
            int r1 = r1 >>> 7
        L16:
            r1 = r1 & r3
            long[] r4 = r13.f9570a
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
            java.lang.Object[] r11 = r13.f9571b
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
            if (r4 == 0) goto L74
            r10 = -1
        L6b:
            if (r10 < 0) goto L72
            java.lang.Object r13 = r13.l(r10)
            return r13
        L72:
            r13 = 0
            return r13
        L74:
            int r0 = r0 + 8
            int r1 = r1 + r0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.h0.k(java.lang.Object):java.lang.Object");
    }

    public final Object l(int i10) {
        this.e--;
        long[] jArr = this.f9570a;
        int i11 = this.f9573d;
        int i12 = i10 >> 3;
        int i13 = (i10 & 7) << 3;
        long j7 = (jArr[i12] & (~(255 << i13))) | (254 << i13);
        jArr[i12] = j7;
        jArr[(((i10 - 7) & i11) + (i11 & 7)) >> 3] = j7;
        this.f9571b[i10] = null;
        Object[] objArr = this.f9572c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        return obj;
    }

    public final void m(Object obj, Object obj2) {
        int f10 = f(obj);
        if (f10 < 0) {
            f10 = ~f10;
        }
        this.f9571b[f10] = obj;
        this.f9572c[f10] = obj2;
    }

    public final String toString() {
        if (i()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f9571b;
        Object[] objArr2 = this.f9572c;
        long[] jArr = this.f9570a;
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
                            Object obj2 = objArr2[i14];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb2.append(obj2);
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

    public /* synthetic */ h0() {
        this(6);
    }
}
