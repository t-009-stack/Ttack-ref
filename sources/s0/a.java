package s0;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.SessionConfiguration;
import cc.c;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8280a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8281b;

    public a(ArrayList arrayList) {
        this.f8281b = arrayList;
    }

    public final c a(SessionConfiguration sessionConfiguration) {
        boolean isSessionConfigurationSupported;
        int i10;
        switch (this.f8280a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f8281b;
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    c a10 = ((a) obj).a(sessionConfiguration);
                    if (a10.Q != 0) {
                        return a10;
                    }
                }
                return new c(0);
            default:
                isSessionConfigurationSupported = ((CameraDevice.CameraDeviceSetup) this.f8281b).isSessionConfigurationSupported(sessionConfiguration);
                if (isSessionConfigurationSupported) {
                    i10 = 1;
                } else {
                    i10 = 2;
                }
                String property = System.getProperty("ro.build.date.utc");
                if (property != null) {
                    try {
                        Long.parseLong(property);
                    } catch (NumberFormatException unused) {
                    }
                }
                return new c(i10);
        }
    }

    public a(CameraManager cameraManager, String str) {
        CameraDevice.CameraDeviceSetup cameraDeviceSetup;
        cameraDeviceSetup = cameraManager.getCameraDeviceSetup(str);
        this.f8281b = cameraDeviceSetup;
    }
}
