package o2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends a {
    public final Object[] R;
    public final j S;

    public g(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        super(i10, i11);
        this.R = objArr2;
        int i13 = (i11 - 1) & (-32);
        this.S = new j(objArr, i10 > i13 ? i13 : i10, i13, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            j jVar = this.S;
            if (jVar.hasNext()) {
                this.P++;
                return jVar.next();
            }
            int i10 = this.P;
            this.P = i10 + 1;
            return this.R[i10 - jVar.Q];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            int i10 = this.P;
            j jVar = this.S;
            int i11 = jVar.Q;
            if (i10 > i11) {
                int i12 = i10 - 1;
                this.P = i12;
                return this.R[i12 - i11];
            }
            this.P = i10 - 1;
            return jVar.previous();
        }
        throw new NoSuchElementException();
    }
}
