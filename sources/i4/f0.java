package i4;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0.a f4721a;

    /* renamed from: b, reason: collision with root package name */
    public static final l0.a f4722b;

    /* renamed from: c, reason: collision with root package name */
    public static final l0.a f4723c;

    /* renamed from: d, reason: collision with root package name */
    public static final l0.a f4724d;
    public static final l0.a e;

    static {
        int i10 = 25;
        f4721a = new l0.a(i10, new a0(8), new z(22));
        f4722b = new l0.a(i10, new a0(9), new z(23));
        f4723c = new l0.a(i10, new a0(10), new z(24));
        f4724d = new l0.a(i10, new a0(11), new z(25));
        e = new l0.a(i10, new a0(12), new z(26));
    }

    public static a a(String str, p0 p0Var, long j7, u4.c cVar, m4.o oVar, int i10, int i11) {
        d8.v vVar = d8.v.P;
        return new a(new q4.c(str, p0Var, vVar, vVar, oVar, cVar), i10, 1, j7);
    }

    public static final long b(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            o4.a.a("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        long j7 = (i11 & 4294967295L) | (i10 << 32);
        int i12 = o0.f4777c;
        return j7;
    }

    public static final long c(long j7, int i10) {
        int i11;
        int i12 = o0.f4777c;
        int i13 = (int) (j7 >> 32);
        int i14 = 0;
        if (i13 < 0) {
            i11 = 0;
        } else {
            i11 = i13;
        }
        if (i11 > i10) {
            i11 = i10;
        }
        int i15 = (int) (4294967295L & j7);
        if (i15 >= 0) {
            i14 = i15;
        }
        if (i14 <= i10) {
            i10 = i14;
        }
        if (i11 == i13 && i10 == i15) {
            return j7;
        }
        return b(i11, i10);
    }

    public static final int d(List list, int i10) {
        int i11;
        char c10;
        int i12 = ((r) d8.o.o0(list)).f4793c;
        if (i10 > ((r) d8.o.o0(list)).f4793c) {
            o4.a.a("Index " + i10 + " should be less or equal than last line's end " + i12);
        }
        int size = list.size() - 1;
        int i13 = 0;
        while (true) {
            if (i13 <= size) {
                i11 = (i13 + size) >>> 1;
                r rVar = (r) list.get(i11);
                if (rVar.f4792b > i10) {
                    c10 = 1;
                } else if (rVar.f4793c <= i10) {
                    c10 = 65535;
                } else {
                    c10 = 0;
                }
                if (c10 < 0) {
                    i13 = i11 + 1;
                } else {
                    if (c10 <= 0) {
                        break;
                    }
                    size = i11 - 1;
                }
            } else {
                i11 = -(i13 + 1);
                break;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            return i11;
        }
        StringBuilder l10 = e2.a.l(i11, "Found paragraph index ", " should be in range [0, ");
        l10.append(list.size());
        l10.append(").\nDebug info: index=");
        l10.append(i10);
        l10.append(", paragraphs=[");
        l10.append(w4.a.a(list, null, new h2.z(20), 31));
        l10.append(']');
        o4.a.a(l10.toString());
        return i11;
    }

    public static final int e(List list, int i10) {
        char c10;
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            r rVar = (r) list.get(i12);
            if (rVar.f4794d > i10) {
                c10 = 1;
            } else if (rVar.e <= i10) {
                c10 = 65535;
            } else {
                c10 = 0;
            }
            if (c10 < 0) {
                i11 = i12 + 1;
            } else if (c10 > 0) {
                size = i12 - 1;
            } else {
                return i12;
            }
        }
        return -(i11 + 1);
    }

    public static final int f(ArrayList arrayList, float f10) {
        char c10;
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((r) d8.o.o0(arrayList)).f4796g) {
            return z.c.v(arrayList);
        }
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            r rVar = (r) arrayList.get(i11);
            if (rVar.f4795f > f10) {
                c10 = 1;
            } else if (rVar.f4796g <= f10) {
                c10 = 65535;
            } else {
                c10 = 0;
            }
            if (c10 < 0) {
                i10 = i11 + 1;
            } else if (c10 > 0) {
                size = i11 - 1;
            } else {
                return i11;
            }
        }
        return -(i10 + 1);
    }

    public static final void g(ArrayList arrayList, long j7, r8.c cVar) {
        int size = arrayList.size();
        for (int d10 = d(arrayList, o0.f(j7)); d10 < size; d10++) {
            r rVar = (r) arrayList.get(d10);
            if (rVar.f4792b < o0.e(j7)) {
                if (rVar.f4792b != rVar.f4793c) {
                    cVar.g(rVar);
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final i4.p0 h(i4.p0 r30, u4.m r31) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.f0.h(i4.p0, u4.m):i4.p0");
    }
}
