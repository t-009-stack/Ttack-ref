package p2;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class f extends d {
    public final e S;
    public Object T;
    public boolean U;
    public int V;

    public f(e eVar, l[] lVarArr) {
        super(eVar.R, lVarArr);
        this.S = eVar;
        this.V = eVar.T;
    }

    public final void c(int i10, k kVar, Object obj, int i11) {
        int i12 = i11 * 5;
        l[] lVarArr = this.P;
        if (i12 > 30) {
            l lVar = lVarArr[i11];
            Object[] objArr = kVar.f7543d;
            lVar.a(objArr, objArr.length, 0);
            while (true) {
                l lVar2 = lVarArr[i11];
                if (!s8.j.b(lVar2.P[lVar2.R], obj)) {
                    lVarArr[i11].R += 2;
                } else {
                    this.Q = i11;
                    return;
                }
            }
        } else {
            int H = 1 << f2.e.H(i10, i12);
            if (kVar.h(H)) {
                lVarArr[i11].a(kVar.f7543d, Integer.bitCount(kVar.f7540a) * 2, kVar.f(H));
                this.Q = i11;
            } else {
                int t3 = kVar.t(H);
                k s10 = kVar.s(t3);
                lVarArr[i11].a(kVar.f7543d, Integer.bitCount(kVar.f7540a) * 2, t3);
                c(i10, s10, obj, i11 + 1);
            }
        }
    }

    @Override // p2.d, java.util.Iterator
    public final Object next() {
        if (this.S.T == this.V) {
            if (this.R) {
                l lVar = this.P[this.Q];
                this.T = lVar.P[lVar.R];
                this.U = true;
                return super.next();
            }
            throw new NoSuchElementException();
        }
        throw new ConcurrentModificationException();
    }

    @Override // p2.d, java.util.Iterator
    public final void remove() {
        int i10;
        if (this.U) {
            boolean z3 = this.R;
            e eVar = this.S;
            if (z3) {
                if (z3) {
                    l lVar = this.P[this.Q];
                    Object obj = lVar.P[lVar.R];
                    w.a(eVar).remove(this.T);
                    if (obj != null) {
                        i10 = obj.hashCode();
                    } else {
                        i10 = 0;
                    }
                    c(i10, eVar.R, obj, 0);
                } else {
                    throw new NoSuchElementException();
                }
            } else {
                w.a(eVar).remove(this.T);
            }
            this.T = null;
            this.U = false;
            this.V = eVar.T;
            return;
        }
        throw new IllegalStateException();
    }
}
