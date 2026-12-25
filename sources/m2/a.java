package m2;

import java.util.NoSuchElementException;
import s8.j;
import y0.d0;
import y0.h0;
import y0.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f6565a;

    public static final Object a(h0 h0Var) {
        Object g5 = h0Var.g(null);
        if (g5 == null) {
            return null;
        }
        if (g5 instanceof d0) {
            d0 d0Var = (d0) g5;
            if (!d0Var.h()) {
                int i10 = d0Var.f9560b - 1;
                Object f10 = d0Var.f(i10);
                d0Var.k(i10);
                j.d("null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap", f10);
                if (d0Var.h()) {
                    h0Var.k(null);
                }
                if (d0Var.f9560b == 1) {
                    h0Var.m(null, d0Var.e());
                }
                return f10;
            }
            throw new NoSuchElementException("List is empty.");
        }
        h0Var.k(null);
        return g5;
    }

    public static final d0 b(h0 h0Var) {
        if (h0Var.i()) {
            d0 d0Var = m0.f9592b;
            j.d("null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>", d0Var);
            return d0Var;
        }
        d0 d0Var2 = new d0();
        Object[] objArr = h0Var.f9572c;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            Object obj = objArr[(i10 << 3) + i12];
                            if (obj instanceof d0) {
                                d0Var2.c((d0) obj);
                            } else {
                                j.d("null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap", obj);
                                d0Var2.a(obj);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return d0Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (!j.b(this.f6565a, ((a) obj).f6565a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6565a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f6565a + ')';
    }
}
