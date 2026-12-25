package l1;

import f1.n1;
import java.util.List;
import java.util.Map;
import v3.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final q f6038a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6039b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6040c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6041d;
    public final o0 e;

    /* renamed from: f, reason: collision with root package name */
    public final float f6042f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6043g;

    /* renamed from: h, reason: collision with root package name */
    public final d9.x f6044h;

    /* renamed from: i, reason: collision with root package name */
    public final u4.c f6045i;

    /* renamed from: j, reason: collision with root package name */
    public final long f6046j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f6047k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6048l;

    /* renamed from: m, reason: collision with root package name */
    public final int f6049m;

    /* renamed from: n, reason: collision with root package name */
    public final int f6050n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f6051o;

    /* renamed from: p, reason: collision with root package name */
    public final n1 f6052p;

    /* renamed from: q, reason: collision with root package name */
    public final int f6053q;

    /* renamed from: r, reason: collision with root package name */
    public final int f6054r;

    public p(q qVar, int i10, boolean z3, float f10, o0 o0Var, float f11, boolean z10, d9.x xVar, u4.c cVar, long j7, List list, int i11, int i12, int i13, boolean z11, n1 n1Var, int i14, int i15) {
        this.f6038a = qVar;
        this.f6039b = i10;
        this.f6040c = z3;
        this.f6041d = f10;
        this.e = o0Var;
        this.f6042f = f11;
        this.f6043g = z10;
        this.f6044h = xVar;
        this.f6045i = cVar;
        this.f6046j = j7;
        this.f6047k = list;
        this.f6048l = i11;
        this.f6049m = i12;
        this.f6050n = i13;
        this.f6051o = z11;
        this.f6052p = n1Var;
        this.f6053q = i14;
        this.f6054r = i15;
    }

    @Override // v3.o0
    public final int a() {
        return this.e.a();
    }

    @Override // v3.o0
    public final int b() {
        return this.e.b();
    }

    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public final p c(int i10, boolean z3) {
        q qVar;
        if (!this.f6043g) {
            ?? r15 = this.f6047k;
            if (!r15.isEmpty() && (qVar = this.f6038a) != null) {
                int i11 = qVar.f6068o;
                int i12 = this.f6039b - i10;
                if (i12 >= 0 && i12 < i11) {
                    q qVar2 = (q) d8.o.h0(r15);
                    q qVar3 = (q) d8.o.o0(r15);
                    if (!qVar2.f6070q && !qVar3.f6070q) {
                        int i13 = this.f6049m;
                        int i14 = this.f6048l;
                        if (i10 < 0) {
                            if (Math.min((qVar2.f6066m + qVar2.f6068o) - i14, (qVar3.f6066m + qVar3.f6068o) - i13) <= (-i10)) {
                                return null;
                            }
                        } else if (Math.min(i14 - qVar2.f6066m, i13 - qVar3.f6066m) <= i10) {
                            return null;
                        }
                        int size = r15.size();
                        boolean z10 = false;
                        for (int i15 = 0; i15 < size; i15++) {
                            q qVar4 = (q) r15.get(i15);
                            boolean z11 = qVar4.f6057c;
                            int[] iArr = qVar4.f6072s;
                            if (!qVar4.f6070q) {
                                qVar4.f6066m += i10;
                                int length = iArr.length;
                                for (int i16 = 0; i16 < length; i16++) {
                                    int i17 = i16 & 1;
                                    if ((z11 && i17 != 0) || (!z11 && i17 == 0)) {
                                        iArr[i16] = iArr[i16] + i10;
                                    }
                                }
                                if (z3) {
                                    int size2 = qVar4.f6056b.size();
                                    for (int i18 = 0; i18 < size2; i18++) {
                                        qVar4.f6065l.a(i18, qVar4.f6063j);
                                    }
                                }
                            }
                        }
                        if (this.f6040c || i10 > 0) {
                            z10 = true;
                        }
                        return new p(this.f6038a, i12, z10, i10, this.e, this.f6042f, this.f6043g, this.f6044h, this.f6045i, this.f6046j, r15, this.f6048l, this.f6049m, this.f6050n, this.f6051o, this.f6052p, this.f6053q, this.f6054r);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // v3.o0
    public final Map d() {
        return this.e.d();
    }

    @Override // v3.o0
    public final void e() {
        this.e.e();
    }

    @Override // v3.o0
    public final r8.c f() {
        return this.e.f();
    }

    public final long g() {
        o0 o0Var = this.e;
        return (o0Var.b() << 32) | (o0Var.a() & 4294967295L);
    }
}
