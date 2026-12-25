package w2;

import com.oxprobabillity.hardtack.vb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f9165a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f9166b = new Object();

    public static final void a(int i10, int i11) {
        if (i10 >= 0 && i10 < i11) {
            return;
        }
        throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
    }

    public static final boolean b(v vVar, int i10, o2.c cVar, boolean z3) {
        boolean z10;
        synchronized (f9165a) {
            try {
                int i11 = vVar.f9191d;
                if (i11 == i10) {
                    vVar.f9190c = cVar;
                    z10 = true;
                    if (z3) {
                        vVar.e++;
                    }
                    vVar.f9191d = i11 + 1;
                } else {
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public static final int c(long[] jArr, long j7) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) >>> 1;
            long j9 = jArr[i11];
            if (j7 > j9) {
                i10 = i11 + 1;
            } else if (j7 < j9) {
                length = i11 - 1;
            } else {
                return i11;
            }
        }
        return -(i10 + 1);
    }

    public static f e() {
        return (f) l.f9155b.m();
    }

    public static final v f(p pVar) {
        v vVar = pVar.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>", vVar);
        return (v) l.t(vVar, pVar);
    }

    public static final int g(p pVar) {
        v vVar = pVar.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
        return ((v) l.h(vVar)).e;
    }

    public static f h(f fVar) {
        if (fVar instanceof c0) {
            c0 c0Var = (c0) fVar;
            if (c0Var.f9141t == s2.i.b()) {
                c0Var.f9139r = null;
                return fVar;
            }
        }
        if (fVar instanceof d0) {
            d0 d0Var = (d0) fVar;
            if (d0Var.f9146i == s2.i.b()) {
                d0Var.f9145h = null;
                return fVar;
            }
        }
        f g5 = l.g(fVar, null, false);
        g5.j();
        return g5;
    }

    public static final boolean i(p pVar, r8.c cVar) {
        int i10;
        o2.c cVar2;
        Object g5;
        f j7;
        boolean b10;
        do {
            synchronized (f9165a) {
                v vVar = pVar.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>", vVar);
                v vVar2 = (v) l.h(vVar);
                i10 = vVar2.f9191d;
                cVar2 = vVar2.f9190c;
            }
            s8.j.c(cVar2);
            o2.f e = cVar2.e();
            g5 = cVar.g(e);
            o2.c c10 = e.c();
            if (s8.j.b(c10, cVar2)) {
                break;
            }
            v vVar3 = pVar.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>", vVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = b((v) l.w(vVar3, pVar, j7), i10, c10, true);
            }
            l.n(j7, pVar);
        } while (!b10);
        return ((Boolean) g5).booleanValue();
    }

    public static Object j(vb vbVar, r8.a aVar) {
        b bVar;
        f c0Var;
        f fVar = (f) l.f9155b.m();
        if (fVar instanceof c0) {
            c0 c0Var2 = (c0) fVar;
            if (c0Var2.f9141t == s2.i.b()) {
                r8.c cVar = c0Var2.f9139r;
                r8.c cVar2 = c0Var2.f9140s;
                try {
                    ((c0) fVar).f9139r = l.k(vbVar, cVar, true);
                    ((c0) fVar).f9140s = cVar2;
                    return aVar.a();
                } finally {
                    c0Var2.f9139r = cVar;
                    c0Var2.f9140s = cVar2;
                }
            }
        }
        if (fVar != null && !(fVar instanceof b)) {
            c0Var = fVar.u(vbVar);
        } else {
            if (fVar instanceof b) {
                bVar = (b) fVar;
            } else {
                bVar = null;
            }
            c0Var = new c0(bVar, vbVar, null, true, false);
        }
        try {
            f j7 = c0Var.j();
            try {
                Object a10 = aVar.a();
                f.q(j7);
                c0Var.c();
                return a10;
            } catch (Throwable th) {
                f.q(j7);
                throw th;
            }
        } catch (Throwable th2) {
            c0Var.c();
            throw th2;
        }
    }

    public static void k(f fVar, f fVar2, r8.c cVar) {
        if (fVar == fVar2) {
            if (fVar instanceof c0) {
                ((c0) fVar).f9139r = cVar;
                return;
            } else if (fVar instanceof d0) {
                ((d0) fVar).f9145h = cVar;
                return;
            } else {
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + fVar).toString());
            }
        }
        fVar2.getClass();
        f.q(fVar);
        fVar2.c();
    }

    public static final void l() {
        throw new UnsupportedOperationException();
    }

    public abstract void d();
}
