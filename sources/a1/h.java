package a1;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.MotionEvent;
import b1.s1;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Map;
import k2.u2;
import org.maplibre.android.log.Logger;
import v3.t1;
import v3.u1;
import v3.v1;
import v3.w1;
import x3.c2;
import x3.z1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i10, Object obj) {
        super(1);
        this.Q = i10;
        this.R = obj;
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [v3.c1, x3.a] */
    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.Q;
        float f10 = 0.0f;
        int i11 = 0;
        h8.c cVar = null;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.R;
        switch (i10) {
            case 0:
                return Boolean.valueOf(s8.j.b(obj, obj2));
            case BuildConfig.VERSION_CODE /* 1 */:
                b1.r rVar = (b1.r) obj;
                float f11 = rVar.f661b;
                if (f11 < 0.0f) {
                    f11 = 0.0f;
                }
                float f12 = 1.0f;
                if (f11 > 1.0f) {
                    f11 = 1.0f;
                }
                float f13 = rVar.f662c;
                float f14 = -0.5f;
                if (f13 < -0.5f) {
                    f13 = -0.5f;
                }
                float f15 = 0.5f;
                if (f13 > 0.5f) {
                    f13 = 0.5f;
                }
                float f16 = rVar.f663d;
                if (f16 >= -0.5f) {
                    f14 = f16;
                }
                if (f14 <= 0.5f) {
                    f15 = f14;
                }
                float f17 = rVar.f660a;
                if (f17 >= 0.0f) {
                    f10 = f17;
                }
                if (f10 <= 1.0f) {
                    f12 = f10;
                }
                return new f3.s(f3.s.a(f3.y.b(f11, f13, f15, f12, g3.d.f3836x), (g3.c) obj2));
            case Logger.VERBOSE /* 2 */:
                return Boolean.valueOf(!s8.j.b(obj, ((s1) obj2).f668d.getValue()));
            case Logger.DEBUG /* 3 */:
                ((f3.l0) obj).d(((Number) ((u2) obj2).getValue()).floatValue());
                return a0Var;
            case Logger.INFO /* 4 */:
                b3.f fVar = (b3.f) obj;
                if (!fVar.P.f9666c0) {
                    return z1.Q;
                }
                b3.f fVar2 = fVar.f795e0;
                if (fVar2 != null) {
                    h hVar = new h(4, (p1) obj2);
                    if (hVar.g(fVar2) == z1.P) {
                        x3.l.B(fVar2, hVar);
                    }
                }
                fVar.f795e0 = null;
                fVar.f794d0 = null;
                return z1.P;
            case 5:
                x3.h0 h0Var = (x3.h0) obj;
                ((d2.d0) obj2).g(h0Var);
                h0Var.a();
                return a0Var;
            case 6:
                f3.l0 l0Var = (f3.l0) obj;
                c3.o oVar = (c3.o) obj2;
                l0Var.i(l0Var.b() * oVar.f1329a);
                l0Var.l(oVar.f1330b);
                l0Var.f(oVar.f1331c);
                l0Var.e(oVar.f1332d);
                l0Var.m(oVar.e);
                return a0Var;
            case 7:
                if (((Throwable) obj) != null) {
                    ((CancellationSignal) obj2).cancel();
                }
                return a0Var;
            case 8:
                f3.l0 l0Var2 = (f3.l0) obj;
                f3.p0 p0Var = (f3.p0) obj2;
                l0Var2.g(p0Var.f3564d0);
                l0Var2.h(p0Var.f3565e0);
                l0Var2.d(p0Var.f3566f0);
                l0Var2.q(0.0f);
                l0Var2.i(p0Var.f3567g0);
                float f18 = p0Var.f3568h0;
                if (l0Var2.X != f18) {
                    l0Var2.P |= 1024;
                    l0Var2.X = f18;
                }
                float f19 = p0Var.f3569i0;
                if (l0Var2.Y != f19) {
                    l0Var2.P |= 2048;
                    l0Var2.Y = f19;
                }
                l0Var2.n(p0Var.f3570j0);
                l0Var2.l(p0Var.f3571k0);
                l0Var2.f(p0Var.f3572l0);
                l0Var2.e(p0Var.f3573m0);
                l0Var2.m(p0Var.f3574n0);
                if (l0Var2.f3547c0 != 0) {
                    l0Var2.P |= 32768;
                    l0Var2.f3547c0 = 0;
                }
                int i12 = p0Var.f3575o0;
                if (l0Var2.f3551g0 != i12) {
                    l0Var2.P |= 524288;
                    l0Var2.f3551g0 = i12;
                }
                return a0Var;
            case j1.d.f4947d /* 9 */:
                f4.x.f((f4.a0) obj, ((f4.j) obj2).f3621a);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                f4.x.c((f4.a0) obj, (String) obj2);
                return a0Var;
            case 11:
                ((List) obj).add((Float) ((n1.x0) obj2).a());
                return true;
            case 12:
                h3.e eVar = (h3.e) obj;
                i3.b bVar = (i3.b) obj2;
                f3.i iVar = bVar.f4650l;
                if (bVar.f4652n && bVar.f4661w && iVar != null) {
                    a8.u0 G = eVar.G();
                    long u10 = G.u();
                    G.n().m();
                    try {
                        ((a8.u0) ((h3.c) G.R).Q).n().l(iVar);
                        bVar.c(eVar);
                    } finally {
                        a.s(G, u10);
                    }
                } else {
                    bVar.c(eVar);
                }
                return a0Var;
            case 13:
                k3.b0 b0Var = (k3.b0) obj;
                k3.b bVar2 = (k3.b) obj2;
                bVar2.g(b0Var);
                r8.c cVar2 = bVar2.f5741i;
                if (cVar2 != null) {
                    cVar2.g(b0Var);
                }
                return a0Var;
            case 14:
                ((r3.b0) ((r3.a0) obj2).g()).g((MotionEvent) obj);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                Throwable th = (Throwable) obj;
                r3.k0 k0Var = (r3.k0) obj2;
                d9.k kVar = k0Var.R;
                if (kVar != null) {
                    kVar.t(th);
                }
                k0Var.R = null;
                return a0Var;
            case 16:
                x3.a aVar = (x3.a) obj;
                x3.g0 g0Var = (x3.g0) obj2;
                if (aVar.T() != Integer.MAX_VALUE) {
                    if (aVar.d().f9324b) {
                        aVar.y();
                    }
                    for (Map.Entry entry : aVar.d().f9330i.entrySet()) {
                        x3.g0.a(g0Var, (v3.a) entry.getKey(), ((Number) entry.getValue()).intValue(), aVar.q());
                    }
                    x3.c1 c1Var = aVar.q().f9266f0;
                    s8.j.c(c1Var);
                    while (!c1Var.equals(g0Var.f9323a.q())) {
                        for (v3.a aVar2 : g0Var.b(c1Var).keySet()) {
                            x3.g0.a(g0Var, aVar2, g0Var.c(c1Var, aVar2), c1Var);
                        }
                        c1Var = c1Var.f9266f0;
                        s8.j.c(c1Var);
                    }
                }
                return a0Var;
            case 17:
                ((m2.e) obj2).b((y2.p) obj);
                return Boolean.TRUE;
            case 18:
                ((x3.f0) obj2).b0((u4.c) obj);
                return a0Var;
            case 19:
                e3.c cVar3 = (e3.c) obj;
                x4.o oVar2 = (x4.o) obj2;
                if (oVar2.f9666c0) {
                    d9.z.r(oVar2.C0(), null, null, new h9.e(oVar2, cVar3, cVar, 7), 3);
                }
                return a0Var;
            case 20:
                return Boolean.valueOf(((d3.c0) obj).V0(((d3.f) obj2).f2820a));
            case 21:
                x3.k0 k0Var2 = (x3.k0) obj;
                y3.t tVar = ((y3.k) obj2).f9744e0;
                if (tVar.getInsetsListener().V.h() > 0) {
                    y0.w wVar = v1.f9070a;
                    k0Var2.P = true;
                    x3.n0 n0Var = k0Var2.S;
                    v3.u C0 = n0Var.C0();
                    if (u4.j.a(k0Var2.Q, 9223372034707292159L)) {
                        k0Var2.Q = f2.h.l0(C0.a(0L));
                        k0Var2.R = C0.M();
                    }
                    n0Var.E0().f9312w0.b();
                    long M = C0.M();
                    y0.h0 h0Var2 = tVar.getInsetsListener().U;
                    int i13 = (int) (M >> 32);
                    int i14 = (int) (M & 4294967295L);
                    for (t1 t1Var : v1.f9071b) {
                        Object g5 = h0Var2.g(t1Var);
                        s8.j.c(g5);
                        w1 w1Var = (w1) g5;
                        u1 u1Var = (u1) t1Var;
                        v1.a(k0Var2, u1Var.f9066c, w1Var.f9080h, i13, i14);
                        if (((Boolean) w1Var.f9075b.getValue()).booleanValue()) {
                            v1.a(k0Var2, w1Var.f9078f, w1Var.f9082j, i13, i14);
                            v1.a(k0Var2, w1Var.f9079g, w1Var.f9083k, i13, i14);
                        }
                        v1.a(k0Var2, u1Var.f9067d, w1Var.f9081i, i13, i14);
                    }
                    y0.d0 d0Var = tVar.getInsetsListener().W;
                    if (d0Var.i()) {
                        w2.p pVar = tVar.getInsetsListener().X;
                        Object[] objArr = d0Var.f9559a;
                        int i15 = d0Var.f9560b;
                        while (i11 < i15) {
                            k2.z0 z0Var = (k2.z0) objArr[i11];
                            v3.n nVar = (v3.n) pVar.get(i11);
                            Rect rect = (Rect) z0Var.getValue();
                            k0Var2.a(nVar.b(), rect.left);
                            k0Var2.a(nVar.d(), rect.top);
                            k0Var2.a(nVar.c(), rect.right);
                            k0Var2.a(nVar.a(), rect.bottom);
                            i11++;
                        }
                    }
                }
                return a0Var;
            case 22:
                return Boolean.valueOf(((y0.k) obj2).a(((f4.r) obj).f3669g));
            case 23:
                return Boolean.valueOf(y3.f0.c((f4.r) obj, (Resources) obj2));
            case 24:
                return new c.b(14, (y3.h1) obj2);
            case 25:
                if (y3.k1.f9751b.compareAndSet(false, true)) {
                    ((f9.c) obj2).r(a0Var);
                }
                return a0Var;
            case 26:
                h3.e eVar2 = (h3.e) obj;
                f3.r n9 = eVar2.G().n();
                r8.e eVar3 = ((y3.l1) obj2).S;
                if (eVar3 != null) {
                    eVar3.e(n9, (i3.b) eVar2.G().Q);
                }
                return a0Var;
            default:
                n4.m mVar = (n4.m) obj;
                b2.a0 a0Var2 = mVar.f6855b;
                if (a0Var2 != null) {
                    mVar.a(a0Var2);
                    mVar.f6855b = null;
                }
                y3.p1 p1Var = (y3.p1) obj2;
                m2.e eVar4 = p1Var.f9777d;
                Object[] objArr2 = eVar4.P;
                int i16 = eVar4.R;
                while (true) {
                    if (i11 < i16) {
                        if (!s8.j.b((c2) objArr2[i11], mVar)) {
                            i11++;
                        }
                    } else {
                        i11 = -1;
                    }
                }
                if (i11 >= 0) {
                    eVar4.k(i11);
                }
                if (eVar4.R == 0) {
                    p1Var.f9775b.a();
                }
                return a0Var;
        }
    }
}
