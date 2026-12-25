package i9;

import d9.b1;
import d9.g0;
import d9.s1;
import d9.t0;
import d9.t1;
import d9.y1;
import d9.z;
import i4.a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final t f4862a = new t("CLOSED", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final t f4863b = new t("UNDEFINED", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final t f4864c = new t("REUSABLE_CLAIMED", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final t f4865d = new t("NO_THREAD_ELEMENTS", 0);
    public static final a0 e = new a0(13);

    /* renamed from: f, reason: collision with root package name */
    public static final a0 f4866f = new a0(14);

    /* renamed from: g, reason: collision with root package name */
    public static final a0 f4867g = new a0(15);

    public static final void a(int i10) {
        if (i10 >= 1) {
        } else {
            throw new IllegalArgumentException(y.c(i10, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final Object b(r rVar, long j7, r8.e eVar) {
        while (true) {
            if (rVar.f4882c >= j7 && !rVar.d()) {
                return rVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f4868a;
            Object obj = atomicReferenceFieldUpdater.get(rVar);
            t tVar = f4862a;
            if (obj == tVar) {
                return tVar;
            }
            r rVar2 = (r) ((c) obj);
            if (rVar2 == null) {
                rVar2 = (r) eVar.e(Long.valueOf(rVar.f4882c + 1), rVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(rVar, null, rVar2)) {
                    if (atomicReferenceFieldUpdater.get(rVar) != null) {
                        break;
                    }
                }
                if (rVar.d()) {
                    rVar.e();
                }
            }
            rVar = rVar2;
        }
    }

    public static final r c(Object obj) {
        if (obj != f4862a) {
            return (r) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(h8.h hVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = e.f4870a.iterator();
        while (it.hasNext()) {
            try {
                ((d9.v) it.next()).j(hVar, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    u8.b.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            u8.b.a(th, new f(hVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean e(Object obj) {
        if (obj == f4862a) {
            return true;
        }
        return false;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(h8.h hVar, Object obj) {
        if (obj != f4865d) {
            if (obj instanceof w) {
                w wVar = (w) obj;
                s1[] s1VarArr = wVar.f4888b;
                int length = s1VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                s1 s1Var = s1VarArr[length];
                s8.j.c(null);
                Object obj2 = wVar.f4887a[length];
                throw null;
            }
            Object n9 = hVar.n(null, f4866f);
            s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>", n9);
            a1.a.w(n9);
            throw null;
        }
    }

    public static final void h(h8.c cVar, Object obj) {
        Object rVar;
        y1 y1Var;
        if (cVar instanceof g) {
            g gVar = (g) cVar;
            d9.t tVar = gVar.S;
            j8.c cVar2 = gVar.T;
            Throwable a10 = c8.m.a(obj);
            if (a10 == null) {
                rVar = obj;
            } else {
                rVar = new d9.r(a10, false);
            }
            if (j(tVar, cVar2.h())) {
                gVar.U = rVar;
                gVar.R = 1;
                i(tVar, cVar2.h(), gVar);
                return;
            }
            t0 a11 = t1.a();
            if (a11.R >= 4294967296L) {
                gVar.U = rVar;
                gVar.R = 1;
                a11.N(gVar);
                return;
            }
            a11.P(true);
            try {
                b1 b1Var = (b1) cVar2.h().C(d9.u.Q);
                if (b1Var != null && !b1Var.c()) {
                    gVar.q(za.b.d(b1Var.v()));
                } else {
                    Object obj2 = gVar.V;
                    h8.h h6 = cVar2.h();
                    Object n9 = n(h6, obj2);
                    if (n9 != f4865d) {
                        y1Var = z.y(cVar2, h6, n9);
                    } else {
                        y1Var = null;
                    }
                    try {
                        cVar2.q(obj);
                    } finally {
                        if (y1Var == null || y1Var.n0()) {
                            g(h6, n9);
                        }
                    }
                }
                do {
                } while (a11.R());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        cVar.q(obj);
    }

    public static final void i(d9.t tVar, h8.h hVar, Runnable runnable) {
        try {
            tVar.I(hVar, runnable);
        } catch (Throwable th) {
            throw new g0(th, tVar, hVar);
        }
    }

    public static final boolean j(d9.t tVar, h8.h hVar) {
        try {
            return tVar.K(hVar);
        } catch (Throwable th) {
            throw new g0(th, tVar, hVar);
        }
    }

    public static final long k(String str, long j7, long j9, long j10) {
        String str2;
        int i10 = u.f4884a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j7;
        }
        Long U = a9.u.U(str2);
        if (U != null) {
            long longValue = U.longValue();
            if (j9 <= longValue && longValue <= j10) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + str + "' should be in range " + j9 + ".." + j10 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
    }

    public static int l(int i10, int i11, String str) {
        int i12;
        if ((i11 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        } else {
            i12 = 2097150;
        }
        return (int) k(str, i10, 1, i12);
    }

    public static final Object m(h8.h hVar) {
        Object n9 = hVar.n(0, e);
        s8.j.c(n9);
        return n9;
    }

    public static final Object n(h8.h hVar, Object obj) {
        if (obj == null) {
            obj = m(hVar);
        }
        if (obj == 0) {
            return f4865d;
        }
        if (obj instanceof Integer) {
            return hVar.n(new w(((Number) obj).intValue(), hVar), f4867g);
        }
        a1.a.w(obj);
        throw null;
    }
}
