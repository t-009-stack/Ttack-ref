package j1;

import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import java.util.ArrayList;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4991a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4992b;

    public g0(boolean z3, boolean z10) {
        this.f4991a = z3;
        this.f4992b = z10;
    }

    public g0(com.oxprobabillity.hardtack.i1 i1Var, int i10) {
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                ArrayList k10 = i1Var.k(CaptureIntentPreviewQuirk.class);
                int size = k10.size();
                boolean z3 = false;
                int i11 = 0;
                while (true) {
                    if (i11 < size) {
                        Object obj = k10.get(i11);
                        i11++;
                        if (((CaptureIntentPreviewQuirk) obj).a()) {
                            z3 = true;
                        }
                    }
                }
                this.f4991a = z3;
                this.f4992b = i1Var.g(ImageCaptureFailedForVideoSnapshotQuirk.class);
                return;
            default:
                this.f4991a = i1Var.g(ImageCaptureFailWithAutoFlashQuirk.class);
                this.f4992b = v.a.f8981a.j(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                return;
        }
    }
}
