package x3;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements List, t8.a {
    public final y0.d0 P = new y0.d0(16);
    public final y0.z Q = new y0.z(16);
    public int R = -1;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a() {
        /*
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = x3.l.a(r0, r1, r1)
            int r2 = r7.R
            int r2 = r2 + 1
            int r3 = z.c.v(r7)
            if (r2 > r3) goto L44
        L11:
            y0.z r4 = r7.Q
            if (r2 < 0) goto L3a
            int r5 = r4.f9625b
            if (r2 >= r5) goto L3d
            long[] r4 = r4.f9624a
            r4 = r4[r2]
            int r6 = x3.l.g(r4, r0)
            if (r6 >= 0) goto L24
            r0 = r4
        L24:
            float r4 = x3.l.j(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L34
            boolean r4 = x3.l.o(r0)
            if (r4 == 0) goto L34
            goto L39
        L34:
            if (r2 == r3) goto L39
            int r2 = r2 + 1
            goto L11
        L39:
            return r0
        L3a:
            r4.getClass()
        L3d:
            java.lang.String r7 = "Index must be between 0 and size"
            z0.a.d(r7)
            r7 = 0
            throw r7
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.q.a():long");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(int i10, int i11) {
        if (i10 < i11) {
            this.P.l(i10, i11);
            y0.z zVar = this.Q;
            if (i10 >= 0) {
                int i12 = zVar.f9625b;
                if (i10 <= i12 && i11 >= 0 && i11 <= i12) {
                    if (i11 >= i10) {
                        if (i11 != i10) {
                            if (i11 < i12) {
                                long[] jArr = zVar.f9624a;
                                d8.l.U(jArr, jArr, i10, i11, i12);
                            }
                            zVar.f9625b -= i11 - i10;
                            return;
                        }
                        return;
                    }
                    z0.a.c("The end index must be < start index");
                    throw null;
                }
            } else {
                zVar.getClass();
            }
            z0.a.d("Index must be between 0 and size");
            throw null;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.R = -1;
        this.P.d();
        this.Q.f9625b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof y2.q) || indexOf((y2.q) obj) == -1) {
            return false;
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((y2.q) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Object f10 = this.P.f(i10);
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", f10);
        return (y2.q) f10;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof y2.q)) {
            return -1;
        }
        y2.q qVar = (y2.q) obj;
        int v10 = z.c.v(this);
        if (v10 >= 0) {
            int i10 = 0;
            while (!s8.j.b(this.P.f(i10), qVar)) {
                if (i10 != v10) {
                    i10++;
                }
            }
            return i10;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.P.h();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new e8.a(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof y2.q)) {
            return -1;
        }
        y2.q qVar = (y2.q) obj;
        for (int v10 = z.c.v(this); -1 < v10; v10--) {
            if (s8.j.b(this.P.f(v10), qVar)) {
                return v10;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e8.a(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.P.f9560b;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        return new p(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        return new e8.a(this, i10, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return s8.i.b(this, objArr);
    }
}
