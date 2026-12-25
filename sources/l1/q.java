package l1;

import java.util.List;
import n1.g0;
import v3.b1;
import v3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6055a;

    /* renamed from: b, reason: collision with root package name */
    public final List f6056b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6057c;

    /* renamed from: d, reason: collision with root package name */
    public final y2.d f6058d;
    public final y2.i e;

    /* renamed from: f, reason: collision with root package name */
    public final u4.m f6059f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6060g;

    /* renamed from: h, reason: collision with root package name */
    public final int f6061h;

    /* renamed from: i, reason: collision with root package name */
    public final long f6062i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f6063j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f6064k;

    /* renamed from: l, reason: collision with root package name */
    public final n1.w f6065l;

    /* renamed from: m, reason: collision with root package name */
    public int f6066m;

    /* renamed from: n, reason: collision with root package name */
    public final int f6067n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6068o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6069p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f6070q;

    /* renamed from: r, reason: collision with root package name */
    public int f6071r = Integer.MIN_VALUE;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f6072s;

    public q(int i10, List list, boolean z3, y2.d dVar, y2.i iVar, u4.m mVar, boolean z10, int i11, int i12, int i13, long j7, Object obj, Object obj2, n1.w wVar, long j9) {
        int i14;
        int i15;
        this.f6055a = i10;
        this.f6056b = list;
        this.f6057c = z3;
        this.f6058d = dVar;
        this.e = iVar;
        this.f6059f = mVar;
        this.f6060g = z10;
        this.f6061h = i13;
        this.f6062i = j7;
        this.f6063j = obj;
        this.f6064k = obj2;
        this.f6065l = wVar;
        int size = list.size();
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            c1 c1Var = (c1) list.get(i18);
            boolean z11 = this.f6057c;
            if (z11) {
                i14 = c1Var.Q;
            } else {
                i14 = c1Var.P;
            }
            i16 += i14;
            if (!z11) {
                i15 = c1Var.Q;
            } else {
                i15 = c1Var.P;
            }
            i17 = Math.max(i17, i15);
        }
        this.f6067n = i16;
        int i19 = i16 + this.f6061h;
        this.f6068o = i19 >= 0 ? i19 : 0;
        this.f6069p = i17;
        this.f6072s = new int[this.f6056b.size() * 2];
    }

    public final void a(b1 b1Var) {
        int i10;
        long j7;
        long j9;
        int i11;
        if (this.f6071r == Integer.MIN_VALUE) {
            i1.b.a("position() should be called first");
        }
        List list = this.f6056b;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            c1 c1Var = (c1) list.get(i12);
            boolean z3 = this.f6057c;
            if (z3) {
                int i13 = c1Var.Q;
            } else {
                int i14 = c1Var.P;
            }
            long h6 = h(i12);
            this.f6065l.a(i12, this.f6063j);
            if (this.f6060g) {
                if (z3) {
                    int i15 = (int) (h6 >> 32);
                    int i16 = this.f6071r - ((int) (h6 & 4294967295L));
                    if (z3) {
                        i11 = c1Var.Q;
                    } else {
                        i11 = c1Var.P;
                    }
                    j7 = i15 << 32;
                    j9 = i16 - i11;
                } else {
                    int i17 = this.f6071r - ((int) (h6 >> 32));
                    if (z3) {
                        i10 = c1Var.Q;
                    } else {
                        i10 = c1Var.P;
                    }
                    j7 = (i17 - i10) << 32;
                    j9 = (int) (h6 & 4294967295L);
                }
                h6 = (j9 & 4294967295L) | j7;
            }
            long c10 = u4.j.c(h6, this.f6062i);
            if (z3) {
                b1.t(b1Var, c1Var, c10);
            } else {
                b1.n(b1Var, c1Var, c10);
            }
        }
    }

    @Override // n1.g0
    public final int b() {
        return this.f6056b.size();
    }

    @Override // n1.g0
    public final boolean c() {
        return this.f6057c;
    }

    @Override // n1.g0
    public final void d() {
        this.f6070q = true;
    }

    @Override // n1.g0
    public final void e(int i10, int i11, int i12) {
        l(i10, i11, i12);
    }

    @Override // n1.g0
    public final int f() {
        return this.f6068o;
    }

    @Override // n1.g0
    public final boolean g() {
        return this.f6070q;
    }

    @Override // n1.g0
    public final int getIndex() {
        return this.f6055a;
    }

    @Override // n1.g0
    public final Object getKey() {
        return this.f6063j;
    }

    @Override // n1.g0
    public final long h(int i10) {
        if (i10 == 0 && this.f6056b.size() == 0) {
            if (this.f6057c) {
                return (this.f6066m & 4294967295L) | (0 << 32);
            }
            return (this.f6066m << 32) | (4294967295L & 0);
        }
        int[] iArr = this.f6072s;
        return (iArr[r6 + 1] & 4294967295L) | (iArr[i10 * 2] << 32);
    }

    @Override // n1.g0
    public final int i() {
        return 1;
    }

    @Override // n1.g0
    public final Object j(int i10) {
        return ((c1) this.f6056b.get(i10)).i();
    }

    @Override // n1.g0
    public final int k() {
        return 0;
    }

    public final void l(int i10, int i11, int i12) {
        int i13;
        int i14;
        this.f6066m = i10;
        boolean z3 = this.f6057c;
        if (z3) {
            i13 = i12;
        } else {
            i13 = i11;
        }
        this.f6071r = i13;
        List list = this.f6056b;
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            c1 c1Var = (c1) list.get(i15);
            int i16 = i15 * 2;
            int[] iArr = this.f6072s;
            if (z3) {
                y2.d dVar = this.f6058d;
                if (dVar != null) {
                    iArr[i16] = dVar.a(c1Var.P, i11, this.f6059f);
                    iArr[i16 + 1] = i10;
                    i14 = c1Var.Q;
                } else {
                    i1.b.b("null horizontalAlignment when isVertical == true");
                    throw new RuntimeException();
                }
            } else {
                iArr[i16] = i10;
                int i17 = i16 + 1;
                y2.i iVar = this.e;
                if (iVar != null) {
                    iArr[i17] = iVar.a(c1Var.Q, i12);
                    i14 = c1Var.P;
                } else {
                    i1.b.b("null verticalAlignment when isVertical == false");
                    throw new RuntimeException();
                }
            }
            i10 += i14;
        }
    }
}
