package v3;

import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements k2.i {
    public final x3.f0 P;
    public k2.w Q;
    public p1 R;
    public int S;
    public int T;
    public final y0.h0 U;
    public final y0.h0 V;
    public final e0 W;
    public final b0 X;
    public final y0.h0 Y;
    public final o1 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final y0.h0 f9033a0;

    /* renamed from: b0, reason: collision with root package name */
    public final m2.e f9034b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f9035c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f9036d0;

    /* renamed from: e0, reason: collision with root package name */
    public final String f9037e0;

    public j0(x3.f0 f0Var, p1 p1Var) {
        this.P = f0Var;
        this.R = p1Var;
        long[] jArr = y0.o0.f9596a;
        this.U = new y0.h0();
        this.V = new y0.h0();
        this.W = new e0(this);
        this.X = new b0(this);
        this.Y = new y0.h0();
        this.Z = new o1();
        this.f9033a0 = new y0.h0();
        this.f9034b0 = new m2.e(new Object[16]);
        this.f9037e0 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void b(c0 c0Var) {
        y0.i0 i0Var;
        k2.l1 l1Var = c0Var.f9005f;
        if (l1Var != null) {
            l1Var.f5601h.set(k2.m1.Q);
            s2.j jVar = l1Var.f5604k;
            if (((y0.i0) jVar.f8480g).h()) {
                i0Var = (y0.i0) jVar.f8480g;
                y0.i0 i0Var2 = y0.p0.f9598a;
                jVar.f8480g = new y0.i0();
                ((m2.e) jVar.f8477c).g();
            } else {
                i0Var = null;
            }
            jVar.b();
            k2.z zVar = l1Var.f5595a;
            zVar.f5723f0 = null;
            if (i0Var != null) {
                zVar.f5727j0.f8482i = i0Var;
                zVar.f5729l0 = 2;
            }
            c0Var.f9005f = null;
            k2.z zVar2 = c0Var.f9003c;
            if (zVar2 != null) {
                zVar2.m();
            }
            c0Var.f9003c = null;
        }
    }

    public final void a(c0 c0Var, boolean z3) {
        r8.c cVar;
        k2.l1 l1Var = c0Var.f9005f;
        if (l1Var != null) {
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                x3.f0 f0Var = this.P;
                f0Var.f9297g0 = true;
                if (z3) {
                    while (!l1Var.c()) {
                        try {
                            l1Var.e(new b1.z(20));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                l1Var.a();
                c0Var.f9005f = null;
                f0Var.f9297g0 = false;
            } finally {
                w2.q.k(e, h6, cVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [v3.k1, java.lang.Object] */
    public final k1 c(Object obj) {
        if (!this.P.H()) {
            return new Object();
        }
        return new i0(this, obj);
    }

    public final void d(int i10) {
        boolean z3;
        r8.c cVar;
        boolean z10 = false;
        this.f9035c0 = 0;
        List o10 = this.P.o();
        m2.b bVar = (m2.b) o10;
        int i11 = (((m2.e) bVar.Q).R - this.f9036d0) - 1;
        if (i10 <= i11) {
            this.Z.clear();
            if (i10 <= i11) {
                int i12 = i10;
                while (true) {
                    Object g5 = this.U.g((x3.f0) bVar.get(i12));
                    s8.j.c(g5);
                    ((y0.e0) this.Z.Q).a(((c0) g5).f9001a);
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.R.l(this.Z);
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            z3 = false;
            while (i11 >= i10) {
                try {
                    x3.f0 f0Var = (x3.f0) ((m2.b) o10).get(i11);
                    Object g10 = this.U.g(f0Var);
                    s8.j.c(g10);
                    c0 c0Var = (c0) g10;
                    Object obj = c0Var.f9001a;
                    if (((y0.e0) this.Z.Q).c(obj)) {
                        this.f9035c0++;
                        if (((Boolean) c0Var.f9006g.getValue()).booleanValue()) {
                            x3.j0 j0Var = f0Var.f9312w0;
                            x3.v0 v0Var = j0Var.f9347p;
                            x3.d0 d0Var = x3.d0.R;
                            v0Var.f9413a0 = d0Var;
                            x3.r0 r0Var = j0Var.f9348q;
                            if (r0Var != null) {
                                r0Var.Y = d0Var;
                            }
                            j(c0Var, false);
                            if (c0Var.f9007h) {
                                z3 = true;
                            }
                        }
                    } else {
                        x3.f0 f0Var2 = this.P;
                        f0Var2.f9297g0 = true;
                        this.U.k(f0Var);
                        k2.z zVar = c0Var.f9003c;
                        if (zVar != null) {
                            zVar.m();
                        }
                        this.P.S(i11, 1);
                        f0Var2.f9297g0 = false;
                    }
                    this.V.k(obj);
                    i11--;
                } catch (Throwable th) {
                    w2.q.k(e, h6, cVar);
                    throw th;
                }
            }
            w2.q.k(e, h6, cVar);
        } else {
            z3 = false;
        }
        if (z3) {
            synchronized (w2.l.f9156c) {
                y0.i0 i0Var = w2.l.f9162j.f9128h;
                if (i0Var != null) {
                    if (i0Var.h()) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                w2.l.a();
            }
        }
        e();
    }

    public final void e() {
        int i10 = ((m2.e) ((m2.b) this.P.o()).Q).R;
        y0.h0 h0Var = this.U;
        if (h0Var.e != i10) {
            u3.a.a("Inconsistency between the count of nodes tracked by the state (" + h0Var.e + ") and the children count on the SubcomposeLayout (" + i10 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i10 - this.f9035c0) - this.f9036d0 < 0) {
            StringBuilder l10 = e2.a.l(i10, "Incorrect state. Total children ", ". Reusable children ");
            l10.append(this.f9035c0);
            l10.append(". Precomposed children ");
            l10.append(this.f9036d0);
            u3.a.a(l10.toString());
        }
        y0.h0 h0Var2 = this.Y;
        if (h0Var2.e == this.f9036d0) {
            return;
        }
        u3.a.a("Incorrect state. Precomposed children " + this.f9036d0 + ". Map size " + h0Var2.e);
    }

    @Override // k2.i
    public final void f() {
        k2.z zVar;
        x3.f0 f0Var = this.P;
        f0Var.f9297g0 = true;
        y0.h0 h0Var = this.U;
        Object[] objArr = h0Var.f9572c;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128 && (zVar = ((c0) objArr[(i10 << 3) + i12]).f9003c) != null) {
                            zVar.m();
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        f0Var.R();
        f0Var.f9297g0 = false;
        h0Var.a();
        this.V.a();
        this.f9036d0 = 0;
        this.f9035c0 = 0;
        this.Y.a();
        e();
    }

    @Override // k2.i
    public final void g() {
        h(true);
    }

    public final void h(boolean z3) {
        r8.c cVar;
        this.f9036d0 = 0;
        this.Y.a();
        List o10 = this.P.o();
        int i10 = ((m2.e) ((m2.b) o10).Q).R;
        if (this.f9035c0 != i10) {
            this.f9035c0 = i10;
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    x3.f0 f0Var = (x3.f0) ((m2.b) o10).get(i11);
                    c0 c0Var = (c0) this.U.g(f0Var);
                    if (c0Var != null && ((Boolean) c0Var.f9006g.getValue()).booleanValue()) {
                        x3.j0 j0Var = f0Var.f9312w0;
                        x3.v0 v0Var = j0Var.f9347p;
                        x3.d0 d0Var = x3.d0.R;
                        v0Var.f9413a0 = d0Var;
                        x3.r0 r0Var = j0Var.f9348q;
                        if (r0Var != null) {
                            r0Var.Y = d0Var;
                        }
                        j(c0Var, z3);
                        c0Var.f9001a = x.f9084a;
                    }
                } catch (Throwable th) {
                    w2.q.k(e, h6, cVar);
                    throw th;
                }
            }
            w2.q.k(e, h6, cVar);
            this.V.a();
        }
        e();
    }

    public final void i(int i10, int i11) {
        x3.f0 f0Var = this.P;
        f0Var.f9297g0 = true;
        f0Var.L(i10, i11, 1);
        f0Var.f9297g0 = false;
    }

    public final void j(c0 c0Var, boolean z3) {
        k2.z zVar;
        if (!z3 && c0Var.f9007h) {
            c0Var.f9006g.setValue(Boolean.FALSE);
        } else {
            c0Var.f9006g = k2.s.x(Boolean.FALSE);
        }
        if (c0Var.f9005f != null) {
            b(c0Var);
            return;
        }
        if (z3) {
            k2.z zVar2 = c0Var.f9003c;
            if (zVar2 != null) {
                zVar2.l();
                return;
            }
            return;
        }
        x3.k1 outOfFrameExecutor = ((y3.t) x3.i0.a(this.P)).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            a1.c0 c0Var2 = new a1.c0(10, c0Var);
            y3.t tVar = (y3.t) outOfFrameExecutor;
            d8.k kVar = tVar.W;
            boolean isEmpty = kVar.isEmpty();
            kVar.addLast(c0Var2);
            if (isEmpty) {
                Handler handler = tVar.getHandler();
                if (handler != null) {
                    handler.postAtFrontOfQueue(tVar.f9788a0);
                    return;
                }
                throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
            return;
        }
        if (!c0Var.f9007h && (zVar = c0Var.f9003c) != null) {
            zVar.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bf, B:49:0x00d3, B:51:0x00d7, B:52:0x010b, B:55:0x00e4, B:56:0x00ef, B:58:0x00f3, B:59:0x0108, B:60:0x00c2, B:63:0x0092, B:65:0x00a0, B:66:0x0115, B:67:0x011f), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d3 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bf, B:49:0x00d3, B:51:0x00d7, B:52:0x010b, B:55:0x00e4, B:56:0x00ef, B:58:0x00f3, B:59:0x0108, B:60:0x00c2, B:63:0x0092, B:65:0x00a0, B:66:0x0115, B:67:0x011f), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bf, B:49:0x00d3, B:51:0x00d7, B:52:0x010b, B:55:0x00e4, B:56:0x00ef, B:58:0x00f3, B:59:0x0108, B:60:0x00c2, B:63:0x0092, B:65:0x00a0, B:66:0x0115, B:67:0x011f), top: B:36:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c2 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:37:0x0076, B:40:0x0082, B:45:0x00ad, B:47:0x00bf, B:49:0x00d3, B:51:0x00d7, B:52:0x010b, B:55:0x00e4, B:56:0x00ef, B:58:0x00f3, B:59:0x0108, B:60:0x00c2, B:63:0x0092, B:65:0x00a0, B:66:0x0115, B:67:0x011f), top: B:36:0x0076 }] */
    /* JADX WARN: Type inference failed for: r1v3, types: [v3.c0, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(x3.f0 r10, java.lang.Object r11, boolean r12, r8.e r13) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v3.j0.k(x3.f0, java.lang.Object, boolean, r8.e):void");
    }

    public final x3.f0 l(Object obj) {
        y0.h0 h0Var;
        int i10;
        if (this.f9035c0 != 0) {
            m2.b bVar = (m2.b) this.P.o();
            int i11 = ((m2.e) bVar.Q).R - this.f9036d0;
            int i12 = i11 - this.f9035c0;
            int i13 = i11 - 1;
            int i14 = i13;
            while (true) {
                h0Var = this.U;
                if (i14 >= i12) {
                    Object g5 = h0Var.g((x3.f0) bVar.get(i14));
                    s8.j.c(g5);
                    if (s8.j.b(((c0) g5).f9001a, obj)) {
                        i10 = i14;
                        break;
                    }
                    i14--;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 == -1) {
                while (i13 >= i12) {
                    Object g10 = h0Var.g((x3.f0) bVar.get(i13));
                    s8.j.c(g10);
                    c0 c0Var = (c0) g10;
                    Object obj2 = c0Var.f9001a;
                    if (obj2 != x.f9084a && !this.R.n(obj, obj2)) {
                        i13--;
                    } else {
                        c0Var.f9001a = obj;
                        i14 = i13;
                        i10 = i14;
                        break;
                    }
                }
                i14 = i13;
            }
            if (i10 == -1) {
                return null;
            }
            if (i14 != i12) {
                i(i14, i12);
            }
            this.f9035c0--;
            x3.f0 f0Var = (x3.f0) bVar.get(i12);
            Object g11 = h0Var.g(f0Var);
            s8.j.c(g11);
            c0 c0Var2 = (c0) g11;
            c0Var2.f9006g = k2.s.x(Boolean.TRUE);
            c0Var2.e = true;
            c0Var2.f9004d = true;
            return f0Var;
        }
        return null;
    }
}
