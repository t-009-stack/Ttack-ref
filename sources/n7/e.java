package n7;

import a7.j;
import a7.n;
import a7.o;
import a7.p;
import java.util.ArrayList;
import java.util.Map;
import m7.h;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f6905i = {1, 10, 34, 70, 126};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f6906j = {4, 20, 48, 81};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6907k = {0, 161, 961, 2015, 2715};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f6908l = {0, 336, 1036, 1516};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f6909m = {8, 6, 4, 3, 1};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f6910n = {2, 4, 6, 8};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f6911o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f6912g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6913h = new ArrayList();

    public static void j(ArrayList arrayList, d dVar) {
        if (dVar == null) {
            return;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d dVar2 = (d) obj;
            if (dVar2.f6898a == dVar.f6898a) {
                dVar2.f6904d++;
                return;
            }
        }
        arrayList.add(dVar);
    }

    @Override // m7.h
    public final n b(int i10, e7.a aVar, Map map) {
        d l10 = l(aVar, false, i10, map);
        ArrayList arrayList = this.f6912g;
        j(arrayList, l10);
        aVar.i();
        d l11 = l(aVar, true, i10, map);
        ArrayList arrayList2 = this.f6913h;
        j(arrayList2, l11);
        aVar.i();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            d dVar = (d) obj;
            int i12 = dVar.f6904d;
            c cVar = dVar.f6903c;
            if (i12 > 1) {
                int size2 = arrayList2.size();
                int i13 = 0;
                while (i13 < size2) {
                    Object obj2 = arrayList2.get(i13);
                    i13++;
                    d dVar2 = (d) obj2;
                    int i14 = dVar2.f6904d;
                    c cVar2 = dVar2.f6903c;
                    if (i14 > 1) {
                        int i15 = ((dVar2.f6899b * 16) + dVar.f6899b) % 79;
                        int i16 = (cVar.f6900a * 9) + cVar2.f6900a;
                        if (i16 > 72) {
                            i16--;
                        }
                        if (i16 > 8) {
                            i16--;
                        }
                        if (i15 == i16) {
                            String valueOf = String.valueOf((dVar.f6898a * 4537077) + dVar2.f6898a);
                            StringBuilder sb2 = new StringBuilder(14);
                            for (int length = 13 - valueOf.length(); length > 0; length--) {
                                sb2.append('0');
                            }
                            sb2.append(valueOf);
                            int i17 = 0;
                            for (int i18 = 0; i18 < 13; i18++) {
                                int charAt = sb2.charAt(i18) - '0';
                                if ((i18 & 1) == 0) {
                                    charAt *= 3;
                                }
                                i17 += charAt;
                            }
                            int i19 = 10 - (i17 % 10);
                            if (i19 == 10) {
                                i19 = 0;
                            }
                            sb2.append(i19);
                            p[] pVarArr = cVar.f6902c;
                            p[] pVarArr2 = cVar2.f6902c;
                            n nVar = new n(sb2.toString(), null, new p[]{pVarArr[0], pVarArr[1], pVarArr2[0], pVarArr2[1]}, a7.a.f132b0);
                            nVar.b(o.f154b0, "]e0");
                            return nVar;
                        }
                    }
                }
            }
        }
        throw j.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0092, code lost:
    
        if (r2 < 4) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0094, code lost:
    
        r16 = false;
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0098, code lost:
    
        r15 = false;
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x00ae, code lost:
    
        if (r2 < 4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final n7.b k(e7.a r19, n7.c r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n7.e.k(e7.a, n7.c, boolean):n7.b");
    }

    public final d l(e7.a aVar, boolean z3, int i10, Map map) {
        try {
            c n9 = n(aVar, i10, z3, m(aVar, z3));
            if (map != null && map.get(a7.d.X) != null) {
                throw new ClassCastException();
            }
            b k10 = k(aVar, n9, true);
            b k11 = k(aVar, n9, false);
            return new d((k10.f6898a * 1597) + k11.f6898a, (k11.f6899b * 4) + k10.f6899b, n9);
        } catch (j unused) {
            return null;
        }
    }

    public final int[] m(e7.a aVar, boolean z3) {
        int[] iArr = this.f6893a;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i10 = aVar.Q;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < i10) {
            z10 = !aVar.d(i11);
            if (z3 == z10) {
                break;
            }
            i11++;
        }
        int i12 = 0;
        int i13 = i11;
        while (i11 < i10) {
            if (aVar.d(i11) != z10) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == 3) {
                    if (a.i(iArr)) {
                        return new int[]{i13, i11};
                    }
                    i13 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z10 = !z10;
            }
            i11++;
        }
        throw j.a();
    }

    public final c n(e7.a aVar, int i10, boolean z3, int[] iArr) {
        int i11;
        int i12;
        boolean d10 = aVar.d(iArr[0]);
        int i13 = iArr[0] - 1;
        while (i13 >= 0 && d10 != aVar.d(i13)) {
            i13--;
        }
        int i14 = i13 + 1;
        int i15 = iArr[0] - i14;
        int[] iArr2 = this.f6893a;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = i15;
        for (int i16 = 0; i16 < 9; i16++) {
            if (h.d(iArr2, f6911o[i16], 0.45f) < 0.2f) {
                int i17 = iArr[1];
                if (z3) {
                    int i18 = aVar.Q - 1;
                    i11 = i18 - i17;
                    i12 = i18 - i14;
                } else {
                    i11 = i17;
                    i12 = i14;
                }
                return new c(i16, i12, i11, i10, new int[]{i14, i17});
            }
        }
        throw j.a();
    }

    @Override // m7.h, a7.l
    public final void reset() {
        this.f6912g.clear();
        this.f6913h.clear();
    }
}
