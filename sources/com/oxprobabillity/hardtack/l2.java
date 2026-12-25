package com.oxprobabillity.hardtack;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l2 implements z.b0, z4.j, i0.a {
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ l2(Object obj, Object obj2, Object obj3, Object obj4) {
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    @Override // z.b0
    public void a(z.h1 h1Var) {
        Executor executor = (Executor) this.P;
        b2.s sVar = (b2.s) this.Q;
        s8.q qVar = (s8.q) this.R;
        k2.z0 z0Var = (k2.z0) this.S;
        try {
            String A = sVar.A(h1Var);
            f2.g.q(h1Var, null);
            if (A != null) {
                executor.execute(new l0(qVar, A, z0Var));
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f2.g.q(h1Var, th);
                throw th2;
            }
        }
    }

    @Override // i0.a
    /* renamed from: apply */
    public q6.a mo0apply(Object obj) {
        s.k1 k1Var = (s.k1) this.P;
        CameraDevice cameraDevice = (CameraDevice) this.Q;
        u.n nVar = (u.n) this.R;
        List list = (List) this.S;
        if (k1Var.f8177u.f5987a) {
            ArrayList i10 = k1Var.f8159b.i();
            int size = i10.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj2 = i10.get(i11);
                i11++;
                ((s.k1) obj2).i();
            }
        }
        k1Var.k("start openCaptureSession");
        synchronized (k1Var.f8158a) {
            try {
                if (k1Var.f8168l) {
                    return new i0.k(1, new CancellationException("Opener is disabled"));
                }
                s.b1 b1Var = k1Var.f8159b;
                synchronized (b1Var.f8084c) {
                    ((LinkedHashSet) b1Var.f8086f).add(k1Var);
                }
                z4.l o10 = f2.a.o(new l2(k1Var, list, new s.r0(cameraDevice), nVar));
                k1Var.f8163g = o10;
                s.r0 r0Var = new s.r0(2, k1Var);
                o10.a(new i0.h(0, o10, r0Var), f2.g.w());
                return i0.i.d(k1Var.f8163g);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        boolean z3;
        String str;
        s.k1 k1Var = (s.k1) this.P;
        List list = (List) this.Q;
        s.r0 r0Var = (s.r0) this.R;
        u.n nVar = (u.n) this.S;
        synchronized (k1Var.f8158a) {
            try {
                synchronized (k1Var.f8158a) {
                    synchronized (k1Var.f8158a) {
                        try {
                            List list2 = k1Var.f8166j;
                            if (list2 != null) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    ((f0.w0) it.next()).b();
                                }
                                k1Var.f8166j = null;
                            }
                        } finally {
                        }
                    }
                    z3 = false;
                    if (!list.isEmpty()) {
                        int i10 = 0;
                        do {
                            try {
                                ((f0.w0) list.get(i10)).d();
                                i10++;
                            } catch (f0.v0 e) {
                                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                                    ((f0.w0) list.get(i11)).b();
                                }
                                throw e;
                            }
                        } while (i10 < list.size());
                    }
                    k1Var.f8166j = list;
                }
                if (k1Var.f8164h == null) {
                    z3 = true;
                }
                f2.c.m("The openCaptureSessionCompleter can only set once!", z3);
                k1Var.f8164h = iVar;
                t.c cVar = (t.c) r0Var.Q;
                cVar.getClass();
                SessionConfiguration sessionConfiguration = nVar.f8630a.f8629a;
                sessionConfiguration.getClass();
                try {
                    ((CameraDevice) cVar.f7591a).createCaptureSession(sessionConfiguration);
                    str = "openCaptureSession[session=" + k1Var + "]";
                } catch (CameraAccessException e10) {
                    throw new t.a(e10);
                }
            } finally {
            }
        }
        return str;
    }
}
