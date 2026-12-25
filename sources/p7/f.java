package p7;

import a8.u0;
import android.content.Context;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public Object f7591a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7592b;

    public f(CameraDevice cameraDevice, f2.h hVar) {
        cameraDevice.getClass();
        this.f7591a = cameraDevice;
        this.f7592b = hVar;
    }

    public abstract int[] a(int i10);

    public Set b() {
        return Collections.EMPTY_SET;
    }

    public int[] c(int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 != i11) {
            int[] iArr = (int[]) this.f7592b;
            iArr[0] = i10;
            iArr[1] = i11;
            return iArr;
        }
        return null;
    }

    public String d() {
        String str = (String) this.f7591a;
        if (str != null) {
            return str;
        }
        s8.j.k("text");
        throw null;
    }

    public abstract String e();

    public abstract int[] f(int i10);

    public f(e7.a aVar) {
        this.f7591a = aVar;
        this.f7592b = new u0(aVar);
    }

    public f(Context context, f2.a aVar) {
        this.f7591a = (CameraManager) context.getSystemService("camera");
        this.f7592b = aVar;
    }

    public f() {
        this.f7592b = new int[2];
    }
}
