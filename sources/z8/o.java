package z8;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements Iterator, t8.a {
    public final Iterator P;
    public final /* synthetic */ p Q;

    public o(p pVar) {
        this.Q = pVar;
        this.P = pVar.f10714a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.P.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.Q.f10715b.g(this.P.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
