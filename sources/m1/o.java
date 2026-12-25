package m1;

import java.util.List;
import n1.g0;
import v3.b1;
import v3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6515a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6516b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6517c;

    /* renamed from: d, reason: collision with root package name */
    public final u4.m f6518d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6519f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f6520g;

    /* renamed from: h, reason: collision with root package name */
    public final n1.w f6521h;

    /* renamed from: i, reason: collision with root package name */
    public final int f6522i;

    /* renamed from: j, reason: collision with root package name */
    public final int f6523j;

    /* renamed from: k, reason: collision with root package name */
    public final int f6524k;

    /* renamed from: l, reason: collision with root package name */
    public final int f6525l;

    /* renamed from: m, reason: collision with root package name */
    public int f6526m = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public final long f6527n;

    /* renamed from: o, reason: collision with root package name */
    public long f6528o;

    /* renamed from: p, reason: collision with root package name */
    public int f6529p;

    /* renamed from: q, reason: collision with root package name */
    public int f6530q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f6531r;

    public o(int i10, Object obj, int i11, int i12, u4.m mVar, int i13, int i14, List list, long j7, Object obj2, n1.w wVar, long j9, int i15, int i16) {
        this.f6515a = i10;
        this.f6516b = obj;
        this.f6517c = i11;
        this.f6518d = mVar;
        this.e = list;
        this.f6519f = j7;
        this.f6520g = obj2;
        this.f6521h = wVar;
        this.f6522i = i15;
        this.f6523j = i16;
        int size = list.size();
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            i17 = Math.max(i17, ((c1) list.get(i18)).Q);
        }
        this.f6524k = i17;
        int i19 = i12 + i17;
        this.f6525l = i19 >= 0 ? i19 : 0;
        this.f6527n = (this.f6517c << 32) | (i17 & 4294967295L);
        this.f6528o = 0L;
        this.f6529p = -1;
        this.f6530q = -1;
    }

    public final void a(b1 b1Var) {
        if (this.f6526m == Integer.MIN_VALUE) {
            i1.b.a("position() should be called first");
        }
        List list = this.e;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            c1 c1Var = (c1) list.get(i10);
            int i11 = c1Var.Q;
            long j7 = this.f6528o;
            this.f6521h.a(i10, this.f6516b);
            b1.t(b1Var, c1Var, u4.j.c(j7, this.f6519f));
        }
    }

    @Override // n1.g0
    public final int b() {
        return this.e.size();
    }

    @Override // n1.g0
    public final boolean c() {
        return true;
    }

    @Override // n1.g0
    public final void d() {
        this.f6531r = true;
    }

    @Override // n1.g0
    public final void e(int i10, int i11, int i12) {
        l(i10, 0, i11, i12, -1, -1);
    }

    @Override // n1.g0
    public final int f() {
        return this.f6525l;
    }

    @Override // n1.g0
    public final boolean g() {
        return this.f6531r;
    }

    @Override // n1.g0
    public final int getIndex() {
        return this.f6515a;
    }

    @Override // n1.g0
    public final Object getKey() {
        return this.f6516b;
    }

    @Override // n1.g0
    public final long h(int i10) {
        return this.f6528o;
    }

    @Override // n1.g0
    public final int i() {
        return this.f6523j;
    }

    @Override // n1.g0
    public final Object j(int i10) {
        return ((c1) this.e.get(i10)).i();
    }

    @Override // n1.g0
    public final int k() {
        return this.f6522i;
    }

    public final void l(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f6526m = i13;
        if (this.f6518d == u4.m.Q) {
            i11 = (i12 - i11) - this.f6517c;
        }
        this.f6528o = (i11 << 32) | (i10 & 4294967295L);
        this.f6529p = i14;
        this.f6530q = i15;
    }
}
