package z8;

import c8.a0;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements Iterator, h8.c, t8.a {
    public int P;
    public Object Q;
    public h8.c R;

    public final RuntimeException a() {
        int i10 = this.P;
        if (i10 != 4) {
            if (i10 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.P);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    public final void b(h8.c cVar, Object obj) {
        this.Q = obj;
        this.P = 3;
        this.R = cVar;
        i8.a aVar = i8.a.P;
        s8.j.f("frame", cVar);
    }

    @Override // h8.c
    public final h8.h h() {
        return h8.i.P;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        while (true) {
            i10 = this.P;
            if (i10 != 0) {
                break;
            }
            this.P = 5;
            h8.c cVar = this.R;
            s8.j.c(cVar);
            this.R = null;
            cVar.q(a0.f1343a);
        }
        if (i10 != 1) {
            if (i10 == 2 || i10 == 3) {
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            throw a();
        }
        s8.j.c(null);
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.P;
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.P = 0;
                    Object obj = this.Q;
                    this.Q = null;
                    return obj;
                }
                throw a();
            }
            this.P = 1;
            s8.j.c(null);
            throw null;
        }
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // h8.c
    public final void q(Object obj) {
        za.b.H(obj);
        this.P = 4;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
