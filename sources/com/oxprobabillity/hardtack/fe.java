package com.oxprobabillity.hardtack;

import android.content.SharedPreferences;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fe {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1633d;
    public static d9.p1 e;

    /* renamed from: f, reason: collision with root package name */
    public static y7.v1 f1634f;

    /* renamed from: h, reason: collision with root package name */
    public static y7.i f1636h;

    /* renamed from: j, reason: collision with root package name */
    public static final k2.j1 f1638j;

    /* renamed from: k, reason: collision with root package name */
    public static final k2.j1 f1639k;

    /* renamed from: l, reason: collision with root package name */
    public static final k2.j1 f1640l;

    /* renamed from: m, reason: collision with root package name */
    public static final k2.g1 f1641m;

    /* renamed from: n, reason: collision with root package name */
    public static final k2.j1 f1642n;

    /* renamed from: o, reason: collision with root package name */
    public static d9.p1 f1643o;

    /* renamed from: p, reason: collision with root package name */
    public static d9.p1 f1644p;

    /* renamed from: a, reason: collision with root package name */
    public static final fe f1630a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1631b = k2.s.x(null);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f1632c = k2.s.x(Boolean.FALSE);

    /* renamed from: g, reason: collision with root package name */
    public static final c8.o f1635g = z.c.I(new g9(25));

    /* renamed from: i, reason: collision with root package name */
    public static final c8.o f1637i = z.c.I(new g9(26));

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.oxprobabillity.hardtack.fe] */
    static {
        d8.v vVar = d8.v.P;
        f1638j = k2.s.x(vVar);
        f1639k = k2.s.x(vVar);
        f1640l = k2.s.x(null);
        f1641m = new k2.g1(0);
        f1642n = k2.s.x(vVar);
    }

    public static void A(String str, y7.o1 o1Var, y7.o1 o1Var2) {
        double d10;
        long j7;
        s8.j.f("name", str);
        double d11 = o1Var.f10127g;
        double d12 = 1.5d;
        if (o1Var.f10125d) {
            d10 = 1.05d;
        } else {
            d10 = 1.5d;
        }
        long j9 = (long) (d10 * d11);
        if (o1Var2 != null) {
            double d13 = o1Var2.f10127g;
            if (o1Var2.f10125d) {
                d12 = 1.05d;
            }
            j7 = (long) (d12 * d13);
        } else {
            j7 = 0;
        }
        y(j9, j7);
        d9.z.r(h7.f1718b, null, null, new b2.e(o1Var2, new y7.g(str, o1Var), o1Var, f1636h, str, null, 1), 3);
        e9.Z0();
    }

    public static void B(sd sdVar) {
        f1640l.setValue(sdVar);
    }

    public static List C() {
        long j7;
        y7.i o10 = o();
        long j9 = 0;
        if (o10 != null) {
            j7 = o10.j();
        } else {
            j7 = 0;
        }
        Long valueOf = Long.valueOf(j7);
        y7.i iVar = f1636h;
        if (iVar != null) {
            j9 = iVar.j();
        }
        return z.c.K(valueOf, Long.valueOf(j9));
    }

    public static final c8.j a(File file) {
        Object d10;
        Object d11;
        Object obj = null;
        try {
            y7.i iVar = new y7.i(file, p(), 4);
            try {
                d11 = new y7.i(new File(file, "photos"), null, 2);
            } catch (Throwable th) {
                d11 = za.b.d(th);
            }
            if (d11 instanceof c8.l) {
                d11 = null;
            }
            d10 = new c8.j(iVar, d11);
        } catch (Throwable th2) {
            d10 = za.b.d(th2);
        }
        if (!(d10 instanceof c8.l)) {
            obj = d10;
        }
        return (c8.j) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.oxprobabillity.hardtack.zd, h8.c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r4v3, types: [r8.a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0055 -> B:10:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.oxprobabillity.hardtack.v r7, j8.c r8) {
        /*
            boolean r0 = r8 instanceof com.oxprobabillity.hardtack.zd
            if (r0 == 0) goto L13
            r0 = r8
            com.oxprobabillity.hardtack.zd r0 = (com.oxprobabillity.hardtack.zd) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.zd r0 = new com.oxprobabillity.hardtack.zd
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.V
            i8.a r1 = i8.a.P
            int r2 = r0.W
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            int r7 = r0.U
            int r2 = r0.T
            r8.a r4 = r0.S
            za.b.H(r8)
            r8 = r4
            goto L58
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            za.b.H(r8)
            r8 = 0
            r2 = 5
            r6 = r8
            r8 = r7
            r7 = r6
        L3e:
            if (r7 >= r2) goto L5a
            java.lang.Object r4 = r8.a()
            if (r4 == 0) goto L47
            return r4
        L47:
            r0.S = r8
            r0.T = r2
            r0.U = r7
            r0.W = r3
            r4 = 400(0x190, double:1.976E-321)
            java.lang.Object r4 = d9.z.g(r4, r0)
            if (r4 != r1) goto L58
            return r1
        L58:
            int r7 = r7 + r3
            goto L3e
        L5a:
            java.lang.Object r7 = r8.a()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.fe.b(com.oxprobabillity.hardtack.v, j8.c):java.lang.Object");
    }

    public static final void c() {
        if (p().exists() && s8.j.b(xi.b().getString("world", null), "6")) {
            return;
        }
        File file = new File(ym.b(), "world.new");
        InputStream open = h7.g().getAssets().open("Map/world.mbtiles");
        s8.j.e("open(...)", open);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                f2.c.p(open, fileOutputStream, 262144);
                fileOutputStream.close();
                open.close();
                if (!file.renameTo(p())) {
                    p().delete();
                    file.renameTo(p());
                }
                SharedPreferences.Editor edit = xi.b().edit();
                s8.j.f("$this$edit", edit);
                edit.putString("world", "6");
                edit.apply();
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f2.d.j(open, th);
                throw th2;
            }
        }
    }

    public static void d(ni niVar) {
        f1642n.setValue(d8.o.v0(z.c.J(niVar), m()));
        c8.o oVar = ym.f2412a;
        ym.c("pins.json", h7.f1719c.b(new q9.d(ni.Companion.serializer(), 0), m()));
    }

    public static void e(y7.g gVar, y7.o1 o1Var) {
        double d10;
        UUID uuid;
        sd k10;
        y7.g gVar2;
        double d11 = o1Var.f10127g;
        if (o1Var.f10125d) {
            d10 = 1.05d;
        } else {
            d10 = 1.5d;
        }
        y(0L, (long) (d10 * d11));
        y7.g a10 = y7.g.a(new y7.g(gVar.f10011b, o1Var), gVar.f10010a, null, 0, 0L, 0, false, 254);
        y7.g u10 = u(gVar);
        boolean z3 = false;
        if (u10 != null && u10.f10013d > a10.f10013d) {
            z3 = true;
        }
        sd k11 = k();
        if (k11 != null && (gVar2 = k11.f2174a) != null) {
            uuid = gVar2.f10010a;
        } else {
            uuid = null;
        }
        if (s8.j.b(uuid, gVar.f10010a) && (k10 = k()) != null && k10.f2175b) {
            q();
        }
        d9.z.r(h7.f1718b, null, null, new td(j(), a10, o1Var, z3, null, 0), 3);
        e9.Z0();
    }

    public static boolean f() {
        return ((Boolean) f1632c.getValue()).booleanValue();
    }

    public static long g() {
        ArrayList v0 = d8.o.v0(n(), l());
        int size = v0.size();
        long j7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = v0.get(i10);
            i10++;
            j7 += ((y7.g) obj).e;
        }
        return j7;
    }

    public static ArrayList h() {
        List n9 = n();
        ArrayList arrayList = new ArrayList();
        for (Object obj : n9) {
            if (((y7.g) obj).f10016h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ArrayList i() {
        List l10 = l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : l10) {
            if (((y7.g) obj).f10016h) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static d9.b1 j() {
        d9.p1 p1Var = f1643o;
        if (p1Var != null && p1Var.U()) {
            return p1Var;
        }
        return null;
    }

    public static sd k() {
        return (sd) f1640l.getValue();
    }

    public static List l() {
        return (List) f1638j.getValue();
    }

    public static List m() {
        return (List) f1642n.getValue();
    }

    public static List n() {
        return (List) f1639k.getValue();
    }

    public static y7.i o() {
        return (y7.i) f1631b.getValue();
    }

    public static File p() {
        return new File(ym.b(), "world.mbtiles");
    }

    public static void q() {
        d9.p1 p1Var = f1643o;
        if (p1Var != null) {
            p1Var.e(null);
        }
        B(null);
        x5.U();
    }

    public static boolean r() {
        if (o() != null && !f() && n().isEmpty() && l().isEmpty()) {
            return true;
        }
        return false;
    }

    public static y7.g u(y7.g gVar) {
        Object obj;
        Iterator it = l().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b(((y7.g) obj).f10010a, gVar.f10010a)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (y7.g) obj;
    }

    public static void w() {
        if (o() == null && f1644p == null) {
            return;
        }
        q();
        f1644p = d9.z.r(h7.f1718b, null, null, new ae(f1644p, null, 1), 3);
    }

    public static void x() {
        Object obj;
        Object obj2;
        String str;
        if (k() != null) {
            sd k10 = k();
            if (k10 != null) {
                str = k10.e;
            } else {
                str = null;
            }
            if (str == null) {
                return;
            }
        }
        if (!f1633d && !f()) {
            Iterator it = n().iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    if (!((y7.g) obj).f10016h) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            y7.g gVar = (y7.g) obj;
            if (gVar != null) {
                z(gVar, null, false);
                return;
            }
            Iterator it2 = l().iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj2 = it2.next();
                    if (!((y7.g) obj2).f10016h) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            y7.g gVar2 = (y7.g) obj2;
            if (gVar2 != null) {
                z(gVar2, null, true);
            }
        }
    }

    public static void y(long j7, long j9) {
        uk.f2252a.getClass();
        String f10 = uk.f();
        long j10 = j7 + j9;
        List C = C();
        long longValue = ((Number) C.get(0)).longValue();
        long longValue2 = ((Number) C.get(1)).longValue();
        if (!f1633d) {
            if (!f()) {
                long j11 = longValue + j7;
                k2.j1 j1Var = ui.f2238a;
                if (j11 <= ui.k(f10) && longValue2 + j9 <= ui.k(f10)) {
                    b8 b8Var = b8.f1465a;
                    if (ui.t(f10) + b8.t(f10) + j10 < ui.g(f10)) {
                        return;
                    } else {
                        throw new bj(e9.F1("This needs {0} and {1} is free. Remove something first, or pick a smaller area.", new Object[]{h7.h(j10), h7.h(ui.g(f10))}, null, null, 28));
                    }
                }
                throw new bj(e9.F1("This card can't hold files bigger than 4 GB, and all your maps are one file. Pick a smaller area, or keep the maps in the phone.", new Object[0], null, null, 28));
            }
            k2.j1 j1Var2 = ui.f2238a;
            throw new bj(ui.i());
        }
        throw new bj(e9.F1("Your maps are being moved. Try again when that is done.", new Object[0], null, null, 28));
    }

    public static void z(y7.g gVar, y7.o1 o1Var, boolean z3) {
        y7.i o10;
        y7.a3 a3Var;
        if (!f1633d && !f()) {
            if (z3) {
                o10 = f1636h;
            } else {
                o10 = o();
            }
            y7.i iVar = o10;
            if (iVar != null) {
                if (z3) {
                    a3Var = (y7.a3) f1637i.getValue();
                } else {
                    a3Var = (y7.a3) f1635g.getValue();
                }
                y7.a3 a3Var2 = a3Var;
                d9.p1 p1Var = f1643o;
                if (p1Var != null) {
                    p1Var.e(null);
                }
                B(new sd(gVar, z3, 0L, gVar.e, null));
                if (!z3) {
                    List n9 = n();
                    if (n9 == null || !n9.isEmpty()) {
                        Iterator it = n9.iterator();
                        while (it.hasNext()) {
                            if (s8.j.b(((y7.g) it.next()).f10010a, gVar.f10010a)) {
                                break;
                            }
                        }
                    }
                    f1639k.setValue(d8.o.w0(n(), gVar));
                }
                x5.U();
                f1643o = d9.z.r(h7.f1718b, null, null, new de(p1Var, o1Var, a3Var2, gVar, z3, iVar, null), 3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
    
        if (v(r0) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r11 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, s8.q] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(j8.c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.oxprobabillity.hardtack.xd
            if (r0 == 0) goto L13
            r0 = r11
            com.oxprobabillity.hardtack.xd r0 = (com.oxprobabillity.hardtack.xd) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.xd r0 = new com.oxprobabillity.hardtack.xd
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.V
            c8.a0 r3 = c8.a0.f1343a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            za.b.H(r11)
            goto L92
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            s8.q r2 = r0.S
            za.b.H(r11)
            goto L61
        L3b:
            za.b.H(r11)
            com.oxprobabillity.hardtack.uk r11 = com.oxprobabillity.hardtack.uk.f2252a
            r11.getClass()
            java.lang.String r11 = com.oxprobabillity.hardtack.uk.f()
            s8.q r2 = new s8.q
            r2.<init>()
            k9.e r7 = d9.j0.f2961a
            k9.d r7 = k9.d.R
            a1.e0 r8 = new a1.e0
            r9 = 7
            r8.<init>(r11, r2, r6, r9)
            r0.S = r2
            r0.V = r5
            java.lang.Object r11 = d9.z.z(r7, r8, r0)
            if (r11 != r1) goto L61
            goto L91
        L61:
            c8.j r11 = (c8.j) r11
            if (r11 != 0) goto L66
            return r3
        L66:
            java.lang.Object r7 = r11.P
            java.lang.Object r11 = r11.Q
            y7.i r11 = (y7.i) r11
            com.oxprobabillity.hardtack.fe.f1636h = r11
            y7.v1 r11 = new y7.v1
            y7.i r7 = (y7.i) r7
            r11.<init>(r7)
            com.oxprobabillity.hardtack.fe.f1634f = r11
            k2.j1 r11 = com.oxprobabillity.hardtack.fe.f1631b
            r11.setValue(r7)
            boolean r11 = r2.P
            k2.j1 r2 = com.oxprobabillity.hardtack.fe.f1632c
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            r2.setValue(r11)
            r0.S = r6
            r0.V = r4
            java.lang.Object r10 = r10.v(r0)
            if (r10 != r1) goto L92
        L91:
            return r1
        L92:
            k2.g1 r10 = com.oxprobabillity.hardtack.fe.f1641m
            int r11 = r10.h()
            int r11 = r11 + r5
            r10.i(r11)
            x()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.fe.s(j8.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x015d, code lost:
    
        if (s(r2) != r3) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        if (r1.o(r2) == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009b, code lost:
    
        if (r1.o(r2) == r3) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0087, code lost:
    
        if (((d9.i1) r1).o(r2) == r3) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0103 A[Catch: all -> 0x003a, LOOP:0: B:23:0x0101->B:24:0x0103, LOOP_END, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0035, B:21:0x0049, B:22:0x00e5, B:24:0x0103, B:26:0x0114, B:31:0x00b6), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.oxprobabillity.hardtack.fe] */
    /* JADX WARN: Type inference failed for: r4v12, types: [r8.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.String r26, com.oxprobabillity.hardtack.rf r27, j8.c r28) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.fe.t(java.lang.String, com.oxprobabillity.hardtack.rf, j8.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object v(j8.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oxprobabillity.hardtack.be
            if (r0 == 0) goto L13
            r0 = r6
            com.oxprobabillity.hardtack.be r0 = (com.oxprobabillity.hardtack.be) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.be r0 = new com.oxprobabillity.hardtack.be
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r5 = r0.S
            i8.a r6 = i8.a.P
            int r1 = r0.U
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            za.b.H(r5)
            goto L46
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            za.b.H(r5)
            k9.e r5 = d9.j0.f2961a
            k9.d r5 = k9.d.R
            com.oxprobabillity.hardtack.l1 r1 = new com.oxprobabillity.hardtack.l1
            r3 = 0
            r4 = 2
            r1.<init>(r4, r3, r4)
            r0.U = r2
            java.lang.Object r5 = d9.z.z(r5, r1, r0)
            if (r5 != r6) goto L46
            return r6
        L46:
            c8.j r5 = (c8.j) r5
            java.lang.Object r6 = r5.P
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r5 = r5.Q
            java.util.List r5 = (java.util.List) r5
            k2.j1 r0 = com.oxprobabillity.hardtack.fe.f1639k
            r0.setValue(r6)
            k2.j1 r6 = com.oxprobabillity.hardtack.fe.f1638j
            r6.setValue(r5)
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.fe.v(j8.c):java.lang.Object");
    }
}
