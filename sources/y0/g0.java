package y0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements t8.e, Set, t8.a {
    public final e0 P;
    public final e0 Q;

    public g0(e0 e0Var) {
        s8.j.f("parent", e0Var);
        this.P = e0Var;
        this.Q = e0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.Q.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        s8.j.f("elements", collection);
        e0 e0Var = this.Q;
        e0Var.getClass();
        int i10 = e0Var.f9567g;
        for (Object obj : collection) {
            int d10 = e0Var.d(obj);
            e0Var.f9563b[d10] = obj;
            long[] jArr = e0Var.f9564c;
            int i11 = e0Var.f9565d;
            jArr[d10] = (i11 & 2147483647L) | 4611686016279904256L;
            if (i11 != Integer.MAX_VALUE) {
                jArr[i11] = ((d10 & 2147483647L) << 31) | (jArr[i11] & (-4611686016279904257L));
            }
            e0Var.f9565d = d10;
            if (e0Var.e == Integer.MAX_VALUE) {
                e0Var.e = d10;
            }
        }
        if (i10 != e0Var.f9567g) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.Q.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.P.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        s8.j.f("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.P.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g0.class == obj.getClass()) {
            return s8.j.b(this.P, ((g0) obj).P);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.P.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        if (this.P.f9567g == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new q2.c(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.Q.g(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0085, code lost:
    
        r18 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        r15 = -1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeAll(java.util.Collection r19) {
        /*
            r18 = this;
            r0 = r19
            java.lang.String r1 = "elements"
            s8.j.f(r1, r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = r18
            y0.e0 r1 = r1.Q
            r1.getClass()
            int r2 = r1.f9567g
            java.util.Iterator r0 = r0.iterator()
        L16:
            boolean r3 = r0.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r0.next()
            if (r3 == 0) goto L29
            int r6 = r3.hashCode()
            goto L2a
        L29:
            r6 = r5
        L2a:
            r7 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r6 = r6 * r7
            int r7 = r6 << 16
            r6 = r6 ^ r7
            r7 = r6 & 127(0x7f, float:1.78E-43)
            int r8 = r1.f9566f
            int r6 = r6 >>> 7
            r6 = r6 & r8
        L38:
            long[] r9 = r1.f9562a
            int r10 = r6 >> 3
            r11 = r6 & 7
            int r11 = r11 << 3
            r12 = r9[r10]
            long r12 = r12 >>> r11
            int r10 = r10 + r4
            r9 = r9[r10]
            int r14 = 64 - r11
            long r9 = r9 << r14
            long r14 = (long) r11
            long r14 = -r14
            r11 = 63
            long r14 = r14 >> r11
            long r9 = r9 & r14
            long r9 = r9 | r12
            long r11 = (long) r7
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r11 = r11 * r13
            long r11 = r11 ^ r9
            long r13 = r11 - r13
            long r11 = ~r11
            long r11 = r11 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
        L62:
            r15 = 0
            int r17 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r17 == 0) goto L85
            int r15 = java.lang.Long.numberOfTrailingZeros(r11)
            int r15 = r15 >> 3
            int r15 = r15 + r6
            r15 = r15 & r8
            r18 = r4
            java.lang.Object[] r4 = r1.f9563b
            r4 = r4[r15]
            boolean r4 = s8.j.b(r4, r3)
            if (r4 == 0) goto L7d
            goto L91
        L7d:
            r15 = 1
            long r15 = r11 - r15
            long r11 = r11 & r15
            r4 = r18
            goto L62
        L85:
            r18 = r4
            long r11 = ~r9
            r4 = 6
            long r11 = r11 << r4
            long r9 = r9 & r11
            long r9 = r9 & r13
            int r4 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r4 == 0) goto L98
            r15 = -1
        L91:
            if (r15 < 0) goto L16
            r1.h(r15)
            goto L16
        L98:
            int r5 = r5 + 8
            int r6 = r6 + r5
            r6 = r6 & r8
            r4 = r18
            goto L38
        L9f:
            r18 = r4
            int r0 = r1.f9567g
            if (r2 == r0) goto La6
            return r18
        La6:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.g0.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        s8.j.f("elements", collection);
        return this.Q.i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.P.f9567g;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    public final String toString() {
        return this.P.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        s8.j.f("array", objArr);
        return s8.i.b(this, objArr);
    }
}
