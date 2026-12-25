package s;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import b1.g2;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final h0.k f8046a;

    /* renamed from: b, reason: collision with root package name */
    public final h0.e f8047b;

    /* renamed from: c, reason: collision with root package name */
    public z f8048c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f8049d;
    public final g2 e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f8050f;

    public a0(b0 b0Var, h0.k kVar, h0.e eVar, long j7) {
        this.f8050f = b0Var;
        this.f8046a = kVar;
        this.f8047b = eVar;
        this.e = new g2(this, j7);
    }

    public final boolean a() {
        if (this.f8049d == null) {
            return false;
        }
        this.f8050f.w("Cancelling scheduled re-open: " + this.f8048c, null);
        this.f8048c.Q = true;
        this.f8048c = null;
        this.f8049d.cancel(false);
        this.f8049d = null;
        return true;
    }

    public final void b() {
        boolean z3;
        boolean z10 = true;
        if (this.f8048c == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m(null, z3);
        if (this.f8049d != null) {
            z10 = false;
        }
        f2.c.m(null, z10);
        g2 g2Var = this.e;
        g2Var.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        if (g2Var.Q == -1) {
            g2Var.Q = uptimeMillis;
        }
        long j7 = uptimeMillis - g2Var.Q;
        long b10 = g2Var.b();
        b0 b0Var = this.f8050f;
        if (j7 >= b10) {
            g2Var.Q = -1L;
            f2.c.u("Camera2CameraImpl", "Camera reopening attempted for " + g2Var.b() + "ms without success.");
            b0Var.H(4, null, false);
            return;
        }
        this.f8048c = new z(this, this.f8046a);
        b0Var.w("Attempting camera re-open in " + g2Var.a() + "ms: " + this.f8048c + " activeResuming = " + b0Var.v0, null);
        this.f8049d = this.f8047b.schedule(this.f8048c, (long) g2Var.a(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        b0 b0Var = this.f8050f;
        if (b0Var.v0) {
            int i10 = b0Var.Z;
            if (i10 == 1 || i10 == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        boolean z3;
        this.f8050f.w("CameraDevice.onClosed()", null);
        if (this.f8050f.Y == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("Unexpected onClose callback on camera device: " + cameraDevice, z3);
        int h6 = y.h(this.f8050f.A0);
        if (h6 != 1 && h6 != 5) {
            if (h6 != 6 && h6 != 7) {
                throw new IllegalStateException("Camera closed while in state: ".concat(y.i(this.f8050f.A0)));
            }
            b0 b0Var = this.f8050f;
            int i10 = b0Var.Z;
            if (i10 != 0) {
                b0Var.w("Camera closed due to error: ".concat(b0.y(i10)), null);
                b();
                return;
            } else {
                b0Var.L(false);
                return;
            }
        }
        f2.c.m(null, this.f8050f.f8061e0.isEmpty());
        this.f8050f.u();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f8050f.w("CameraDevice.onDisconnected()", null);
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i10) {
        boolean z3;
        int i11;
        b0 b0Var = this.f8050f;
        b0Var.Y = cameraDevice;
        b0Var.Z = i10;
        l0.a aVar = b0Var.f8081z0;
        ((b0) aVar.R).w("Camera receive onErrorCallback", null);
        aVar.r();
        int h6 = y.h(this.f8050f.A0);
        if (h6 != 1) {
            switch (h6) {
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                case j1.d.f4947d /* 9 */:
                case j1.d.f4948f /* 10 */:
                    String id = cameraDevice.getId();
                    String y5 = b0.y(i10);
                    String g5 = y.g(this.f8050f.A0);
                    StringBuilder e = y.e("CameraDevice.onError(): ", id, " failed with ", y5, " while in ");
                    e.append(g5);
                    e.append(" state. Will attempt recovering from error.");
                    f2.c.q("Camera2CameraImpl", e.toString());
                    boolean z10 = false;
                    if (this.f8050f.A0 != 9 && this.f8050f.A0 != 10 && this.f8050f.A0 != 11 && this.f8050f.A0 != 8 && this.f8050f.A0 != 7) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    f2.c.m("Attempt to handle open error from non open state: ".concat(y.i(this.f8050f.A0)), z3);
                    int i12 = 3;
                    if (i10 != 1 && i10 != 2 && i10 != 4) {
                        f2.c.u("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + b0.y(i10) + " closing camera.");
                        if (i10 == 3) {
                            i11 = 5;
                        } else {
                            i11 = 6;
                        }
                        this.f8050f.H(6, new z.e(i11, null), true);
                        this.f8050f.t();
                        return;
                    }
                    f2.c.q("Camera2CameraImpl", y.d("Attempt to reopen camera[", cameraDevice.getId(), "] after error[", b0.y(i10), "]"));
                    b0 b0Var2 = this.f8050f;
                    if (b0Var2.Z != 0) {
                        z10 = true;
                    }
                    f2.c.m("Can only reopen camera device after error if the camera device is actually in an error state.", z10);
                    if (i10 != 1) {
                        if (i10 == 2) {
                            i12 = 1;
                        }
                    } else {
                        i12 = 2;
                    }
                    b0Var2.H(8, new z.e(i12, null), true);
                    b0Var2.t();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: ".concat(y.i(this.f8050f.A0)));
            }
        }
        String id2 = cameraDevice.getId();
        String y10 = b0.y(i10);
        String g10 = y.g(this.f8050f.A0);
        StringBuilder e10 = y.e("CameraDevice.onError(): ", id2, " failed with ", y10, " while in ");
        e10.append(g10);
        e10.append(" state. Will finish closing camera.");
        f2.c.u("Camera2CameraImpl", e10.toString());
        this.f8050f.t();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f8050f.w("CameraDevice.onOpened()", null);
        b0 b0Var = this.f8050f;
        b0Var.Y = cameraDevice;
        b0Var.Z = 0;
        this.e.Q = -1L;
        int h6 = y.h(b0Var.A0);
        if (h6 != 1 && h6 != 5) {
            if (h6 != 6 && h6 != 7 && h6 != 8) {
                throw new IllegalStateException("onOpened() should not be possible from state: ".concat(y.i(this.f8050f.A0)));
            }
            this.f8050f.G(10);
            f0.l0 l0Var = this.f8050f.f8065i0;
            String id = cameraDevice.getId();
            b0 b0Var2 = this.f8050f;
            if (l0Var.e(id, b0Var2.f8064h0.c(b0Var2.Y.getId()))) {
                this.f8050f.E();
                return;
            }
            return;
        }
        f2.c.m(null, this.f8050f.f8061e0.isEmpty());
        this.f8050f.Y.close();
        this.f8050f.Y = null;
    }
}
