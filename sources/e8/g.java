package e8;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements Map, Serializable, t8.d {

    /* renamed from: c0, reason: collision with root package name */
    public static final g f3104c0;
    public Object[] P;
    public Object[] Q;
    public int[] R;
    public int[] S;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public h Y;
    public i Z;

    /* renamed from: a0, reason: collision with root package name */
    public h f3105a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f3106b0;

    static {
        g gVar = new g(0);
        gVar.f3106b0 = true;
        f3104c0 = gVar;
    }

    public g(int i10) {
        if (i10 >= 0) {
            Object[] objArr = new Object[i10];
            int[] iArr = new int[i10];
            int highestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
            this.P = objArr;
            this.Q = null;
            this.R = iArr;
            this.S = new int[highestOneBit];
            this.T = 2;
            this.U = 0;
            this.V = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public final int a(Object obj) {
        b();
        while (true) {
            int i10 = i(obj);
            int i11 = this.T * 2;
            int length = this.S.length / 2;
            if (i11 > length) {
                i11 = length;
            }
            int i12 = 0;
            while (true) {
                int[] iArr = this.S;
                int i13 = iArr[i10];
                if (i13 == 0) {
                    int i14 = this.U;
                    Object[] objArr = this.P;
                    if (i14 >= objArr.length) {
                        f(1);
                    } else {
                        int i15 = i14 + 1;
                        this.U = i15;
                        objArr[i14] = obj;
                        this.R[i14] = i10;
                        iArr[i10] = i15;
                        this.X++;
                        this.W++;
                        if (i12 > this.T) {
                            this.T = i12;
                        }
                        return i14;
                    }
                } else {
                    if (j.b(this.P[i13 - 1], obj)) {
                        return -i13;
                    }
                    i12++;
                    if (i12 > i11) {
                        j(this.S.length * 2);
                        break;
                    }
                    int i16 = i10 - 1;
                    if (i10 == 0) {
                        i10 = this.S.length - 1;
                    } else {
                        i10 = i16;
                    }
                }
            }
        }
    }

    public final void b() {
        if (!this.f3106b0) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void c(boolean z3) {
        int i10;
        Object[] objArr = this.Q;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.U;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.R;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.P;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z3) {
                    iArr[i12] = i13;
                    this.S[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        g0.d.E(this.P, i12, i10);
        if (objArr != null) {
            g0.d.E(objArr, i12, this.U);
        }
        this.U = i12;
    }

    @Override // java.util.Map
    public final void clear() {
        b();
        int i10 = this.U - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.R;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.S[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        g0.d.E(this.P, 0, this.U);
        Object[] objArr = this.Q;
        if (objArr != null) {
            g0.d.E(objArr, 0, this.U);
        }
        this.X = 0;
        this.U = 0;
        this.W++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (g(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (h(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final boolean d(Collection collection) {
        j.f("m", collection);
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!e((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean e(Map.Entry entry) {
        j.f("entry", entry);
        int g5 = g(entry.getKey());
        if (g5 < 0) {
            return false;
        }
        Object[] objArr = this.Q;
        j.c(objArr);
        return j.b(objArr[g5], entry.getValue());
    }

    @Override // java.util.Map
    public final Set entrySet() {
        h hVar = this.f3105a0;
        if (hVar == null) {
            h hVar2 = new h(this, 0);
            this.f3105a0 = hVar2;
            return hVar2;
        }
        return hVar;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (this.X != map.size() || !d(map.entrySet())) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void f(int i10) {
        Object[] objArr;
        Object[] objArr2 = this.P;
        int length = objArr2.length;
        int i11 = this.U;
        int i12 = length - i11;
        int i13 = i11 - this.X;
        int i14 = 1;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= objArr2.length / 4) {
            c(true);
            return;
        }
        int i15 = i11 + i10;
        if (i15 >= 0) {
            if (i15 > objArr2.length) {
                int length2 = objArr2.length;
                int i16 = length2 + (length2 >> 1);
                if (i16 - i15 < 0) {
                    i16 = i15;
                }
                if (i16 - 2147483639 > 0) {
                    if (i15 > 2147483639) {
                        i16 = Integer.MAX_VALUE;
                    } else {
                        i16 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr2, i16);
                j.e("copyOf(...)", copyOf);
                this.P = copyOf;
                Object[] objArr3 = this.Q;
                if (objArr3 != null) {
                    objArr = Arrays.copyOf(objArr3, i16);
                    j.e("copyOf(...)", objArr);
                } else {
                    objArr = null;
                }
                this.Q = objArr;
                int[] copyOf2 = Arrays.copyOf(this.R, i16);
                j.e("copyOf(...)", copyOf2);
                this.R = copyOf2;
                if (i16 >= 1) {
                    i14 = i16;
                }
                int highestOneBit = Integer.highestOneBit(i14 * 3);
                if (highestOneBit > this.S.length) {
                    j(highestOneBit);
                    return;
                }
                return;
            }
            return;
        }
        throw new OutOfMemoryError();
    }

    public final int g(Object obj) {
        int i10 = i(obj);
        int i11 = this.T;
        while (true) {
            int i12 = this.S[i10];
            if (i12 == 0) {
                return -1;
            }
            int i13 = i12 - 1;
            if (j.b(this.P[i13], obj)) {
                return i13;
            }
            i11--;
            if (i11 < 0) {
                return -1;
            }
            int i14 = i10 - 1;
            if (i10 == 0) {
                i10 = this.S.length - 1;
            } else {
                i10 = i14;
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int g5 = g(obj);
        if (g5 < 0) {
            return null;
        }
        Object[] objArr = this.Q;
        j.c(objArr);
        return objArr[g5];
    }

    public final int h(Object obj) {
        int i10 = this.U;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.R[i10] >= 0) {
                Object[] objArr = this.Q;
                j.c(objArr);
                if (j.b(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i10;
        int i11;
        d dVar = new d(this, 0);
        int i12 = 0;
        while (dVar.hasNext()) {
            int i13 = dVar.P;
            g gVar = (g) dVar.S;
            if (i13 < gVar.U) {
                dVar.P = i13 + 1;
                dVar.Q = i13;
                Object obj = gVar.P[i13];
                if (obj != null) {
                    i10 = obj.hashCode();
                } else {
                    i10 = 0;
                }
                Object[] objArr = gVar.Q;
                j.c(objArr);
                Object obj2 = objArr[dVar.Q];
                if (obj2 != null) {
                    i11 = obj2.hashCode();
                } else {
                    i11 = 0;
                }
                dVar.c();
                i12 += i10 ^ i11;
            } else {
                throw new NoSuchElementException();
            }
        }
        return i12;
    }

    public final int i(Object obj) {
        int i10;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return (i10 * (-1640531527)) >>> this.V;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        if (this.X == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.R[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r6) {
        /*
            r5 = this;
            int r0 = r5.W
            int r0 = r0 + 1
            r5.W = r0
            int r0 = r5.U
            int r1 = r5.X
            r2 = 0
            if (r0 <= r1) goto L10
            r5.c(r2)
        L10:
            int[] r0 = new int[r6]
            r5.S = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.V = r6
        L1c:
            int r6 = r5.U
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.P
            r0 = r0[r2]
            int r0 = r5.i(r0)
            int r1 = r5.T
        L2c:
            int[] r3 = r5.S
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.R
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r5.<init>(r6)
            throw r5
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e8.g.j(int):void");
    }

    public final void k(int i10) {
        int i11;
        int i12;
        int i13;
        int[] iArr;
        Object[] objArr = this.P;
        j.f("<this>", objArr);
        objArr[i10] = null;
        Object[] objArr2 = this.Q;
        if (objArr2 != null) {
            objArr2[i10] = null;
        }
        int i14 = this.R[i10];
        loop0: while (true) {
            int i15 = i14;
            int i16 = 0;
            do {
                int i17 = i14 - 1;
                if (i14 == 0) {
                    i14 = this.S.length - 1;
                } else {
                    i14 = i17;
                }
                int[] iArr2 = this.S;
                i11 = iArr2[i14];
                i16++;
                if (i16 > this.T) {
                    iArr2[i15] = 0;
                    break loop0;
                } else if (i11 == 0) {
                    iArr2[i15] = 0;
                    break loop0;
                } else {
                    i12 = i11 - 1;
                    i13 = i(this.P[i12]) - i14;
                    iArr = this.S;
                }
            } while ((i13 & (iArr.length - 1)) < i16);
            iArr[i15] = i11;
            this.R[i12] = i15;
        }
        this.R[i10] = -1;
        this.X--;
        this.W++;
    }

    @Override // java.util.Map
    public final Set keySet() {
        h hVar = this.Y;
        if (hVar == null) {
            h hVar2 = new h(this, 1);
            this.Y = hVar2;
            return hVar2;
        }
        return hVar;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        b();
        int a10 = a(obj);
        Object[] objArr = this.Q;
        if (objArr == null) {
            int length = this.P.length;
            if (length >= 0) {
                objArr = new Object[length];
                this.Q = objArr;
            } else {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
        }
        if (a10 < 0) {
            int i10 = (-a10) - 1;
            Object obj3 = objArr[i10];
            objArr[i10] = obj2;
            return obj3;
        }
        objArr[a10] = obj2;
        return null;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        j.f("from", map);
        b();
        Set<Map.Entry> entrySet = map.entrySet();
        if (!entrySet.isEmpty()) {
            f(entrySet.size());
            for (Map.Entry entry : entrySet) {
                int a10 = a(entry.getKey());
                Object[] objArr = this.Q;
                if (objArr == null) {
                    int length = this.P.length;
                    if (length >= 0) {
                        objArr = new Object[length];
                        this.Q = objArr;
                    } else {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                }
                if (a10 >= 0) {
                    objArr[a10] = entry.getValue();
                } else {
                    int i10 = (-a10) - 1;
                    if (!j.b(entry.getValue(), objArr[i10])) {
                        objArr[i10] = entry.getValue();
                    }
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        b();
        int g5 = g(obj);
        if (g5 < 0) {
            return null;
        }
        Object[] objArr = this.Q;
        j.c(objArr);
        Object obj2 = objArr[g5];
        k(g5);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.X;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.X * 3) + 2);
        sb2.append("{");
        d dVar = new d(this, 0);
        int i10 = 0;
        while (dVar.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            int i11 = dVar.P;
            g gVar = (g) dVar.S;
            if (i11 < gVar.U) {
                dVar.P = i11 + 1;
                dVar.Q = i11;
                Object obj = gVar.P[i11];
                if (obj == gVar) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj);
                }
                sb2.append('=');
                Object[] objArr = gVar.Q;
                j.c(objArr);
                Object obj2 = objArr[dVar.Q];
                if (obj2 == gVar) {
                    sb2.append("(this Map)");
                } else {
                    sb2.append(obj2);
                }
                dVar.c();
                i10++;
            } else {
                throw new NoSuchElementException();
            }
        }
        sb2.append("}");
        String sb3 = sb2.toString();
        j.e("toString(...)", sb3);
        return sb3;
    }

    @Override // java.util.Map
    public final Collection values() {
        i iVar = this.Z;
        if (iVar == null) {
            i iVar2 = new i(0, this);
            this.Z = iVar2;
            return iVar2;
        }
        return iVar;
    }
}
