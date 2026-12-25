package s;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 extends h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8233a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8234b;

    public s0(List list, int i10) {
        CameraCaptureSession.StateCallback k0Var;
        this.f8233a = i10;
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList = new ArrayList();
                this.f8234b = arrayList;
                arrayList.addAll(list);
                return;
            default:
                if (list.isEmpty()) {
                    k0Var = new CameraCaptureSession.StateCallback();
                } else if (list.size() == 1) {
                    k0Var = (CameraCaptureSession.StateCallback) list.get(0);
                } else {
                    k0Var = new k0(list);
                }
                this.f8234b = k0Var;
                return;
        }
    }

    @Override // s.h1
    public void a(k1 k1Var) {
        switch (this.f8233a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onActive((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).a(k1Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // s.h1
    public void b(k1 k1Var) {
        switch (this.f8233a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onCaptureQueueEmpty((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).b(k1Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // s.h1
    public void c(k1 k1Var) {
        switch (this.f8233a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onClosed((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).c(k1Var);
                }
                return;
            default:
                return;
        }
    }

    @Override // s.h1
    public final void d(k1 k1Var) {
        switch (this.f8233a) {
            case 0:
                synchronized (((t0) this.f8234b).f8237a) {
                    try {
                        switch (y.h(((t0) this.f8234b).f8245j)) {
                            case 0:
                            case Logger.VERBOSE /* 2 */:
                            case Logger.DEBUG /* 3 */:
                            case 7:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: ".concat(y.j(((t0) this.f8234b).f8245j)));
                            case BuildConfig.VERSION_CODE /* 1 */:
                                f2.c.q("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                                break;
                            case Logger.INFO /* 4 */:
                            case 5:
                            case 6:
                                ((t0) this.f8234b).e();
                                break;
                        }
                        f2.c.u("CaptureSession", "CameraCaptureSession.onConfigureFailed() ".concat(y.j(((t0) this.f8234b).f8245j)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onConfigureFailed((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).d(k1Var);
                }
                return;
        }
    }

    @Override // s.h1
    public final void e(k1 k1Var) {
        switch (this.f8233a) {
            case 0:
                synchronized (((t0) this.f8234b).f8237a) {
                    try {
                        switch (y.h(((t0) this.f8234b).f8245j)) {
                            case 0:
                            case BuildConfig.VERSION_CODE /* 1 */:
                            case Logger.VERBOSE /* 2 */:
                            case Logger.DEBUG /* 3 */:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: ".concat(y.j(((t0) this.f8234b).f8245j)));
                            case Logger.INFO /* 4 */:
                                k1Var.i();
                                break;
                            case 5:
                                ((t0) this.f8234b).e = k1Var;
                                break;
                            case 6:
                                ((t0) this.f8234b).o(8);
                                ((t0) this.f8234b).e = k1Var;
                                f2.c.q("CaptureSession", "Attempting to send capture request onConfigured");
                                t0 t0Var = (t0) this.f8234b;
                                t0Var.k(t0Var.f8241f);
                                t0 t0Var2 = (t0) this.f8234b;
                                t0Var2.f8251p.c().a(new a3.a(28, t0Var2), f2.g.w());
                                break;
                        }
                        f2.c.q("CaptureSession", "CameraCaptureSession.onConfigured() mState=".concat(y.j(((t0) this.f8234b).f8245j)));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onConfigured((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).e(k1Var);
                }
                return;
        }
    }

    @Override // s.h1
    public final void f(k1 k1Var) {
        switch (this.f8233a) {
            case 0:
                synchronized (((t0) this.f8234b).f8237a) {
                    try {
                        if (y.h(((t0) this.f8234b).f8245j) != 0) {
                            f2.c.q("CaptureSession", "CameraCaptureSession.onReady() ".concat(y.j(((t0) this.f8234b).f8245j)));
                        } else {
                            throw new IllegalStateException("onReady() should not be possible in state: ".concat(y.j(((t0) this.f8234b).f8245j)));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onReady((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q);
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).f(k1Var);
                }
                return;
        }
    }

    @Override // s.h1
    public final void g(k1 k1Var) {
        switch (this.f8233a) {
            case 0:
                synchronized (((t0) this.f8234b).f8237a) {
                    try {
                        if (((t0) this.f8234b).f8245j != 1) {
                            f2.c.q("CaptureSession", "onSessionFinished()");
                            ((t0) this.f8234b).e();
                        } else {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: ".concat(y.j(((t0) this.f8234b).f8245j)));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).g(k1Var);
                }
                return;
        }
    }

    @Override // s.h1
    public void h(k1 k1Var, Surface surface) {
        switch (this.f8233a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                ((CameraCaptureSession.StateCallback) this.f8234b).onSurfacePrepared((CameraCaptureSession) ((l0.a) k1Var.r().Q).Q, surface);
                return;
            case Logger.VERBOSE /* 2 */:
                ArrayList arrayList = (ArrayList) this.f8234b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((h1) obj).h(k1Var, surface);
                }
                return;
            default:
                return;
        }
    }

    public s0(t0 t0Var) {
        this.f8233a = 0;
        this.f8234b = t0Var;
    }

    private final void i(k1 k1Var) {
    }
}
