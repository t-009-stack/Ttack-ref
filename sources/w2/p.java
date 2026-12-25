package w2;

import android.os.Parcel;
import android.os.Parcelable;
import com.oxprobabillity.hardtack.m5;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements Parcelable, y, List, RandomAccess, t8.b {
    public static final Parcelable.Creator<p> CREATOR = new o(0);
    public v P;

    public p(o2.c cVar) {
        f j7 = l.j();
        v vVar = new v(j7.g(), cVar);
        if (!(j7 instanceof a)) {
            vVar.f9124b = new v(1, cVar);
        }
        this.P = vVar;
    }

    @Override // w2.y
    public final a0 a() {
        return this.P;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i10;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c c10 = cVar.c(obj);
            if (c10.equals(cVar)) {
                return false;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i10, c10, true);
            }
            l.n(j7, this);
        } while (!b10);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        return q.i(this, new m5(i10, collection, 4));
    }

    public final void b(int i10, int i11) {
        int i12;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i12 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.f e = cVar.e();
            e.subList(i10, i11).clear();
            o2.c c10 = e.c();
            if (!s8.j.b(c10, cVar)) {
                v vVar3 = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
                synchronized (l.f9156c) {
                    j7 = l.j();
                    b10 = q.b((v) l.w(vVar3, this, j7), i12, c10, true);
                }
                l.n(j7, this);
            } else {
                return;
            }
        } while (!b10);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        f j7;
        v vVar = this.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar);
        synchronized (l.f9156c) {
            j7 = l.j();
            v vVar2 = (v) l.w(vVar, this, j7);
            synchronized (q.f9165a) {
                vVar2.f9190c = o2.i.Q;
                vVar2.f9191d++;
                vVar2.e++;
            }
        }
        l.n(j7, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return q.f(this).f9190c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return q.f(this).f9190c.containsAll(collection);
    }

    @Override // w2.y
    public final void d(a0 a0Var) {
        a0Var.f9124b = this.P;
        this.P = (v) a0Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        return q.f(this).f9190c.get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return q.f(this).f9190c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return q.f(this).f9190c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return q.f(this).f9190c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new e8.a(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        int i11;
        o2.c cVar;
        f j7;
        boolean b10;
        Object obj = get(i10);
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i11 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c g5 = cVar.g(i10);
            if (g5.equals(cVar)) {
                break;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i11, g5, true);
            }
            l.n(j7, this);
        } while (!b10);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i10;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c f10 = cVar.f(new o2.b(0, collection));
            if (s8.j.b(f10, cVar)) {
                return false;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i10, f10, true);
            }
            l.n(j7, this);
        } while (!b10);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return q.i(this, new o2.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        int i11;
        o2.c cVar;
        f j7;
        boolean b10;
        Object obj2 = get(i10);
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i11 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c h6 = cVar.h(i10, obj);
            if (h6.equals(cVar)) {
                break;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i11, h6, false);
            }
            l.n(j7, this);
        } while (!b10);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return q.f(this).f9190c.a();
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        boolean z3;
        if (i10 >= 0 && i10 <= i11 && i11 <= size()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            p1.a("fromIndex or toIndex are out of bounds");
        }
        return new b0(this, i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    public final String toString() {
        v vVar = this.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>", vVar);
        return "SnapshotStateList(value=" + ((v) l.h(vVar)).f9190c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        o2.c cVar = q.f(this).f9190c;
        int a10 = cVar.a();
        parcel.writeInt(a10);
        for (int i11 = 0; i11 < a10; i11++) {
            parcel.writeValue(cVar.get(i11));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i10;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c d10 = cVar.d(collection);
            if (s8.j.b(d10, cVar)) {
                return false;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i10, d10, true);
            }
            l.n(j7, this);
        } while (!b10);
        return true;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        return new e8.a(this, i10);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return s8.i.b(this, objArr);
    }

    public p() {
        this(o2.i.Q);
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i11 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            o2.c b11 = cVar.b(i10, obj);
            if (b11.equals(cVar)) {
                return;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i11, b11, true);
            }
            l.n(j7, this);
        } while (!b10);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i10;
        o2.c cVar;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9165a) {
                v vVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar = vVar2.f9190c;
            }
            s8.j.c(cVar);
            int indexOf = cVar.indexOf(obj);
            o2.c g5 = indexOf != -1 ? cVar.g(indexOf) : cVar;
            if (g5.equals(cVar)) {
                return false;
            }
            v vVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = q.b((v) l.w(vVar3, this, j7), i10, g5, true);
            }
            l.n(j7, this);
        } while (!b10);
        return true;
    }
}
