package y7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static volatile r8.e f10029a = new i4.a0(27);

    /* renamed from: b, reason: collision with root package name */
    public static final double[][] f10030b = {new double[]{49.8d, -11.0d, 49.8d, 1.0d, 51.05d, 1.6d, 52.5d, 2.5d, 61.2d, 0.5d, 61.2d, -11.0d}, new double[]{49.1d, -2.8d, 49.1d, -1.95d, 49.8d, -1.95d, 49.8d, -2.8d}, new double[]{35.7d, 14.1d, 35.7d, 14.7d, 36.15d, 14.7d, 36.15d, 14.1d}, new double[]{34.4d, 32.1d, 34.4d, 34.7d, 35.8d, 34.7d, 35.8d, 32.1d}, new double[]{25.1d, 61.6d, 29.4d, 60.9d, 29.8d, 66.3d, 31.8d, 68.9d, 34.0d, 69.9d, 36.7d, 71.6d, 37.1d, 74.6d, 35.5d, 78.0d, 32.6d, 79.4d, 30.3d, 81.4d, 28.0d, 86.0d, 27.8d, 88.8d, 28.2d, 91.6d, 29.4d, 95.5d, 28.2d, 97.3d, 25.5d, 94.8d, 23.9d, 93.6d, 21.1d, 92.4d, 20.5d, 92.4d, 14.0d, 94.5d, 6.0d, 94.5d, 5.0d, 80.0d, -1.0d, 74.0d, -1.0d, 72.0d, 15.0d, 71.0d}, new double[]{5.8d, 97.5d, 10.0d, 98.6d, 13.8d, 99.1d, 16.4d, 98.5d, 18.0d, 97.4d, 20.4d, 100.1d, 19.5d, 101.2d, 17.6d, 101.0d, 17.93d, 102.55d, 17.87d, 102.75d, 18.4d, 103.4d, 17.4d, 104.8d, 15.3d, 105.6d, 14.4d, 105.2d, 14.3d, 103.0d, 13.6d, 102.4d, 11.6d, 102.9d, 6.5d, 104.0d, 5.0d, 100.0d}, new double[]{6.4d, 99.5d, 6.3d, 102.2d, 5.0d, 109.0d, 7.6d, 117.0d, 4.5d, 119.5d, 3.5d, 126.5d, 3.0d, 132.0d, -1.5d, 141.0d, -1.0d, 156.0d, -12.0d, 156.0d, -11.5d, 95.0d, 6.2d, 94.8d}, new double[]{-9.0d, 110.0d, -9.0d, 145.0d, -11.0d, 155.0d, -30.0d, 155.0d, -48.0d, 180.0d, -48.0d, 110.0d}, new double[]{-12.0d, 156.0d, -4.0d, 154.0d, 2.0d, 172.0d, 2.0d, 180.0d, -48.0d, 180.0d, -30.0d, 155.0d}, new double[]{-24.0d, -180.0d, -24.0d, -172.5d, -12.0d, -170.5d, -12.0d, -180.0d}, new double[]{24.0d, 122.9d, 24.0d, 131.0d, 30.0d, 128.6d, 33.0d, 128.0d, 34.8d, 129.1d, 37.0d, 133.0d, 41.4d, 138.5d, 45.7d, 141.0d, 45.7d, 146.0d, 34.0d, 142.0d, 26.0d, 143.0d}, new double[]{22.13d, 113.52d, 22.13d, 114.5d, 22.52d, 114.4d, 22.52d, 113.9d, 22.22d, 113.53d}, new double[]{4.6d, 35.9d, 3.5d, 39.0d, 4.2d, 41.9d, -1.7d, 41.6d, -11.0d, 41.5d, -27.0d, 36.0d, -36.0d, 28.0d, -36.0d, 17.0d, -17.2d, 11.5d, -17.4d, 14.0d, -17.8d, 21.4d, -13.0d, 22.0d, -13.0d, 24.0d, -11.0d, 24.3d, -12.4d, 27.0d, -13.4d, 29.0d, -12.3d, 29.8d, -9.5d, 28.6d, -8.3d, 28.9d, -8.2d, 30.8d, -4.4d, 29.4d, -2.8d, 30.8d, -1.1d, 30.4d, -1.3d, 29.6d, 1.2d, 30.2d, 3.6d, 30.9d, 4.0d, 34.0d}, new double[]{-21.0d, 57.0d, -21.0d, 64.0d, -4.0d, 57.0d, -4.0d, 55.0d, -10.0d, 46.0d}, new double[]{1.2d, -59.9d, 5.2d, -61.3d, 8.6d, -60.0d, 6.0d, -53.9d, 2.3d, -54.6d, 1.8d, -57.0d}, new double[]{10.0d, -61.95d, 10.0d, -60.4d, 14.2d, -59.3d, 14.2d, -61.3d}, new double[]{15.15d, -61.55d, 15.15d, -61.2d, 15.7d, -61.2d, 15.7d, -61.55d}, new double[]{16.6d, -62.95d, 16.6d, -61.6d, 18.8d, -62.9d, 18.8d, -65.1d, 17.6d, -65.1d, 17.6d, -62.95d}, new double[]{17.6d, -78.5d, 17.6d, -76.1d, 18.6d, -76.1d, 18.6d, -78.5d}, new double[]{20.8d, -79.5d, 20.8d, -71.0d, 27.3d, -76.5d, 27.3d, -79.3d, 24.0d, -79.3d}, new double[]{19.1d, -81.5d, 19.1d, -79.6d, 19.9d, -79.6d, 19.9d, -81.5d}, new double[]{32.2d, -65.0d, 32.2d, -64.6d, 32.5d, -64.6d, 32.5d, -65.0d}, new double[]{-53.0d, -62.0d, -53.0d, -57.0d, -50.8d, -57.0d, -50.8d, -62.0d}};

    public static String a(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char charAt = str.charAt(i10);
            char[] cArr = q2.f10154j;
            if (d8.l.P(cArr, charAt)) {
                List q02 = a9.n.q0(str, Arrays.copyOf(cArr, cArr.length), 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : q02) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                return d8.o.n0(arrayList, " / ", null, null, null, 62);
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        if (r0 != 4) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float b(y7.z1 r6, y7.d3 r7, int r8, int r9, boolean r10) {
        /*
            java.lang.String r0 = "p"
            s8.j.f(r0, r7)
            byte[] r0 = r6.f10295j
            r0 = r0[r8]
            if (r0 > r9) goto L9a
            int r9 = r6.c(r8)
            float[] r6 = r6.f10294i
            r6 = r6[r8]
            float r8 = r7.a(r0, r9, r10)
            r10 = 0
            int r10 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r10 > 0) goto L1e
            goto L9a
        L1e:
            y7.c3 r7 = r7.f9988a
            int r7 = r7.ordinal()
            r10 = 1066024305(0x3f8a3d71, float:1.08)
            r1 = 3
            r2 = 10
            r3 = 2
            r4 = 1
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r7 == 0) goto L6c
            if (r7 == r4) goto L51
            if (r7 != r3) goto L4b
            r7 = r9 & 2048(0x800, float:2.87E-42)
            if (r7 == 0) goto L3c
            r10 = 1086324736(0x40c00000, float:6.0)
            goto L93
        L3c:
            r7 = 8
            if (r0 != r7) goto L44
            r10 = 1070386381(0x3fcccccd, float:1.6)
            goto L93
        L44:
            if (r0 != r2) goto L49
            r10 = 1082130432(0x40800000, float:4.0)
            goto L93
        L49:
            r10 = r5
            goto L93
        L4b:
            c8.f r6 = new c8.f
            r6.<init>()
            throw r6
        L51:
            if (r0 == r4) goto L61
            if (r0 == r3) goto L5e
            if (r0 == r1) goto L5b
            r7 = 4
            if (r0 == r7) goto L93
            goto L49
        L5b:
            r10 = 1067450368(0x3fa00000, float:1.25)
            goto L93
        L5e:
            r10 = 1069547520(0x3fc00000, float:1.5)
            goto L93
        L61:
            r7 = r9 & 256(0x100, float:3.59E-43)
            if (r7 == 0) goto L69
            r10 = 1072064102(0x3fe66666, float:1.8)
            goto L93
        L69:
            r10 = 1077936128(0x40400000, float:3.0)
            goto L93
        L6c:
            if (r0 == r4) goto L89
            if (r0 == r3) goto L85
            if (r0 == r1) goto L93
            if (r0 == r2) goto L7d
            r7 = 15
            if (r0 == r7) goto L79
            goto L49
        L79:
            r10 = 1066192077(0x3f8ccccd, float:1.1)
            goto L93
        L7d:
            r7 = r9 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L49
            r10 = 1065772646(0x3f866666, float:1.05)
            goto L93
        L85:
            r10 = 1066611507(0x3f933333, float:1.15)
            goto L93
        L89:
            r7 = r9 & 64
            if (r7 == 0) goto L91
            r10 = 1068708659(0x3fb33333, float:1.4)
            goto L93
        L91:
            r10 = 1073741824(0x40000000, float:2.0)
        L93:
            r7 = 1080452710(0x40666666, float:3.6)
            float r6 = r6 * r7
            float r6 = r6 / r8
            float r6 = r6 * r10
            return r6
        L9a:
            r6 = 2139095040(0x7f800000, float:Infinity)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.j.b(y7.z1, y7.d3, int, int, boolean):float");
    }

    public static List c(r rVar, int i10) {
        s8.j.f("b", rVar);
        int i11 = (1 << i10) - 1;
        double d10 = rVar.f10161a;
        double d11 = rVar.f10163c;
        if (d10 <= d11) {
            return z.c.J(d(i10, rVar, i11, d10, d11));
        }
        s2 d12 = d(i10, rVar, i11, d10, 180.0d);
        s2 d13 = d(i10, rVar, i11, -180.0d, rVar.f10163c);
        if (d12.f10195b <= d13.f10196c && d13.f10195b <= d12.f10196c) {
            return z.c.J(new s2(i10, 0, i11, d12.f10197d, d12.e));
        }
        return z.c.K(d12, d13);
    }

    public static final s2 d(int i10, r rVar, int i11, double d10, double d11) {
        int min = Math.min(i11, Math.max(0, (int) Math.floor(l(d10, i10))));
        int min2 = Math.min(i11, Math.max(0, (int) Math.floor(m(rVar.f10164d, i10))));
        return new s2(i10, min, Math.max(min, Math.min(i11, Math.max(0, (int) Math.floor(l(d11, i10) - 1.0E-9d)))), min2, Math.max(min2, Math.min(i11, Math.max(0, (int) Math.floor(m(rVar.f10162b, i10) - 1.0E-9d)))));
    }

    public static final double e(double d10, double d11) {
        return Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static final float f(float f10, float f11) {
        double d10 = f10;
        double d11 = f11;
        return (float) Math.sqrt((d11 * d11) + (d10 * d10));
    }

    public static final Object g(int i10, r8.c cVar, j8.c cVar2) {
        Object f10 = d9.z.f(new h9.e(i10, (h8.c) null, cVar), cVar2);
        if (f10 == i8.a.P) {
            return f10;
        }
        return c8.a0.f1343a;
    }

    public static final double h(double d10) {
        double d11;
        int i10;
        if (!Double.isNaN(d10) && !Double.isInfinite(d10)) {
            if (d10 > 0.0d) {
                d11 = Math.floor(d10);
            } else {
                d11 = Math.ceil(d10);
            }
        } else {
            d11 = d10;
        }
        if (Math.abs(d10 - d11) >= 0.5d) {
            if (d10 < 0.0d) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            return d11 + i10;
        }
        return d11;
    }

    public static final float i(float f10) {
        float f11;
        int i10;
        double ceil;
        if (!Float.isNaN(f10) && !Float.isInfinite(f10)) {
            if (f10 > 0.0f) {
                ceil = Math.floor(f10);
            } else {
                ceil = Math.ceil(f10);
            }
            f11 = (float) ceil;
        } else {
            f11 = f10;
        }
        if (Math.abs(f10 - f11) >= 0.5f) {
            if (f10 < 0.0f) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            return f11 + i10;
        }
        return f11;
    }

    public static final boolean j(byte[] bArr, int i10, int i11, byte[] bArr2) {
        s8.j.f("data", bArr);
        s8.j.f("text", bArr2);
        if (i11 - i10 != bArr2.length) {
            return false;
        }
        int length = bArr2.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (bArr[i10 + i12] != bArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    public static double k(double d10, int i10) {
        return (Math.cos((d10 * 3.141592653589793d) / 180) * 4.0075016686E7d) / (1 << i10);
    }

    public static double l(double d10, int i10) {
        return ((d10 + 180) / 360) * (1 << i10);
    }

    public static double m(double d10, int i10) {
        return ((1 - (u8.b.b(Math.tan((Math.min(85.05112877980659d, Math.max(-85.05112877980659d, d10)) * 3.141592653589793d) / 180)) / 3.141592653589793d)) / 2) * (1 << i10);
    }

    public static final byte[][] n(String... strArr) {
        s8.j.f("names", strArr);
        int length = strArr.length;
        byte[][] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            byte[] bytes = strArr[i10].getBytes(a9.b.f263a);
            s8.j.e("getBytes(...)", bytes);
            bArr[i10] = bytes;
        }
        return bArr;
    }

    public static final String o(String str, String... strArr) {
        s8.j.f("key", str);
        return (String) f10029a.e(str, d8.l.M(strArr));
    }
}
