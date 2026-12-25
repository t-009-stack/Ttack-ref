package s;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import f0.g2;
import f0.q2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends CameraCaptureSession.CaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8108a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8109b;

    public d0(f0.n nVar) {
        this.f8108a = 1;
        if (nVar != null) {
            this.f8109b = nVar;
            return;
        }
        throw new NullPointerException("cameraCaptureCallback is null");
    }

    public static int a(CaptureRequest captureRequest) {
        Integer num;
        if (!(captureRequest.getTag() instanceof q2) || (num = (Integer) ((q2) captureRequest.getTag()).f3267a.get("CAPTURE_CONFIG_ID_KEY")) == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureBufferLost(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, Surface surface, long j7) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((CameraCaptureSession.CaptureCallback) arrayList.get(i10)).onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j7);
                }
                return;
            default:
                super.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j7);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        q2 q2Var;
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.CaptureCallback) obj).onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                Object tag = captureRequest.getTag();
                if (tag != null) {
                    f2.c.d("The tagBundle object from the CaptureResult is not a TagBundle object.", tag instanceof q2);
                    q2Var = (q2) tag;
                } else {
                    q2Var = q2.f3266b;
                }
                ((f0.n) this.f8109b).b(a(captureRequest), new l0.a(14, q2Var, totalCaptureResult));
                return;
            default:
                synchronized (((t0) this.f8109b).f8237a) {
                    try {
                        g2 g2Var = ((t0) this.f8109b).f8241f;
                        if (g2Var != null) {
                            f0.r0 r0Var = g2Var.f3194g;
                            f2.c.q("CaptureSession", "Submit FLASH_MODE_OFF request");
                            t0 t0Var = (t0) this.f8109b;
                            t0Var.f8250o.getClass();
                            t0Var.j(Collections.singletonList(l0.b.a(r0Var)));
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.CaptureCallback) obj).onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                ((f0.n) this.f8109b).c(a(captureRequest), new e0.g(4));
                return;
            default:
                super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraCaptureSession.CaptureCallback) obj).onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
                return;
            default:
                super.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceAborted(CameraCaptureSession cameraCaptureSession, int i10) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((CameraCaptureSession.CaptureCallback) obj).onCaptureSequenceAborted(cameraCaptureSession, i10);
                }
                return;
            default:
                super.onCaptureSequenceAborted(cameraCaptureSession, i10);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i10, long j7) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((CameraCaptureSession.CaptureCallback) obj).onCaptureSequenceCompleted(cameraCaptureSession, i10, j7);
                }
                return;
            default:
                super.onCaptureSequenceCompleted(cameraCaptureSession, i10, j7);
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j7, long j9) {
        switch (this.f8108a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8109b;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((CameraCaptureSession.CaptureCallback) arrayList.get(i10)).onCaptureStarted(cameraCaptureSession, captureRequest, j7, j9);
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j7, j9);
                ((f0.n) this.f8109b).d(a(captureRequest));
                return;
            default:
                super.onCaptureStarted(cameraCaptureSession, captureRequest, j7, j9);
                return;
        }
    }

    public d0(List list) {
        this.f8108a = 0;
        this.f8109b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) it.next();
            if (!(captureCallback instanceof e0)) {
                ((ArrayList) this.f8109b).add(captureCallback);
            }
        }
    }

    public d0(t0 t0Var) {
        this.f8108a = 2;
        this.f8109b = t0Var;
    }
}
