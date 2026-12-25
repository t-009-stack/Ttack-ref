package o8;

import d8.n;
import java.io.BufferedReader;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements Iterator, t8.a {
    public String P;
    public boolean Q;
    public final /* synthetic */ n R;

    public k(n nVar) {
        this.R = nVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.P == null && !this.Q) {
            String readLine = ((BufferedReader) this.R.f2951b).readLine();
            this.P = readLine;
            if (readLine == null) {
                this.Q = true;
            }
        }
        if (this.P != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            String str = this.P;
            this.P = null;
            s8.j.c(str);
            return str;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
