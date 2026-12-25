package s;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class o implements z4.j {
    public final /* synthetic */ int P;
    public final /* synthetic */ b0 Q;

    public /* synthetic */ o(b0 b0Var, int i10) {
        this.P = i10;
        this.Q = b0Var;
    }

    @Override // z4.j
    public Object b(final z4.i iVar) {
        boolean z3;
        switch (this.P) {
            case 0:
                b0 b0Var = this.Q;
                try {
                    ArrayList arrayList = new ArrayList(b0Var.P.i().b().f3191c);
                    arrayList.add((m0) b0Var.f8073q0.f8087g);
                    arrayList.add(new t(b0Var, iVar));
                    t.d dVar = b0Var.Q;
                    String str = b0Var.X.f8092a;
                    h0.k kVar = b0Var.R;
                    CameraDevice.StateCallback K = f2.h.K(arrayList);
                    t.e eVar = dVar.f8546a;
                    eVar.getClass();
                    try {
                        ((CameraManager) eVar.f7591a).openCamera(str, kVar, K);
                        return "configAndCloseTask";
                    } catch (CameraAccessException e) {
                        throw new t.a(e);
                    }
                } catch (RuntimeException | t.a e10) {
                    b0Var.w("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
                    iVar.b(e10);
                    return "configAndCloseTask";
                }
            case BuildConfig.VERSION_CODE /* 1 */:
            default:
                final b0 b0Var2 = this.Q;
                final int i10 = 0;
                b0Var2.R.execute(new Runnable() { // from class: s.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        a8.u0 u0Var;
                        boolean n9;
                        switch (i10) {
                            case 0:
                                b0 b0Var3 = b0Var2;
                                z4.i iVar2 = iVar;
                                boolean z10 = true;
                                if (b0Var3.f8059c0 == null) {
                                    if (b0Var3.A0 != 1) {
                                        b0Var3.f8059c0 = f2.a.o(new o(b0Var3, 2));
                                    } else {
                                        b0Var3.f8059c0 = i0.k.R;
                                    }
                                }
                                q6.a aVar = b0Var3.f8059c0;
                                switch (y.h(b0Var3.A0)) {
                                    case BuildConfig.VERSION_CODE /* 1 */:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        if (!b0Var3.W.a() && ((u0Var = (a8.u0) b0Var3.f8081z0.Q) == null || ((AtomicBoolean) u0Var.Q).get())) {
                                            z10 = false;
                                        }
                                        b0Var3.f8081z0.r();
                                        b0Var3.G(2);
                                        if (z10) {
                                            f2.c.m(null, b0Var3.f8061e0.isEmpty());
                                            b0Var3.u();
                                            break;
                                        }
                                        break;
                                    case Logger.VERBOSE /* 2 */:
                                    case Logger.DEBUG /* 3 */:
                                    case Logger.INFO /* 4 */:
                                        if (b0Var3.Y != null) {
                                            z10 = false;
                                        }
                                        f2.c.m(null, z10);
                                        b0Var3.G(2);
                                        f2.c.m(null, b0Var3.f8061e0.isEmpty());
                                        b0Var3.u();
                                        break;
                                    case j1.d.f4947d /* 9 */:
                                    case j1.d.f4948f /* 10 */:
                                        b0Var3.G(2);
                                        b0Var3.t();
                                        break;
                                    default:
                                        b0Var3.w("release() ignored due to being in state: ".concat(y.i(b0Var3.A0)), null);
                                        break;
                                }
                                i0.i.e(aVar, iVar2);
                                return;
                            default:
                                b0 b0Var4 = b0Var2;
                                z4.i iVar3 = iVar;
                                b1 b1Var = b0Var4.f8072p0;
                                if (b1Var == null) {
                                    n9 = false;
                                } else {
                                    n9 = b0Var4.P.n(b0.z(b1Var));
                                }
                                iVar3.a(Boolean.valueOf(n9));
                                return;
                        }
                    }
                });
                return "Release[request=" + b0Var2.f8058b0.getAndIncrement() + "]";
            case Logger.VERBOSE /* 2 */:
                b0 b0Var3 = this.Q;
                if (b0Var3.f8060d0 == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.m("Camera can only be released once, so release completer should be null on creation.", z3);
                b0Var3.f8060d0 = iVar;
                return "Release[camera=" + b0Var3 + "]";
            case Logger.DEBUG /* 3 */:
                final b0 b0Var4 = this.Q;
                try {
                    final int i11 = 1;
                    b0Var4.R.execute(new Runnable() { // from class: s.p
                        @Override // java.lang.Runnable
                        public final void run() {
                            a8.u0 u0Var;
                            boolean n9;
                            switch (i11) {
                                case 0:
                                    b0 b0Var32 = b0Var4;
                                    z4.i iVar2 = iVar;
                                    boolean z10 = true;
                                    if (b0Var32.f8059c0 == null) {
                                        if (b0Var32.A0 != 1) {
                                            b0Var32.f8059c0 = f2.a.o(new o(b0Var32, 2));
                                        } else {
                                            b0Var32.f8059c0 = i0.k.R;
                                        }
                                    }
                                    q6.a aVar = b0Var32.f8059c0;
                                    switch (y.h(b0Var32.A0)) {
                                        case BuildConfig.VERSION_CODE /* 1 */:
                                        case 5:
                                        case 6:
                                        case 7:
                                        case 8:
                                            if (!b0Var32.W.a() && ((u0Var = (a8.u0) b0Var32.f8081z0.Q) == null || ((AtomicBoolean) u0Var.Q).get())) {
                                                z10 = false;
                                            }
                                            b0Var32.f8081z0.r();
                                            b0Var32.G(2);
                                            if (z10) {
                                                f2.c.m(null, b0Var32.f8061e0.isEmpty());
                                                b0Var32.u();
                                                break;
                                            }
                                            break;
                                        case Logger.VERBOSE /* 2 */:
                                        case Logger.DEBUG /* 3 */:
                                        case Logger.INFO /* 4 */:
                                            if (b0Var32.Y != null) {
                                                z10 = false;
                                            }
                                            f2.c.m(null, z10);
                                            b0Var32.G(2);
                                            f2.c.m(null, b0Var32.f8061e0.isEmpty());
                                            b0Var32.u();
                                            break;
                                        case j1.d.f4947d /* 9 */:
                                        case j1.d.f4948f /* 10 */:
                                            b0Var32.G(2);
                                            b0Var32.t();
                                            break;
                                        default:
                                            b0Var32.w("release() ignored due to being in state: ".concat(y.i(b0Var32.A0)), null);
                                            break;
                                    }
                                    i0.i.e(aVar, iVar2);
                                    return;
                                default:
                                    b0 b0Var42 = b0Var4;
                                    z4.i iVar3 = iVar;
                                    b1 b1Var = b0Var42.f8072p0;
                                    if (b1Var == null) {
                                        n9 = false;
                                    } else {
                                        n9 = b0Var42.P.n(b0.z(b1Var));
                                    }
                                    iVar3.a(Boolean.valueOf(n9));
                                    return;
                            }
                        }
                    });
                    return "isMeteringRepeatingAttached";
                } catch (RejectedExecutionException unused) {
                    iVar.b(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
                    return "isMeteringRepeatingAttached";
                }
        }
    }
}
