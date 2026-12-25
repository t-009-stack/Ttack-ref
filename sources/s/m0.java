package s;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 extends CameraDevice.StateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8215a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8216b;

    public m0(b1 b1Var) {
        this.f8215a = 1;
        this.f8216b = b1Var;
    }

    public void a() {
        ArrayList j7;
        synchronized (((b1) this.f8216b).f8084c) {
            j7 = ((b1) this.f8216b).j();
            ((LinkedHashSet) ((b1) this.f8216b).f8086f).clear();
            ((LinkedHashSet) ((b1) this.f8216b).f8085d).clear();
            ((LinkedHashSet) ((b1) this.f8216b).e).clear();
        }
        int size = j7.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = j7.get(i10);
            i10++;
            k1 k1Var = (k1) obj;
            synchronized (k1Var.f8158a) {
                try {
                    List list = k1Var.f8166j;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((f0.w0) it.next()).b();
                        }
                        k1Var.f8166j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            k1Var.f8176t.o();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((b1) this.f8216b).f8084c) {
            linkedHashSet.addAll((LinkedHashSet) ((b1) this.f8216b).f8086f);
            linkedHashSet.addAll((LinkedHashSet) ((b1) this.f8216b).f8085d);
        }
        ((h0.k) ((b1) this.f8216b).f8083b).execute(new a3.a(29, linkedHashSet));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.f8215a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8216b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraDevice.StateCallback) obj).onClosed(cameraDevice);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.f8215a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8216b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraDevice.StateCallback) obj).onDisconnected(cameraDevice);
                }
                return;
            default:
                b();
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i10) {
        switch (this.f8215a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8216b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    ((CameraDevice.StateCallback) obj).onError(cameraDevice, i10);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((b1) this.f8216b).f8084c) {
                    linkedHashSet.addAll((LinkedHashSet) ((b1) this.f8216b).f8086f);
                    linkedHashSet.addAll((LinkedHashSet) ((b1) this.f8216b).f8085d);
                }
                ((h0.k) ((b1) this.f8216b).f8083b).execute(new b2.g(linkedHashSet, i10, 3));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.f8215a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8216b;
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    ((CameraDevice.StateCallback) obj).onOpened(cameraDevice);
                }
                return;
            default:
                return;
        }
    }

    public m0(ArrayList arrayList) {
        this.f8215a = 0;
        this.f8216b = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) obj;
            if (!(stateCallback instanceof n0)) {
                ((ArrayList) this.f8216b).add(stateCallback);
            }
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }
}
