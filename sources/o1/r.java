package o1;

import f1.n1;
import java.util.List;
import java.util.Map;
import v3.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f7012a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7013b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7014c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7015d;
    public final n1 e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7016f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7017g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7018h;

    /* renamed from: i, reason: collision with root package name */
    public final f f7019i;

    /* renamed from: j, reason: collision with root package name */
    public final f f7020j;

    /* renamed from: k, reason: collision with root package name */
    public final float f7021k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7022l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f7023m;

    /* renamed from: n, reason: collision with root package name */
    public final g1.m f7024n;

    /* renamed from: o, reason: collision with root package name */
    public final o0 f7025o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f7026p;

    /* renamed from: q, reason: collision with root package name */
    public final List f7027q;

    /* renamed from: r, reason: collision with root package name */
    public final List f7028r;

    /* renamed from: s, reason: collision with root package name */
    public final d9.x f7029s;

    /* renamed from: t, reason: collision with root package name */
    public final u4.c f7030t;

    /* renamed from: u, reason: collision with root package name */
    public final long f7031u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ r(int r24, int r25, int r26, int r27, int r28, int r29, g1.m r30, v3.o0 r31, d9.x r32, u4.c r33, long r34) {
        /*
            r23 = this;
            f1.n1 r5 = f1.n1.Q
            r13 = 0
            r16 = 0
            d8.v r1 = d8.v.P
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r17 = r1
            r18 = r1
            r0 = r23
            r2 = r24
            r3 = r25
            r4 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r14 = r30
            r15 = r31
            r19 = r32
            r20 = r33
            r21 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.r.<init>(int, int, int, int, int, int, g1.m, v3.o0, d9.x, u4.c, long):void");
    }

    @Override // v3.o0
    public final int a() {
        return this.f7025o.a();
    }

    @Override // v3.o0
    public final int b() {
        return this.f7025o.b();
    }

    public final r c(int i10) {
        int i11;
        float f10;
        int i12 = this.f7013b + this.f7014c;
        if (!this.f7026p) {
            List list = this.f7012a;
            if (!list.isEmpty() && this.f7019i != null && (i11 = this.f7022l - i10) >= 0 && i11 < i12) {
                if (i12 != 0) {
                    f10 = i10 / i12;
                } else {
                    f10 = 0.0f;
                }
                float f11 = this.f7021k - f10;
                if (this.f7020j != null && f11 < 0.5f && f11 > -0.5f) {
                    f fVar = (f) d8.o.h0(list);
                    f fVar2 = (f) d8.o.o0(list);
                    int i13 = this.f7017g;
                    int i14 = this.f7016f;
                    if (i10 < 0) {
                        if (Math.min((fVar.f6985j + i12) - i14, (fVar2.f6985j + i12) - i13) <= (-i10)) {
                            return null;
                        }
                    } else if (Math.min(i14 - fVar.f6985j, i13 - fVar2.f6985j) <= i10) {
                        return null;
                    }
                    int size = list.size();
                    boolean z3 = false;
                    for (int i15 = 0; i15 < size; i15++) {
                        ((f) list.get(i15)).a(i10);
                    }
                    List list2 = this.f7027q;
                    int size2 = list2.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        ((f) list2.get(i16)).a(i10);
                    }
                    List list3 = this.f7028r;
                    int size3 = list3.size();
                    for (int i17 = 0; i17 < size3; i17++) {
                        ((f) list3.get(i17)).a(i10);
                    }
                    if (this.f7023m || i10 > 0) {
                        z3 = true;
                    }
                    return new r(this.f7012a, this.f7013b, this.f7014c, this.f7015d, this.e, this.f7016f, this.f7017g, this.f7018h, this.f7019i, this.f7020j, f11, i11, z3, this.f7024n, this.f7025o, this.f7026p, this.f7027q, this.f7028r, this.f7029s, this.f7030t, this.f7031u);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // v3.o0
    public final Map d() {
        return this.f7025o.d();
    }

    @Override // v3.o0
    public final void e() {
        this.f7025o.e();
    }

    @Override // v3.o0
    public final r8.c f() {
        return this.f7025o.f();
    }

    public final long g() {
        o0 o0Var = this.f7025o;
        return (o0Var.b() << 32) | (o0Var.a() & 4294967295L);
    }

    public r(List list, int i10, int i11, int i12, n1 n1Var, int i13, int i14, int i15, f fVar, f fVar2, float f10, int i16, boolean z3, g1.m mVar, o0 o0Var, boolean z10, List list2, List list3, d9.x xVar, u4.c cVar, long j7) {
        this.f7012a = list;
        this.f7013b = i10;
        this.f7014c = i11;
        this.f7015d = i12;
        this.e = n1Var;
        this.f7016f = i13;
        this.f7017g = i14;
        this.f7018h = i15;
        this.f7019i = fVar;
        this.f7020j = fVar2;
        this.f7021k = f10;
        this.f7022l = i16;
        this.f7023m = z3;
        this.f7024n = mVar;
        this.f7025o = o0Var;
        this.f7026p = z10;
        this.f7027q = list2;
        this.f7028r = list3;
        this.f7029s = xVar;
        this.f7030t = cVar;
        this.f7031u = j7;
    }
}
