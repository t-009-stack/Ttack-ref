package o2;

import d8.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends c {
    public static final i Q = new i(new Object[0]);
    public final Object[] P;

    public i(Object[] objArr) {
        this.P = objArr;
    }

    @Override // d8.a
    public final int a() {
        return this.P.length;
    }

    @Override // o2.c
    public final c b(int i10, Object obj) {
        Object[] objArr = this.P;
        f2.c.k(i10, objArr.length);
        if (i10 == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            l.Y(objArr, objArr2, 0, i10, 6);
            l.V(objArr, objArr2, i10 + 1, i10, objArr.length);
            objArr2[i10] = obj;
            return new i(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        s8.j.e("copyOf(...)", copyOf);
        l.V(objArr, copyOf, i10 + 1, i10, objArr.length - 1);
        copyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(copyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // o2.c
    public final c c(Object obj) {
        Object[] objArr = this.P;
        if (objArr.length < 32) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
            s8.j.e("copyOf(...)", copyOf);
            copyOf[objArr.length] = obj;
            return new i(copyOf);
        }
        Object[] objArr2 = new Object[32];
        objArr2[0] = obj;
        return new e(objArr, objArr2, objArr.length + 1, 0);
    }

    @Override // o2.c
    public final c d(Collection collection) {
        Object[] objArr = this.P;
        if (collection.size() + objArr.length <= 32) {
            Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
            s8.j.e("copyOf(...)", copyOf);
            int length = objArr.length;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                copyOf[length] = it.next();
                length++;
            }
            return new i(copyOf);
        }
        f e = e();
        e.addAll(collection);
        return e.c();
    }

    @Override // o2.c
    public final f e() {
        return new f(this, null, this.P, 0);
    }

    @Override // o2.c
    public final c f(b bVar) {
        Object[] objArr = this.P;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z3 = false;
        for (int i10 = 0; i10 < length2; i10++) {
            Object obj = objArr[i10];
            if (((Boolean) bVar.g(obj)).booleanValue()) {
                if (!z3) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    s8.j.e("copyOf(...)", objArr2);
                    z3 = true;
                    length = i10;
                }
            } else if (z3) {
                objArr2[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        if (length == 0) {
            return Q;
        }
        return new i(l.a0(objArr2, 0, length));
    }

    @Override // o2.c
    public final c g(int i10) {
        Object[] objArr = this.P;
        f2.c.i(i10, objArr.length);
        if (objArr.length == 1) {
            return Q;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        s8.j.e("copyOf(...)", copyOf);
        l.V(objArr, copyOf, i10, i10 + 1, objArr.length);
        return new i(copyOf);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f2.c.i(i10, a());
        return this.P[i10];
    }

    @Override // o2.c
    public final c h(int i10, Object obj) {
        Object[] objArr = this.P;
        f2.c.i(i10, objArr.length);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        s8.j.e("copyOf(...)", copyOf);
        copyOf[i10] = obj;
        return new i(copyOf);
    }

    @Override // d8.e, java.util.List
    public final int indexOf(Object obj) {
        return l.j0(this.P, obj);
    }

    @Override // d8.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.P;
        s8.j.f("<this>", objArr);
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i10 < 0) {
                        break;
                    }
                    length = i10;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i11 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length2 = i11;
                }
            }
        }
        return -1;
    }

    @Override // d8.e, java.util.List
    public final ListIterator listIterator(int i10) {
        Object[] objArr = this.P;
        f2.c.k(i10, objArr.length);
        return new d(objArr, i10, objArr.length);
    }
}
