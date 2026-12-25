package y0;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements Cloneable {
    public /* synthetic */ boolean P;
    public /* synthetic */ long[] Q;
    public /* synthetic */ Object[] R;
    public /* synthetic */ int S;

    public q(int i10) {
        if (i10 == 0) {
            this.Q = z0.a.f10573b;
            this.R = z0.a.f10574c;
            return;
        }
        int i11 = i10 * 8;
        int i12 = 4;
        while (true) {
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 8;
        this.Q = new long[i14];
        this.R = new Object[i14];
    }

    public final Object a(long j7) {
        Object obj;
        int b10 = z0.a.b(this.Q, this.S, j7);
        if (b10 >= 0 && (obj = this.R[b10]) != r.f9599a) {
            return obj;
        }
        return null;
    }

    public final long b(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.S)) {
            if (this.P) {
                long[] jArr = this.Q;
                Object[] objArr = this.R;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != r.f9599a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.P = false;
                this.S = i12;
            }
            return this.Q[i10];
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public final void c(long j7, Object obj) {
        Object obj2 = r.f9599a;
        int b10 = z0.a.b(this.Q, this.S, j7);
        if (b10 >= 0) {
            this.R[b10] = obj;
            return;
        }
        int i10 = ~b10;
        int i11 = this.S;
        if (i10 < i11) {
            Object[] objArr = this.R;
            if (objArr[i10] == obj2) {
                this.Q[i10] = j7;
                objArr[i10] = obj;
                return;
            }
        }
        if (this.P) {
            long[] jArr = this.Q;
            if (i11 >= jArr.length) {
                Object[] objArr2 = this.R;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj3 = objArr2[i13];
                    if (obj3 != obj2) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr2[i12] = obj3;
                            objArr2[i13] = null;
                        }
                        i12++;
                    }
                }
                this.P = false;
                this.S = i12;
                i10 = ~z0.a.b(this.Q, i12, j7);
            }
        }
        int i14 = this.S;
        if (i14 >= this.Q.length) {
            int i15 = (i14 + 1) * 8;
            int i16 = 4;
            while (true) {
                if (i16 >= 32) {
                    break;
                }
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
                i16++;
            }
            int i18 = i15 / 8;
            long[] copyOf = Arrays.copyOf(this.Q, i18);
            s8.j.e("copyOf(...)", copyOf);
            this.Q = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.R, i18);
            s8.j.e("copyOf(...)", copyOf2);
            this.R = copyOf2;
        }
        int i19 = this.S;
        if (i19 - i10 != 0) {
            long[] jArr2 = this.Q;
            int i20 = i10 + 1;
            d8.l.U(jArr2, jArr2, i20, i10, i19);
            Object[] objArr3 = this.R;
            d8.l.V(objArr3, objArr3, i20, i10, this.S);
        }
        this.Q[i10] = j7;
        this.R[i10] = obj;
        this.S++;
    }

    public final Object clone() {
        Object clone = super.clone();
        s8.j.d("null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>", clone);
        q qVar = (q) clone;
        qVar.Q = (long[]) this.Q.clone();
        qVar.R = (Object[]) this.R.clone();
        return qVar;
    }

    public final void d(long j7) {
        int b10 = z0.a.b(this.Q, this.S, j7);
        if (b10 >= 0) {
            Object[] objArr = this.R;
            Object obj = objArr[b10];
            Object obj2 = r.f9599a;
            if (obj != obj2) {
                objArr[b10] = obj2;
                this.P = true;
            }
        }
    }

    public final int e() {
        if (this.P) {
            int i10 = this.S;
            long[] jArr = this.Q;
            Object[] objArr = this.R;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != r.f9599a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.P = false;
            this.S = i11;
        }
        return this.S;
    }

    public final Object f(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.S)) {
            if (this.P) {
                long[] jArr = this.Q;
                Object[] objArr = this.R;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj = objArr[i13];
                    if (obj != r.f9599a) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr[i12] = obj;
                            objArr[i13] = null;
                        }
                        i12++;
                    }
                }
                this.P = false;
                this.S = i12;
            }
            return this.R[i10];
        }
        z0.a.c("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.S * 28);
        sb2.append('{');
        int i10 = this.S;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(b(i11));
            sb2.append('=');
            Object f10 = f(i11);
            if (f10 != sb2) {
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

    public /* synthetic */ q(Object obj) {
        this(10);
    }
}
