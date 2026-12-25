package y0;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 implements Cloneable {
    public /* synthetic */ int[] P;
    public /* synthetic */ Object[] Q;
    public /* synthetic */ int R;

    public r0(int i10) {
        int i11;
        int i12 = 4;
        while (true) {
            i11 = 40;
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (40 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 4;
        this.P = new int[i14];
        this.Q = new Object[i14];
    }

    public final void a(int i10, Object obj) {
        int i11 = this.R;
        if (i11 != 0 && i10 <= this.P[i11 - 1]) {
            e(i10, obj);
            return;
        }
        if (i11 >= this.P.length) {
            int i12 = (i11 + 1) * 4;
            int i13 = 4;
            while (true) {
                if (i13 >= 32) {
                    break;
                }
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
                i13++;
            }
            int i15 = i12 / 4;
            int[] copyOf = Arrays.copyOf(this.P, i15);
            s8.j.e("copyOf(...)", copyOf);
            this.P = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.Q, i15);
            s8.j.e("copyOf(...)", copyOf2);
            this.Q = copyOf2;
        }
        this.P[i11] = i10;
        this.Q[i11] = obj;
        this.R = i11 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final r0 clone() {
        Object clone = super.clone();
        s8.j.d("null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>", clone);
        r0 r0Var = (r0) clone;
        r0Var.P = (int[]) this.P.clone();
        r0Var.Q = (Object[]) this.Q.clone();
        return r0Var;
    }

    public final boolean c(int i10) {
        if (z0.a.a(this.R, i10, this.P) >= 0) {
            return true;
        }
        return false;
    }

    public final Object d(int i10) {
        Object obj;
        int a10 = z0.a.a(this.R, i10, this.P);
        if (a10 >= 0 && (obj = this.Q[a10]) != r.f9601c) {
            return obj;
        }
        return null;
    }

    public final void e(int i10, Object obj) {
        int a10 = z0.a.a(this.R, i10, this.P);
        if (a10 >= 0) {
            this.Q[a10] = obj;
            return;
        }
        int i11 = ~a10;
        int i12 = this.R;
        if (i11 < i12) {
            Object[] objArr = this.Q;
            if (objArr[i11] == r.f9601c) {
                this.P[i11] = i10;
                objArr[i11] = obj;
                return;
            }
        }
        if (i12 >= this.P.length) {
            int i13 = (i12 + 1) * 4;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 4;
            int[] copyOf = Arrays.copyOf(this.P, i16);
            s8.j.e("copyOf(...)", copyOf);
            this.P = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.Q, i16);
            s8.j.e("copyOf(...)", copyOf2);
            this.Q = copyOf2;
        }
        int i17 = this.R;
        if (i17 - i11 != 0) {
            int[] iArr = this.P;
            int i18 = i11 + 1;
            d8.l.S(i18, i11, i17, iArr, iArr);
            Object[] objArr2 = this.Q;
            d8.l.V(objArr2, objArr2, i18, i11, this.R);
        }
        this.P[i11] = i10;
        this.Q[i11] = obj;
        this.R++;
    }

    public final Object f(int i10) {
        Object[] objArr = this.Q;
        if (i10 < objArr.length) {
            return objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        int i10 = this.R;
        if (i10 <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(i10 * 28);
        sb2.append('{');
        int i11 = this.R;
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            sb2.append(this.P[i12]);
            sb2.append('=');
            Object f10 = f(i12);
            if (f10 != this) {
                sb2.append(f10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }
}
