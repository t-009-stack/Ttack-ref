package f0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p0 {

    /* renamed from: a, reason: collision with root package name */
    public static final z.p f3262a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new j1(2));
        f3262a = new z.p(linkedHashSet);
    }

    public static void a(Context context, j0 j0Var, z.p pVar) {
        Integer b10;
        if (Build.VERSION.SDK_INT >= 34 && n0.f(context) != 0) {
            f2.c.q("CameraValidator", "Virtual device with ID: " + n0.f(context) + " has " + j0Var.c().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e = null;
        if (pVar != null) {
            try {
                b10 = pVar.b();
                if (b10 == null) {
                    f2.c.T("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e10) {
                f2.c.v("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e10);
                return;
            }
        } else {
            b10 = null;
        }
        f2.c.q("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + b10);
        PackageManager packageManager = context.getPackageManager();
        int i10 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera")) {
                if (pVar != null) {
                    if (b10.intValue() == 1) {
                    }
                }
                z.p.f10518c.c(j0Var.c());
                i10 = 1;
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
            f2.c.U("CameraValidator", "Camera LENS_FACING_BACK verification failed", e);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (pVar != null) {
                    if (b10.intValue() == 0) {
                    }
                }
                z.p.f10517b.c(j0Var.c());
                i10++;
            }
        } catch (IllegalArgumentException e12) {
            e = e12;
            f2.c.U("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e);
        }
        try {
            f3262a.c(j0Var.c());
            f2.c.q("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (e == null) {
            return;
        }
        f2.c.u("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + j0Var.c());
        throw new o0(i10, e);
    }
}
