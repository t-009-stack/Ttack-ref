package o2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends a {
    public final /* synthetic */ int R = 1;
    public final Object S;

    public d(Object[] objArr, int i10, int i11) {
        super(i10, i11);
        this.S = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                if (hasNext()) {
                    Object[] objArr = (Object[]) this.S;
                    int i10 = this.P;
                    this.P = i10 + 1;
                    return objArr[i10];
                }
                throw new NoSuchElementException();
            default:
                if (hasNext()) {
                    this.P++;
                    return this.S;
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.R) {
            case 0:
                if (hasPrevious()) {
                    Object[] objArr = (Object[]) this.S;
                    int i10 = this.P - 1;
                    this.P = i10;
                    return objArr[i10];
                }
                throw new NoSuchElementException();
            default:
                if (hasPrevious()) {
                    this.P--;
                    return this.S;
                }
                throw new NoSuchElementException();
        }
    }

    public d(int i10, Object obj) {
        super(i10, 1);
        this.S = obj;
    }
}
