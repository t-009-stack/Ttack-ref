package b8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.HardtackApp;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.gb;
import com.oxprobabillity.hardtack.jb;
import com.oxprobabillity.hardtack.np;
import com.oxprobabillity.hardtack.t3;
import com.oxprobabillity.hardtack.x5;
import com.oxprobabillity.hardtack.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b0 implements r8.e {
    public final /* synthetic */ int P;

    public /* synthetic */ b0(int i10) {
        this.P = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10;
        int i11 = this.P;
        int i12 = 0;
        c8.a0 a0Var = c8.a0.f1343a;
        int i13 = 1;
        switch (i11) {
            case 0:
                s8.j.f("<unused var>", (j) obj);
                s8.j.f("<unused var>", (j) obj2);
                return Boolean.TRUE;
            case BuildConfig.VERSION_CODE /* 1 */:
                f0 f0Var = (f0) obj;
                f0 f0Var2 = (f0) obj2;
                double d10 = f0Var.f902a.f872c;
                double d11 = f0Var2.f902a.f872c;
                if (d10 == d11) {
                    int i14 = f0Var.f903b;
                    int i15 = f0Var2.f903b;
                    if (i14 != i15) {
                        i13 = s8.j.g(i14, i15);
                    } else {
                        String str = f0Var.f904c;
                        String str2 = f0Var2.f904c;
                        s8.j.f("a", str);
                        s8.j.f("b", str2);
                        int min = Math.min(str.length(), str2.length());
                        int i16 = 0;
                        while (true) {
                            if (i16 < min) {
                                char charAt = str.charAt(i16);
                                char charAt2 = str2.charAt(i16);
                                if (charAt != charAt2) {
                                    if (55296 <= charAt && charAt < 57344) {
                                        i10 = 1;
                                    } else {
                                        i10 = 0;
                                    }
                                    if (55296 <= charAt2 && charAt2 < 57344) {
                                        i12 = 1;
                                    }
                                    if (i10 == i12) {
                                        i13 = s8.j.g(charAt, charAt2);
                                    } else if (55296 > charAt || charAt >= 57344) {
                                        i13 = -1;
                                    }
                                } else {
                                    i16++;
                                }
                            } else {
                                i13 = str.length() - str2.length();
                            }
                        }
                    }
                } else {
                    i13 = Double.compare(d11, d10);
                }
                return Integer.valueOf(i13);
            case Logger.VERBOSE /* 2 */:
                String str3 = (String) obj;
                List list = (List) obj2;
                s8.j.f("key", str3);
                s8.j.f("args", list);
                for (Object obj3 : list) {
                    int i17 = i12 + 1;
                    if (i12 >= 0) {
                        str3 = a9.u.P(str3, "{" + i12 + "}", (String) obj3);
                        i12 = i17;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                return str3;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                com.oxprobabillity.hardtack.p.e(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case Logger.INFO /* 4 */:
                ((Integer) obj2).getClass();
                com.oxprobabillity.hardtack.c0.b(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 5:
                ((Integer) obj2).getClass();
                x5.d(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 6:
                ((Integer) obj2).getClass();
                x5.u(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 7:
                ((Integer) obj2).getClass();
                x5.g(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 8:
                ((Integer) obj).intValue();
                z1 z1Var = (z1) obj2;
                s8.j.f("m", z1Var);
                String uuid = z1Var.f2417a.toString();
                s8.j.e("toString(...)", uuid);
                return uuid;
            case j1.d.f4947d /* 9 */:
                ((Integer) obj2).getClass();
                x5.f(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                ((Integer) obj2).getClass();
                x5.p(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 11:
                ((Integer) obj2).getClass();
                x5.j(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 12:
                return Integer.valueOf(t3.f2210f.compare(((np) obj).f1970a, ((np) obj2).f1970a));
            case 13:
                String str4 = (String) obj;
                List list2 = (List) obj2;
                int i18 = HardtackApp.P;
                s8.j.f("t", str4);
                s8.j.f("a", list2);
                List list3 = jb.f1817a;
                gb f10 = jb.f();
                ArrayList arrayList = new ArrayList(d8.p.T(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(jb.l((String) it.next()));
                }
                return gb.c(f10, str4, list2, arrayList, 16);
            case 14:
                String str5 = (String) obj;
                List list4 = (List) obj2;
                int i19 = HardtackApp.P;
                s8.j.f("t", str5);
                s8.j.f("a", list4);
                List list5 = jb.f1817a;
                gb f11 = jb.f();
                ArrayList arrayList2 = new ArrayList(d8.p.T(list4, 10));
                Iterator it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(jb.l((String) it2.next()));
                }
                return gb.c(f11, str5, list4, arrayList2, 18);
            case j1.d.f4950h /* 15 */:
                ((Integer) obj2).getClass();
                e9.K0(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 16:
                ((Integer) obj2).getClass();
                e9.K(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 17:
                ((Integer) obj2).getClass();
                e9.B0(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 18:
                ((Integer) obj2).getClass();
                e9.D0(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 19:
                ((Integer) obj2).getClass();
                e9.e0(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 20:
                ((Integer) obj2).getClass();
                e9.q(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 21:
                ((Integer) obj2).getClass();
                e9.N(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 22:
                ((Integer) obj2).getClass();
                e9.x(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 23:
                ((Integer) obj2).getClass();
                e9.x(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 24:
                ((Integer) obj2).getClass();
                e9.U(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 25:
                ((Integer) obj2).getClass();
                e9.H0(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 26:
                ((Integer) obj2).getClass();
                e9.X(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 27:
                ((Integer) obj2).getClass();
                e9.X(k2.s.G(1), (k2.r) obj);
                return a0Var;
            case 28:
                ((Integer) obj2).getClass();
                e9.Y(k2.s.G(1), (k2.r) obj);
                return a0Var;
            default:
                ((Integer) obj2).getClass();
                e9.B(k2.s.G(1), (k2.r) obj);
                return a0Var;
        }
    }

    public /* synthetic */ b0(int i10, int i11) {
        this.P = i11;
    }
}
