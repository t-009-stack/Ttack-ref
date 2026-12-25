package com.oxprobabillity.hardtack;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public static final p1 f2026a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final c8.o f2027b = z.c.I(new b1.v1(15));

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f2028c;

    /* renamed from: d, reason: collision with root package name */
    public static c8.p f2029d;
    public static final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final k2.j1 f2030f;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.oxprobabillity.hardtack.p1] */
    static {
        d8.v vVar = d8.v.P;
        f2028c = k2.s.x(new j1(vVar, vVar));
        e = k2.s.x(null);
        f2030f = k2.s.x(Boolean.FALSE);
    }

    public static List a(String str) {
        s8.j.f("name", str);
        List list = (List) d().f1807d.get(str);
        if (list == null) {
            return d8.v.P;
        }
        return list;
    }

    public static s1 b(String str) {
        List list;
        s8.j.f("id", str);
        List q02 = a9.n.q0(str, new char[]{':'}, 6);
        Object obj = null;
        if (q02.size() != 3 || !s8.j.b(q02.get(0), "zim") || (list = (List) d().f1807d.get(q02.get(1))) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (s8.j.b(((s1) next).f2161c, q02.get(2))) {
                obj = next;
                break;
            }
        }
        return (s1) obj;
    }

    public static void c() {
        if (d().f1806c.isEmpty()) {
            return;
        }
        uk.f2252a.getClass();
        String g5 = uk.g();
        List list = jb.f1817a;
        String a10 = jb.a();
        if (!xi.b().contains("readingLanguage") || !((Set) jb.f1818b.getValue()).contains(g5) || s8.j.b(g5, (String) uk.f2258h.u(uk.f2253b[5]))) {
            uk.q(a10);
        }
        uk.f2258h.E(uk.f2253b[5], a10);
    }

    public static j1 d() {
        return (j1) f2028c.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
    
        if (s8.j.b(r1, com.oxprobabillity.hardtack.jb.f().f1657a) != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List e() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.p1.e():java.util.List");
    }

    public static String f(String str) {
        String b10;
        s8.j.f("code", str);
        if (str.equals("hbs")) {
            b10 = "sh";
        } else {
            b10 = kb.b(str);
        }
        Locale forLanguageTag = Locale.forLanguageTag(b10);
        List list = jb.f1817a;
        String displayLanguage = forLanguageTag.getDisplayLanguage(jb.f().f1658b);
        if (displayLanguage.length() != 0) {
            str = displayLanguage;
        }
        if (str.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) z.c.Q(str.charAt(0), jb.f().f1658b));
            String substring = str.substring(1);
            s8.j.e("substring(...)", substring);
            sb2.append(substring);
            return sb2.toString();
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(j8.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.oxprobabillity.hardtack.k1
            if (r0 == 0) goto L13
            r0 = r8
            com.oxprobabillity.hardtack.k1 r0 = (com.oxprobabillity.hardtack.k1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.k1 r0 = new com.oxprobabillity.hardtack.k1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r7 = r0.S
            i8.a r8 = i8.a.P
            int r1 = r0.U
            c8.a0 r2 = c8.a0.f1343a
            r3 = 1
            if (r1 == 0) goto L31
            if (r1 != r3) goto L29
            za.b.H(r7)
            goto L54
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            za.b.H(r7)
            com.oxprobabillity.hardtack.j1 r7 = d()
            java.util.ArrayList r7 = r7.f1806c
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L41
            return r2
        L41:
            k9.e r7 = d9.j0.f2961a
            com.oxprobabillity.hardtack.l1 r1 = new com.oxprobabillity.hardtack.l1
            r4 = 2
            r5 = 0
            r6 = 0
            r1.<init>(r4, r6, r5)
            r0.U = r3
            java.lang.Object r7 = d9.z.z(r7, r1, r0)
            if (r7 != r8) goto L54
            return r8
        L54:
            c8.j r7 = (c8.j) r7
            java.lang.Object r8 = r7.P
            com.oxprobabillity.hardtack.j1 r8 = (com.oxprobabillity.hardtack.j1) r8
            java.lang.Object r7 = r7.Q
            java.lang.Long r7 = (java.lang.Long) r7
            k2.j1 r0 = com.oxprobabillity.hardtack.p1.f2028c
            r0.setValue(r8)
            k2.j1 r8 = com.oxprobabillity.hardtack.p1.e
            r8.setValue(r7)
            c()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.p1.g(j8.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        if (d9.z.z(r1, r6, r0) == r9) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e A[Catch: all -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002f, blocks: (B:11:0x002b, B:17:0x0039, B:18:0x0064, B:20:0x006e, B:27:0x0052), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(j8.c r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.oxprobabillity.hardtack.m1
            if (r0 == 0) goto L13
            r0 = r9
            com.oxprobabillity.hardtack.m1 r0 = (com.oxprobabillity.hardtack.m1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.m1 r0 = new com.oxprobabillity.hardtack.m1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r8 = r0.S
            i8.a r9 = i8.a.P
            int r1 = r0.U
            k2.j1 r2 = com.oxprobabillity.hardtack.p1.f2030f
            r3 = 0
            c8.a0 r4 = c8.a0.f1343a
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L39
            if (r1 != r5) goto L31
            za.b.H(r8)     // Catch: java.lang.Throwable -> L2f
            goto L68
        L2f:
            r8 = move-exception
            goto L94
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            za.b.H(r8)     // Catch: java.lang.Throwable -> L2f
            goto L64
        L3d:
            za.b.H(r8)
            java.lang.Object r8 = r2.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L4d
            return r4
        L4d:
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r2.setValue(r8)
            k9.e r8 = d9.j0.f2961a     // Catch: java.lang.Throwable -> L2f
            k9.d r8 = k9.d.R     // Catch: java.lang.Throwable -> L2f
            com.oxprobabillity.hardtack.l1 r1 = new com.oxprobabillity.hardtack.l1     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r5, r3, r6)     // Catch: java.lang.Throwable -> L2f
            r0.U = r6     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = d9.z.z(r8, r1, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r9) goto L64
            goto L93
        L64:
            com.oxprobabillity.hardtack.j1 r8 = (com.oxprobabillity.hardtack.j1) r8     // Catch: java.lang.Throwable -> L2f
            if (r8 != 0) goto L6e
        L68:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r2.setValue(r8)
            return r4
        L6e:
            k2.j1 r1 = com.oxprobabillity.hardtack.p1.f2028c     // Catch: java.lang.Throwable -> L2f
            r1.setValue(r8)     // Catch: java.lang.Throwable -> L2f
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L2f
            java.lang.Long r1 = new java.lang.Long     // Catch: java.lang.Throwable -> L2f
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L2f
            k2.j1 r6 = com.oxprobabillity.hardtack.p1.e     // Catch: java.lang.Throwable -> L2f
            r6.setValue(r1)     // Catch: java.lang.Throwable -> L2f
            k9.e r1 = d9.j0.f2961a     // Catch: java.lang.Throwable -> L2f
            k9.d r1 = k9.d.R     // Catch: java.lang.Throwable -> L2f
            com.oxprobabillity.hardtack.n1 r6 = new com.oxprobabillity.hardtack.n1     // Catch: java.lang.Throwable -> L2f
            r7 = 0
            r6.<init>(r8, r3, r7)     // Catch: java.lang.Throwable -> L2f
            r0.U = r5     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = d9.z.z(r1, r6, r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r9) goto L68
        L93:
            return r9
        L94:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r2.setValue(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.p1.h(j8.c):java.lang.Object");
    }

    public final Object i(j8.i iVar) {
        Object h6;
        Long l10 = (Long) e.getValue();
        if ((l10 == null || System.currentTimeMillis() - l10.longValue() > 86400000) && (h6 = h(iVar)) == i8.a.P) {
            return h6;
        }
        return c8.a0.f1343a;
    }
}
