package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c8 {

    /* renamed from: a, reason: collision with root package name */
    public static final a9.l f1511a = new a9.l("^\\s*(?:\\d+[.)]|[-*•])\\s+|\\[\\d+(?:,\\s*\\d+)*]");

    public static Integer a(CharSequence charSequence) {
        HashSet hashSet = new HashSet();
        int i10 = 0;
        while (true) {
            int e02 = a9.n.e0(charSequence, '\n', i10, 4);
            if (e02 < 0) {
                return null;
            }
            String obj = charSequence.subSequence(i10, e02).toString();
            a9.l lVar = f1511a;
            lVar.getClass();
            s8.j.f("input", obj);
            String replaceAll = ((Pattern) lVar.Q).matcher(obj).replaceAll(BuildConfig.FLAVOR);
            s8.j.e("replaceAll(...)", replaceAll);
            String lowerCase = a9.n.z0(replaceAll, ' ', '.').toLowerCase(Locale.ROOT);
            s8.j.e("toLowerCase(...)", lowerCase);
            if (lowerCase.length() > 15 && !hashSet.add(lowerCase)) {
                return Integer.valueOf(i10);
            }
            i10 = e02 + 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer b(java.lang.CharSequence r8) {
        /*
            x8.d r0 = new x8.d
            int r1 = r8.length()
            int r1 = r1 / 3
            r2 = 200(0xc8, float:2.8E-43)
            int r1 = java.lang.Math.min(r2, r1)
            r2 = 12
            r3 = 1
            r0.<init>(r2, r1, r3)
            java.util.Iterator r0 = r0.iterator()
        L18:
            r1 = r0
            x8.c r1 = (x8.c) r1
            boolean r2 = r1.R
            if (r2 == 0) goto L8f
            java.lang.Object r1 = r1.next()
            r2 = r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r4 = r8.length()
            x8.d r5 = new x8.d
            int r6 = r2 * 2
            r5.<init>(r3, r6, r3)
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L43
            r6 = r5
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L43
            goto L60
        L43:
            java.util.Iterator r5 = r5.iterator()
        L47:
            r6 = r5
            x8.c r6 = (x8.c) r6
            boolean r7 = r6.R
            if (r7 == 0) goto L60
            int r6 = r6.nextInt()
            int r6 = r4 - r6
            char r7 = r8.charAt(r6)
            int r6 = r6 - r2
            char r6 = r8.charAt(r6)
            if (r7 != r6) goto L18
            goto L47
        L60:
            x8.d r5 = new x8.d
            r5.<init>(r3, r2, r3)
            boolean r2 = r5 instanceof java.util.Collection
            if (r2 == 0) goto L73
            r2 = r5
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L73
            goto L18
        L73:
            java.util.Iterator r2 = r5.iterator()
        L77:
            r5 = r2
            x8.c r5 = (x8.c) r5
            boolean r6 = r5.R
            if (r6 == 0) goto L18
            int r5 = r5.nextInt()
            int r5 = r4 - r5
            char r5 = r8.charAt(r5)
            boolean r5 = java.lang.Character.isLetter(r5)
            if (r5 == 0) goto L77
            goto L90
        L8f:
            r1 = 0
        L90:
            java.lang.Integer r1 = (java.lang.Integer) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.c8.b(java.lang.CharSequence):java.lang.Integer");
    }
}
