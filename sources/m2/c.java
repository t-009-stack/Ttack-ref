package m2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import s8.i;
import s8.j;
import y0.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements List, t8.b {
    public final /* synthetic */ int P;
    public final Object Q;
    public final int R;
    public int S;

    public /* synthetic */ c(List list, int i10, int i11, int i12) {
        this.P = i12;
        this.Q = list;
        this.R = i10;
        this.S = i11;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                this.S = i10 + 1;
                this.Q.add(i10, obj);
                return true;
            default:
                int i11 = this.S;
                this.S = i11 + 1;
                this.Q.add(i11, obj);
                return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        switch (this.P) {
            case 0:
                this.Q.addAll(i10 + this.R, collection);
                int size = collection.size();
                this.S += size;
                return size > 0;
            default:
                j.f("elements", collection);
                this.Q.addAll(i10 + this.R, collection);
                this.S = collection.size() + this.S;
                return collection.size() > 0;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.P) {
            case 0:
                int i10 = this.S - 1;
                int i11 = this.R;
                if (i11 <= i10) {
                    while (true) {
                        this.Q.remove(i10);
                        if (i10 != i11) {
                            i10--;
                        }
                    }
                }
                this.S = i11;
                return;
            default:
                int i12 = this.S - 1;
                int i13 = this.R;
                if (i13 <= i12) {
                    while (true) {
                        this.Q.remove(i12);
                        if (i12 != i13) {
                            i12--;
                        }
                    }
                }
                this.S = i13;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                for (int i11 = this.R; i11 < i10; i11++) {
                    if (j.b(this.Q.get(i11), obj)) {
                        return true;
                    }
                }
                return false;
            default:
                int i12 = this.S;
                for (int i13 = this.R; i13 < i12; i13++) {
                    if (j.b(this.Q.get(i13), obj)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.P) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                j.f("elements", collection);
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!contains(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                return this.Q.get(i10 + this.R);
            default:
                m0.a(this, i10);
                return this.Q.get(i10 + this.R);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                int i11 = this.R;
                for (int i12 = i11; i12 < i10; i12++) {
                    if (j.b(this.Q.get(i12), obj)) {
                        return i12 - i11;
                    }
                }
                return -1;
            default:
                int i13 = this.S;
                int i14 = this.R;
                for (int i15 = i14; i15 < i13; i15++) {
                    if (j.b(this.Q.get(i15), obj)) {
                        return i15 - i14;
                    }
                }
                return -1;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.P) {
            case 0:
                if (this.S == this.R) {
                    return true;
                }
                return false;
            default:
                if (this.S == this.R) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new d(this, 0, 0);
            default:
                return new d(this, 0, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        switch (this.P) {
            case 0:
                int i10 = this.S - 1;
                int i11 = this.R;
                if (i11 <= i10) {
                    while (!j.b(this.Q.get(i10), obj)) {
                        if (i10 != i11) {
                            i10--;
                        }
                    }
                    return i10 - i11;
                }
                return -1;
            default:
                int i12 = this.S - 1;
                int i13 = this.R;
                if (i13 <= i12) {
                    while (!j.b(this.Q.get(i12), obj)) {
                        if (i12 != i13) {
                            i12--;
                        }
                    }
                    return i12 - i13;
                }
                return -1;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.P) {
            case 0:
                return new d(this, 0, 0);
            default:
                return new d(this, 0, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                for (int i11 = this.R; i11 < i10; i11++) {
                    ?? r22 = this.Q;
                    if (j.b(r22.get(i11), obj)) {
                        r22.remove(i11);
                        this.S--;
                        return true;
                    }
                }
                return false;
            default:
                int i12 = this.S;
                for (int i13 = this.R; i13 < i12; i13++) {
                    ?? r23 = this.Q;
                    if (j.b(r23.get(i13), obj)) {
                        r23.remove(i13);
                        this.S--;
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    remove(it.next());
                }
                if (i10 != this.S) {
                    return true;
                }
                return false;
            default:
                j.f("elements", collection);
                int i11 = this.S;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    remove(it2.next());
                }
                if (i11 != this.S) {
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.P) {
            case 0:
                int i10 = this.S;
                int i11 = i10 - 1;
                int i12 = this.R;
                if (i12 <= i11) {
                    while (true) {
                        ?? r32 = this.Q;
                        if (!collection.contains(r32.get(i11))) {
                            r32.remove(i11);
                            this.S--;
                        }
                        if (i11 != i12) {
                            i11--;
                        }
                    }
                }
                if (i10 != this.S) {
                    return true;
                }
                return false;
            default:
                j.f("elements", collection);
                int i13 = this.S;
                int i14 = i13 - 1;
                int i15 = this.R;
                if (i15 <= i14) {
                    while (true) {
                        ?? r33 = this.Q;
                        if (!collection.contains(r33.get(i14))) {
                            r33.remove(i14);
                            this.S--;
                        }
                        if (i14 != i15) {
                            i14--;
                        }
                    }
                }
                if (i13 != this.S) {
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                return this.Q.set(i10 + this.R, obj);
            default:
                m0.a(this, i10);
                return this.Q.set(i10 + this.R, obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        int i10;
        int i11;
        switch (this.P) {
            case 0:
                i10 = this.S;
                i11 = this.R;
                break;
            default:
                i10 = this.S;
                i11 = this.R;
                break;
        }
        return i10 - i11;
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        switch (this.P) {
            case 0:
                f.b(this, i10, i11);
                return new c(this, i10, i11, 0);
            default:
                m0.b(this, i10, i11);
                return new c(this, i10, i11, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.P) {
            case 0:
                return i.a(this);
            default:
                return i.a(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final void add(int i10, Object obj) {
        switch (this.P) {
            case 0:
                this.Q.add(i10 + this.R, obj);
                this.S++;
                return;
            default:
                this.Q.add(i10 + this.R, obj);
                this.S++;
                return;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        switch (this.P) {
            case 0:
                return new d(this, i10, 0);
            default:
                return new d(this, i10, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.P) {
            case 0:
                return i.b(this, objArr);
            default:
                j.f("array", objArr);
                return i.b(this, objArr);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                this.Q.addAll(this.S, collection);
                int size = collection.size();
                this.S += size;
                return size > 0;
            default:
                j.f("elements", collection);
                this.Q.addAll(this.S, collection);
                this.S = collection.size() + this.S;
                return collection.size() > 0;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List, java.lang.Object] */
    @Override // java.util.List
    public final Object remove(int i10) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                this.S--;
                return this.Q.remove(i10 + this.R);
            default:
                m0.a(this, i10);
                this.S--;
                return this.Q.remove(i10 + this.R);
        }
    }
}
