package o2;

import c8.r;
import d8.l;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends d8.g implements Collection, t8.b {
    public c P;
    public Object[] Q;
    public Object[] R;
    public int S;
    public r2.b T = new Object();
    public Object[] U;
    public Object[] V;
    public int W;

    /* JADX WARN: Type inference failed for: r4v1, types: [r2.b, java.lang.Object] */
    public f(c cVar, Object[] objArr, Object[] objArr2, int i10) {
        this.P = cVar;
        this.Q = objArr;
        this.R = objArr2;
        this.S = i10;
        this.U = objArr;
        this.V = objArr2;
        this.W = cVar.a();
    }

    public static void d(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
    }

    public final Object A(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.W - i10;
        if (i13 == 1) {
            Object obj = this.V[0];
            q(objArr, i10, i11);
            return obj;
        }
        Object[] objArr2 = this.V;
        Object obj2 = objArr2[i12];
        Object[] k10 = k(objArr2);
        l.V(objArr2, k10, i12, i12 + 1, i13);
        k10[i13 - 1] = null;
        this.U = objArr;
        this.V = k10;
        this.W = (i10 + i13) - 1;
        this.S = i11;
        return obj2;
    }

    public final int B() {
        int i10 = this.W;
        if (i10 <= 32) {
            return 0;
        }
        return (i10 - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i10, int i11, Object obj, g.a aVar) {
        int u10 = f2.b.u(i11, i10);
        Object[] k10 = k(objArr);
        if (i10 == 0) {
            if (k10 != objArr) {
                ((AbstractList) this).modCount++;
            }
            aVar.f3743a = k10[u10];
            k10[u10] = obj;
            return k10;
        }
        Object obj2 = k10[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        k10[u10] = C((Object[]) obj2, i10 - 5, i11, obj, aVar);
        return k10;
    }

    public final void D(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] m10;
        if (i12 < 1) {
            p1.a("requires at least one nullBuffer");
        }
        Object[] k10 = k(objArr);
        objArr2[0] = k10;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            l.V(k10, objArr3, size + 1, i13, i11);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                m10 = k10;
            } else {
                m10 = m();
                i12--;
                objArr2[i12] = m10;
            }
            int i16 = i11 - i15;
            l.V(k10, objArr3, 0, i16, i11);
            l.V(k10, m10, size + 1, i13, i16);
            objArr3 = m10;
        }
        Iterator it = collection.iterator();
        d(k10, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            Object[] m11 = m();
            d(m11, 0, it);
            objArr2[i17] = m11;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i10 = this.W;
        if (i10 <= 32) {
            return i10;
        }
        return i10 - ((i10 - 1) & (-32));
    }

    @Override // d8.g
    public final int a() {
        return this.W;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        f2.c.k(i10, a());
        if (i10 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int B = B();
        if (i10 >= B) {
            h(this.U, i10 - B, obj);
            return;
        }
        g.a aVar = new g.a(null);
        Object[] objArr = this.U;
        s8.j.c(objArr);
        h(g(objArr, this.S, i10, obj, aVar), 0, aVar.f3743a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        Collection collection2;
        Object[] m10;
        f2.c.k(i10, this.W);
        if (i10 == this.W) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (this.W - i11)) - 1) / 32;
        if (size == 0) {
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.V;
            Object[] k10 = k(objArr);
            l.V(objArr, k10, size2 + 1, i12, E());
            d(k10, i12, collection.iterator());
            this.V = k10;
            this.W = collection.size() + this.W;
            return true;
        }
        Object[][] objArr2 = new Object[size];
        int E = E();
        int size3 = collection.size() + this.W;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i10 >= B()) {
            m10 = m();
            collection2 = collection;
            D(collection2, i10, this.V, E, objArr2, size, m10);
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            if (size3 > E) {
                int i13 = size3 - E;
                Object[] l10 = l(i13, this.V);
                f(collection2, i10, i13, objArr2, size, l10);
                objArr2 = objArr2;
                m10 = l10;
            } else {
                Object[] objArr3 = this.V;
                m10 = m();
                int i14 = E - size3;
                l.V(objArr3, m10, 0, i14, E);
                int i15 = 32 - i14;
                Object[] l11 = l(i15, this.V);
                int i16 = size - 1;
                objArr2[i16] = l11;
                f(collection2, i10, i15, objArr2, i16, l11);
                collection2 = collection2;
            }
        }
        this.U = s(this.U, i11, objArr2);
        this.V = m10;
        this.W = collection2.size() + this.W;
        return true;
    }

    @Override // d8.g
    public final Object b(int i10) {
        f2.c.i(i10, a());
        ((AbstractList) this).modCount++;
        int B = B();
        if (i10 >= B) {
            return A(this.U, B, this.S, i10 - B);
        }
        g.a aVar = new g.a(this.V[0]);
        Object[] objArr = this.U;
        s8.j.c(objArr);
        A(z(objArr, this.S, i10, aVar), B, this.S, 0);
        return aVar.f3743a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [r2.b, java.lang.Object] */
    public final c c() {
        c eVar;
        Object[] objArr = this.U;
        if (objArr == this.Q && this.V == this.R) {
            eVar = this.P;
        } else {
            this.T = new Object();
            this.Q = objArr;
            Object[] objArr2 = this.V;
            this.R = objArr2;
            if (objArr == null) {
                if (objArr2.length == 0) {
                    eVar = i.Q;
                } else {
                    Object[] copyOf = Arrays.copyOf(objArr2, this.W);
                    s8.j.e("copyOf(...)", copyOf);
                    eVar = new i(copyOf);
                }
            } else {
                eVar = new e(objArr, objArr2, this.W, this.S);
            }
        }
        this.P = eVar;
        return eVar;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.U != null) {
            int i13 = i10 >> 5;
            a j7 = j(B() >> 5);
            int i14 = i12;
            Object[] objArr3 = objArr2;
            while (j7.P - 1 != i13) {
                Object[] objArr4 = (Object[]) j7.previous();
                l.V(objArr4, objArr3, 0, 32 - i11, 32);
                objArr3 = l(i11, objArr4);
                i14--;
                objArr[i14] = objArr3;
            }
            Object[] objArr5 = (Object[]) j7.previous();
            int B = i12 - (((B() >> 5) - 1) - i13);
            if (B < i12) {
                objArr2 = objArr[B];
                s8.j.c(objArr2);
            }
            D(collection, i10, objArr5, 32, objArr, B, objArr2);
            return;
        }
        throw new IllegalStateException("root is null");
    }

    public final Object[] g(Object[] objArr, int i10, int i11, Object obj, g.a aVar) {
        Object obj2;
        int u10 = f2.b.u(i11, i10);
        if (i10 == 0) {
            aVar.f3743a = objArr[31];
            Object[] k10 = k(objArr);
            l.V(objArr, k10, u10 + 1, u10, 31);
            k10[u10] = obj;
            return k10;
        }
        Object[] k11 = k(objArr);
        int i12 = i10 - 5;
        Object obj3 = k11[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
        k11[u10] = g((Object[]) obj3, i12, i11, obj, aVar);
        while (true) {
            u10++;
            if (u10 >= 32 || (obj2 = k11[u10]) == null) {
                break;
            }
            k11[u10] = g((Object[]) obj2, i12, 0, aVar.f3743a, aVar);
        }
        return k11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        Object[] objArr;
        f2.c.i(i10, a());
        if (B() <= i10) {
            objArr = this.V;
        } else {
            Object[] objArr2 = this.U;
            s8.j.c(objArr2);
            for (int i11 = this.S; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[f2.b.u(i10, i11)];
                s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", objArr3);
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i10 & 31];
    }

    public final void h(Object[] objArr, int i10, Object obj) {
        int E = E();
        Object[] k10 = k(this.V);
        if (E < 32) {
            l.V(this.V, k10, i10 + 1, i10, E);
            k10[i10] = obj;
            this.U = objArr;
            this.V = k10;
            this.W++;
            return;
        }
        Object[] objArr2 = this.V;
        Object obj2 = objArr2[31];
        l.V(objArr2, k10, i10 + 1, i10, 31);
        k10[i10] = obj;
        t(objArr, k10, n(obj2));
    }

    public final boolean i(Object[] objArr) {
        if (objArr.length == 33 && objArr[32] == this.T) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(int i10) {
        Object[] objArr = this.U;
        if (objArr != null) {
            int B = B() >> 5;
            f2.c.k(i10, B);
            int i11 = this.S;
            if (i11 == 0) {
                return new d(i10, objArr);
            }
            return new j(objArr, i10, B, i11 / 5);
        }
        throw new IllegalStateException("Invalid root");
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] m10 = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        l.Y(objArr, m10, 0, length, 6);
        return m10;
    }

    public final Object[] l(int i10, Object[] objArr) {
        if (i(objArr)) {
            l.V(objArr, objArr, i10, 0, 32 - i10);
            return objArr;
        }
        Object[] m10 = m();
        l.V(objArr, m10, i10, 0, 32 - i10);
        return m10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        f2.c.k(i10, this.W);
        return new h(this, i10);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.T;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.T;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i10, int i11) {
        if (i11 < 0) {
            p1.a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int u10 = f2.b.u(i10, i11);
        Object obj = objArr[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object o10 = o((Object[]) obj, i10, i11 - 5);
        if (u10 < 31) {
            int i12 = u10 + 1;
            if (objArr[i12] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i12, 32, (Object) null);
                }
                Object[] m10 = m();
                l.V(objArr, m10, 0, 0, i12);
                objArr = m10;
            }
        }
        if (o10 != objArr[u10]) {
            Object[] k10 = k(objArr);
            k10[u10] = o10;
            return k10;
        }
        return objArr;
    }

    public final Object[] p(Object[] objArr, int i10, int i11, g.a aVar) {
        Object[] p5;
        int u10 = f2.b.u(i11 - 1, i10);
        if (i10 == 5) {
            aVar.f3743a = objArr[u10];
            p5 = null;
        } else {
            Object obj = objArr[u10];
            s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            p5 = p((Object[]) obj, i10 - 5, i11, aVar);
        }
        if (p5 == null && u10 == 0) {
            return null;
        }
        Object[] k10 = k(objArr);
        k10[u10] = p5;
        return k10;
    }

    public final void q(Object[] objArr, int i10, int i11) {
        if (i11 == 0) {
            this.U = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.V = objArr;
            this.W = i10;
            this.S = i11;
            return;
        }
        g.a aVar = new g.a(null);
        s8.j.c(objArr);
        Object[] p5 = p(objArr, i11, i10, aVar);
        s8.j.c(p5);
        Object obj = aVar.f3743a;
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        this.V = (Object[]) obj;
        this.W = i10;
        if (p5[1] == null) {
            this.U = (Object[]) p5[0];
            this.S = i11 - 5;
        } else {
            this.U = p5;
            this.S = i11;
        }
    }

    public final Object[] r(Object[] objArr, int i10, int i11, Iterator it) {
        boolean z3;
        if (!it.hasNext()) {
            p1.a("invalid buffersIterator");
        }
        if (i11 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            p1.a("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it.next();
        }
        Object[] k10 = k(objArr);
        int u10 = f2.b.u(i10, i11);
        int i12 = i11 - 5;
        k10[u10] = r((Object[]) k10[u10], i10, i12, it);
        while (true) {
            u10++;
            if (u10 >= 32 || !it.hasNext()) {
                break;
            }
            k10[u10] = r((Object[]) k10[u10], 0, i12, it);
        }
        return k10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new b(1, collection));
    }

    public final Object[] s(Object[] objArr, int i10, Object[][] objArr2) {
        Object[] k10;
        r i11 = s8.j.i(objArr2);
        int i12 = i10 >> 5;
        int i13 = this.S;
        if (i12 < (1 << i13)) {
            k10 = r(objArr, i10, i13, i11);
        } else {
            k10 = k(objArr);
        }
        while (i11.hasNext()) {
            this.S += 5;
            k10 = n(k10);
            int i14 = this.S;
            r(k10, 1 << i14, i14, i11);
        }
        return k10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f2.c.i(i10, a());
        if (B() <= i10) {
            Object[] k10 = k(this.V);
            if (k10 != this.V) {
                ((AbstractList) this).modCount++;
            }
            int i11 = i10 & 31;
            Object obj2 = k10[i11];
            k10[i11] = obj;
            this.V = k10;
            return obj2;
        }
        g.a aVar = new g.a(null);
        Object[] objArr = this.U;
        s8.j.c(objArr);
        this.U = C(objArr, this.S, i10, obj, aVar);
        return aVar.f3743a;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.W;
        int i11 = i10 >> 5;
        int i12 = this.S;
        if (i11 > (1 << i12)) {
            this.U = u(this.S + 5, n(objArr), objArr2);
            this.V = objArr3;
            this.S += 5;
            this.W++;
            return;
        }
        if (objArr == null) {
            this.U = objArr2;
            this.V = objArr3;
            this.W = i10 + 1;
        } else {
            this.U = u(i12, objArr, objArr2);
            this.V = objArr3;
            this.W++;
        }
    }

    public final Object[] u(int i10, Object[] objArr, Object[] objArr2) {
        int u10 = f2.b.u(a() - 1, i10);
        Object[] k10 = k(objArr);
        if (i10 == 5) {
            k10[u10] = objArr2;
            return k10;
        }
        k10[u10] = u(i10 - 5, (Object[]) k10[u10], objArr2);
        return k10;
    }

    public final int v(r8.c cVar, Object[] objArr, int i10, int i11, g.a aVar, ArrayList arrayList, ArrayList arrayList2) {
        Object[] m10;
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = aVar.f3743a;
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj2 = objArr[i12];
            if (!((Boolean) cVar.g(obj2)).booleanValue()) {
                if (i11 == 32) {
                    if (!arrayList.isEmpty()) {
                        m10 = (Object[]) arrayList.remove(arrayList.size() - 1);
                    } else {
                        m10 = m();
                    }
                    objArr3 = m10;
                    i11 = 0;
                }
                objArr3[i11] = obj2;
                i11++;
            }
        }
        aVar.f3743a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i11;
    }

    public final int w(r8.c cVar, Object[] objArr, int i10, g.a aVar) {
        Object[] objArr2 = objArr;
        int i11 = i10;
        boolean z3 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) cVar.g(obj)).booleanValue()) {
                if (!z3) {
                    objArr2 = k(objArr);
                    z3 = true;
                    i11 = i12;
                }
            } else if (z3) {
                objArr2[i11] = obj;
                i11++;
            }
        }
        aVar.f3743a = objArr2;
        return i11;
    }

    public final int x(r8.c cVar, int i10, g.a aVar) {
        int w10 = w(cVar, this.V, i10, aVar);
        if (w10 == i10) {
            return i10;
        }
        Object obj = aVar.f3743a;
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, w10, i10, (Object) null);
        this.V = objArr;
        this.W -= i10 - w10;
        return w10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (x(r1, r8, r5) != r8) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean y(r8.c r16) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.f.y(r8.c):boolean");
    }

    public final Object[] z(Object[] objArr, int i10, int i11, g.a aVar) {
        int u10 = f2.b.u(i11, i10);
        int i12 = 31;
        if (i10 == 0) {
            Object obj = objArr[u10];
            Object[] k10 = k(objArr);
            l.V(objArr, k10, u10, u10 + 1, 32);
            k10[31] = aVar.f3743a;
            aVar.f3743a = obj;
            return k10;
        }
        if (objArr[31] == null) {
            i12 = f2.b.u(B() - 1, i10);
        }
        Object[] k11 = k(objArr);
        int i13 = i10 - 5;
        int i14 = u10 + 1;
        if (i14 <= i12) {
            while (true) {
                Object obj2 = k11[i12];
                s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
                k11[i12] = z((Object[]) obj2, i13, 0, aVar);
                if (i12 == i14) {
                    break;
                }
                i12--;
            }
        }
        Object obj3 = k11[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
        k11[u10] = z((Object[]) obj3, i13, i11, aVar);
        return k11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int E = E();
        if (E < 32) {
            Object[] k10 = k(this.V);
            k10[E] = obj;
            this.V = k10;
            this.W = a() + 1;
        } else {
            t(this.U, this.V, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int E = E();
        Iterator it = collection.iterator();
        if (32 - E >= collection.size()) {
            Object[] k10 = k(this.V);
            d(k10, E, it);
            this.V = k10;
            this.W = collection.size() + this.W;
            return true;
        }
        int size = ((collection.size() + E) - 1) / 32;
        Object[][] objArr = new Object[size];
        Object[] k11 = k(this.V);
        d(k11, E, it);
        objArr[0] = k11;
        for (int i10 = 1; i10 < size; i10++) {
            Object[] m10 = m();
            d(m10, 0, it);
            objArr[i10] = m10;
        }
        this.U = s(this.U, B(), objArr);
        Object[] m11 = m();
        d(m11, 0, it);
        this.V = m11;
        this.W = collection.size() + this.W;
        return true;
    }
}
