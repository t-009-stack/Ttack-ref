package k2;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w1 extends j8.i implements r8.f {
    public List T;
    public List U;
    public List V;
    public y0.i0 W;
    public y0.i0 X;
    public y0.i0 Y;
    public Set Z;

    /* renamed from: a0, reason: collision with root package name */
    public y0.i0 f5687a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f5688b0;

    /* renamed from: c0, reason: collision with root package name */
    public /* synthetic */ e f5689c0;

    /* renamed from: d0, reason: collision with root package name */
    public final /* synthetic */ x1 f5690d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, h8.c cVar) {
        super(3, cVar);
        this.f5690d0 = x1Var;
    }

    public static final void r(x1 x1Var, List list, List list2, List list3, y0.i0 i0Var, y0.i0 i0Var2, y0.i0 i0Var3, y0.i0 i0Var4) {
        char c10;
        long j7;
        long j9;
        synchronized (x1Var.f5696c) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i10 = 0; i10 < size; i10++) {
                    z zVar = (z) list3.get(i10);
                    zVar.a();
                    x1Var.L(zVar);
                }
                list3.clear();
                Object[] objArr = i0Var.f9577b;
                long[] jArr = i0Var.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    j7 = 255;
                    while (true) {
                        long j10 = jArr[i11];
                        c10 = 7;
                        j9 = -9187201950435737472L;
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((j10 & 255) < 128) {
                                    z zVar2 = (z) objArr[(i11 << 3) + i13];
                                    zVar2.a();
                                    x1Var.L(zVar2);
                                }
                                j10 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                } else {
                    c10 = 7;
                    j7 = 255;
                    j9 = -9187201950435737472L;
                }
                i0Var.b();
                Object[] objArr2 = i0Var2.f9577b;
                long[] jArr2 = i0Var2.f9576a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i14 = 0;
                    while (true) {
                        long j11 = jArr2[i14];
                        if ((((~j11) << c10) & j11 & j9) != j9) {
                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                            for (int i16 = 0; i16 < i15; i16++) {
                                if ((j11 & j7) < 128) {
                                    ((z) objArr2[(i14 << 3) + i16]).g();
                                }
                                j11 >>= 8;
                            }
                            if (i15 != 8) {
                                break;
                            }
                        }
                        if (i14 == length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
                i0Var2.b();
                i0Var3.b();
                Object[] objArr3 = i0Var4.f9577b;
                long[] jArr3 = i0Var4.f9576a;
                int length3 = jArr3.length - 2;
                if (length3 >= 0) {
                    int i17 = 0;
                    while (true) {
                        long j12 = jArr3[i17];
                        if ((((~j12) << c10) & j12 & j9) != j9) {
                            int i18 = 8 - ((~(i17 - length3)) >>> 31);
                            for (int i19 = 0; i19 < i18; i19++) {
                                if ((j12 & j7) < 128) {
                                    z zVar3 = (z) objArr3[(i17 << 3) + i19];
                                    zVar3.a();
                                    x1Var.L(zVar3);
                                }
                                j12 >>= 8;
                            }
                            if (i18 != 8) {
                                break;
                            }
                        }
                        if (i17 == length3) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                }
                i0Var4.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void s(List list, x1 x1Var) {
        list.clear();
        synchronized (x1Var.f5696c) {
            try {
                ArrayList arrayList = x1Var.f5703k;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.add((y0) arrayList.get(i10));
                }
                x1Var.f5703k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        w1 w1Var = new w1(this.f5690d0, (h8.c) obj3);
        w1Var.f5689c0 = (e) obj2;
        w1Var.o(c8.a0.f1343a);
        return i8.a.P;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0126 -> B:6:0x012e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01db -> B:20:0x0094). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.w1.o(java.lang.Object):java.lang.Object");
    }
}
