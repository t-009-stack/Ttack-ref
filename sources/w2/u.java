package w2;

import h2.k1;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import k2.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f9181a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9183c;

    /* renamed from: h, reason: collision with root package name */
    public b.y f9187h;

    /* renamed from: i, reason: collision with root package name */
    public t f9188i;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f9182b = new AtomicReference(null);

    /* renamed from: d, reason: collision with root package name */
    public final k2.t f9184d = new k2.t(8, this);
    public final k1 e = new k1(24, this);

    /* renamed from: f, reason: collision with root package name */
    public final m2.e f9185f = new m2.e(new t[16]);

    /* renamed from: g, reason: collision with root package name */
    public final Object f9186g = new Object();

    /* renamed from: j, reason: collision with root package name */
    public long f9189j = -1;

    public u(r8.c cVar) {
        this.f9181a = cVar;
    }

    public final void a() {
        synchronized (this.f9186g) {
            m2.e eVar = this.f9185f;
            Object[] objArr = eVar.P;
            int i10 = eVar.R;
            for (int i11 = 0; i11 < i10; i11++) {
                t tVar = (t) objArr[i11];
                tVar.e.a();
                tVar.f9173f.a();
                tVar.f9179l.a();
                tVar.f9180m.clear();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b() {
        boolean z3;
        Set set;
        Set set2;
        synchronized (this.f9186g) {
            z3 = this.f9183c;
        }
        if (z3) {
            return false;
        }
        boolean z10 = false;
        while (true) {
            AtomicReference atomicReference = this.f9182b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                List list = null;
                List list2 = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else if (obj instanceof List) {
                    List list3 = (List) obj;
                    Set set3 = (Set) list3.get(0);
                    if (list3.size() == 2) {
                        list2 = list3.get(1);
                    } else if (list3.size() > 2) {
                        list2 = list3.subList(1, list3.size());
                    }
                    set2 = set3;
                    list = list2;
                } else {
                    k2.u.b("Unexpected notification");
                    throw new RuntimeException();
                }
                while (!atomicReference.compareAndSet(obj, list)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set = set2;
                break;
            }
            if (set == null) {
                return z10;
            }
            synchronized (this.f9186g) {
                m2.e eVar = this.f9185f;
                Object[] objArr = eVar.P;
                int i10 = eVar.R;
                for (int i11 = 0; i11 < i10; i11++) {
                    if (!((t) objArr[i11]).a(set) && !z10) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            }
        }
    }

    public final void c(Object obj, r8.c cVar, r8.a aVar) {
        b bVar;
        Object obj2;
        t tVar;
        boolean z3;
        y0.c0 c0Var;
        f c0Var2;
        f j7;
        Object obj3;
        Object obj4;
        long[] jArr;
        int i10;
        long[] jArr2;
        long j9;
        boolean z10;
        synchronized (this.f9186g) {
            m2.e eVar = this.f9185f;
            Object[] objArr = eVar.P;
            int i11 = eVar.R;
            int i12 = 0;
            while (true) {
                bVar = null;
                if (i12 < i11) {
                    obj2 = objArr[i12];
                    if (((t) obj2).f9169a == cVar) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            tVar = (t) obj2;
            z3 = true;
            if (tVar == null) {
                s8.j.d("null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>", cVar);
                s8.w.b(1, cVar);
                tVar = new t(cVar);
                eVar.b(tVar);
            }
        }
        t tVar2 = this.f9188i;
        long j10 = this.f9189j;
        if (j10 != -1 && j10 != s2.i.b()) {
            p1.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j10 + "), currentThread={id=" + s2.i.b() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        }
        try {
            this.f9188i = tVar;
            this.f9189j = s2.i.b();
            k1 k1Var = this.e;
            Object obj5 = tVar.f9170b;
            y0.c0 c0Var3 = tVar.f9171c;
            int i13 = tVar.f9172d;
            tVar.f9170b = obj;
            tVar.f9171c = (y0.c0) tVar.f9173f.g(obj);
            if (tVar.f9172d == -1) {
                tVar.f9172d = Long.hashCode(l.j().g());
            }
            k2.q qVar = tVar.f9176i;
            m2.e o10 = k2.s.o();
            try {
                o10.b(qVar);
                if (k1Var == null) {
                    aVar.a();
                    c0Var = c0Var3;
                } else {
                    f fVar = (f) l.f9155b.m();
                    if (fVar instanceof c0) {
                        c0Var = c0Var3;
                        if (((c0) fVar).f9141t == s2.i.b()) {
                            r8.c cVar2 = ((c0) fVar).f9139r;
                            r8.c cVar3 = ((c0) fVar).f9140s;
                            try {
                                ((c0) fVar).f9139r = l.k(k1Var, cVar2, true);
                                ((c0) fVar).f9140s = cVar3;
                                aVar.a();
                                ((c0) fVar).f9139r = cVar2;
                                ((c0) fVar).f9140s = cVar3;
                            } catch (Throwable th) {
                                ((c0) fVar).f9139r = cVar2;
                                ((c0) fVar).f9140s = cVar3;
                                throw th;
                            }
                        }
                    } else {
                        c0Var = c0Var3;
                    }
                    try {
                        try {
                            if (fVar != null && !(fVar instanceof b)) {
                                c0Var2 = fVar.u(k1Var);
                                j7 = c0Var2.j();
                                aVar.a();
                                f.q(j7);
                                c0Var2.c();
                            }
                            aVar.a();
                            f.q(j7);
                            c0Var2.c();
                        } catch (Throwable th2) {
                            try {
                                f.q(j7);
                                throw th2;
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    c0Var2.c();
                                    throw th;
                                } catch (Throwable th4) {
                                    th = th4;
                                    o10.k(o10.R - 1);
                                    throw th;
                                }
                            }
                        }
                        j7 = c0Var2.j();
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    if (fVar instanceof b) {
                        bVar = (b) fVar;
                    }
                    c0Var2 = new c0(bVar, k1Var, null, true, false);
                }
                o10.k(o10.R - 1);
                Object obj6 = tVar.f9170b;
                s8.j.c(obj6);
                int i14 = tVar.f9172d;
                y0.c0 c0Var4 = tVar.f9171c;
                if (c0Var4 != null) {
                    long[] jArr3 = c0Var4.f9554a;
                    int length = jArr3.length - 2;
                    if (length >= 0) {
                        int i15 = 0;
                        while (true) {
                            long j11 = jArr3[i15];
                            boolean z11 = z3;
                            obj4 = obj5;
                            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i16 = 8 - ((~(i15 - length)) >>> 31);
                                int i17 = 0;
                                while (i17 < i16) {
                                    if ((j11 & 255) < 128) {
                                        i10 = i17;
                                        int i18 = (i15 << 3) + i10;
                                        jArr2 = jArr3;
                                        Object obj7 = c0Var4.f9555b[i18];
                                        j9 = j11;
                                        if (c0Var4.f9556c[i18] != i14) {
                                            z10 = z11;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            tVar.c(obj6, obj7);
                                        }
                                        if (z10) {
                                            c0Var4.f(i18);
                                        }
                                    } else {
                                        i10 = i17;
                                        jArr2 = jArr3;
                                        j9 = j11;
                                    }
                                    j11 = j9 >> 8;
                                    i17 = i10 + 1;
                                    jArr3 = jArr2;
                                }
                                jArr = jArr3;
                                if (i16 != 8) {
                                    break;
                                }
                            } else {
                                jArr = jArr3;
                            }
                            if (i15 == length) {
                                break;
                            }
                            i15++;
                            z3 = z11;
                            obj5 = obj4;
                            jArr3 = jArr;
                        }
                        obj3 = obj4;
                        tVar.f9170b = obj3;
                        tVar.f9171c = c0Var;
                        tVar.f9172d = i13;
                        this.f9188i = tVar2;
                        this.f9189j = j10;
                    }
                }
                obj3 = obj5;
                tVar.f9170b = obj3;
                tVar.f9171c = c0Var;
                tVar.f9172d = i13;
                this.f9188i = tVar2;
                this.f9189j = j10;
            } catch (Throwable th6) {
                th = th6;
            }
        } finally {
            this.f9188i = tVar2;
            this.f9189j = j10;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Collection, java.lang.Object] */
    public final void d() {
        k2.t tVar = this.f9184d;
        l.e(l.f9154a);
        synchronized (l.f9156c) {
            l.f9160h = d8.o.w0(l.f9160h, tVar);
        }
        this.f9187h = new b.y(15, tVar);
    }
}
