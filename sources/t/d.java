package t;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import android.util.ArrayMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final e f8546a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayMap f8547b = new ArrayMap(4);

    public d(e eVar) {
        this.f8546a = eVar;
    }

    public final b a(String str) {
        b bVar;
        synchronized (this.f8547b) {
            try {
                bVar = (b) this.f8547b.get(str);
                if (bVar == null) {
                    try {
                        e eVar = this.f8546a;
                        eVar.getClass();
                        try {
                            b bVar2 = new b(((CameraManager) eVar.f7591a).getCameraCharacteristics(str), str);
                            this.f8547b.put(str, bVar2);
                            bVar = bVar2;
                        } catch (CameraAccessException e) {
                            throw new a(e);
                        }
                    } catch (AssertionError e10) {
                        throw new a(e10.getMessage(), e10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final String[] b() {
        e eVar = this.f8546a;
        eVar.getClass();
        try {
            return ((CameraManager) eVar.f7591a).getCameraIdList();
        } catch (CameraAccessException e) {
            throw new a(e);
        }
    }
}
