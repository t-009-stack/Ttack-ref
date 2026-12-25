package e0;

import a1.p1;
import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import b1.i2;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.l0;
import f0.a0;
import f0.f1;
import f0.g1;
import f0.h1;
import f0.q0;
import f0.v0;
import f0.w0;
import i0.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.maplibre.android.log.Logger;
import s.k1;
import s.t0;
import u0.v;
import z.m1;
import z.n1;
import z.r;
import z.s;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h implements f1, z4.j, m1, i0.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // z.m1
    public void a(z.j jVar) {
        p0.f fVar;
        n0.d dVar = (n0.d) this.Q;
        n1 n1Var = (n1) this.R;
        dVar.getClass();
        if (n1Var.f10503c.a() && jVar.f10494d) {
            fVar = p0.f.R;
        } else {
            fVar = p0.f.Q;
        }
        i2 i2Var = dVar.f6679a;
        p0.i.d((AtomicBoolean) i2Var.R, true);
        p0.i.c((Thread) i2Var.T);
        if (((p0.f) i2Var.f620b0) != fVar) {
            i2Var.f620b0 = fVar;
            i2Var.t(i2Var.Q);
        }
    }

    @Override // i0.a
    /* renamed from: apply */
    public q6.a mo0apply(Object obj) {
        switch (this.P) {
            case Logger.INFO /* 4 */:
                t0 t0Var = (t0) this.Q;
                h1 h1Var = (h1) this.R;
                t0Var.b();
                h1Var.a();
                return t0Var.m();
            default:
                k1 k1Var = (k1) this.Q;
                ArrayList arrayList = (ArrayList) this.R;
                List list = (List) obj;
                f2.c.q("SyncCaptureSessionBase", "[" + k1Var + "] getSurface done with results: " + list);
                if (list.isEmpty()) {
                    return new k(1, new IllegalArgumentException("Unable to open capture session without surfaces"));
                }
                if (list.contains(null)) {
                    return new k(1, new v0("Surface closed", (w0) arrayList.get(list.indexOf(null))));
                }
                return i0.i.c(list);
        }
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                n0.d dVar = (n0.d) this.Q;
                w wVar = (w) this.R;
                Map map = Collections.EMPTY_MAP;
                dVar.e(new l0(dVar, wVar, iVar), new s.f(0));
                return "Init GlRenderer";
            case Logger.DEBUG /* 3 */:
                o0.e eVar = (o0.e) this.Q;
                w wVar2 = (w) this.R;
                Map map2 = Collections.EMPTY_MAP;
                eVar.e(new l0(eVar, wVar2, iVar), new s.f(0));
                return "Init GlRenderer";
            case 7:
                a0 a0Var = (a0) this.Q;
                ArrayList arrayList = (ArrayList) this.R;
                s.i iVar2 = new s.i(iVar, a0Var);
                arrayList.add(iVar2);
                a0Var.s(f2.g.w(), iVar2);
                return "waitForCaptureResult";
            case 8:
                v vVar = (v) this.Q;
                Surface surface = (Surface) this.R;
                f2.c.q("TextureViewImpl", "Surface set on Preview.");
                vVar.f8662h.a(surface, f2.g.w(), new d(3, iVar));
                return "provideSurface[request=" + vVar.f8662h + " surface=" + surface + "]";
            case j1.d.f4948f /* 10 */:
                s sVar = (s) this.Q;
                Context context = (Context) this.R;
                Executor executor = sVar.f10549d;
                executor.execute(new r(sVar, context, executor, 1, iVar, SystemClock.elapsedRealtime()));
                return "CameraX initInternal";
            default:
                n1 n1Var = (n1) this.Q;
                ((AtomicReference) this.R).set(iVar);
                return "SurfaceRequest-surface-recreation(" + n1Var.hashCode() + ")";
        }
    }

    @Override // f0.f1
    public void c(g1 g1Var) {
        switch (this.P) {
            case 0:
                p1 p1Var = (p1) this.Q;
                f1 f1Var = (f1) this.R;
                p1Var.getClass();
                f1Var.c(p1Var);
                return;
            default:
                q0 q0Var = (q0) this.Q;
                f1 f1Var2 = (f1) this.R;
                q0Var.getClass();
                f1Var2.c(q0Var);
                return;
        }
    }

    public /* synthetic */ h(n0.d dVar, w wVar) {
        this.P = 1;
        Map map = Collections.EMPTY_MAP;
        this.Q = dVar;
        this.R = wVar;
    }

    public /* synthetic */ h(o0.e eVar, w wVar) {
        this.P = 3;
        Map map = Collections.EMPTY_MAP;
        this.Q = eVar;
        this.R = wVar;
    }

    public /* synthetic */ h(u0.c cVar, a0 a0Var, ArrayList arrayList) {
        this.P = 7;
        this.Q = a0Var;
        this.R = arrayList;
    }
}
