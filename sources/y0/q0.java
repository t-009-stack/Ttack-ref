package y0;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class q0 {
    public int[] P;
    public Object[] Q;
    public int R;

    public q0(int i10) {
        int[] iArr;
        Object[] objArr;
        if (i10 == 0) {
            iArr = z0.a.f10572a;
        } else {
            iArr = new int[i10];
        }
        this.P = iArr;
        if (i10 == 0) {
            objArr = z0.a.f10574c;
        } else {
            objArr = new Object[i10 << 1];
        }
        this.Q = objArr;
    }

    public final int a(Object obj) {
        int i10 = this.R * 2;
        Object[] objArr = this.Q;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (obj.equals(objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i10, Object obj) {
        int i11 = this.R;
        if (i11 == 0) {
            return -1;
        }
        int a10 = z0.a.a(i11, i10, this.P);
        if (a10 < 0 || s8.j.b(obj, this.Q[a10 << 1])) {
            return a10;
        }
        int i12 = a10 + 1;
        while (i12 < i11 && this.P[i12] == i10) {
            if (s8.j.b(obj, this.Q[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = a10 - 1; i13 >= 0 && this.P[i13] == i10; i13--) {
            if (s8.j.b(obj, this.Q[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public final int c(Object obj) {
        if (obj == null) {
            return d();
        }
        return b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.R > 0) {
            this.P = z0.a.f10572a;
            this.Q = z0.a.f10574c;
            this.R = 0;
        }
        if (this.R <= 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        if (c(obj) >= 0) {
            return true;
        }
        return false;
    }

    public boolean containsValue(Object obj) {
        if (a(obj) >= 0) {
            return true;
        }
        return false;
    }

    public final int d() {
        int i10 = this.R;
        if (i10 == 0) {
            return -1;
        }
        int a10 = z0.a.a(i10, 0, this.P);
        if (a10 < 0 || this.Q[a10 << 1] == null) {
            return a10;
        }
        int i11 = a10 + 1;
        while (i11 < i10 && this.P[i11] == 0) {
            if (this.Q[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a10 - 1; i12 >= 0 && this.P[i12] == 0; i12--) {
            if (this.Q[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final Object e(int i10) {
        boolean z3 = false;
        if (i10 >= 0 && i10 < this.R) {
            z3 = true;
        }
        if (z3) {
            return this.Q[i10 << 1];
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof q0) {
                int i10 = this.R;
                if (i10 != ((q0) obj).R) {
                    return false;
                }
                q0 q0Var = (q0) obj;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object e = e(i11);
                    Object h6 = h(i11);
                    Object obj2 = q0Var.get(e);
                    if (h6 == null) {
                        if (obj2 != null || !q0Var.containsKey(e)) {
                            return false;
                        }
                    } else if (!h6.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.R != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.R;
            for (int i13 = 0; i13 < i12; i13++) {
                Object e10 = e(i13);
                Object h10 = h(i13);
                Object obj3 = ((Map) obj).get(e10);
                if (h10 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(e10)) {
                        return false;
                    }
                } else if (!h10.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.R)) {
            Object[] objArr = this.Q;
            int i12 = i10 << 1;
            Object obj = objArr[i12 + 1];
            if (i11 <= 1) {
                clear();
                return obj;
            }
            int i13 = i11 - 1;
            int[] iArr = this.P;
            int i14 = 8;
            if (iArr.length > 8 && i11 < iArr.length / 3) {
                if (i11 > 8) {
                    i14 = i11 + (i11 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i14);
                s8.j.e("copyOf(...)", copyOf);
                this.P = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.Q, i14 << 1);
                s8.j.e("copyOf(...)", copyOf2);
                this.Q = copyOf2;
                if (i11 == this.R) {
                    if (i10 > 0) {
                        d8.l.S(0, 0, i10, iArr, this.P);
                        d8.l.V(objArr, this.Q, 0, 0, i12);
                    }
                    if (i10 < i13) {
                        int i15 = i10 + 1;
                        d8.l.S(i10, i15, i11, iArr, this.P);
                        d8.l.V(objArr, this.Q, i12, i15 << 1, i11 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            } else {
                if (i10 < i13) {
                    int i16 = i10 + 1;
                    d8.l.S(i10, i16, i11, iArr, iArr);
                    Object[] objArr2 = this.Q;
                    d8.l.V(objArr2, objArr2, i12, i16 << 1, i11 << 1);
                }
                Object[] objArr3 = this.Q;
                int i17 = i13 << 1;
                objArr3[i17] = null;
                objArr3[i17 + 1] = null;
            }
            if (i11 == this.R) {
                this.R = i13;
                return obj;
            }
            throw new ConcurrentModificationException();
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public final Object g(int i10, Object obj) {
        boolean z3 = false;
        if (i10 >= 0 && i10 < this.R) {
            z3 = true;
        }
        if (z3) {
            int i11 = (i10 << 1) + 1;
            Object[] objArr = this.Q;
            Object obj2 = objArr[i11];
            objArr[i11] = obj;
            return obj2;
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public Object get(Object obj) {
        int c10 = c(obj);
        if (c10 >= 0) {
            return this.Q[(c10 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int c10 = c(obj);
        if (c10 >= 0) {
            return this.Q[(c10 << 1) + 1];
        }
        return obj2;
    }

    public final Object h(int i10) {
        boolean z3 = false;
        if (i10 >= 0 && i10 < this.R) {
            z3 = true;
        }
        if (z3) {
            return this.Q[(i10 << 1) + 1];
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public final int hashCode() {
        int i10;
        int[] iArr = this.P;
        Object[] objArr = this.Q;
        int i11 = this.R;
        int i12 = 1;
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            Object obj = objArr[i12];
            int i15 = iArr[i13];
            if (obj != null) {
                i10 = obj.hashCode();
            } else {
                i10 = 0;
            }
            i14 += i10 ^ i15;
            i13++;
            i12 += 2;
        }
        return i14;
    }

    public final boolean isEmpty() {
        if (this.R <= 0) {
            return true;
        }
        return false;
    }

    public final Object put(Object obj, Object obj2) {
        int i10;
        int d10;
        int i11 = this.R;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        if (obj != null) {
            d10 = b(i10, obj);
        } else {
            d10 = d();
        }
        if (d10 >= 0) {
            int i12 = (d10 << 1) + 1;
            Object[] objArr = this.Q;
            Object obj3 = objArr[i12];
            objArr[i12] = obj2;
            return obj3;
        }
        int i13 = ~d10;
        int[] iArr = this.P;
        if (i11 >= iArr.length) {
            int i14 = 8;
            if (i11 >= 8) {
                i14 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i14 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i14);
            s8.j.e("copyOf(...)", copyOf);
            this.P = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.Q, i14 << 1);
            s8.j.e("copyOf(...)", copyOf2);
            this.Q = copyOf2;
            if (i11 != this.R) {
                throw new ConcurrentModificationException();
            }
        }
        if (i13 < i11) {
            int[] iArr2 = this.P;
            int i15 = i13 + 1;
            d8.l.S(i15, i13, i11, iArr2, iArr2);
            Object[] objArr2 = this.Q;
            d8.l.V(objArr2, objArr2, i15 << 1, i13 << 1, this.R << 1);
        }
        int i16 = this.R;
        if (i11 == i16) {
            int[] iArr3 = this.P;
            if (i13 < iArr3.length) {
                iArr3[i13] = i10;
                Object[] objArr3 = this.Q;
                int i17 = i13 << 1;
                objArr3[i17] = obj;
                objArr3[i17 + 1] = obj2;
                this.R = i16 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        if (obj3 == null) {
            return put(obj, obj2);
        }
        return obj3;
    }

    public Object remove(Object obj) {
        int c10 = c(obj);
        if (c10 >= 0) {
            return f(c10);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int c10 = c(obj);
        if (c10 >= 0) {
            return g(c10, obj2);
        }
        return null;
    }

    public final int size() {
        return this.R;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.R * 28);
        sb2.append('{');
        int i10 = this.R;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object e = e(i11);
            if (e != sb2) {
                sb2.append(e);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object h6 = h(i11);
            if (h6 != sb2) {
                sb2.append(h6);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int c10 = c(obj);
        if (c10 < 0 || !s8.j.b(obj2, h(c10))) {
            return false;
        }
        f(c10);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int c10 = c(obj);
        if (c10 < 0 || !s8.j.b(obj2, h(c10))) {
            return false;
        }
        g(c10, obj3);
        return true;
    }
}
