package p2;

import java.util.Arrays;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {
    public static final k e = new k(0, 0, new Object[0], null);

    /* renamed from: a, reason: collision with root package name */
    public int f7540a;

    /* renamed from: b, reason: collision with root package name */
    public int f7541b;

    /* renamed from: c, reason: collision with root package name */
    public final r2.b f7542c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f7543d;

    public k(int i10, int i11, Object[] objArr, r2.b bVar) {
        this.f7540a = i10;
        this.f7541b = i11;
        this.f7542c = bVar;
        this.f7543d = objArr;
    }

    public static k j(int i10, Object obj, Object obj2, int i11, Object obj3, Object obj4, int i12, r2.b bVar) {
        Object[] objArr;
        if (i12 > 30) {
            return new k(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int H = f2.e.H(i10, i12);
        int H2 = f2.e.H(i11, i12);
        if (H != H2) {
            if (H < H2) {
                objArr = new Object[]{obj, obj2, obj3, obj4};
            } else {
                objArr = new Object[]{obj3, obj4, obj, obj2};
            }
            return new k((1 << H) | (1 << H2), 0, objArr, bVar);
        }
        return new k(0, 1 << H, new Object[]{j(i10, obj, obj2, i11, obj3, obj4, i12 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i10, int i11, int i12, Object obj, Object obj2, int i13, r2.b bVar) {
        int i14;
        Object obj3 = this.f7543d[i10];
        if (obj3 != null) {
            i14 = obj3.hashCode();
        } else {
            i14 = 0;
        }
        k j7 = j(i14, obj3, x(i10), i12, obj, obj2, i13 + 5, bVar);
        int t3 = t(i11);
        int i15 = t3 + 1;
        Object[] objArr = this.f7543d;
        Object[] objArr2 = new Object[objArr.length - 1];
        d8.l.Y(objArr, objArr2, 0, i10, 6);
        d8.l.V(objArr, objArr2, i10, i10 + 2, i15);
        objArr2[t3 - 1] = j7;
        d8.l.V(objArr, objArr2, t3, i15, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f7541b == 0) {
            return this.f7543d.length / 2;
        }
        int bitCount = Integer.bitCount(this.f7540a);
        int length = this.f7543d.length;
        for (int i10 = bitCount * 2; i10 < length; i10++) {
            bitCount += s(i10).b();
        }
        return bitCount;
    }

    public final boolean c(Object obj) {
        x8.b P = f2.e.P(f2.e.T(0, this.f7543d.length), 2);
        int i10 = P.P;
        int i11 = P.Q;
        int i12 = P.R;
        if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
            while (!s8.j.b(obj, this.f7543d[i10])) {
                if (i10 != i11) {
                    i10 += i12;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i10, Object obj, int i11) {
        int H = 1 << f2.e.H(i10, i11);
        if (h(H)) {
            return s8.j.b(obj, this.f7543d[f(H)]);
        }
        if (i(H)) {
            k s10 = s(t(H));
            if (i11 == 30) {
                return s10.c(obj);
            }
            return s10.d(i10, obj, i11 + 5);
        }
        return false;
    }

    public final boolean e(k kVar) {
        if (this != kVar) {
            if (this.f7541b == kVar.f7541b && this.f7540a == kVar.f7540a) {
                int length = this.f7543d.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.f7543d[i10] == kVar.f7543d[i10]) {
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int f(int i10) {
        return Integer.bitCount(this.f7540a & (i10 - 1)) * 2;
    }

    public final Object g(int i10, Object obj, int i11) {
        int H = 1 << f2.e.H(i10, i11);
        if (h(H)) {
            int f10 = f(H);
            if (s8.j.b(obj, this.f7543d[f10])) {
                return x(f10);
            }
            return null;
        }
        if (i(H)) {
            k s10 = s(t(H));
            if (i11 == 30) {
                x8.b P = f2.e.P(f2.e.T(0, s10.f7543d.length), 2);
                int i12 = P.P;
                int i13 = P.Q;
                int i14 = P.R;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!s8.j.b(obj, s10.f7543d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        } else {
                            return null;
                        }
                    }
                    return s10.x(i12);
                }
                return null;
            }
            return s10.g(i10, obj, i11 + 5);
        }
        return null;
    }

    public final boolean h(int i10) {
        if ((this.f7540a & i10) != 0) {
            return true;
        }
        return false;
    }

    public final boolean i(int i10) {
        if ((this.f7541b & i10) != 0) {
            return true;
        }
        return false;
    }

    public final k k(int i10, e eVar) {
        eVar.b(eVar.U - 1);
        eVar.S = x(i10);
        Object[] objArr = this.f7543d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f7542c == eVar.Q) {
            this.f7543d = f2.e.d(i10, objArr);
            return this;
        }
        return new k(0, 0, f2.e.d(i10, objArr), eVar.Q);
    }

    public final k l(int i10, Object obj, Object obj2, int i11, e eVar) {
        e eVar2;
        k l10;
        int H = 1 << f2.e.H(i10, i11);
        boolean h6 = h(H);
        r2.b bVar = this.f7542c;
        if (h6) {
            int f10 = f(H);
            if (s8.j.b(obj, this.f7543d[f10])) {
                eVar.S = x(f10);
                if (x(f10) == obj2) {
                    return this;
                }
                if (bVar == eVar.Q) {
                    this.f7543d[f10 + 1] = obj2;
                    return this;
                }
                eVar.T++;
                Object[] objArr = this.f7543d;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                s8.j.e("copyOf(...)", copyOf);
                copyOf[f10 + 1] = obj2;
                return new k(this.f7540a, this.f7541b, copyOf, eVar.Q);
            }
            eVar.b(eVar.U + 1);
            r2.b bVar2 = eVar.Q;
            if (bVar == bVar2) {
                this.f7543d = a(f10, H, i10, obj, obj2, i11, bVar2);
                this.f7540a ^= H;
                this.f7541b |= H;
                return this;
            }
            return new k(this.f7540a ^ H, this.f7541b | H, a(f10, H, i10, obj, obj2, i11, bVar2), bVar2);
        }
        if (i(H)) {
            int t3 = t(H);
            k s10 = s(t3);
            if (i11 == 30) {
                x8.b P = f2.e.P(f2.e.T(0, s10.f7543d.length), 2);
                int i12 = P.P;
                int i13 = P.Q;
                int i14 = P.R;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!s8.j.b(obj, s10.f7543d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        }
                    }
                    eVar.S = s10.x(i12);
                    if (s10.f7542c == eVar.Q) {
                        s10.f7543d[i12 + 1] = obj2;
                        l10 = s10;
                    } else {
                        eVar.T++;
                        Object[] objArr2 = s10.f7543d;
                        Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                        s8.j.e("copyOf(...)", copyOf2);
                        copyOf2[i12 + 1] = obj2;
                        l10 = new k(0, 0, copyOf2, eVar.Q);
                    }
                    eVar2 = eVar;
                }
                eVar.b(eVar.U + 1);
                l10 = new k(0, 0, f2.e.c(s10.f7543d, 0, obj, obj2), eVar.Q);
                eVar2 = eVar;
            } else {
                eVar2 = eVar;
                l10 = s10.l(i10, obj, obj2, i11 + 5, eVar2);
            }
            if (s10 == l10) {
                return this;
            }
            return r(t3, l10, eVar2.Q);
        }
        eVar.b(eVar.U + 1);
        r2.b bVar3 = eVar.Q;
        int f11 = f(H);
        if (bVar == bVar3) {
            this.f7543d = f2.e.c(this.f7543d, f11, obj, obj2);
            this.f7540a |= H;
            return this;
        }
        return new k(this.f7540a | H, this.f7541b, f2.e.c(this.f7543d, f11, obj, obj2), bVar3);
    }

    public final k m(k kVar, int i10, r2.a aVar, e eVar) {
        k kVar2;
        Object[] objArr;
        int i11;
        int i12;
        k j7;
        int i13;
        int i14;
        int i15;
        if (this == kVar) {
            aVar.f7868a += b();
            return this;
        }
        int i16 = 0;
        if (i10 > 30) {
            r2.b bVar = eVar.Q;
            int i17 = kVar.f7541b;
            Object[] objArr2 = this.f7543d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + kVar.f7543d.length);
            s8.j.e("copyOf(...)", copyOf);
            int length = this.f7543d.length;
            x8.b P = f2.e.P(f2.e.T(0, kVar.f7543d.length), 2);
            int i18 = P.P;
            int i19 = P.Q;
            int i20 = P.R;
            if ((i20 > 0 && i18 <= i19) || (i20 < 0 && i19 <= i18)) {
                while (true) {
                    if (!c(kVar.f7543d[i18])) {
                        Object[] objArr3 = kVar.f7543d;
                        copyOf[length] = objArr3[i18];
                        copyOf[length + 1] = objArr3[i18 + 1];
                        length += 2;
                    } else {
                        aVar.f7868a++;
                    }
                    if (i18 == i19) {
                        break;
                    }
                    i18 += i20;
                }
            }
            if (length != this.f7543d.length) {
                if (length == kVar.f7543d.length) {
                    return kVar;
                }
                if (length == copyOf.length) {
                    return new k(0, 0, copyOf, bVar);
                }
                Object[] copyOf2 = Arrays.copyOf(copyOf, length);
                s8.j.e("copyOf(...)", copyOf2);
                return new k(0, 0, copyOf2, bVar);
            }
        } else {
            int i21 = this.f7541b | kVar.f7541b;
            int i22 = this.f7540a;
            int i23 = kVar.f7540a;
            int i24 = (i22 ^ i23) & (~i21);
            int i25 = i22 & i23;
            int i26 = i24;
            while (i25 != 0) {
                int lowestOneBit = Integer.lowestOneBit(i25);
                if (s8.j.b(this.f7543d[f(lowestOneBit)], kVar.f7543d[kVar.f(lowestOneBit)])) {
                    i26 |= lowestOneBit;
                } else {
                    i21 |= lowestOneBit;
                }
                i25 ^= lowestOneBit;
            }
            if ((i21 & i26) != 0) {
                p1.b("Check failed.");
            }
            if (s8.j.b(this.f7542c, eVar.Q) && this.f7540a == i26 && this.f7541b == i21) {
                kVar2 = this;
            } else {
                kVar2 = new k(i26, i21, new Object[Integer.bitCount(i21) + (Integer.bitCount(i26) * 2)], null);
            }
            int i27 = i21;
            int i28 = 0;
            while (i27 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i27);
                Object[] objArr4 = kVar2.f7543d;
                int length2 = (objArr4.length - 1) - i28;
                if (i(lowestOneBit2)) {
                    j7 = s(t(lowestOneBit2));
                    if (kVar.i(lowestOneBit2)) {
                        j7 = j7.m(kVar.s(kVar.t(lowestOneBit2)), i10 + 5, aVar, eVar);
                        objArr = objArr4;
                    } else if (kVar.h(lowestOneBit2)) {
                        int f10 = kVar.f(lowestOneBit2);
                        Object obj = kVar.f7543d[f10];
                        Object x10 = kVar.x(f10);
                        int i29 = eVar.U;
                        if (obj != null) {
                            i15 = obj.hashCode();
                        } else {
                            i15 = i16;
                        }
                        int i30 = i15;
                        objArr = objArr4;
                        j7 = j7.l(i30, obj, x10, i10 + 5, eVar);
                        if (eVar.U == i29) {
                            aVar.f7868a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (kVar.i(lowestOneBit2)) {
                        k s10 = kVar.s(kVar.t(lowestOneBit2));
                        if (h(lowestOneBit2)) {
                            int f11 = f(lowestOneBit2);
                            Object obj2 = this.f7543d[f11];
                            if (obj2 != null) {
                                i13 = obj2.hashCode();
                            } else {
                                i13 = 0;
                            }
                            int i31 = i10 + 5;
                            if (s10.d(i13, obj2, i31)) {
                                aVar.f7868a++;
                            } else {
                                Object x11 = x(f11);
                                if (obj2 != null) {
                                    i14 = obj2.hashCode();
                                } else {
                                    i14 = 0;
                                }
                                j7 = s10.l(i14, obj2, x11, i31, eVar);
                            }
                        }
                        j7 = s10;
                    } else {
                        int f12 = f(lowestOneBit2);
                        Object obj3 = this.f7543d[f12];
                        Object x12 = x(f12);
                        int f13 = kVar.f(lowestOneBit2);
                        Object obj4 = kVar.f7543d[f13];
                        Object x13 = kVar.x(f13);
                        if (obj3 != null) {
                            i11 = obj3.hashCode();
                        } else {
                            i11 = 0;
                        }
                        if (obj4 != null) {
                            i12 = obj4.hashCode();
                        } else {
                            i12 = 0;
                        }
                        j7 = j(i11, obj3, x12, i12, obj4, x13, i10 + 5, eVar.Q);
                    }
                }
                objArr[length2] = j7;
                i28++;
                i27 ^= lowestOneBit2;
                i16 = 0;
            }
            int i32 = 0;
            while (i26 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i26);
                int i33 = i32 * 2;
                if (!kVar.h(lowestOneBit3)) {
                    int f14 = f(lowestOneBit3);
                    Object[] objArr5 = kVar2.f7543d;
                    objArr5[i33] = this.f7543d[f14];
                    objArr5[i33 + 1] = x(f14);
                } else {
                    int f15 = kVar.f(lowestOneBit3);
                    Object[] objArr6 = kVar2.f7543d;
                    objArr6[i33] = kVar.f7543d[f15];
                    objArr6[i33 + 1] = kVar.x(f15);
                    if (h(lowestOneBit3)) {
                        aVar.f7868a++;
                    }
                }
                i32++;
                i26 ^= lowestOneBit3;
            }
            if (!e(kVar2)) {
                if (kVar.e(kVar2)) {
                    return kVar;
                }
                return kVar2;
            }
        }
        return this;
    }

    public final k n(int i10, Object obj, int i11, e eVar) {
        k n9;
        int H = 1 << f2.e.H(i10, i11);
        if (h(H)) {
            int f10 = f(H);
            if (s8.j.b(obj, this.f7543d[f10])) {
                return p(f10, H, eVar);
            }
        } else if (i(H)) {
            int t3 = t(H);
            k s10 = s(t3);
            if (i11 == 30) {
                x8.b P = f2.e.P(f2.e.T(0, s10.f7543d.length), 2);
                int i12 = P.P;
                int i13 = P.Q;
                int i14 = P.R;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!s8.j.b(obj, s10.f7543d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        }
                    }
                    n9 = s10.k(i12, eVar);
                }
                n9 = s10;
                break;
            }
            n9 = s10.n(i10, obj, i11 + 5, eVar);
            return q(s10, n9, t3, H, eVar.Q);
        }
        return this;
    }

    public final k o(int i10, Object obj, Object obj2, int i11, e eVar) {
        e eVar2;
        k o10;
        int H = 1 << f2.e.H(i10, i11);
        if (h(H)) {
            int f10 = f(H);
            if (s8.j.b(obj, this.f7543d[f10]) && s8.j.b(obj2, x(f10))) {
                return p(f10, H, eVar);
            }
            return this;
        }
        if (i(H)) {
            int t3 = t(H);
            k s10 = s(t3);
            if (i11 == 30) {
                x8.b P = f2.e.P(f2.e.T(0, s10.f7543d.length), 2);
                int i12 = P.P;
                int i13 = P.Q;
                int i14 = P.R;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (true) {
                        if (s8.j.b(obj, s10.f7543d[i12]) && s8.j.b(obj2, s10.x(i12))) {
                            o10 = s10.k(i12, eVar);
                            break;
                        }
                        if (i12 == i13) {
                            break;
                        }
                        i12 += i14;
                    }
                    eVar2 = eVar;
                }
                o10 = s10;
                eVar2 = eVar;
            } else {
                eVar2 = eVar;
                o10 = s10.o(i10, obj, obj2, i11 + 5, eVar2);
            }
            return q(s10, o10, t3, H, eVar2.Q);
        }
        return this;
    }

    public final k p(int i10, int i11, e eVar) {
        eVar.b(eVar.U - 1);
        eVar.S = x(i10);
        Object[] objArr = this.f7543d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f7542c == eVar.Q) {
            this.f7543d = f2.e.d(i10, objArr);
            this.f7540a ^= i11;
            return this;
        }
        return new k(i11 ^ this.f7540a, this.f7541b, f2.e.d(i10, objArr), eVar.Q);
    }

    public final k q(k kVar, k kVar2, int i10, int i11, r2.b bVar) {
        r2.b bVar2 = this.f7542c;
        if (kVar2 == null) {
            Object[] objArr = this.f7543d;
            if (objArr.length == 1) {
                return null;
            }
            if (bVar2 == bVar) {
                this.f7543d = f2.e.e(i10, objArr);
                this.f7541b ^= i11;
                return this;
            }
            return new k(this.f7540a, this.f7541b ^ i11, f2.e.e(i10, objArr), bVar);
        }
        if (bVar2 != bVar && kVar == kVar2) {
            return this;
        }
        return r(i10, kVar2, bVar);
    }

    public final k r(int i10, k kVar, r2.b bVar) {
        Object[] objArr = this.f7543d;
        if (objArr.length == 1 && kVar.f7543d.length == 2 && kVar.f7541b == 0) {
            kVar.f7540a = this.f7541b;
            return kVar;
        }
        if (this.f7542c == bVar) {
            objArr[i10] = kVar;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        s8.j.e("copyOf(...)", copyOf);
        copyOf[i10] = kVar;
        return new k(this.f7540a, this.f7541b, copyOf, bVar);
    }

    public final k s(int i10) {
        Object obj = this.f7543d[i10];
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>", obj);
        return (k) obj;
    }

    public final int t(int i10) {
        return (this.f7543d.length - 1) - Integer.bitCount(this.f7541b & (i10 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d0, code lost:
    
        if (r13 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00dc, code lost:
    
        r13.f2871c = w(r11, r4, (p2.k) r13.f2871c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e6, code lost:
    
        return r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
    
        if (r13 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final d5.d u(java.lang.Object r12, int r13, java.lang.Object r14, int r15) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p2.k.u(java.lang.Object, int, java.lang.Object, int):d5.d");
    }

    public final k v(int i10, Object obj, int i11) {
        k v10;
        int H = 1 << f2.e.H(i10, i11);
        if (h(H)) {
            int f10 = f(H);
            if (s8.j.b(obj, this.f7543d[f10])) {
                Object[] objArr = this.f7543d;
                if (objArr.length != 2) {
                    return new k(this.f7540a ^ H, this.f7541b, f2.e.d(f10, objArr), null);
                }
            } else {
                return this;
            }
        } else if (i(H)) {
            int t3 = t(H);
            k s10 = s(t3);
            if (i11 == 30) {
                x8.b P = f2.e.P(f2.e.T(0, s10.f7543d.length), 2);
                int i12 = P.P;
                int i13 = P.Q;
                int i14 = P.R;
                if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                    while (!s8.j.b(obj, s10.f7543d[i12])) {
                        if (i12 != i13) {
                            i12 += i14;
                        }
                    }
                    Object[] objArr2 = s10.f7543d;
                    if (objArr2.length == 2) {
                        v10 = null;
                    } else {
                        v10 = new k(0, 0, f2.e.d(i12, objArr2), null);
                    }
                }
                v10 = s10;
                break;
            }
            v10 = s10.v(i10, obj, i11 + 5);
            if (v10 == null) {
                Object[] objArr3 = this.f7543d;
                if (objArr3.length != 1) {
                    return new k(this.f7540a, this.f7541b ^ H, f2.e.e(t3, objArr3), null);
                }
            } else {
                if (s10 != v10) {
                    return w(t3, H, v10);
                }
                return this;
            }
        } else {
            return this;
        }
        return null;
    }

    public final k w(int i10, int i11, k kVar) {
        Object[] objArr = kVar.f7543d;
        if (objArr.length == 2 && kVar.f7541b == 0) {
            if (this.f7543d.length == 1) {
                kVar.f7540a = this.f7541b;
                return kVar;
            }
            int f10 = f(i11);
            Object[] objArr2 = this.f7543d;
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + 1);
            s8.j.e("copyOf(...)", copyOf);
            d8.l.V(copyOf, copyOf, i10 + 2, i10 + 1, objArr2.length);
            d8.l.V(copyOf, copyOf, f10 + 2, f10, i10);
            copyOf[f10] = obj;
            copyOf[f10 + 1] = obj2;
            return new k(this.f7540a ^ i11, this.f7541b ^ i11, copyOf, null);
        }
        Object[] objArr3 = this.f7543d;
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length);
        s8.j.e("copyOf(...)", copyOf2);
        copyOf2[i10] = kVar;
        return new k(this.f7540a, this.f7541b, copyOf2, null);
    }

    public final Object x(int i10) {
        return this.f7543d[i10 + 1];
    }
}
