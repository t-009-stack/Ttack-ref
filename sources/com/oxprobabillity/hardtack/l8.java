package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l8 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f1892a = k2.s.x(Boolean.FALSE);

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1893b;

    /* renamed from: c, reason: collision with root package name */
    public static rc f1894c;

    public static String a(String str, List list, String str2) {
        s8.j.f("prefill", str2);
        StringBuilder e = s.y.e("<|im_start|>system\n", b(str), "<|im_end|>\n", d8.o.n0(list, BuildConfig.FLAVOR, null, null, new s4(21), 30), "<|im_start|>assistant\n");
        e.append(str2);
        return e.toString();
    }

    public static String b(String str) {
        s8.j.f("s", str);
        for (String str2 : z.c.K("<|", "|>", "<start_of_turn>", "<end_of_turn>", "<turn|>", "[INST]", "[/INST]", "<s>", "</s>")) {
            str = a9.u.P(str, str2, a9.n.x0(1, str2) + " " + a9.n.X(1, str2));
        }
        return str;
    }

    public static String c(String str, List list) {
        return s.y.d("<|turn>system\n", b(str), "<turn|>\n", d8.o.n0(list, BuildConfig.FLAVOR, null, null, new s4(22), 30), "<|turn>model\n");
    }

    public static ArrayList d() {
        nb nbVar = nb.f1948a;
        ArrayList l10 = nb.l(lf.T);
        ArrayList arrayList = new ArrayList(d8.p.T(l10, 10));
        int size = l10.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = l10.get(i10);
            i10++;
            arrayList.add(((ab) obj).f1444a.f1994a);
        }
        return arrayList;
    }

    public static String e() {
        Object obj;
        ArrayList d10 = d();
        int size = d10.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                obj = d10.get(i10);
                i10++;
                uk.f2252a.getClass();
                if (s8.j.b((String) obj, (String) uk.C.u(uk.f2253b[26]))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        String str = (String) obj;
        if (str == null) {
            return (String) d8.o.j0(d());
        }
        return str;
    }

    public static a1.p1 f(String str, List list, int i10) {
        int i11;
        if ((i10 & 4) != 0) {
            i11 = 700;
        } else {
            i11 = 400;
        }
        return new a1.p1(new k8(str, list, i11, null));
    }

    public static void g(String str) {
        uk ukVar = uk.f2252a;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        ukVar.getClass();
        uk.C.E(uk.f2253b[26], str);
        i();
    }

    public static String h(String str) {
        of ofVar;
        String b10;
        s8.j.f("id", str);
        nb nbVar = nb.f1948a;
        ab j7 = nb.j(str);
        if (j7 != null && (ofVar = j7.f1444a) != null && (b10 = ofVar.b()) != null) {
            return b10;
        }
        return e9.F1("AI", new Object[0], null, null, 28);
    }

    public static void i() {
        rc rcVar = f1894c;
        h8.c cVar = null;
        if (rcVar != null) {
            rcVar.a();
            rcVar.f2110d = true;
            d9.z.r(h7.f1718b, rc.f2105f, null, new nc(rcVar, cVar, 0), 2);
        }
        f1894c = null;
    }
}
