package m2;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements RandomAccess {
    public Object[] P;
    public b Q;
    public int R = 0;

    public e(Object[] objArr) {
        this.P = objArr;
    }

    public final void a(int i10, Object obj) {
        int i11 = this.R + 1;
        if (this.P.length < i11) {
            m(i11);
        }
        Object[] objArr = this.P;
        int i12 = this.R;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i12 - i10);
        }
        objArr[i10] = obj;
        this.R++;
    }

    public final void b(Object obj) {
        int i10 = this.R + 1;
        if (this.P.length < i10) {
            m(i10);
        }
        Object[] objArr = this.P;
        int i11 = this.R;
        objArr[i11] = obj;
        this.R = i11 + 1;
    }

    public final void c(int i10, e eVar) {
        int i11 = eVar.R;
        if (i11 == 0) {
            return;
        }
        int i12 = this.R + i11;
        if (this.P.length < i12) {
            m(i12);
        }
        Object[] objArr = this.P;
        int i13 = this.R;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(eVar.P, 0, objArr, i10, i11);
        this.R += i11;
    }

    public final void d(List list, int i10) {
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i11 = this.R + size;
        if (this.P.length < i11) {
            m(i11);
        }
        Object[] objArr = this.P;
        int i12 = this.R;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.R += size;
    }

    public final boolean e(int i10, Collection collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.R + size;
        if (this.P.length < i12) {
            m(i12);
        }
        Object[] objArr = this.P;
        int i13 = this.R;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i13 - i10);
        }
        for (Object obj : collection) {
            int i14 = i11 + 1;
            if (i11 >= 0) {
                objArr[i11 + i10] = obj;
                i11 = i14;
            } else {
                z.c.P();
                throw null;
            }
        }
        this.R += size;
        return true;
    }

    public final List f() {
        b bVar = this.Q;
        if (bVar == null) {
            b bVar2 = new b(0, this);
            this.Q = bVar2;
            return bVar2;
        }
        return bVar;
    }

    public final void g() {
        Object[] objArr = this.P;
        int i10 = this.R;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.R = 0;
    }

    public final boolean h(Object obj) {
        int i10 = this.R - 1;
        if (i10 >= 0) {
            for (int i11 = 0; !j.b(this.P[i11], obj); i11++) {
                if (i11 != i10) {
                }
            }
            return true;
        }
        return false;
    }

    public final int i(Object obj) {
        Object[] objArr = this.P;
        int i10 = this.R;
        for (int i11 = 0; i11 < i10; i11++) {
            if (j.b(obj, objArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final boolean j(Object obj) {
        int i10 = i(obj);
        if (i10 >= 0) {
            k(i10);
            return true;
        }
        return false;
    }

    public final Object k(int i10) {
        Object[] objArr = this.P;
        Object obj = objArr[i10];
        int i11 = this.R;
        if (i10 != i11 - 1) {
            int i12 = i10 + 1;
            System.arraycopy(objArr, i12, objArr, i10, i11 - i12);
        }
        int i13 = this.R - 1;
        this.R = i13;
        objArr[i13] = null;
        return obj;
    }

    public final void l(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.R;
            if (i11 < i12) {
                Object[] objArr = this.P;
                System.arraycopy(objArr, i11, objArr, i10, i12 - i11);
            }
            int i13 = this.R;
            int i14 = i13 - (i11 - i10);
            int i15 = i13 - 1;
            if (i14 <= i15) {
                int i16 = i14;
                while (true) {
                    this.P[i16] = null;
                    if (i16 == i15) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            this.R = i14;
        }
    }

    public final void m(int i10) {
        Object[] objArr = this.P;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i10, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.P = objArr2;
    }
}
