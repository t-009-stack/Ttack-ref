package p2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d implements Iterator, t8.a {
    public final l[] P;
    public int Q;
    public boolean R = true;

    public d(k kVar, l[] lVarArr) {
        this.P = lVarArr;
        lVarArr[0].a(kVar.f7543d, Integer.bitCount(kVar.f7540a) * 2, 0);
        this.Q = 0;
        a();
    }

    public final void a() {
        int i10 = this.Q;
        l[] lVarArr = this.P;
        l lVar = lVarArr[i10];
        if (lVar.R < lVar.Q) {
            return;
        }
        while (-1 < i10) {
            int b10 = b(i10);
            if (b10 == -1) {
                l lVar2 = lVarArr[i10];
                int i11 = lVar2.R;
                Object[] objArr = lVar2.P;
                if (i11 < objArr.length) {
                    int length = objArr.length;
                    lVar2.R = i11 + 1;
                    b10 = b(i10);
                }
            }
            if (b10 != -1) {
                this.Q = b10;
                return;
            }
            if (i10 > 0) {
                l lVar3 = lVarArr[i10 - 1];
                int i12 = lVar3.R;
                int length2 = lVar3.P.length;
                lVar3.R = i12 + 1;
            }
            lVarArr[i10].a(k.e.f7543d, 0, 0);
            i10--;
        }
        this.R = false;
    }

    public final int b(int i10) {
        l[] lVarArr = this.P;
        l lVar = lVarArr[i10];
        int i11 = lVar.R;
        if (i11 < lVar.Q) {
            return i10;
        }
        Object[] objArr = lVar.P;
        if (i11 < objArr.length) {
            int length = objArr.length;
            Object obj = objArr[i11];
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>", obj);
            k kVar = (k) obj;
            if (i10 == 6) {
                l lVar2 = lVarArr[i10 + 1];
                Object[] objArr2 = kVar.f7543d;
                lVar2.a(objArr2, objArr2.length, 0);
            } else {
                lVarArr[i10 + 1].a(kVar.f7543d, Integer.bitCount(kVar.f7540a) * 2, 0);
            }
            return b(i10 + 1);
        }
        return -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.R;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (this.R) {
            Object next = this.P[this.Q].next();
            a();
            return next;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
