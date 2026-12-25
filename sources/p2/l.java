package p2;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l implements Iterator, t8.a {
    public Object[] P = k.e.f7543d;
    public int Q;
    public int R;

    public final void a(Object[] objArr, int i10, int i11) {
        this.P = objArr;
        this.Q = i10;
        this.R = i11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.R < this.Q) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
