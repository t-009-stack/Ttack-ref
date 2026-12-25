package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s4 implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ s4(int i10) {
        this.P = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String F1;
        String str;
        String str2;
        String str3;
        Object obj2;
        int i10 = this.P;
        int i11 = 0;
        Object obj3 = null;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var2);
                f4.x.b(a0Var2);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                lh lhVar = (lh) obj;
                s8.j.f("it", lhVar);
                rk.b(lhVar);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                f4.x.b(a0Var3);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                h0 h0Var = h0.f1687a;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                h0.f1693h.setValue(bool);
                return a0Var;
            case Logger.INFO /* 4 */:
                s8.j.f("$this$clearAndSetSemantics", (f4.a0) obj);
                return a0Var;
            case 5:
                s8.j.f("$this$clearAndSetSemantics", (f4.a0) obj);
                return a0Var;
            case 6:
                s8.j.f("$this$semantics", (f4.a0) obj);
                return a0Var;
            case 7:
                f4.a0 a0Var4 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var4);
                f4.x.b(a0Var4);
                return a0Var;
            case 8:
                String str4 = (String) obj;
                s8.j.f("it", str4);
                uk.f2252a.getClass();
                uk.q(str4);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                String str5 = (String) obj;
                s8.j.f("it", str5);
                uk.f2252a.getClass();
                uk.f2260j.E(uk.f2253b[7], str5);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                uk.f2252a.getClass();
                uk.f2262l.E(uk.f2253b[9], bool2);
                return a0Var;
            case 11:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                uk.f2252a.getClass();
                uk.f2263m.E(uk.f2253b[10], bool3);
                b8 b8Var = b8.f1465a;
                d9.p1 p1Var = b8.f1472i;
                if (p1Var != null) {
                    p1Var.e(null);
                }
                b8.f1472i = d9.z.r(h7.f1718b, null, null, new g0(2, z3 ? 1 : 0, 5), 3);
                return a0Var;
            case 12:
                String str6 = (String) obj;
                s8.j.f("it", str6);
                uk.f2252a.getClass();
                uk.f2261k.E(uk.f2253b[8], str6);
                return a0Var;
            case 13:
                f4.a0 a0Var5 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var5);
                f4.x.c(a0Var5, e9.F1("Morse key", new Object[0], null, null, 28));
                return a0Var;
            case 14:
                f4.a0 a0Var6 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var6);
                eo eoVar = eo.f1601a;
                if (eo.d()) {
                    F1 = e9.F1("Turn light off", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("Turn light on", new Object[0], null, null, 28);
                }
                f4.x.c(a0Var6, F1);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                s8.j.f("$this$semantics", (f4.a0) obj);
                return a0Var;
            case 16:
                String str7 = (String) obj;
                s8.j.f("w", str7);
                if (str7.length() > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    char charAt = str7.charAt(0);
                    List list = jb.f1817a;
                    sb2.append((Object) z.c.Q(charAt, jb.f().f1658b));
                    String substring = str7.substring(1);
                    s8.j.e("substring(...)", substring);
                    sb2.append(substring);
                    return sb2.toString();
                }
                return str7;
            case 17:
                o7 o7Var = (o7) obj;
                s8.j.f("it", o7Var);
                return o7.a(o7Var, n7.S, 0L, null, null, null, 0, 1021);
            case 18:
                o7 o7Var2 = (o7) obj;
                s8.j.f("it", o7Var2);
                return o7.a(o7Var2, null, 0L, null, null, null, o7Var2.f1986i + 1, 767);
            case 19:
                o7 o7Var3 = (o7) obj;
                s8.j.f("it", o7Var3);
                return o7.a(o7Var3, n7.R, 0L, null, null, null, 0, 1021);
            case 20:
                o7 o7Var4 = (o7) obj;
                s8.j.f("it", o7Var4);
                b8 b8Var2 = b8.f1465a;
                return b8.z(o7.a(o7Var4, n7.Q, 0L, null, null, null, 0, 701));
            case 21:
                f3 f3Var = (f3) obj;
                s8.j.f("it", f3Var);
                String name = f3Var.f1619a.name();
                k2.j1 j1Var = l8.f1892a;
                return s.y.d("<|im_start|>", name, "\n", l8.b(f3Var.f1620b), "<|im_end|>\n");
            case 22:
                f3 f3Var2 = (f3) obj;
                s8.j.f("it", f3Var2);
                if (f3Var2.f1619a == e3.P) {
                    str = "user";
                } else {
                    str = "model";
                }
                k2.j1 j1Var2 = l8.f1892a;
                return s.y.d("<|turn>", str, "\n", l8.b(f3Var2.f1620b), "<turn|>\n");
            case 23:
                j9 j9Var = (j9) obj;
                s8.j.f("b", j9Var);
                String str8 = j9Var.f1812a;
                ArrayList arrayList = new ArrayList();
                String str9 = j9Var.f1813b;
                if (str9 != null) {
                    arrayList.add(str9.concat(":"));
                }
                String str10 = j9Var.f1814c;
                if (str10 != null) {
                    if (s8.j.b(str8, "warning")) {
                        String F12 = e9.F1("Warning:", new Object[0], null, null, 28);
                        List list2 = jb.f1817a;
                        str10 = e2.a.j(F12, jb.c(), str10);
                    }
                    arrayList.add(str10);
                }
                for (Object obj4 : j9Var.f1815d) {
                    int i12 = i11 + 1;
                    if (i11 >= 0) {
                        n9 n9Var = (n9) obj4;
                        if (s8.j.b(str8, "steps")) {
                            str2 = i12 + ". ";
                        } else {
                            str2 = "- ";
                        }
                        String str11 = n9Var.f1946a;
                        String str12 = n9Var.f1947b;
                        if (str12 != null) {
                            List list3 = jb.f1817a;
                            str3 = jb.c().concat(str12);
                            if (str3 != null) {
                                arrayList.add(str2 + str11 + str3);
                                i11 = i12;
                            }
                        }
                        str3 = BuildConfig.FLAVOR;
                        arrayList.add(str2 + str11 + str3);
                        i11 = i12;
                    } else {
                        z.c.P();
                        throw null;
                    }
                }
                Iterator it = j9Var.f1816f.iterator();
                while (it.hasNext()) {
                    arrayList.add(d8.o.n0(d8.o.L0(j9Var.e, (List) it.next()), ", ", null, null, new s4(24), 30));
                }
                return d8.o.n0(arrayList, "\n", null, null, null, 62);
            case 24:
                c8.j jVar = (c8.j) obj;
                s8.j.f("it", jVar);
                return jVar.P + ": " + jVar.Q;
            case 25:
                f4.a0 a0Var7 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var7);
                f4.x.c(a0Var7, e9.F1("Previous step", new Object[0], null, null, 28));
                return a0Var;
            case 26:
                String str13 = (String) obj;
                s8.j.f("p", str13);
                try {
                    obj2 = ym.a(str13);
                } catch (Throwable th) {
                    obj2 = za.b.d(th);
                }
                if (!(obj2 instanceof c8.l)) {
                    obj3 = obj2;
                }
                return (String) obj3;
            case 27:
                s8.j.f("it", (String) obj);
                return null;
            case 28:
                ab abVar = (ab) obj;
                s8.j.f("it", abVar);
                return abVar.f1444a.f1994a;
            default:
                List list4 = (List) obj;
                s8.j.f("it", list4);
                return ((s1) list4.get(0)).f2160b;
        }
    }
}
