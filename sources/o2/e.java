package o2;

import d8.l;
import java.util.Arrays;
import java.util.ListIterator;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends c {
    public final Object[] P;
    public final Object[] Q;
    public final int R;
    public final int S;

    public e(Object[] objArr, Object[] objArr2, int i10, int i11) {
        boolean z3;
        this.P = objArr;
        this.Q = objArr2;
        this.R = i10;
        this.S = i11;
        if (a() > 32) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            p1.a("Trie-based persistent vector should have at least 33 elements, got " + a());
        }
        int length = objArr2.length;
    }

    public static Object[] i(Object[] objArr, int i10, int i11, Object obj, g.a aVar) {
        Object[] copyOf;
        int u10 = f2.b.u(i11, i10);
        if (i10 == 0) {
            if (u10 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                s8.j.e("copyOf(...)", copyOf);
            }
            l.V(objArr, copyOf, u10 + 1, u10, 31);
            aVar.f3743a = objArr[31];
            copyOf[u10] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        s8.j.e("copyOf(...)", copyOf2);
        int i12 = i10 - 5;
        Object obj2 = objArr[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        copyOf2[u10] = i((Object[]) obj2, i12, i11, obj, aVar);
        while (true) {
            u10++;
            if (u10 >= 32 || copyOf2[u10] == null) {
                break;
            }
            Object obj3 = objArr[u10];
            s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj3);
            copyOf2[u10] = i((Object[]) obj3, i12, 0, aVar.f3743a, aVar);
        }
        return copyOf2;
    }

    public static Object[] k(Object[] objArr, int i10, int i11, g.a aVar) {
        Object[] k10;
        int u10 = f2.b.u(i11, i10);
        if (i10 == 5) {
            aVar.f3743a = objArr[u10];
            k10 = null;
        } else {
            Object obj = objArr[u10];
            s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            k10 = k((Object[]) obj, i10 - 5, i11, aVar);
        }
        if (k10 == null && u10 == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        s8.j.e("copyOf(...)", copyOf);
        copyOf[u10] = k10;
        return copyOf;
    }

    public static Object[] q(Object[] objArr, int i10, int i11, Object obj) {
        int u10 = f2.b.u(i11, i10);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        s8.j.e("copyOf(...)", copyOf);
        if (i10 == 0) {
            copyOf[u10] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        copyOf[u10] = q((Object[]) obj2, i10 - 5, i11, obj);
        return copyOf;
    }

    @Override // d8.a
    public final int a() {
        return this.R;
    }

    @Override // o2.c
    public final c b(int i10, Object obj) {
        int i11 = this.R;
        f2.c.k(i10, i11);
        if (i10 == i11) {
            return c(obj);
        }
        int p5 = p();
        Object[] objArr = this.P;
        if (i10 >= p5) {
            return j(objArr, i10 - p5, obj);
        }
        g.a aVar = new g.a(null);
        return j(i(objArr, this.S, i10, obj, aVar), 0, aVar.f3743a);
    }

    @Override // o2.c
    public final c c(Object obj) {
        int p5 = p();
        int i10 = this.R;
        int i11 = i10 - p5;
        Object[] objArr = this.P;
        Object[] objArr2 = this.Q;
        if (i11 < 32) {
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            s8.j.e("copyOf(...)", copyOf);
            copyOf[i11] = obj;
            return new e(objArr, copyOf, i10 + 1, this.S);
        }
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj;
        return l(objArr, objArr2, objArr3);
    }

    @Override // o2.c
    public final f e() {
        return new f(this, this.P, this.Q, this.S);
    }

    @Override // o2.c
    public final c f(b bVar) {
        f fVar = new f(this, this.P, this.Q, this.S);
        fVar.y(bVar);
        return fVar.c();
    }

    @Override // o2.c
    public final c g(int i10) {
        f2.c.i(i10, this.R);
        int p5 = p();
        Object[] objArr = this.P;
        int i11 = this.S;
        if (i10 >= p5) {
            return o(objArr, p5, i11, i10 - p5);
        }
        return o(n(objArr, i11, i10, new g.a(this.Q[0])), p5, i11, 0);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Object[] objArr;
        f2.c.i(i10, a());
        if (p() <= i10) {
            objArr = this.Q;
        } else {
            Object[] objArr2 = this.P;
            for (int i11 = this.S; i11 > 0; i11 -= 5) {
                Object[] objArr3 = objArr2[f2.b.u(i10, i11)];
                s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", objArr3);
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i10 & 31];
    }

    @Override // o2.c
    public final c h(int i10, Object obj) {
        int i11 = this.R;
        f2.c.i(i10, i11);
        int p5 = p();
        Object[] objArr = this.P;
        Object[] objArr2 = this.Q;
        int i12 = this.S;
        if (p5 <= i10) {
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            s8.j.e("copyOf(...)", copyOf);
            copyOf[i10 & 31] = obj;
            return new e(objArr, copyOf, i11, i12);
        }
        return new e(q(objArr, i12, i10, obj), objArr2, i11, i12);
    }

    public final e j(Object[] objArr, int i10, Object obj) {
        int p5 = p();
        int i11 = this.R;
        int i12 = i11 - p5;
        Object[] objArr2 = this.Q;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        s8.j.e("copyOf(...)", copyOf);
        if (i12 < 32) {
            l.V(objArr2, copyOf, i10 + 1, i10, i12);
            copyOf[i10] = obj;
            return new e(objArr, copyOf, i11 + 1, this.S);
        }
        Object obj2 = objArr2[31];
        l.V(objArr2, copyOf, i10 + 1, i10, i12 - 1);
        copyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return l(objArr, copyOf, objArr3);
    }

    public final e l(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.R;
        int i11 = i10 >> 5;
        int i12 = this.S;
        if (i11 > (1 << i12)) {
            Object[] objArr4 = new Object[32];
            objArr4[0] = objArr;
            int i13 = i12 + 5;
            return new e(m(i13, objArr4, objArr2), objArr3, i10 + 1, i13);
        }
        return new e(m(i12, objArr, objArr2), objArr3, i10 + 1, i12);
    }

    @Override // d8.e, java.util.List
    public final ListIterator listIterator(int i10) {
        f2.c.k(i10, this.R);
        return new g(this.P, this.Q, i10, this.R, (this.S / 5) + 1);
    }

    public final Object[] m(int i10, Object[] objArr, Object[] objArr2) {
        Object[] objArr3;
        int u10 = f2.b.u(a() - 1, i10);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            s8.j.e("copyOf(...)", objArr3);
        } else {
            objArr3 = new Object[32];
        }
        if (i10 == 5) {
            objArr3[u10] = objArr2;
            return objArr3;
        }
        objArr3[u10] = m(i10 - 5, (Object[]) objArr3[u10], objArr2);
        return objArr3;
    }

    public final Object[] n(Object[] objArr, int i10, int i11, g.a aVar) {
        Object[] copyOf;
        int u10 = f2.b.u(i11, i10);
        int i12 = 31;
        if (i10 == 0) {
            if (u10 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                s8.j.e("copyOf(...)", copyOf);
            }
            l.V(objArr, copyOf, u10, u10 + 1, 32);
            copyOf[31] = aVar.f3743a;
            aVar.f3743a = objArr[u10];
            return copyOf;
        }
        if (objArr[31] == null) {
            i12 = f2.b.u(p() - 1, i10);
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        s8.j.e("copyOf(...)", copyOf2);
        int i13 = i10 - 5;
        int i14 = u10 + 1;
        if (i14 <= i12) {
            while (true) {
                Object obj = copyOf2[i12];
                s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
                copyOf2[i12] = n((Object[]) obj, i13, 0, aVar);
                if (i12 == i14) {
                    break;
                }
                i12--;
            }
        }
        Object obj2 = copyOf2[u10];
        s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
        copyOf2[u10] = n((Object[]) obj2, i13, i11, aVar);
        return copyOf2;
    }

    public final c o(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.R - i10;
        if (i13 == 1) {
            if (i11 == 0) {
                if (objArr.length == 33) {
                    objArr = Arrays.copyOf(objArr, 32);
                    s8.j.e("copyOf(...)", objArr);
                }
                return new i(objArr);
            }
            g.a aVar = new g.a(null);
            Object[] k10 = k(objArr, i11, i10 - 1, aVar);
            s8.j.c(k10);
            Object obj = aVar.f3743a;
            s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj);
            Object[] objArr2 = (Object[]) obj;
            if (k10[1] == null) {
                Object obj2 = k10[0];
                s8.j.d("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>", obj2);
                return new e((Object[]) obj2, objArr2, i10, i11 - 5);
            }
            return new e(k10, objArr2, i10, i11);
        }
        Object[] objArr3 = this.Q;
        Object[] copyOf = Arrays.copyOf(objArr3, 32);
        s8.j.e("copyOf(...)", copyOf);
        int i14 = i13 - 1;
        if (i12 < i14) {
            l.V(objArr3, copyOf, i12, i12 + 1, i13);
        }
        copyOf[i14] = null;
        return new e(objArr, copyOf, (i10 + i13) - 1, i11);
    }

    public final int p() {
        return (this.R - 1) & (-32);
    }
}
