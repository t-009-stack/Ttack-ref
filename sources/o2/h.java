package o2;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends a {
    public final f R;
    public int S;
    public j T;
    public int U;

    public h(f fVar, int i10) {
        super(i10, fVar.W);
        this.R = fVar;
        this.S = fVar.e();
        this.U = -1;
        b();
    }

    public final void a() {
        if (this.S == this.R.e()) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // o2.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i10 = this.P;
        f fVar = this.R;
        fVar.add(i10, obj);
        this.P++;
        this.Q = fVar.a();
        this.S = fVar.e();
        this.U = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        f fVar = this.R;
        Object[] objArr = fVar.U;
        if (objArr == null) {
            this.T = null;
            return;
        }
        int i10 = (fVar.W - 1) & (-32);
        int i11 = this.P;
        if (i11 > i10) {
            i11 = i10;
        }
        int i12 = (fVar.S / 5) + 1;
        j jVar = this.T;
        if (jVar == null) {
            this.T = new j(objArr, i11, i10, i12);
            return;
        }
        jVar.P = i11;
        jVar.Q = i10;
        jVar.R = i12;
        if (jVar.S.length < i12) {
            jVar.S = new Object[i12];
        }
        ?? r02 = 0;
        jVar.S[0] = objArr;
        if (i11 == i10) {
            r02 = 1;
        }
        jVar.T = r02;
        jVar.b(i11 - r02, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (hasNext()) {
            int i10 = this.P;
            this.U = i10;
            j jVar = this.T;
            f fVar = this.R;
            if (jVar == null) {
                Object[] objArr = fVar.V;
                this.P = i10 + 1;
                return objArr[i10];
            }
            if (jVar.hasNext()) {
                this.P++;
                return jVar.next();
            }
            Object[] objArr2 = fVar.V;
            int i11 = this.P;
            this.P = i11 + 1;
            return objArr2[i11 - jVar.Q];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (hasPrevious()) {
            int i10 = this.P;
            this.U = i10 - 1;
            j jVar = this.T;
            f fVar = this.R;
            if (jVar == null) {
                Object[] objArr = fVar.V;
                int i11 = i10 - 1;
                this.P = i11;
                return objArr[i11];
            }
            int i12 = jVar.Q;
            if (i10 > i12) {
                Object[] objArr2 = fVar.V;
                int i13 = i10 - 1;
                this.P = i13;
                return objArr2[i13 - i12];
            }
            this.P = i10 - 1;
            return jVar.previous();
        }
        throw new NoSuchElementException();
    }

    @Override // o2.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i10 = this.U;
        if (i10 != -1) {
            f fVar = this.R;
            fVar.b(i10);
            int i11 = this.U;
            if (i11 < this.P) {
                this.P = i11;
            }
            this.Q = fVar.a();
            this.S = fVar.e();
            this.U = -1;
            b();
            return;
        }
        throw new IllegalStateException();
    }

    @Override // o2.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i10 = this.U;
        if (i10 != -1) {
            f fVar = this.R;
            fVar.set(i10, obj);
            this.S = fVar.e();
            b();
            return;
        }
        throw new IllegalStateException();
    }
}
