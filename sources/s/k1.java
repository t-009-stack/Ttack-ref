package s;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import com.oxprobabillity.hardtack.l2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 extends h1 {

    /* renamed from: b, reason: collision with root package name */
    public final b1 f8159b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.k f8160c;

    /* renamed from: d, reason: collision with root package name */
    public final h0.e f8161d;
    public s0 e;

    /* renamed from: f, reason: collision with root package name */
    public r0 f8162f;

    /* renamed from: g, reason: collision with root package name */
    public z4.l f8163g;

    /* renamed from: h, reason: collision with root package name */
    public z4.i f8164h;

    /* renamed from: i, reason: collision with root package name */
    public i0.d f8165i;

    /* renamed from: n, reason: collision with root package name */
    public final h0.e f8170n;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f8172p;

    /* renamed from: q, reason: collision with root package name */
    public i0.m f8173q;

    /* renamed from: r, reason: collision with root package name */
    public final w.a f8174r;

    /* renamed from: s, reason: collision with root package name */
    public final r0 f8175s;

    /* renamed from: t, reason: collision with root package name */
    public final e0.i f8176t;

    /* renamed from: u, reason: collision with root package name */
    public final l0.b f8177u;

    /* renamed from: a, reason: collision with root package name */
    public final Object f8158a = new Object();

    /* renamed from: j, reason: collision with root package name */
    public List f8166j = null;

    /* renamed from: k, reason: collision with root package name */
    public boolean f8167k = false;

    /* renamed from: l, reason: collision with root package name */
    public boolean f8168l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8169m = false;

    /* renamed from: o, reason: collision with root package name */
    public final Object f8171o = new Object();

    /* renamed from: v, reason: collision with root package name */
    public final AtomicBoolean f8178v = new AtomicBoolean(false);

    public k1(Handler handler, com.oxprobabillity.hardtack.i1 i1Var, com.oxprobabillity.hardtack.i1 i1Var2, h0.e eVar, h0.k kVar, b1 b1Var) {
        this.f8159b = b1Var;
        this.f8160c = kVar;
        this.f8161d = eVar;
        this.f8174r = new w.a(i1Var, i1Var2);
        this.f8176t = new e0.i(i1Var.g(CaptureSessionStuckQuirk.class) || i1Var.g(IncorrectCaptureStateQuirk.class));
        this.f8175s = new r0(i1Var2);
        this.f8177u = new l0.b(i1Var2);
        this.f8170n = eVar;
    }

    @Override // s.h1
    public final void a(k1 k1Var) {
        Objects.requireNonNull(this.e);
        this.e.a(k1Var);
    }

    @Override // s.h1
    public final void b(k1 k1Var) {
        Objects.requireNonNull(this.e);
        this.e.b(k1Var);
    }

    @Override // s.h1
    public final void c(k1 k1Var) {
        z4.l lVar;
        synchronized (this.f8171o) {
            this.f8174r.a(this.f8172p);
        }
        k("onClosed()");
        synchronized (this.f8158a) {
            try {
                if (!this.f8167k) {
                    this.f8167k = true;
                    f2.c.j("Need to call openCaptureSession before using this API.", this.f8163g);
                    lVar = this.f8163g;
                } else {
                    lVar = null;
                }
            } finally {
            }
        }
        synchronized (this.f8158a) {
            try {
                List list = this.f8166j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((f0.w0) it.next()).b();
                    }
                    this.f8166j = null;
                }
            } finally {
            }
        }
        this.f8176t.o();
        if (lVar != null) {
            lVar.Q.a(new i1(this, k1Var, 0), f2.g.w());
        }
    }

    @Override // s.h1
    public final void d(k1 k1Var) {
        Objects.requireNonNull(this.e);
        synchronized (this.f8158a) {
            try {
                List list = this.f8166j;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((f0.w0) it.next()).b();
                    }
                    this.f8166j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8176t.o();
        b1 b1Var = this.f8159b;
        b1Var.h(this);
        synchronized (b1Var.f8084c) {
            ((LinkedHashSet) b1Var.f8086f).remove(this);
        }
        this.e.d(k1Var);
    }

    @Override // s.h1
    public final void e(k1 k1Var) {
        ArrayList arrayList;
        k("Session onConfigured()");
        r0 r0Var = this.f8175s;
        b1 b1Var = this.f8159b;
        synchronized (b1Var.f8084c) {
            arrayList = new ArrayList((LinkedHashSet) b1Var.f8086f);
        }
        ArrayList i10 = this.f8159b.i();
        int i11 = 0;
        if (((CaptureSessionOnClosedNotCalledQuirk) r0Var.Q) != null) {
            LinkedHashSet<k1> linkedHashSet = new LinkedHashSet();
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                k1 k1Var2 = (k1) obj;
                if (k1Var2 == k1Var) {
                    break;
                } else {
                    linkedHashSet.add(k1Var2);
                }
            }
            for (k1 k1Var3 : linkedHashSet) {
                k1Var3.getClass();
                k1Var3.d(k1Var3);
            }
        }
        Objects.requireNonNull(this.e);
        b1 b1Var2 = this.f8159b;
        synchronized (b1Var2.f8084c) {
            ((LinkedHashSet) b1Var2.f8085d).add(this);
            ((LinkedHashSet) b1Var2.f8086f).remove(this);
        }
        b1Var2.h(this);
        this.e.e(k1Var);
        if (((CaptureSessionOnClosedNotCalledQuirk) r0Var.Q) != null) {
            LinkedHashSet<k1> linkedHashSet2 = new LinkedHashSet();
            int size2 = i10.size();
            while (i11 < size2) {
                Object obj2 = i10.get(i11);
                i11++;
                k1 k1Var4 = (k1) obj2;
                if (k1Var4 == k1Var) {
                    break;
                } else {
                    linkedHashSet2.add(k1Var4);
                }
            }
            for (k1 k1Var5 : linkedHashSet2) {
                k1Var5.getClass();
                k1Var5.c(k1Var5);
            }
        }
    }

    @Override // s.h1
    public final void f(k1 k1Var) {
        Objects.requireNonNull(this.e);
        this.e.f(k1Var);
    }

    @Override // s.h1
    public final void g(k1 k1Var) {
        z4.l lVar;
        synchronized (this.f8158a) {
            try {
                if (!this.f8169m) {
                    this.f8169m = true;
                    f2.c.j("Need to call openCaptureSession before using this API.", this.f8163g);
                    lVar = this.f8163g;
                } else {
                    lVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (lVar != null) {
            lVar.Q.a(new i1(this, k1Var, 1), f2.g.w());
        }
    }

    @Override // s.h1
    public final void h(k1 k1Var, Surface surface) {
        Objects.requireNonNull(this.e);
        this.e.h(k1Var, surface);
    }

    public final void i() {
        if (!this.f8178v.compareAndSet(false, true)) {
            k("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f8177u.f5987a) {
            try {
                k("Call abortCaptures() before closing session.");
                f2.c.j("Need to call openCaptureSession before using this API.", this.f8162f);
                ((CameraCaptureSession) ((l0.a) this.f8162f.Q).Q).abortCaptures();
            } catch (Exception e) {
                k("Exception when calling abortCaptures()" + e);
            }
        }
        k("Session call close()");
        this.f8176t.c().a(new j1(this, 1), this.f8160c);
    }

    public final void j(CameraCaptureSession cameraCaptureSession) {
        if (this.f8162f == null) {
            this.f8162f = new r0(cameraCaptureSession);
        }
    }

    public final void k(String str) {
        f2.c.q("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    public final boolean l() {
        boolean z3;
        synchronized (this.f8158a) {
            if (this.f8163g != null) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public final q6.a m(CameraDevice cameraDevice, u.n nVar, List list) {
        q6.a d10;
        synchronized (this.f8171o) {
            try {
                ArrayList i10 = this.f8159b.i();
                ArrayList arrayList = new ArrayList();
                int size = i10.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = i10.get(i11);
                    i11++;
                    k1 k1Var = (k1) obj;
                    arrayList.add(f2.a.o(new i0.f(k1Var.f8176t.c(), k1Var.f8170n, 1500L)));
                }
                i0.m mVar = new i0.m(new ArrayList(arrayList), false, f2.g.w());
                this.f8173q = mVar;
                d10 = i0.i.d(i0.i.g(i0.d.b(mVar), new l2(this, cameraDevice, nVar, list), this.f8160c));
            } catch (Throwable th) {
                throw th;
            }
        }
        return d10;
    }

    public final int n(List list, CameraCaptureSession.CaptureCallback captureCallback) {
        f2.c.j("Need to call openCaptureSession before using this API.", this.f8162f);
        return ((CameraCaptureSession) ((l0.a) this.f8162f.Q).Q).setRepeatingBurstRequests(list, this.f8160c, captureCallback);
    }

    public final int o(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) {
        CameraCaptureSession.CaptureCallback b10 = this.f8176t.b(captureCallback);
        f2.c.j("Need to call openCaptureSession before using this API.", this.f8162f);
        return ((CameraCaptureSession) ((l0.a) this.f8162f.Q).Q).setSingleRepeatingRequest(captureRequest, this.f8160c, b10);
    }

    public final q6.a p(ArrayList arrayList) {
        synchronized (this.f8158a) {
            try {
                if (this.f8168l) {
                    return new i0.k(1, new CancellationException("Opener is disabled"));
                }
                i0.b g5 = i0.i.g(i0.d.b(z.c.N(arrayList, this.f8160c, this.f8161d)), new e0.h(5, this, arrayList), this.f8160c);
                this.f8165i = g5;
                return i0.i.d(g5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q() {
        boolean z3;
        synchronized (this.f8171o) {
            try {
                if (l()) {
                    this.f8174r.a(this.f8172p);
                } else {
                    i0.m mVar = this.f8173q;
                    if (mVar != null) {
                        mVar.cancel(true);
                    }
                }
                i0.d dVar = null;
                try {
                    synchronized (this.f8158a) {
                        try {
                            if (!this.f8168l) {
                                i0.d dVar2 = this.f8165i;
                                if (dVar2 != null) {
                                    dVar = dVar2;
                                }
                                this.f8168l = true;
                            }
                            z3 = !l();
                        } finally {
                        }
                    }
                } finally {
                    if (dVar != null) {
                        dVar.cancel(true);
                    }
                }
            } finally {
            }
        }
        return z3;
    }

    public final r0 r() {
        this.f8162f.getClass();
        return this.f8162f;
    }
}
