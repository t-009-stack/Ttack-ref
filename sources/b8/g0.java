package b8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: b, reason: collision with root package name */
    public static final List f908b = z.c.K("text/html", "application/pdf", "application/epub", "text/plain");

    /* renamed from: c, reason: collision with root package name */
    public static final List f909c = z.c.K("category:", "kategorie:", "categorie:", "categoria:", "категория:", "portal:", "портал:", "portail:");

    /* renamed from: a, reason: collision with root package name */
    public final y0 f910a;

    public g0(y0 y0Var) {
        this.f910a = y0Var;
    }

    public static boolean c(String str, String str2) {
        List<String> list = f909c;
        if (list == null || !list.isEmpty()) {
            for (String str3 : list) {
                if (r.i(str, str3) && !r.i(str2, a9.n.Y(1, str3))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static List e(String str) {
        String n02 = d8.o.n0(d1.w(str), " ", null, null, null, 62);
        if (n02.length() == 0) {
            return d8.v.P;
        }
        String m10 = d1.m(n02);
        String f10 = f(n02);
        String f11 = f(m10);
        String n03 = d8.o.n0(a9.n.q0(m10, new char[]{' '}, 6), " ", null, null, new a8.g(24), 30);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String upperCase = n02.toUpperCase(locale);
        s8.j.e("toUpperCase(...)", upperCase);
        List K = z.c.K(n02, f10, f11, m10, n03, upperCase);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : K) {
            if (hashSet.add(d1.f((String) obj))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final String f(String str) {
        int d10 = r.d(0, str);
        String substring = str.substring(0, d10);
        s8.j.e("substring(...)", substring);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String upperCase = substring.toUpperCase(locale);
        s8.j.e("toUpperCase(...)", upperCase);
        String substring2 = str.substring(d10);
        s8.j.e("substring(...)", substring2);
        return upperCase.concat(substring2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0099, code lost:
    
        r7 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(b8.g0 r17, java.lang.String r18, java.util.ArrayList r19, java.lang.String r20, java.util.LinkedHashMap r21, java.lang.String r22, b8.j r23) {
        /*
            r0 = r18
            r1 = r21
            r2 = r23
            long r3 = r2.f918a
            java.lang.String r5 = b8.l0.c(r22)
            int r6 = r0.length()
            r7 = 0
            int r6 = r0.codePointCount(r7, r6)
            int r8 = r5.length()
            int r8 = r5.codePointCount(r7, r8)
            int r8 = r8 - r6
            r6 = 60
            int r6 = f2.e.l(r8, r7, r6)
            double r8 = (double) r6
            r10 = 4598175219545276416(0x3fd0000000000000, double:0.25)
            double r8 = r8 * r10
            boolean r6 = c(r5, r0)
            if (r6 == 0) goto L31
            r6 = 30
            goto L32
        L31:
            r6 = r7
        L32:
            double r10 = (double) r6
            double r8 = r8 + r10
            boolean r6 = r5.equals(r0)
            r10 = 4636737291354636288(0x4059000000000000, double:100.0)
            if (r6 == 0) goto L3f
            r5 = r10
            goto La3
        L3f:
            boolean r6 = b8.r.i(r5, r0)
            if (r6 == 0) goto L5b
            int r0 = r0.length()
            int r0 = r5.codePointAt(r0)
            boolean r0 = java.lang.Character.isAlphabetic(r0)
            if (r0 == 0) goto L56
            r0 = 68
            goto L58
        L56:
            r0 = 80
        L58:
            double r5 = (double) r0
            double r5 = r5 - r8
            goto La3
        L5b:
            java.util.ArrayList r0 = b8.l0.d(r5)
            boolean r5 = r19.isEmpty()
            if (r5 == 0) goto L66
            goto La0
        L66:
            int r5 = r19.size()
            r6 = r7
        L6b:
            if (r6 >= r5) goto La0
            r12 = r19
            java.lang.Object r13 = r12.get(r6)
            int r6 = r6 + 1
            java.lang.String r13 = (java.lang.String) r13
            boolean r14 = r0.isEmpty()
            if (r14 == 0) goto L7e
            goto L9d
        L7e:
            int r14 = r0.size()
            r15 = r7
        L83:
            if (r15 >= r14) goto L9d
            java.lang.Object r16 = r0.get(r15)
            int r15 = r15 + 1
            r7 = r16
            b8.k0 r7 = (b8.k0) r7
            int[] r16 = b8.r.f987a
            java.lang.String r7 = r7.f949a
            boolean r7 = b8.r.i(r7, r13)
            if (r7 == 0) goto L9b
            r7 = 0
            goto L6b
        L9b:
            r7 = 0
            goto L83
        L9d:
            r0 = 40
            goto L58
        La0:
            r0 = 55
            goto L58
        La3:
            int r0 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r0 != 0) goto Lb9
            java.lang.String r0 = b8.d1.m(r22)
            java.lang.String r0 = b8.d1.f(r0)
            r7 = r20
            boolean r0 = r0.equals(r7)
            if (r0 != 0) goto Lb9
            r5 = 4636174341401214976(0x4057000000000000, double:92.0)
        Lb9:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            java.lang.Object r0 = r1.get(r0)
            b8.d0 r0 = (b8.d0) r0
            if (r0 == 0) goto Ld4
            double r1 = r0.f888b
            double r1 = java.lang.Math.max(r1, r5)
            r0.f888b = r1
            int r1 = r0.f889c
            int r1 = r1 + 1
            r0.f889c = r1
            return
        Ld4:
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            b8.d0 r3 = new b8.d0
            r3.<init>(r2, r5)
            r1.put(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.g0.h(b8.g0, java.lang.String, java.util.ArrayList, java.lang.String, java.util.LinkedHashMap, java.lang.String, b8.j):void");
    }

    public static final void i(ArrayList arrayList, g0 g0Var, String str, String str2, LinkedHashMap linkedHashMap, n0 n0Var, r8.e eVar) {
        j jVar;
        long j7 = n0Var.f967d;
        for (long j9 = 0; j9 < j7; j9++) {
            j jVar2 = null;
            try {
                jVar = n0Var.a(j9);
            } catch (a1 unused) {
                jVar = null;
            }
            if (jVar != null) {
                Object obj = l0.f951a;
                String c10 = l0.c(jVar.a());
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (!r.b(c10, (String) obj2)) {
                            break;
                        }
                    }
                }
                try {
                    jVar2 = g0Var.f910a.Q.p(jVar);
                } catch (a1 unused2) {
                }
                if (jVar2 != null) {
                    if (((Boolean) eVar.e(jVar, jVar2)).booleanValue()) {
                        h(g0Var, str, arrayList, str2, linkedHashMap, jVar.a(), jVar2);
                    }
                }
            } else {
                return;
            }
        }
    }

    public final int a() {
        if (((s) this.f910a.Q.Q).b()) {
            return 67;
        }
        return 65;
    }

    public final boolean b(j jVar) {
        List list;
        String o10 = this.f910a.Q.o(jVar);
        if (o10 != null && ((list = f908b) == null || !list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (a9.u.R(o10, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01d9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList d(java.lang.String r29, int r30, b8.u0 r31) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.g0.d(java.lang.String, int, b8.u0):java.util.ArrayList");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a1 A[LOOP:5: B:134:0x029b->B:136:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02fe A[LOOP:6: B:139:0x02f8->B:141:0x02fe, LOOP_END] */
    /* JADX WARN: Type inference failed for: r10v3, types: [b8.u0] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List g(int r31, java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.g0.g(int, java.lang.String):java.util.List");
    }
}
