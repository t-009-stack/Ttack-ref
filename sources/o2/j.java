package o2;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends a {
    public int R;
    public Object[] S;
    public boolean T;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        ?? r52;
        this.R = i12;
        Object[] objArr2 = new Object[i12];
        this.S = objArr2;
        if (i10 == i11) {
            r52 = 1;
        } else {
            r52 = 0;
        }
        this.T = r52;
        objArr2[0] = objArr;
        b(i10 - r52, 1);
    }

    public final Object a() {
        int i10 = this.P & 31;
        Object obj = this.S[this.R - 1];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>", obj);
        return ((Object[]) obj)[i10];
    }

    public final void b(int i10, int i11) {
        int i12 = (this.R - i11) * 5;
        while (i11 < this.R) {
            Object[] objArr = this.S;
            Object obj = objArr[i11 - 1];
            s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            objArr[i11] = ((Object[]) obj)[f2.b.u(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    public final void c(int i10) {
        int i11 = 0;
        while (f2.b.u(this.P, i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            b(this.P, ((this.R - 1) - (i11 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            Object a10 = a();
            int i10 = this.P + 1;
            this.P = i10;
            if (i10 == this.Q) {
                this.T = true;
                return a10;
            }
            c(0);
            return a10;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            this.P--;
            if (this.T) {
                this.T = false;
                return a();
            }
            c(31);
            return a();
        }
        throw new NoSuchElementException();
    }
}
