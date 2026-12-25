package w2;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements List, t8.b {
    public final p P;
    public final int Q;
    public int R;
    public int S;

    public b0(p pVar, int i10, int i11) {
        this.P = pVar;
        this.Q = i10;
        this.R = q.g(pVar);
        this.S = i11 - i10;
    }

    public final void a() {
        if (q.g(this.P) == this.R) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i10 = this.Q + this.S;
        p pVar = this.P;
        pVar.add(i10, obj);
        this.S++;
        this.R = q.g(pVar);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.S, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        if (this.S > 0) {
            a();
            int i10 = this.S;
            int i11 = this.Q;
            p pVar = this.P;
            pVar.b(i11, i10 + i11);
            this.S = 0;
            this.R = q.g(pVar);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (indexOf(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        a();
        q.a(i10, this.S);
        return this.P.get(this.Q + i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i10 = this.S;
        int i11 = this.Q;
        Iterator it = f2.e.T(i11, i10 + i11).iterator();
        while (it.hasNext()) {
            int nextInt = ((x8.c) it).nextInt();
            if (s8.j.b(obj, this.P.get(nextInt))) {
                return nextInt - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        if (this.S == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i10 = this.S;
        int i11 = this.Q;
        for (int i12 = (i10 + i11) - 1; i12 >= i11; i12--) {
            if (s8.j.b(obj, this.P.get(i12))) {
                return i12 - i11;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z3 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z3) {
                    z3 = true;
                }
            }
            return z3;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i10;
        o2.c cVar;
        f j7;
        boolean b10;
        a();
        p pVar = this.P;
        int i11 = this.Q;
        int i12 = this.S + i11;
        int size = pVar.size();
        do {
            synchronized (q.f9165a) {
                v vVar = pVar.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.f e = cVar.e();
            e.subList(i11, i12).retainAll(collection);
            o2.c c10 = e.c();
            if (s8.j.b(c10, cVar)) {
                break;
            }
            v vVar3 = pVar.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, pVar, j7), i10, c10, true);
            }
            l.n(j7, pVar);
        } while (!b10);
        int size2 = size - pVar.size();
        if (size2 > 0) {
            this.R = q.g(this.P);
            this.S -= size2;
        }
        if (size2 > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        q.a(i10, this.S);
        a();
        int i11 = i10 + this.Q;
        p pVar = this.P;
        Object obj2 = pVar.set(i11, obj);
        this.R = q.g(pVar);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.S;
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        boolean z3;
        if (i10 >= 0 && i10 <= i11 && i11 <= this.S) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            p1.a("fromIndex or toIndex are out of bounds");
        }
        a();
        int i12 = this.Q;
        return new b0(this.P, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s8.s] */
    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        a();
        ?? obj = new Object();
        obj.P = i10 - 1;
        return new d8.d0((s8.s) obj, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return s8.i.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        a();
        int i11 = i10 + this.Q;
        p pVar = this.P;
        boolean addAll = pVar.addAll(i11, collection);
        if (addAll) {
            this.S = collection.size() + this.S;
            this.R = q.g(pVar);
        }
        return addAll;
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        a();
        int i11 = this.Q + i10;
        p pVar = this.P;
        Object remove = pVar.remove(i11);
        this.S--;
        this.R = q.g(pVar);
        return remove;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        a();
        int i11 = this.Q + i10;
        p pVar = this.P;
        pVar.add(i11, obj);
        this.S++;
        this.R = q.g(pVar);
    }
}
