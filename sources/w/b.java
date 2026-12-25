package w;

import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ExtraCroppingQuirk f9117a;

    public b(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f9117a = (ExtraCroppingQuirk) v.a.f8981a.j(ExtraCroppingQuirk.class);
                return;
            default:
                this.f9117a = (ExtraCroppingQuirk) v.a.f8981a.j(ExtraCroppingQuirk.class);
                return;
        }
    }
}
