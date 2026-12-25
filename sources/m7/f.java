package m7;

import a7.n;
import a7.o;
import a7.p;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends h {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6641b = {6, 8, 10, 12, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f6642c = {1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f6643d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};
    public static final int[][] e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a, reason: collision with root package name */
    public int f6644a = -1;

    public static int g(int[] iArr) {
        float f10 = 0.38f;
        int i10 = -1;
        for (int i11 = 0; i11 < 20; i11++) {
            float d10 = h.d(iArr, e[i11], 0.5f);
            if (d10 < f10) {
                i10 = i11;
                f10 = d10;
            } else if (d10 == f10) {
                i10 = -1;
            }
        }
        if (i10 >= 0) {
            return i10 % 10;
        }
        throw a7.j.a();
    }

    public static int[] h(int i10, e7.a aVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i11 = aVar.Q;
        int i12 = i10;
        boolean z3 = false;
        int i13 = 0;
        while (i10 < i11) {
            if (aVar.d(i10) != z3) {
                iArr2[i13] = iArr2[i13] + 1;
            } else {
                if (i13 == length - 1) {
                    if (h.d(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i14 = i13 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i13] = 0;
                    i13--;
                } else {
                    i13++;
                }
                iArr2[i13] = 1;
                z3 = !z3;
            }
            i10++;
        }
        throw a7.j.a();
    }

    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        int[] h6;
        int[] iArr;
        boolean z3;
        int i11 = aVar.Q;
        int e10 = aVar.e(0);
        if (e10 != i11) {
            int[] h10 = h(e10, aVar, f6642c);
            int i12 = h10[1];
            int i13 = h10[0];
            this.f6644a = (i12 - i13) / 4;
            i(aVar, i13);
            int[][] iArr2 = f6643d;
            aVar.i();
            try {
                int i14 = aVar.Q;
                int e11 = aVar.e(0);
                if (e11 != i14) {
                    try {
                        h6 = h(e11, aVar, iArr2[0]);
                    } catch (a7.j unused) {
                        h6 = h(e11, aVar, iArr2[1]);
                    }
                    i(aVar, h6[0]);
                    int i15 = h6[0];
                    int i16 = aVar.Q;
                    h6[0] = i16 - h6[1];
                    h6[1] = i16 - i15;
                    aVar.i();
                    StringBuilder sb2 = new StringBuilder(20);
                    int i17 = h10[1];
                    int i18 = h6[0];
                    int[] iArr3 = new int[10];
                    int[] iArr4 = new int[5];
                    int[] iArr5 = new int[5];
                    while (i17 < i18) {
                        h.e(i17, aVar, iArr3);
                        for (int i19 = 0; i19 < 5; i19++) {
                            int i20 = i19 * 2;
                            iArr4[i19] = iArr3[i20];
                            iArr5[i19] = iArr3[i20 + 1];
                        }
                        sb2.append((char) (g(iArr4) + 48));
                        sb2.append((char) (g(iArr5) + 48));
                        for (int i21 = 0; i21 < 10; i21++) {
                            i17 += iArr3[i21];
                        }
                    }
                    String sb3 = sb2.toString();
                    if (map != null) {
                        iArr = (int[]) map.get(a7.d.T);
                    } else {
                        iArr = null;
                    }
                    if (iArr == null) {
                        iArr = f6641b;
                    }
                    int length = sb3.length();
                    int length2 = iArr.length;
                    int i22 = 0;
                    int i23 = 0;
                    while (true) {
                        if (i22 < length2) {
                            int i24 = iArr[i22];
                            if (length == i24) {
                                z3 = true;
                                break;
                            }
                            if (i24 > i23) {
                                i23 = i24;
                            }
                            i22++;
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    if (!z3 && length > i23) {
                        z3 = true;
                    }
                    if (z3) {
                        float f10 = i10;
                        n nVar = new n(sb3, null, new p[]{new p(h10[1], f10), new p(h6[0], f10)}, a7.a.X);
                        nVar.b(o.f154b0, "]I0");
                        return nVar;
                    }
                    throw a7.f.a();
                }
                throw a7.j.a();
            } catch (Throwable th) {
                aVar.i();
                throw th;
            }
        }
        throw a7.j.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(e7.a r2, int r3) {
        /*
            r1 = this;
            int r1 = r1.f6644a
            int r1 = r1 * 10
            int r1 = java.lang.Math.min(r1, r3)
            int r3 = r3 + (-1)
        La:
            if (r1 <= 0) goto L1a
            if (r3 < 0) goto L1a
            boolean r0 = r2.d(r3)
            if (r0 == 0) goto L15
            goto L1a
        L15:
            int r1 = r1 + (-1)
            int r3 = r3 + (-1)
            goto La
        L1a:
            if (r1 != 0) goto L1d
            return
        L1d:
            a7.j r1 = a7.j.a()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m7.f.i(e7.a, int):void");
    }
}
