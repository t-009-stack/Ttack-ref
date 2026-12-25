package e8;

import com.github.luben.zstd.BuildConfig;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.maplibre.android.log.Logger;
import s8.j;
import w2.p;
import x3.q;
import y0.d0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements ListIterator, t8.a {
    public final /* synthetic */ int P;
    public int Q;
    public int R;
    public int S;
    public final Object T;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(q qVar, int i10, int i11) {
        this(qVar, (i11 & 1) != 0 ? 0 : i10, 0, qVar.P.f9560b);
        this.P = 3;
    }

    public void a() {
        int i10;
        i10 = ((AbstractList) ((b) this.T).T).modCount;
        if (i10 == this.S) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i10;
        int i11;
        switch (this.P) {
            case 0:
                a();
                b bVar = (b) this.T;
                int i12 = this.Q;
                this.Q = i12 + 1;
                bVar.add(i12, obj);
                this.R = -1;
                i10 = ((AbstractList) bVar).modCount;
                this.S = i10;
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                b();
                c cVar = (c) this.T;
                int i13 = this.Q;
                this.Q = i13 + 1;
                cVar.add(i13, obj);
                this.R = -1;
                i11 = ((AbstractList) cVar).modCount;
                this.S = i11;
                return;
            case Logger.VERBOSE /* 2 */:
                c();
                p pVar = (p) this.T;
                pVar.add(this.Q + 1, obj);
                this.R = -1;
                this.Q++;
                this.S = w2.q.g(pVar);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public void b() {
        int i10;
        i10 = ((AbstractList) ((c) this.T)).modCount;
        if (i10 == this.S) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (w2.q.g((p) this.T) == this.S) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                if (this.Q < ((b) this.T).R) {
                    return true;
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (this.Q < ((c) this.T).Q) {
                    return true;
                }
                return false;
            case Logger.VERBOSE /* 2 */:
                if (this.Q < ((p) this.T).size() - 1) {
                    return true;
                }
                return false;
            default:
                if (this.Q < this.S) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.P) {
            case 0:
                if (this.Q > 0) {
                    return true;
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (this.Q > 0) {
                    return true;
                }
                return false;
            case Logger.VERBOSE /* 2 */:
                if (this.Q >= 0) {
                    return true;
                }
                return false;
            default:
                if (this.Q > this.R) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                a();
                int i10 = this.Q;
                b bVar = (b) this.T;
                if (i10 < bVar.R) {
                    this.Q = i10 + 1;
                    this.R = i10;
                    return bVar.P[bVar.Q + i10];
                }
                throw new NoSuchElementException();
            case BuildConfig.VERSION_CODE /* 1 */:
                b();
                int i11 = this.Q;
                c cVar = (c) this.T;
                if (i11 < cVar.Q) {
                    this.Q = i11 + 1;
                    this.R = i11;
                    return cVar.P[i11];
                }
                throw new NoSuchElementException();
            case Logger.VERBOSE /* 2 */:
                c();
                int i12 = this.Q + 1;
                this.R = i12;
                p pVar = (p) this.T;
                w2.q.a(i12, pVar.size());
                Object obj = pVar.get(i12);
                this.Q = i12;
                return obj;
            default:
                d0 d0Var = ((q) this.T).P;
                int i13 = this.Q;
                this.Q = i13 + 1;
                Object f10 = d0Var.f(i13);
                j.d("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", f10);
                return (y2.q) f10;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.P) {
            case 0:
                return this.Q;
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q;
            case Logger.VERBOSE /* 2 */:
                return this.Q + 1;
            default:
                return this.Q - this.R;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.P) {
            case 0:
                a();
                int i10 = this.Q;
                if (i10 > 0) {
                    int i11 = i10 - 1;
                    this.Q = i11;
                    this.R = i11;
                    b bVar = (b) this.T;
                    return bVar.P[bVar.Q + i11];
                }
                throw new NoSuchElementException();
            case BuildConfig.VERSION_CODE /* 1 */:
                b();
                int i12 = this.Q;
                if (i12 > 0) {
                    int i13 = i12 - 1;
                    this.Q = i13;
                    this.R = i13;
                    return ((c) this.T).P[i13];
                }
                throw new NoSuchElementException();
            case Logger.VERBOSE /* 2 */:
                c();
                int i14 = this.Q;
                p pVar = (p) this.T;
                w2.q.a(i14, pVar.size());
                int i15 = this.Q;
                this.R = i15;
                this.Q--;
                return pVar.get(i15);
            default:
                d0 d0Var = ((q) this.T).P;
                int i16 = this.Q - 1;
                this.Q = i16;
                Object f10 = d0Var.f(i16);
                j.d("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", f10);
                return (y2.q) f10;
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i10;
        switch (this.P) {
            case 0:
                i10 = this.Q;
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                i10 = this.Q;
                break;
            case Logger.VERBOSE /* 2 */:
                return this.Q;
            default:
                return (this.Q - this.R) - 1;
        }
        return i10 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i10;
        int i11;
        switch (this.P) {
            case 0:
                b bVar = (b) this.T;
                a();
                int i12 = this.R;
                if (i12 != -1) {
                    bVar.b(i12);
                    this.Q = this.R;
                    this.R = -1;
                    i10 = ((AbstractList) bVar).modCount;
                    this.S = i10;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            case BuildConfig.VERSION_CODE /* 1 */:
                c cVar = (c) this.T;
                b();
                int i13 = this.R;
                if (i13 != -1) {
                    cVar.b(i13);
                    this.Q = this.R;
                    this.R = -1;
                    i11 = ((AbstractList) cVar).modCount;
                    this.S = i11;
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            case Logger.VERBOSE /* 2 */:
                c();
                p pVar = (p) this.T;
                pVar.remove(this.R);
                this.Q--;
                this.R = -1;
                this.S = w2.q.g(pVar);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.P) {
            case 0:
                a();
                int i10 = this.R;
                if (i10 != -1) {
                    ((b) this.T).set(i10, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            case BuildConfig.VERSION_CODE /* 1 */:
                b();
                int i11 = this.R;
                if (i11 != -1) {
                    ((c) this.T).set(i11, obj);
                    return;
                }
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            case Logger.VERBOSE /* 2 */:
                p pVar = (p) this.T;
                c();
                int i12 = this.R;
                if (i12 >= 0) {
                    pVar.set(i12, obj);
                    this.S = w2.q.g(pVar);
                    return;
                }
                throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public a(c cVar, int i10) {
        int i11;
        this.P = 1;
        this.T = cVar;
        this.Q = i10;
        this.R = -1;
        i11 = ((AbstractList) cVar).modCount;
        this.S = i11;
    }

    public a(p pVar, int i10) {
        this.P = 2;
        this.T = pVar;
        this.Q = i10 - 1;
        this.R = -1;
        this.S = w2.q.g(pVar);
    }

    public a(q qVar, int i10, int i11, int i12) {
        this.P = 3;
        this.T = qVar;
        this.Q = i10;
        this.R = i11;
        this.S = i12;
    }

    public a(b bVar, int i10) {
        int i11;
        this.P = 0;
        this.T = bVar;
        this.Q = i10;
        this.R = -1;
        i11 = ((AbstractList) bVar).modCount;
        this.S = i11;
    }
}
