package a9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements Iterator, t8.a {
    public final CharSequence P;
    public int Q;
    public int R;
    public int S;
    public int T;

    public f(CharSequence charSequence) {
        s8.j.f("string", charSequence);
        this.P = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11 = this.Q;
        if (i11 != 0) {
            if (i11 != 1) {
                return false;
            }
            return true;
        }
        int i12 = 2;
        if (this.T < 0) {
            this.Q = 2;
            return false;
        }
        CharSequence charSequence = this.P;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i13 = this.R; i13 < length2; i13++) {
            char charAt = charSequence.charAt(i13);
            if (charAt == '\n' || charAt == '\r') {
                if (charAt != '\r' || (i10 = i13 + 1) >= charSequence.length() || charSequence.charAt(i10) != '\n') {
                    i12 = 1;
                }
                length = i13;
                this.Q = 1;
                this.T = i12;
                this.S = length;
                return true;
            }
        }
        i12 = -1;
        this.Q = 1;
        this.T = i12;
        this.S = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.Q = 0;
            int i10 = this.S;
            int i11 = this.R;
            this.R = this.T + i10;
            return this.P.subSequence(i11, i10).toString();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
