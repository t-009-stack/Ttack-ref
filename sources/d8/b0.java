package d8;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements Iterator, t8.a {
    public final /* synthetic */ int P = 0;
    public final Iterator Q;
    public int R;

    public b0(Iterator it) {
        s8.j.f("iterator", it);
        this.Q = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.P) {
            case 0:
                return this.Q.hasNext();
            case BuildConfig.VERSION_CODE /* 1 */:
                break;
            default:
                if (this.R > 0 && this.Q.hasNext()) {
                    return true;
                }
                return false;
        }
        while (true) {
            int i10 = this.R;
            it = this.Q;
            if (i10 > 0 && it.hasNext()) {
                it.next();
                this.R--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.P) {
            case 0:
                int i10 = this.R;
                this.R = i10 + 1;
                if (i10 >= 0) {
                    return new z(i10, this.Q.next());
                }
                z.c.P();
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                break;
            default:
                int i11 = this.R;
                if (i11 != 0) {
                    this.R = i11 - 1;
                    return this.Q.next();
                }
                throw new NoSuchElementException();
        }
        while (true) {
            int i12 = this.R;
            it = this.Q;
            if (i12 > 0 && it.hasNext()) {
                it.next();
                this.R--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b0(z8.b bVar, byte b10) {
        this.R = bVar.f10703c;
        this.Q = bVar.f10702b.iterator();
    }

    public b0(z8.b bVar) {
        this.Q = bVar.f10702b.iterator();
        this.R = bVar.f10703c;
    }
}
