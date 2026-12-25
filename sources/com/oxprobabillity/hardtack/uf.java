package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class uf {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f2235a = k2.s.x(null);

    /* renamed from: b, reason: collision with root package name */
    public static d9.p1 f2236b;

    public static final void a(String str, String str2) {
        uk.f2252a.getClass();
        uk.p(BuildConfig.FLAVOR);
        qf d10 = d();
        qf qfVar = null;
        if (d10 != null) {
            if (!s8.j.b(d10.f2063a, str)) {
                d10 = null;
            }
            if (d10 != null) {
                qfVar = qf.a(d10, 0L, str2, 7);
            }
        }
        h(qfVar);
    }

    public static void b() {
        uk.f2252a.getClass();
        String str = (String) uk.f2266p.u(uk.f2253b[13]);
        if (str.length() != 0 && !c()) {
            k2.j1 j1Var = ui.f2238a;
            if (ui.o(str)) {
                if (e(str) == 0) {
                    uk.p(BuildConfig.FLAVOR);
                    return;
                }
                try {
                    i(str);
                } catch (bj unused) {
                    uk.f2252a.getClass();
                    uk.p(BuildConfig.FLAVOR);
                }
            }
        }
    }

    public static boolean c() {
        String str;
        if (d() != null) {
            qf d10 = d();
            if (d10 != null) {
                str = d10.f2066d;
            } else {
                str = null;
            }
            if (str == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static qf d() {
        return (qf) f2235a.getValue();
    }

    public static long e(String str) {
        s8.j.f("to", str);
        k2.j1 j1Var = ui.f2238a;
        long j7 = 0;
        if (!ui.o(str)) {
            return 0L;
        }
        ArrayList f10 = f(str);
        int size = f10.size();
        int i10 = 0;
        long j9 = 0;
        while (i10 < size) {
            Object obj = f10.get(i10);
            i10++;
            j9 += ((ab) obj).f1445b;
        }
        if (g(str)) {
            fe feVar = fe.f1630a;
            j7 = d8.o.B0(fe.C());
        }
        return j9 + j7;
    }

    public static ArrayList f(String str) {
        nb nbVar = nb.f1948a;
        List f10 = nb.f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : f10) {
            ab abVar = (ab) obj;
            if (!s8.j.b(abVar.e, str)) {
                long j7 = abVar.f1445b;
                k2.j1 j1Var = ui.f2238a;
                if (j7 <= ui.k(str)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public static boolean g(String str) {
        uk.f2252a.getClass();
        if (!s8.j.b(uk.f(), str)) {
            fe feVar = fe.f1630a;
            if (!fe.f() && !fe.r()) {
                long longValue = ((Number) d8.o.r0(fe.C())).longValue();
                k2.j1 j1Var = ui.f2238a;
                if (longValue <= ui.k(str)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void h(qf qfVar) {
        f2235a.setValue(qfVar);
    }

    public static void i(String str) {
        s8.j.f("to", str);
        if (c()) {
            return;
        }
        k2.j1 j1Var = ui.f2238a;
        if (ui.o(str)) {
            long e = e(str);
            long g5 = ui.g(str);
            b8 b8Var = b8.f1465a;
            long max = Math.max(0L, (g5 - b8.t(str)) - ui.t(str));
            if (e <= max) {
                uk.f2252a.getClass();
                uk.p(str);
                h(new qf(str, 0L, e, null));
                f2236b = d9.z.r(h7.f1718b, null, null, new tf(f2236b, str, null), 3);
                return;
            }
            throw new bj(e9.F1("This needs {0}, and only {1} is free there. Delete something first.", new Object[]{h7.h(e), h7.h(max)}, null, null, 28));
        }
        throw new bj(ui.i());
    }
}
