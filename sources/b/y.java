package b;

import a8.u0;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.MainActivity;
import com.oxprobabillity.hardtack.l2;
import com.oxprobabillity.hardtack.wc;
import f0.f1;
import f0.g1;
import f0.j0;
import h2.k1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import k2.z0;
import l5.y0;
import org.maplibre.android.log.Logger;
import s.p1;
import z.a1;
import z.h1;
import z.x0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class y implements f1, z4.j, l5.g, i0.a, z.b0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ y(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // z.b0
    public void a(h1 h1Var) {
        ((l2) this.Q).a(h1Var);
    }

    @Override // i0.a
    /* renamed from: apply */
    public q6.a mo0apply(Object obj) {
        return (q6.a) ((k1) this.Q).g(obj);
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        q6.a aVar;
        int i10 = this.P;
        Object obj = this.Q;
        switch (i10) {
            case Logger.INFO /* 4 */:
                j0 j0Var = (j0) obj;
                synchronized (j0Var.f3207a) {
                    j0Var.e = iVar;
                }
                return "CameraRepository-deinit";
            case 5:
                n0.j jVar = (n0.j) obj;
                jVar.f6690p = iVar;
                return "SettableFuture hashCode: " + jVar.hashCode();
            case 6:
                ((n0.l) obj).f6707a0 = iVar;
                return "SurfaceOutputImpl close future complete";
            case 7:
            case j1.d.f4947d /* 9 */:
            case 11:
            case 12:
            default:
                z.s sVar = (z.s) obj;
                sVar.f10558n.e();
                j0 j0Var2 = sVar.f10546a;
                synchronized (j0Var2.f3207a) {
                    try {
                        if (j0Var2.f3208b.isEmpty()) {
                            aVar = j0Var2.f3210d;
                            if (aVar == null) {
                                aVar = i0.k.R;
                            }
                        } else {
                            z4.l lVar = j0Var2.f3210d;
                            if (lVar == null) {
                                lVar = f2.a.o(new y(4, j0Var2));
                                j0Var2.f3210d = lVar;
                            }
                            j0Var2.f3209c.addAll(j0Var2.f3208b.values());
                            for (f0.c0 c0Var : j0Var2.f3208b.values()) {
                                c0Var.a().a(new a3.d(7, j0Var2, c0Var), f2.g.w());
                            }
                            j0Var2.f3208b.clear();
                            aVar = lVar;
                        }
                    } finally {
                    }
                }
                aVar.a(new u0.s(2, sVar, iVar), sVar.f10549d);
                return "CameraX shutdownInternal";
            case 8:
                s.l lVar2 = (s.l) obj;
                lVar2.f8180c.execute(new a3.d(21, lVar2, iVar));
                return "updateSessionConfigAsync";
            case j1.d.f4948f /* 10 */:
                d6.a aVar2 = (d6.a) obj;
                ((Executor) aVar2.Q).execute(new a3.d(26, aVar2, iVar));
                return "FetchData for CameraAvailability";
            case 13:
                ((u0.v) obj).f8665k.set(iVar);
                return "textureViewImpl_waitForNextFrame";
            case 14:
                s.j jVar2 = (s.j) obj;
                jVar2.f8154c = iVar;
                return "RequestCompleteListener[" + jVar2 + "]";
        }
    }

    @Override // f0.f1
    public void c(g1 g1Var) {
        int i10 = this.P;
        Object obj = this.Q;
        switch (i10) {
            case Logger.DEBUG /* 3 */:
                ((u0) obj).getClass();
                try {
                    x0 g5 = g1Var.g();
                    if (g5 != null) {
                        f2.a.e();
                        f2.c.T("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + g5);
                        g5.close();
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    return;
                }
            case 11:
                p1 p1Var = (p1) obj;
                p1Var.getClass();
                try {
                    x0 g10 = g1Var.g();
                    if (g10 != null) {
                        p1Var.f8227c.k(g10);
                        return;
                    }
                    return;
                } catch (IllegalStateException e) {
                    f2.c.u("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
                    return;
                }
            default:
                a1 a1Var = (a1) obj;
                synchronized (a1Var.P) {
                    a1Var.R++;
                }
                a1Var.f(g1Var);
                return;
        }
    }

    public void d() {
        r8.e eVar = (r8.e) this.Q;
        synchronized (w2.l.f9156c) {
            w2.l.f9160h = d8.o.t0((List) w2.l.f9160h, eVar);
        }
    }

    public void e(Object obj) {
        int i10 = this.P;
        Object obj2 = this.Q;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((r8.c) ((z0) obj2).getValue()).g(obj);
                return;
            default:
                MainActivity mainActivity = (MainActivity) obj2;
                Map map = (Map) obj;
                MainActivity mainActivity2 = MainActivity.f1420k0;
                s8.j.f("r", map);
                b1.f1 f1Var = mainActivity.f1421i0;
                mainActivity.f1421i0 = null;
                if (f1Var != null) {
                    f1Var.g(map);
                }
                wc.f2330a.l();
                return;
        }
    }

    @Override // l5.g
    public y0 h(View view, y0 y0Var) {
        o5.g gVar = (o5.g) this.Q;
        ArrayList arrayList = gVar.f7068b;
        l5.u0 u0Var = y0Var.f6240a;
        e5.b b10 = e5.b.b(u0Var.g(519), u0Var.g(64));
        e5.b b11 = e5.b.b(u0Var.h(519), u0Var.h(64));
        if (!b10.equals(gVar.f7069c) || !b11.equals(gVar.f7070d)) {
            gVar.f7069c = b10;
            gVar.f7070d = b11;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                o5.c cVar = (o5.c) arrayList.get(size);
                cVar.f7064c = b10;
                cVar.f7065d = b11;
                cVar.c();
            }
        }
        return y0Var;
    }
}
