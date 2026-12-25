package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class lp {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [c8.l] */
    public static String a(String str) {
        String str2;
        s8.j.f("s", str);
        try {
            str2 = URLDecoder.decode(a9.u.P(str, "+", "%2B"), "UTF-8");
        } catch (Throwable th) {
            str2 = za.b.d(th);
        }
        if (!(str2 instanceof c8.l)) {
            str = str2;
        }
        return str;
    }

    public static String b(String str) {
        s8.j.f("path", str);
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : a9.u.I(str)) {
            char c10 = (char) (b10 & 255);
            if (a9.n.W("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-._~!$&'()*+,=:@/", c10)) {
                sb2.append(c10);
            } else {
                sb2.append(String.format("%%%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
            }
        }
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    public static h1 d(s1 s1Var) {
        Object obj;
        String str = s1Var.f2160b + " " + s1Var.f2164g + " " + s1Var.f2165h;
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        List list = h1.Q;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (a9.n.V(lowerCase, (String) it.next(), false)) {
                    return h1.T;
                }
            }
        }
        ki a10 = wk.a(s1Var);
        if (a10 != null) {
            Iterator it2 = wk.f2347a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    vk vkVar = (vk) obj;
                    if (vkVar.b() != null && vkVar.f2313d.contains(a10)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            vk vkVar2 = (vk) obj;
            if (vkVar2 != null) {
                return vkVar2.b();
            }
        }
        return null;
    }

    public static h1 e(r9 r9Var) {
        if (!h1.S.contains(r9Var.f2096a)) {
            ArrayList arrayList = z9.f2436a;
            Collection collection = (List) ((LinkedHashMap) z9.f2437b.f1400a).get("first-aid");
            if (collection == null) {
                collection = d8.v.P;
            }
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (s8.j.b(((r9) it.next()).f2096a, r9Var.f2096a)) {
                    }
                }
            }
            if (h1.R.contains(r9Var.f2096a)) {
                return null;
            }
            return h1.U;
        }
        return h1.T;
    }

    public static String f(String str, String str2) {
        String str3 = BuildConfig.FLAVOR;
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        String a10 = a(a9.n.m0(str, "/"));
        if (str2 != null && str2.length() != 0) {
            str3 = a1.a.m("?", a(str2));
        }
        return e2.a.i(a10, str3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0  */
    /* JADX WARN: Type inference failed for: r0v50, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r0v52, types: [x8.e, x8.g] */
    /* JADX WARN: Type inference failed for: r28v0, types: [b8.y0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.oxprobabillity.hardtack.kp g(final b8.y0 r28, java.lang.String r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.lp.g(b8.y0, java.lang.String, java.lang.String):com.oxprobabillity.hardtack.kp");
    }

    public static of h(String str, String str2, String str3, String str4, String str5, long j7, String str6, int i10) {
        String str7;
        String str8;
        long j9;
        String str9;
        List list = ck.f1539g;
        if ((i10 & 4) != 0) {
            str7 = null;
        } else {
            str7 = str3;
        }
        if ((i10 & 16) != 0) {
            str8 = "chevron.left.forwardslash.chevron.right";
        } else {
            str8 = str5;
        }
        if ((i10 & 32) != 0) {
            j9 = 0;
        } else {
            j9 = j7;
        }
        if ((i10 & 64) != 0) {
            str9 = null;
        } else {
            str9 = str6;
        }
        s8.j.f("repo", str);
        s8.j.f("branch", str2);
        s8.j.f("summary", str4);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String lowerCase = str.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        String concat = "repo:".concat(lowerCase);
        lf lfVar = lf.U;
        if (str7 == null) {
            str7 = a9.n.u0(str, '/', str);
        }
        return new of(concat, lfVar, str7, str4, str8, "https://codeload.github.com/" + str + "/zip/refs/heads/" + str2, j9, str2, a9.u.P(str, "/", "__").concat(".zip"), (String) null, (String) null, "github.com/".concat(str), str9, (String) null, 9728);
    }

    public static String i(String str) {
        if (str.length() == 0) {
            str = "application/octet-stream";
        }
        if (a9.u.R(str, "text/", false) && !a9.n.V(str, "charset", false)) {
            return str.concat("; charset=utf-8");
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r7, j8.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.oxprobabillity.hardtack.r3
            if (r0 == 0) goto L13
            r0 = r8
            com.oxprobabillity.hardtack.r3 r0 = (com.oxprobabillity.hardtack.r3) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            com.oxprobabillity.hardtack.r3 r0 = new com.oxprobabillity.hardtack.r3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.T
            i8.a r8 = i8.a.P
            int r1 = r0.V
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            java.lang.String r7 = r0.S
            za.b.H(r6)
            goto L5d
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            za.b.H(r6)
            java.util.HashMap r6 = com.oxprobabillity.hardtack.t3.e
            java.lang.Object r6 = r6.get(r7)
            com.oxprobabillity.hardtack.t3 r6 = (com.oxprobabillity.hardtack.t3) r6
            if (r6 == 0) goto L3f
            return r6
        L3f:
            com.oxprobabillity.hardtack.nb r6 = com.oxprobabillity.hardtack.nb.f1948a
            com.oxprobabillity.hardtack.ab r6 = com.oxprobabillity.hardtack.nb.j(r7)
            r1 = 0
            if (r6 == 0) goto L66
            k9.e r3 = d9.j0.f2961a
            k9.d r3 = k9.d.R
            com.oxprobabillity.hardtack.n1 r4 = new com.oxprobabillity.hardtack.n1
            r5 = 3
            r4.<init>(r6, r1, r5)
            r0.S = r7
            r0.V = r2
            java.lang.Object r6 = d9.z.z(r3, r4, r0)
            if (r6 != r8) goto L5d
            return r8
        L5d:
            r8 = r6
            com.oxprobabillity.hardtack.t3 r8 = (com.oxprobabillity.hardtack.t3) r8
            java.util.HashMap r0 = com.oxprobabillity.hardtack.t3.e
            r0.put(r7, r8)
            return r6
        L66:
            com.oxprobabillity.hardtack.bj r6 = new com.oxprobabillity.hardtack.bj
            r7 = 0
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r8 = 28
            java.lang.String r0 = "This code is no longer on the phone."
            java.lang.String r7 = com.oxprobabillity.hardtack.e9.F1(r0, r7, r1, r1, r8)
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.lp.c(java.lang.String, j8.c):java.lang.Object");
    }
}
