package w2;

import java.util.HashMap;
import k2.e0;
import k2.f0;
import y0.h0;
import y0.i0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f9169a;

    /* renamed from: b, reason: collision with root package name */
    public Object f9170b;

    /* renamed from: c, reason: collision with root package name */
    public y0.c0 f9171c;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9177j;

    /* renamed from: k, reason: collision with root package name */
    public int f9178k;

    /* renamed from: d, reason: collision with root package name */
    public int f9172d = -1;
    public final h0 e = f2.e.o();

    /* renamed from: f, reason: collision with root package name */
    public final h0 f9173f = new h0();

    /* renamed from: g, reason: collision with root package name */
    public final i0 f9174g = new i0();

    /* renamed from: h, reason: collision with root package name */
    public final m2.e f9175h = new m2.e(new f0[16]);

    /* renamed from: i, reason: collision with root package name */
    public final k2.q f9176i = new k2.q(1, this);

    /* renamed from: l, reason: collision with root package name */
    public final h0 f9179l = f2.e.o();

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f9180m = new HashMap();

    public t(r8.c cVar) {
        this.f9169a = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        if (((w2.z) r11).f(2) == false) goto L137;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:298:0x052b  */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.util.Set r46) {
        /*
            Method dump skipped, instructions count: 1635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.t.a(java.util.Set):boolean");
    }

    public final void b(Object obj, int i10, Object obj2, y0.c0 c0Var) {
        int i11;
        if (this.f9178k <= 0) {
            int c10 = c0Var.c(obj);
            if (c10 < 0) {
                c10 = ~c10;
                i11 = -1;
            } else {
                i11 = c0Var.f9556c[c10];
            }
            c0Var.f9555b[c10] = obj;
            c0Var.f9556c[c10] = i10;
            if ((obj instanceof f0) && i11 != i10) {
                e0 i12 = ((f0) obj).i();
                this.f9180m.put(obj, i12.f5552f);
                y0.c0 c0Var2 = i12.e;
                h0 h0Var = this.f9179l;
                f2.e.N(h0Var, obj);
                Object[] objArr = c0Var2.f9555b;
                long[] jArr = c0Var2.f9554a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j7 = jArr[i13];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i14 = 8 - ((~(i13 - length)) >>> 31);
                            for (int i15 = 0; i15 < i14; i15++) {
                                if ((j7 & 255) < 128) {
                                    y yVar = (y) objArr[(i13 << 3) + i15];
                                    if (yVar instanceof z) {
                                        ((z) yVar).g(2);
                                    }
                                    f2.e.g(h0Var, yVar, obj);
                                }
                                j7 >>= 8;
                            }
                            if (i14 != 8) {
                                break;
                            }
                        }
                        if (i13 == length) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
            if (i11 == -1) {
                if (obj instanceof z) {
                    ((z) obj).g(2);
                }
                f2.e.g(this.e, obj, obj2);
            }
        }
    }

    public final void c(Object obj, Object obj2) {
        h0 h0Var = this.e;
        f2.e.M(h0Var, obj2, obj);
        if ((obj2 instanceof f0) && !h0Var.c(obj2)) {
            f2.e.N(this.f9179l, obj2);
            this.f9180m.remove(obj2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.t.d():void");
    }
}
