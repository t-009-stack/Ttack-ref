package y0;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f9559a;

    /* renamed from: b, reason: collision with root package name */
    public int f9560b;

    /* renamed from: c, reason: collision with root package name */
    public m2.b f9561c;

    public d0(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = m0.f9591a;
        } else {
            objArr = new Object[i10];
        }
        this.f9559a = objArr;
    }

    public final void a(Object obj) {
        int i10 = this.f9560b + 1;
        Object[] objArr = this.f9559a;
        if (objArr.length < i10) {
            m(i10, objArr);
        }
        Object[] objArr2 = this.f9559a;
        int i11 = this.f9560b;
        objArr2[i11] = obj;
        this.f9560b = i11 + 1;
    }

    public final void b(List list) {
        if (!list.isEmpty()) {
            int i10 = this.f9560b;
            int size = list.size() + i10;
            Object[] objArr = this.f9559a;
            if (objArr.length < size) {
                m(size, objArr);
            }
            Object[] objArr2 = this.f9559a;
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                objArr2[i11 + i10] = list.get(i11);
            }
            this.f9560b = list.size() + this.f9560b;
        }
    }

    public final void c(d0 d0Var) {
        s8.j.f("elements", d0Var);
        if (!d0Var.h()) {
            int i10 = this.f9560b + d0Var.f9560b;
            Object[] objArr = this.f9559a;
            if (objArr.length < i10) {
                m(i10, objArr);
            }
            d8.l.V(d0Var.f9559a, this.f9559a, this.f9560b, 0, d0Var.f9560b);
            this.f9560b += d0Var.f9560b;
        }
    }

    public final void d() {
        d8.l.b0(this.f9559a, 0, this.f9560b);
        this.f9560b = 0;
    }

    public final Object e() {
        if (!h()) {
            return this.f9559a[0];
        }
        z0.a.e("ObjectList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            int i10 = d0Var.f9560b;
            int i11 = this.f9560b;
            if (i10 == i11) {
                Object[] objArr = this.f9559a;
                Object[] objArr2 = d0Var.f9559a;
                x8.d T = f2.e.T(0, i11);
                int i12 = T.P;
                int i13 = T.Q;
                if (i12 <= i13) {
                    while (s8.j.b(objArr[i12], objArr2[i12])) {
                        if (i12 != i13) {
                            i12++;
                        } else {
                            return true;
                        }
                    }
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final Object f(int i10) {
        if (i10 >= 0 && i10 < this.f9560b) {
            return this.f9559a[i10];
        }
        n(i10);
        throw null;
    }

    public final int g(Object obj) {
        int i10 = 0;
        if (obj == null) {
            Object[] objArr = this.f9559a;
            int i11 = this.f9560b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f9559a;
        int i12 = this.f9560b;
        while (i10 < i12) {
            if (obj.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final boolean h() {
        if (this.f9560b == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Object[] objArr = this.f9559a;
        int i11 = this.f9560b;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != null) {
                i10 = obj.hashCode();
            } else {
                i10 = 0;
            }
            i12 += i10 * 31;
        }
        return i12;
    }

    public final boolean i() {
        if (this.f9560b != 0) {
            return true;
        }
        return false;
    }

    public final boolean j(Object obj) {
        int g5 = g(obj);
        if (g5 >= 0) {
            k(g5);
            return true;
        }
        return false;
    }

    public final Object k(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f9560b)) {
            Object[] objArr = this.f9559a;
            Object obj = objArr[i10];
            if (i10 != i11 - 1) {
                d8.l.V(objArr, objArr, i10, i10 + 1, i11);
            }
            int i12 = this.f9560b - 1;
            this.f9560b = i12;
            objArr[i12] = null;
            return obj;
        }
        n(i10);
        throw null;
    }

    public final void l(int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 <= (i12 = this.f9560b) && i11 >= 0 && i11 <= i12) {
            if (i11 >= i10) {
                if (i11 != i10) {
                    if (i11 < i12) {
                        Object[] objArr = this.f9559a;
                        d8.l.V(objArr, objArr, i10, i11, i12);
                    }
                    int i13 = this.f9560b;
                    int i14 = i13 - (i11 - i10);
                    d8.l.b0(this.f9559a, i14, i13);
                    this.f9560b = i14;
                    return;
                }
                return;
            }
            z0.a.c("Start (" + i10 + ") is more than end (" + i11 + ')');
            throw null;
        }
        z0.a.d("Start (" + i10 + ") and end (" + i11 + ") must be in 0.." + this.f9560b);
        throw null;
    }

    public final void m(int i10, Object[] objArr) {
        s8.j.f("oldContent", objArr);
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i10, (length * 3) / 2)];
        d8.l.V(objArr, objArr2, 0, 0, length);
        this.f9559a = objArr2;
    }

    public final void n(int i10) {
        StringBuilder l10 = e2.a.l(i10, "Index ", " must be in 0..");
        l10.append(this.f9560b - 1);
        z0.a.d(l10.toString());
        throw null;
    }

    public final String toString() {
        String valueOf;
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        Object[] objArr = this.f9559a;
        int i10 = this.f9560b;
        int i11 = 0;
        while (true) {
            if (i11 < i10) {
                Object obj = objArr[i11];
                if (i11 == -1) {
                    sb2.append((CharSequence) "...");
                    break;
                }
                if (i11 != 0) {
                    sb2.append((CharSequence) ", ");
                }
                if (obj == this) {
                    valueOf = "(this)";
                } else {
                    valueOf = String.valueOf(obj);
                }
                sb2.append((CharSequence) valueOf);
                i11++;
            } else {
                sb2.append((CharSequence) "]");
                break;
            }
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public /* synthetic */ d0() {
        this(16);
    }
}
