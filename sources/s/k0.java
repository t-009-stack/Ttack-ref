package s;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 extends CameraCaptureSession.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8156a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8157b;

    public /* synthetic */ k0(int i10, Object obj) {
        this.f8156a = i10;
        this.f8157b = obj;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onActive(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var = (k1) this.f8157b;
                k1Var.j(cameraCaptureSession);
                k1Var.a(k1Var);
                return;
            default:
                super.onActive(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onCaptureQueueEmpty(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var = (k1) this.f8157b;
                k1Var.j(cameraCaptureSession);
                k1Var.b(k1Var);
                return;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onClosed(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var = (k1) this.f8157b;
                k1Var.j(cameraCaptureSession);
                k1Var.c(k1Var);
                return;
            default:
                super.onClosed(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        z4.i iVar;
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                try {
                    ((k1) this.f8157b).j(cameraCaptureSession);
                    k1 k1Var = (k1) this.f8157b;
                    k1Var.d(k1Var);
                    synchronized (((k1) this.f8157b).f8158a) {
                        f2.c.j("OpenCaptureSession completer should not null", ((k1) this.f8157b).f8164h);
                        k1 k1Var2 = (k1) this.f8157b;
                        iVar = k1Var2.f8164h;
                        k1Var2.f8164h = null;
                    }
                    iVar.b(new IllegalStateException("onConfigureFailed"));
                    return;
                } catch (Throwable th) {
                    synchronized (((k1) this.f8157b).f8158a) {
                        f2.c.j("OpenCaptureSession completer should not null", ((k1) this.f8157b).f8164h);
                        k1 k1Var3 = (k1) this.f8157b;
                        z4.i iVar2 = k1Var3.f8164h;
                        k1Var3.f8164h = null;
                        iVar2.b(new IllegalStateException("onConfigureFailed"));
                        throw th;
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        z4.i iVar;
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onConfigured(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                try {
                    ((k1) this.f8157b).j(cameraCaptureSession);
                    k1 k1Var = (k1) this.f8157b;
                    k1Var.e(k1Var);
                    synchronized (((k1) this.f8157b).f8158a) {
                        f2.c.j("OpenCaptureSession completer should not null", ((k1) this.f8157b).f8164h);
                        k1 k1Var2 = (k1) this.f8157b;
                        iVar = k1Var2.f8164h;
                        k1Var2.f8164h = null;
                    }
                    iVar.a(null);
                    return;
                } catch (Throwable th) {
                    synchronized (((k1) this.f8157b).f8158a) {
                        f2.c.j("OpenCaptureSession completer should not null", ((k1) this.f8157b).f8164h);
                        k1 k1Var3 = (k1) this.f8157b;
                        z4.i iVar2 = k1Var3.f8164h;
                        k1Var3.f8164h = null;
                        iVar2.a(null);
                        throw th;
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    l0.a aVar = (l0.a) this.f8157b;
                    ImageWriter newInstance = ImageWriter.newInstance(inputSurface, 1);
                    if (((AtomicBoolean) aVar.R).get()) {
                        if (((ImageWriter) aVar.Q) != null) {
                            f2.c.T("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                            ((ImageWriter) aVar.Q).close();
                        }
                        aVar.Q = newInstance;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onReady(cameraCaptureSession);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var = (k1) this.f8157b;
                k1Var.j(cameraCaptureSession);
                k1Var.f(k1Var);
                return;
            default:
                super.onReady(cameraCaptureSession);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        switch (this.f8156a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8157b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.StateCallback) obj).onSurfacePrepared(cameraCaptureSession, surface);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k1 k1Var = (k1) this.f8157b;
                k1Var.j(cameraCaptureSession);
                k1Var.h(k1Var, surface);
                return;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                return;
        }
    }

    public k0(List list) {
        this.f8156a = 0;
        this.f8157b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof l0)) {
                ((ArrayList) this.f8157b).add(stateCallback);
            }
        }
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }
}
