package b8;

import android.util.Rational;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.c2;
import com.oxprobabillity.hardtack.h2;
import com.oxprobabillity.hardtack.np;
import com.oxprobabillity.hardtack.o1;
import com.oxprobabillity.hardtack.s1;
import com.oxprobabillity.hardtack.x5;
import java.util.Comparator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Comparator {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ a(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10;
        float f10;
        float f11;
        switch (this.P) {
            case 0:
                int compare = ((a8.i0) this.Q).compare(obj, obj2);
                if (compare == 0) {
                    return f2.d.k(Long.valueOf(((q0) obj).f984a), Long.valueOf(((q0) obj2).f984a));
                }
                return compare;
            case BuildConfig.VERSION_CODE /* 1 */:
                int compare2 = ((a8.i0) this.Q).compare(obj, obj2);
                if (compare2 == 0) {
                    return f2.d.k(Long.valueOf(((e0) obj).f898a), Long.valueOf(((e0) obj2).f898a));
                }
                return compare2;
            case Logger.VERBOSE /* 2 */:
                com.oxprobabillity.hardtack.y0 y0Var = (com.oxprobabillity.hardtack.y0) this.Q;
                return f2.d.k(Integer.valueOf(com.oxprobabillity.hardtack.y0.a(y0Var, (String) obj)), Integer.valueOf(com.oxprobabillity.hardtack.y0.a(y0Var, (String) obj2)));
            case Logger.DEBUG /* 3 */:
                int compare3 = ((a) this.Q).compare(obj, obj2);
                if (compare3 == 0) {
                    return f2.d.k(((s1) ((List) obj).get(0)).f2162d, ((s1) ((List) obj2).get(0)).f2162d);
                }
                return compare3;
            case Logger.INFO /* 4 */:
                int compare4 = ((o1) this.Q).compare(obj, obj2);
                if (compare4 == 0) {
                    return f2.d.k(Integer.valueOf(((s1) ((List) obj2).get(0)).f2166i), Integer.valueOf(((s1) ((List) obj).get(0)).f2166i));
                }
                return compare4;
            case 5:
                int compare5 = ((a) this.Q).compare(obj, obj2);
                if (compare5 == 0) {
                    return f2.d.k(((c2) obj).f1504a, ((c2) obj2).f1504a);
                }
                return compare5;
            case 6:
                int compare6 = ((com.oxprobabillity.hardtack.w0) this.Q).compare(obj, obj2);
                if (compare6 == 0) {
                    c2 c2Var = (c2) obj2;
                    Long a10 = h2.a(c2Var);
                    if (a10 == null) {
                        a10 = Long.valueOf(c2Var.f1507d);
                    }
                    c2 c2Var2 = (c2) obj;
                    Long a11 = h2.a(c2Var2);
                    if (a11 == null) {
                        a11 = Long.valueOf(c2Var2.f1507d);
                    }
                    return f2.d.k(a10, a11);
                }
                return compare6;
            case 7:
                y7.f fVar = (y7.f) obj;
                y7.u uVar = (y7.u) this.Q;
                double x10 = x5.x(uVar, fVar.e);
                y7.s0 s0Var = fVar.f10004d;
                y7.s0 s0Var2 = y7.s0.T;
                int i11 = 3000;
                if (s0Var == s0Var2) {
                    i10 = 0;
                } else {
                    i10 = 3000;
                }
                Double valueOf = Double.valueOf(x10 + i10);
                y7.f fVar2 = (y7.f) obj2;
                double x11 = x5.x(uVar, fVar2.e);
                if (fVar2.f10004d == s0Var2) {
                    i11 = 0;
                }
                return f2.d.k(valueOf, Double.valueOf(x11 + i11));
            case 8:
                int compare7 = ((o1) this.Q).compare(obj, obj2);
                if (compare7 == 0) {
                    return f2.d.k(Integer.valueOf(((np) obj).f1970a.length()), Integer.valueOf(((np) obj2).f1970a.length()));
                }
                return compare7;
            case j1.d.f4947d /* 9 */:
                long longValue = ((Number) obj).longValue();
                y0.y yVar = (y0.y) this.Q;
                return f2.d.k(Integer.valueOf(yVar.c(longValue)), Integer.valueOf(yVar.c(((Number) obj2).longValue())));
            case j1.d.f4948f /* 10 */:
                int compare8 = ((Comparator) this.Q).compare(obj, obj2);
                if (compare8 == 0) {
                    return x3.f0.J0.compare(((f4.r) obj).f3666c, ((f4.r) obj2).f3666c);
                }
                return compare8;
            case 11:
                int compare9 = ((a) this.Q).compare(obj, obj2);
                if (compare9 == 0) {
                    return f2.d.k(Integer.valueOf(((f4.r) obj).f3669g), Integer.valueOf(((f4.r) obj2).f3669g));
                }
                return compare9;
            default:
                Rational rational = (Rational) obj2;
                Rational rational2 = (Rational) this.Q;
                float floatValue = ((Rational) obj).floatValue();
                float floatValue2 = rational2.floatValue();
                if (floatValue > floatValue2) {
                    f10 = floatValue2 / floatValue;
                } else {
                    f10 = floatValue / floatValue2;
                }
                float floatValue3 = rational.floatValue();
                float floatValue4 = rational2.floatValue();
                if (floatValue3 > floatValue4) {
                    f11 = floatValue4 / floatValue3;
                } else {
                    f11 = floatValue3 / floatValue4;
                }
                return Float.compare(f11, f10);
        }
    }

    public a(Comparator comparator) {
        this.P = 10;
        this.Q = comparator;
    }
}
