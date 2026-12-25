package z;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import b1.e2;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ s Q;
    public final /* synthetic */ Executor R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ z4.i V;

    public /* synthetic */ r(s sVar, Context context, Executor executor, int i10, z4.i iVar, long j7) {
        this.Q = sVar;
        this.U = context;
        this.R = executor;
        this.T = i10;
        this.V = iVar;
        this.S = j7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                s sVar = this.Q;
                Context context = this.U;
                Executor executor = this.R;
                int i10 = this.T;
                z4.i iVar = this.V;
                long j7 = this.S;
                Trace.beginSection(f2.d.E("CX:initAndRetryRecursively"));
                Context A = f2.g.A(context);
                try {
                    try {
                    } catch (f0.o0 | RuntimeException | z0 e) {
                        f1 b10 = sVar.f10556l.b(new f0.g0(j7, e));
                        if (k6.a.a()) {
                            Trace.setCounter(f2.d.E("CX:CameraProvider-RetryStatus"), r3.f3185a);
                        }
                        sVar.f10558n.e();
                        if (b10.f10471b && i10 < Integer.MAX_VALUE) {
                            f2.c.U("CameraX", "Retry init. Start time " + j7 + " current time " + SystemClock.elapsedRealtime(), e);
                            sVar.e.postDelayed(new r(sVar, executor, j7, i10, A, iVar), "retry_token", b10.f10470a);
                        } else {
                            synchronized (sVar.f10547b) {
                                sVar.f10559o = 3;
                                if (b10.f10472c) {
                                    synchronized (sVar.f10547b) {
                                        sVar.f10559o = 4;
                                        iVar.a(null);
                                    }
                                } else if (e instanceof f0.o0) {
                                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((f0.o0) e).P;
                                    f2.c.v("CameraX", str, e);
                                    iVar.b(new Exception(new Exception(str)));
                                } else if (e instanceof z0) {
                                    iVar.b(e);
                                } else {
                                    iVar.b(new Exception(e));
                                }
                            }
                        }
                    }
                    if (sVar.f10548c.m() != null) {
                        f0.f fVar = new f0.f(sVar.f10549d, sVar.e);
                        p g5 = sVar.f10548c.g();
                        long p5 = sVar.f10548c.p();
                        if (sVar.f10548c.t() != null) {
                            s.j0 j0Var = new s.j0(A);
                            sVar.f10553i = j0Var;
                            b2.s sVar2 = new b2.s(j0Var);
                            sVar.f10554j = sVar2;
                            sVar.f10551g = new s.m(A, fVar, g5, p5, sVar.f10548c, sVar2);
                            if (sVar.f10548c.q() != null) {
                                s.m mVar = sVar.f10551g;
                                s.g0 a10 = q.b.a(A, mVar.e, mVar.a());
                                sVar.f10552h = a10;
                                sVar.f10554j.R = a10;
                                if (executor instanceof m) {
                                    ((m) executor).a(sVar.f10551g);
                                }
                                sVar.f10546a.d(sVar.f10551g);
                                x.a aVar = sVar.f10551g.f8204b;
                                aVar.getClass();
                                sVar.f10555k = new e2(sVar.f10546a, aVar, sVar.f10553i, sVar.f10554j);
                                Iterator it = sVar.f10546a.c().iterator();
                                while (it.hasNext()) {
                                    ((f0.c0) it.next()).o().i(sVar.f10555k);
                                }
                                sVar.f10558n.f(sVar.f10551g, sVar.f10546a);
                                f0.f0 f0Var = sVar.f10558n;
                                s.g0 g0Var = sVar.f10552h;
                                f0Var.getClass();
                                s8.j.f("listener", g0Var);
                                f0Var.f3174i.add(g0Var);
                                f0.f0 f0Var2 = sVar.f10558n;
                                x.a aVar2 = sVar.f10551g.f8204b;
                                f0Var2.getClass();
                                s8.j.f("listener", aVar2);
                                f0Var2.f3174i.add(aVar2);
                                f0.p0.a(A, sVar.f10546a, g5);
                                if (i10 > 1 && k6.a.a()) {
                                    Trace.setCounter(f2.d.E("CX:CameraProvider-RetryStatus"), -1);
                                }
                                synchronized (sVar.f10547b) {
                                    sVar.f10559o = 4;
                                }
                                iVar.a(null);
                                return;
                            }
                            throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                        }
                        throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                    }
                    throw new Exception(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                } finally {
                    Trace.endSection();
                }
            default:
                s sVar3 = this.Q;
                Executor executor2 = this.R;
                executor2.execute(new r(sVar3, this.U, executor2, this.T + 1, this.V, this.S));
                return;
        }
    }

    public /* synthetic */ r(s sVar, Executor executor, long j7, int i10, Context context, z4.i iVar) {
        this.Q = sVar;
        this.R = executor;
        this.S = j7;
        this.T = i10;
        this.U = context;
        this.V = iVar;
    }
}
