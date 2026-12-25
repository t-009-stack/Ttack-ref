package k2;

import com.oxprobabillity.hardtack.gc;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f5610a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5611b;

    /* renamed from: c, reason: collision with root package name */
    public int f5612c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5613d;
    public final y0.w e;

    /* renamed from: f, reason: collision with root package name */
    public final c8.o f5614f;

    public n1(int i10, ArrayList arrayList) {
        this.f5610a = arrayList;
        this.f5611b = i10;
        if (i10 < 0) {
            p1.a("Invalid start index");
        }
        this.f5613d = new ArrayList();
        y0.w wVar = new y0.w();
        int size = arrayList.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            s0 s0Var = (s0) this.f5610a.get(i12);
            int i13 = s0Var.f5665c;
            int i14 = s0Var.f5666d;
            wVar.i(i13, new l0(i12, i11, i14));
            i11 += i14;
        }
        this.e = wVar;
        this.f5614f = z.c.I(new gc(2, this));
    }

    public final boolean a(int i10, int i11) {
        int i12;
        y0.w wVar = this.e;
        l0 l0Var = (l0) wVar.b(i10);
        if (l0Var == null) {
            return false;
        }
        int i13 = l0Var.f5593b;
        int i14 = i11 - l0Var.f5594c;
        l0Var.f5594c = i11;
        if (i14 != 0) {
            Object[] objArr = wVar.f9586c;
            long[] jArr = wVar.f9584a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i15 = 0;
                while (true) {
                    long j7 = jArr[i15];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((255 & j7) < 128) {
                                l0 l0Var2 = (l0) objArr[(i15 << 3) + i17];
                                if (l0Var2.f5593b >= i13 && !l0Var2.equals(l0Var) && (i12 = l0Var2.f5593b + i14) >= 0) {
                                    l0Var2.f5593b = i12;
                                }
                            }
                            j7 >>= 8;
                        }
                        if (i16 != 8) {
                            return true;
                        }
                    }
                    if (i15 != length) {
                        i15++;
                    } else {
                        return true;
                    }
                }
            } else {
                return true;
            }
        } else {
            return true;
        }
    }
}
