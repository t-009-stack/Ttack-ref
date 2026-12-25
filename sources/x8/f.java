package x8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements Iterator, t8.a {
    public final long P;
    public final long Q;
    public boolean R;
    public long S;

    public f(long j7, long j9, long j10) {
        this.P = j10;
        this.Q = j9;
        boolean z3 = false;
        if (j10 <= 0 ? j7 >= j9 : j7 <= j9) {
            z3 = true;
        }
        this.R = z3;
        this.S = z3 ? j7 : j9;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.R;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j7 = this.S;
        if (j7 == this.Q) {
            if (this.R) {
                this.R = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.S = this.P + j7;
        }
        return Long.valueOf(j7);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
