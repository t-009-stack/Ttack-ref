package w2;

import java.util.ArrayList;
import java.util.HashMap;
import k2.p1;
import y0.i0;
import y0.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b extends f {

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f9125n = new int[0];
    public final r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public final r8.c f9126f;

    /* renamed from: g, reason: collision with root package name */
    public int f9127g;

    /* renamed from: h, reason: collision with root package name */
    public i0 f9128h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f9129i;

    /* renamed from: j, reason: collision with root package name */
    public j f9130j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f9131k;

    /* renamed from: l, reason: collision with root package name */
    public int f9132l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9133m;

    public b(long j7, j jVar, r8.c cVar, r8.c cVar2) {
        super(j7, jVar);
        this.e = cVar;
        this.f9126f = cVar2;
        this.f9130j = j.T;
        this.f9131k = f9125n;
        this.f9132l = 1;
    }

    public final void A(long j7) {
        synchronized (l.f9156c) {
            this.f9130j = this.f9130j.e(j7);
        }
    }

    public void B(i0 i0Var) {
        this.f9128h = i0Var;
    }

    public b C(r8.c cVar, r8.c cVar2) {
        long j7;
        c cVar3;
        if (this.f9150c) {
            p1.a("Cannot use a disposed snapshot");
        }
        if (this.f9133m && this.f9151d < 0) {
            p1.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = l.f9156c;
        synchronized (obj) {
            long j9 = l.e;
            j7 = 1;
            l.e = j9 + j7;
            l.f9157d = l.f9157d.e(j9);
            j d10 = d();
            r(d10.e(j9));
            cVar3 = new c(j9, l.d(d10, g() + j7, j9), l.k(cVar, e(), true), l.l(cVar2, i()), this);
        }
        if (!this.f9133m && !this.f9150c) {
            long g5 = g();
            synchronized (obj) {
                long j10 = l.e;
                l.e = j10 + j7;
                s(j10);
                l.f9157d = l.f9157d.e(g());
            }
            r(l.d(d(), g5 + j7, g()));
            return cVar3;
        }
        return cVar3;
    }

    @Override // w2.f
    public final void b() {
        l.f9157d = l.f9157d.b(g()).a(this.f9130j);
    }

    @Override // w2.f
    public void c() {
        if (!this.f9150c) {
            this.f9150c = true;
            synchronized (l.f9156c) {
                o();
            }
            l();
        }
    }

    @Override // w2.f
    public boolean f() {
        return false;
    }

    @Override // w2.f
    public int h() {
        return this.f9127g;
    }

    @Override // w2.f
    public r8.c i() {
        return this.f9126f;
    }

    @Override // w2.f
    public void k() {
        this.f9132l++;
    }

    @Override // w2.f
    public void l() {
        if (this.f9132l <= 0) {
            p1.a("no pending nested snapshots");
        }
        int i10 = this.f9132l - 1;
        this.f9132l = i10;
        if (i10 == 0 && !this.f9133m) {
            i0 x10 = x();
            if (x10 != null) {
                if (this.f9133m) {
                    p1.b("Unsupported operation on a snapshot that has been applied");
                }
                B(null);
                long g5 = g();
                Object[] objArr = x10.f9577b;
                long[] jArr = x10.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j7 = jArr[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((255 & j7) < 128) {
                                    for (a0 a10 = ((y) objArr[(i11 << 3) + i13]).a(); a10 != null; a10 = a10.f9124b) {
                                        long j9 = a10.f9123a;
                                        if (j9 == g5 || d8.o.d0(this.f9130j, Long.valueOf(j9))) {
                                            v2.d dVar = l.f9154a;
                                            a10.f9123a = 0L;
                                        }
                                    }
                                }
                                j7 >>= 8;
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
                }
            }
            a();
        }
    }

    @Override // w2.f
    public void m() {
        if (!this.f9133m && !this.f9150c) {
            v();
        }
    }

    @Override // w2.f
    public void n(y yVar) {
        i0 x10 = x();
        if (x10 == null) {
            i0 i0Var = p0.f9598a;
            x10 = new i0();
            B(x10);
        }
        x10.a(yVar);
    }

    @Override // w2.f
    public final void p() {
        int length = this.f9131k.length;
        for (int i10 = 0; i10 < length; i10++) {
            l.u(this.f9131k[i10]);
        }
        o();
    }

    @Override // w2.f
    public void t(int i10) {
        this.f9127g = i10;
    }

    @Override // w2.f
    public f u(r8.c cVar) {
        long j7;
        d dVar;
        if (this.f9150c) {
            p1.a("Cannot use a disposed snapshot");
        }
        if (this.f9133m && this.f9151d < 0) {
            p1.b("Unsupported operation on a disposed or applied snapshot");
        }
        long g5 = g();
        A(g());
        Object obj = l.f9156c;
        synchronized (obj) {
            long j9 = l.e;
            j7 = 1;
            l.e = j9 + j7;
            l.f9157d = l.f9157d.e(j9);
            dVar = new d(j9, l.d(d(), g5 + j7, j9), l.k(cVar, e(), true), this);
        }
        if (!this.f9133m && !this.f9150c) {
            long g10 = g();
            synchronized (obj) {
                long j10 = l.e;
                l.e = j10 + j7;
                s(j10);
                l.f9157d = l.f9157d.e(g());
            }
            r(l.d(d(), g10 + j7, g()));
            return dVar;
        }
        return dVar;
    }

    public final void v() {
        long j7;
        A(g());
        if (!this.f9133m && !this.f9150c) {
            long g5 = g();
            synchronized (l.f9156c) {
                long j9 = l.e;
                j7 = 1;
                l.e = j9 + j7;
                s(j9);
                l.f9157d = l.f9157d.e(g());
            }
            r(l.d(d(), g5 + j7, g()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab A[LOOP:1: B:31:0x00a9->B:32:0x00ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111 A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:37:0x00ba, B:39:0x00ca, B:42:0x00d6, B:44:0x00e2, B:46:0x00ec, B:48:0x00f2, B:50:0x0100, B:56:0x0111, B:59:0x011b, B:61:0x0125, B:63:0x012f, B:65:0x0135, B:67:0x013f, B:73:0x0147, B:75:0x014a, B:77:0x014e, B:79:0x0155, B:81:0x0161, B:87:0x0108), top: B:36:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014e A[Catch: all -> 0x00fe, TryCatch #1 {all -> 0x00fe, blocks: (B:37:0x00ba, B:39:0x00ca, B:42:0x00d6, B:44:0x00e2, B:46:0x00ec, B:48:0x00f2, B:50:0x0100, B:56:0x0111, B:59:0x011b, B:61:0x0125, B:63:0x012f, B:65:0x0135, B:67:0x013f, B:73:0x0147, B:75:0x014a, B:77:0x014e, B:79:0x0155, B:81:0x0161, B:87:0x0108), top: B:36:0x00ba }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public w2.q w() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.b.w():w2.q");
    }

    public i0 x() {
        return this.f9128h;
    }

    @Override // w2.f
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public r8.c e() {
        return this.e;
    }

    public final q z(long j7, i0 i0Var, HashMap hashMap, j jVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        j jVar2;
        Object[] objArr;
        long[] jArr;
        j jVar3;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        long j9;
        ArrayList arrayList4;
        a0 c10;
        c8.j jVar4;
        ArrayList arrayList5;
        j d10 = d().e(g()).d(this.f9130j);
        Object[] objArr3 = i0Var.f9577b;
        long[] jArr3 = i0Var.f9576a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i11 = 0;
            arrayList3 = null;
            arrayList2 = null;
            while (true) {
                long j10 = jArr3[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j10 & 255) < 128) {
                            objArr2 = objArr3;
                            y yVar = (y) objArr3[(i11 << 3) + i13];
                            jArr2 = jArr3;
                            a0 a10 = yVar.a();
                            i10 = i13;
                            ArrayList arrayList6 = arrayList3;
                            a0 s10 = l.s(a10, j7, jVar);
                            if (s10 == null) {
                                jVar3 = d10;
                                arrayList4 = arrayList2;
                                j9 = j10;
                            } else {
                                arrayList4 = arrayList2;
                                j9 = j10;
                                a0 s11 = l.s(a10, g(), d10);
                                if (s11 == null) {
                                    jVar3 = d10;
                                } else {
                                    jVar3 = d10;
                                    if (s11.f9123a != 1 && !s10.equals(s11)) {
                                        a0 s12 = l.s(a10, g(), d());
                                        if (s12 != null) {
                                            if (hashMap == null || (c10 = (a0) hashMap.get(s10)) == null) {
                                                c10 = yVar.c(s11, s10, s12);
                                            }
                                            if (c10 == null) {
                                                return new g(this);
                                            }
                                            if (!c10.equals(s12)) {
                                                if (c10.equals(s10)) {
                                                    if (arrayList6 == null) {
                                                        arrayList5 = new ArrayList();
                                                    } else {
                                                        arrayList5 = arrayList6;
                                                    }
                                                    arrayList5.add(new c8.j(yVar, s10.b(g())));
                                                    if (arrayList4 == null) {
                                                        arrayList2 = new ArrayList();
                                                    } else {
                                                        arrayList2 = arrayList4;
                                                    }
                                                    arrayList2.add(yVar);
                                                    arrayList3 = arrayList5;
                                                } else {
                                                    if (arrayList6 == null) {
                                                        arrayList3 = new ArrayList();
                                                    } else {
                                                        arrayList3 = arrayList6;
                                                    }
                                                    if (!c10.equals(s11)) {
                                                        jVar4 = new c8.j(yVar, c10);
                                                    } else {
                                                        jVar4 = new c8.j(yVar, s11.b(g()));
                                                    }
                                                    arrayList3.add(jVar4);
                                                    arrayList2 = arrayList4;
                                                }
                                            }
                                        } else {
                                            l.r();
                                            throw null;
                                        }
                                    }
                                }
                            }
                            arrayList3 = arrayList6;
                            arrayList2 = arrayList4;
                        } else {
                            jVar3 = d10;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i10 = i13;
                            j9 = j10;
                        }
                        j10 = j9 >> 8;
                        i13 = i10 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        d10 = jVar3;
                    }
                    jVar2 = d10;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    jVar2 = d10;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i11 != length) {
                    i11++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    d10 = jVar2;
                } else {
                    arrayList = arrayList3;
                    break;
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        arrayList3 = arrayList;
        if (arrayList3 != null) {
            v();
            int size = arrayList3.size();
            for (int i14 = 0; i14 < size; i14++) {
                c8.j jVar5 = (c8.j) arrayList3.get(i14);
                y yVar2 = (y) jVar5.P;
                a0 a0Var = (a0) jVar5.Q;
                a0Var.f9123a = j7;
                synchronized (l.f9156c) {
                    a0Var.f9124b = yVar2.a();
                    yVar2.d(a0Var);
                }
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i15 = 0; i15 < size2; i15++) {
                i0Var.l((y) arrayList2.get(i15));
            }
            ArrayList arrayList7 = this.f9129i;
            if (arrayList7 != null) {
                arrayList2 = d8.o.v0(arrayList7, arrayList2);
            }
            this.f9129i = arrayList2;
        }
        return h.f9153c;
    }
}
