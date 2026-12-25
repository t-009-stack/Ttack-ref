package b9;

import b2.s;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f1059a = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f1060b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f1061c = {3, 6};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f1062d = {1, 2, 4, 5, 7, 8};

    public static final long a(long j7, long j9) {
        if (j7 != 4611686018427387903L && j7 != -4611686018427387903L) {
            if (j9 != 4611686018427387903L && j9 != -4611686018427387903L) {
                return f2.e.m(j7 + j9, -4611686018427387903L, 4611686018427387903L);
            }
            return j9;
        }
        if (-4611686018427387903L < j9 && j9 < 4611686018427387903L) {
            return j7;
        }
        if ((j9 ^ j7) >= 0) {
            return j7;
        }
        return 9223372036854759646L;
    }

    public static final long b(long j7, c cVar, c cVar2) {
        s8.j.f("sourceUnit", cVar);
        s8.j.f("targetUnit", cVar2);
        return cVar2.P.convert(j7, cVar.P);
    }

    public static final long c(long j7, c cVar) {
        long j9;
        s8.j.f("unit", cVar);
        int ordinal = cVar.ordinal();
        if (ordinal != 2) {
            if (ordinal != 3) {
                if (ordinal != 4) {
                    if (ordinal != 5) {
                        if (ordinal == 6) {
                            j9 = 86400000;
                        } else {
                            throw new IllegalStateException(("Wrong unit for millisMultiplier: " + cVar).toString());
                        }
                    } else {
                        j9 = 3600000;
                    }
                } else {
                    j9 = 60000;
                }
            } else {
                j9 = 1000;
            }
        } else {
            j9 = 1;
        }
        if (j7 == 0) {
            return 0L;
        }
        if (j7 == 1) {
            if (j9 <= 4611686018427387903L) {
                return j9;
            }
        } else if (j9 == 1) {
            if (j7 <= 4611686018427387903L) {
                return j7;
            }
        } else {
            int numberOfLeadingZeros = (128 - Long.numberOfLeadingZeros(j7)) - Long.numberOfLeadingZeros(j9);
            if (numberOfLeadingZeros < 63) {
                return j7 * j9;
            }
            if (numberOfLeadingZeros <= 63) {
                long j10 = j7 * j9;
                if (j10 <= 4611686018427387903L) {
                    return j10;
                }
            }
        }
        return 4611686018427387903L;
    }

    public static final long d(long j7) {
        long j9 = (j7 << 1) + 1;
        a.Q.getClass();
        int i10 = b.f1058a;
        return j9;
    }

    public static final void e(StringBuilder sb2, StringBuilder sb3, int i10) {
        if (i10 < 10) {
            sb2.append('0');
        }
        sb3.append(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b8, code lost:
    
        if (r8 == r23.length()) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01c0, code lost:
    
        if (r23.charAt(r8) != 'S') goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01c2, code lost:
    
        r2 = (r13 * 1000000000) + r14;
        r4 = r10;
        r13 = b9.c.S;
        r2 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01d2, code lost:
    
        switch(r13.ordinal()) {
            case 0: goto L133;
            case 1: goto L132;
            case 2: goto L131;
            case 3: goto L130;
            case 4: goto L129;
            case 5: goto L128;
            case 6: goto L127;
            default: goto L207;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01ed, code lost:
    
        r13 = 0.0864d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0216, code lost:
    
        r13 = u8.b.J(r2 * r13) * r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01f3, code lost:
    
        r13 = 0.0036d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01f9, code lost:
    
        r13 = 6.0E-5d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01ff, code lost:
    
        r13 = 1.0E-6d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0205, code lost:
    
        r13 = 1.0E-9d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x020b, code lost:
    
        r13 = 1.0E-12d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0211, code lost:
    
        r13 = 1.0E-15d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01ec, code lost:
    
        throw new java.lang.IllegalStateException(("Unknown unit: " + r13).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0104, code lost:
    
        throw new java.lang.IllegalArgumentException(com.github.luben.zstd.BuildConfig.FLAVOR);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x00f1, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d0, code lost:
    
        if (r8 >= r23.length()) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d2, code lost:
    
        r4 = r23.charAt(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d8, code lost:
    
        if ('0' > r4) goto L224;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dc, code lost:
    
        if (r4 >= ':') goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00de, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e5, code lost:
    
        if (r8 == r23.length()) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e9, code lost:
    
        if (r3 == '+') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ed, code lost:
    
        if (r3 == '-') goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ef, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f5, code lost:
    
        if (r8 == (r20 + r3)) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        r6 = r7.f1063a;
     */
    /* JADX WARN: Removed duplicated region for block: B:170:0x018d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x02b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157 A[LOOP:5: B:75:0x0155->B:76:0x0157, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0194 A[LOOP:7: B:88:0x0192->B:89:0x0194, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long f(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b9.g.f(java.lang.String):long");
    }

    public static final s g(String str, String str2, int i10, r8.c cVar) {
        char charAt = str.charAt(i10);
        if (((Boolean) cVar.g(Character.valueOf(charAt))).booleanValue()) {
            return null;
        }
        return h(str, "Expected " + str2 + ", but got '" + charAt + "' at position " + i10);
    }

    public static final s h(String str, String str2) {
        return new s(str2 + " when parsing an Instant from \"" + k(64, str) + '\"', str);
    }

    public static final int i(int i10, String str) {
        return (str.charAt(i10 + 1) - '0') + ((str.charAt(i10) - '0') * 10);
    }

    public static final long j(long j7, c cVar) {
        s8.j.f("unit", cVar);
        c cVar2 = c.Q;
        s8.j.f("sourceUnit", cVar2);
        TimeUnit timeUnit = cVar.P;
        TimeUnit timeUnit2 = cVar2.P;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) <= j7 && j7 <= convert) {
            long convert2 = timeUnit2.convert(j7, timeUnit);
            a4.a aVar = a.Q;
            long j9 = convert2 << 1;
            int i10 = b.f1058a;
            return j9;
        }
        c cVar3 = c.R;
        if (cVar.compareTo(cVar3) >= 0) {
            long signum = Long.signum(j7);
            if (j7 < -9223372036854775807L) {
                j7 = -9223372036854775807L;
            }
            return d(c(Math.abs(j7), cVar) * signum);
        }
        return d(f2.e.m(b(j7, cVar, cVar3), -4611686018427387903L, 4611686018427387903L));
    }

    public static final String k(int i10, String str) {
        if (str.length() <= i10) {
            return str.toString();
        }
        return str.subSequence(0, i10).toString() + "...";
    }
}
