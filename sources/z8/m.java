package z8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Iterator, t8.a {
    public boolean P = true;
    public final /* synthetic */ Object Q;

    public m(Object obj) {
        this.Q = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.P) {
            this.P = false;
            return this.Q;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
