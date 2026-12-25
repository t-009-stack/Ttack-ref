package r7;

import a8.u0;
import java.math.BigInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f8000a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f8001b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c, reason: collision with root package name */
    public static final BigInteger[] f8002c;

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f8002c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f8002c;
            if (i10 < bigIntegerArr2.length) {
                bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(valueOf);
                i10++;
            } else {
                return;
            }
        }
    }

    public static String a(int i10, int[] iArr) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigInteger = bigInteger.add(f8002c[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw a7.f.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:50:0x0084. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:74:0x00c8. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int b(int[] r16, int[] r17, int r18, a8.u0 r19, int r20) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.d.b(int[], int[], int, a8.u0, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        ((java.lang.StringBuilder) r10.R).append(a(r3, r0));
        r3 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(int[] r8, int r9, a8.u0 r10) {
        /*
            r0 = 15
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            r4 = r8[r1]
            if (r9 >= r4) goto L4b
            if (r2 != 0) goto L4b
            int r5 = r9 + 1
            r6 = r8[r9]
            r7 = 1
            if (r5 != r4) goto L15
            r2 = r7
        L15:
            r4 = 900(0x384, float:1.261E-42)
            if (r6 >= r4) goto L1f
            r0[r3] = r6
            int r3 = r3 + 1
        L1d:
            r9 = r5
            goto L32
        L1f:
            if (r6 == r4) goto L31
            r4 = 901(0x385, float:1.263E-42)
            if (r6 == r4) goto L31
            r4 = 927(0x39f, float:1.299E-42)
            if (r6 == r4) goto L31
            r4 = 928(0x3a0, float:1.3E-42)
            if (r6 == r4) goto L31
            switch(r6) {
                case 922: goto L31;
                case 923: goto L31;
                case 924: goto L31;
                default: goto L30;
            }
        L30:
            goto L1d
        L31:
            r2 = r7
        L32:
            int r4 = r3 % 15
            if (r4 == 0) goto L3c
            r4 = 902(0x386, float:1.264E-42)
            if (r6 == r4) goto L3c
            if (r2 == 0) goto L7
        L3c:
            if (r3 <= 0) goto L7
            java.lang.String r3 = a(r3, r0)
            java.lang.Object r4 = r10.R
            java.lang.StringBuilder r4 = (java.lang.StringBuilder) r4
            r4.append(r3)
            r3 = r1
            goto L7
        L4b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: r7.d.c(int[], int, a8.u0):int");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0036. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0039. Please report as an issue. */
    public static int d(int[] iArr, int i10, u0 u0Var) {
        int i11 = (iArr[0] - i10) * 2;
        int[] iArr2 = new int[i11];
        int[] iArr3 = new int[i11];
        boolean z3 = false;
        int i12 = 0;
        int i13 = 1;
        while (i10 < iArr[0] && !z3) {
            int i14 = i10 + 1;
            int i15 = iArr[i10];
            if (i15 < 900) {
                iArr2[i12] = i15 / 30;
                iArr2[i12 + 1] = i15 % 30;
                i12 += 2;
            } else if (i15 != 913) {
                if (i15 != 927) {
                    if (i15 != 928) {
                        switch (i15) {
                            case 900:
                                iArr2[i12] = 900;
                                i12++;
                                break;
                            case 901:
                            case 902:
                                break;
                            default:
                                switch (i15) {
                                }
                        }
                    }
                    z3 = true;
                } else {
                    i13 = b(iArr2, iArr3, i12, u0Var, i13);
                    i10 += 2;
                    u0Var.e(iArr[i14]);
                    int i16 = iArr[0];
                    if (i10 <= i16) {
                        int i17 = (i16 - i10) * 2;
                        iArr2 = new int[i17];
                        iArr3 = new int[i17];
                        i12 = 0;
                    } else {
                        throw a7.f.a();
                    }
                }
            } else {
                iArr2[i12] = 913;
                i10 += 2;
                iArr3[i12] = iArr[i14];
                i12++;
            }
            i10 = i14;
        }
        b(iArr2, iArr3, i12, u0Var, i13);
        return i10;
    }
}
