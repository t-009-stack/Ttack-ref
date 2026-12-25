package w;

import androidx.camera.camera2.internal.compat.quirk.ConfigureSurfaceToSecondarySessionFailQuirk;
import androidx.camera.camera2.internal.compat.quirk.PreviewOrientationIncorrectQuirk;
import androidx.camera.camera2.internal.compat.quirk.TextureViewIsClosedQuirk;
import com.oxprobabillity.hardtack.i1;
import f0.w0;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9114a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9115b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9116c;

    public a(i1 i1Var, i1 i1Var2) {
        this.f9114a = i1Var2.g(TextureViewIsClosedQuirk.class);
        this.f9115b = i1Var.g(PreviewOrientationIncorrectQuirk.class);
        this.f9116c = i1Var.g(ConfigureSurfaceToSecondarySessionFailQuirk.class);
    }

    public final void a(ArrayList arrayList) {
        if ((this.f9114a || this.f9115b || this.f9116c) && arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                ((w0) obj).a();
            }
            f2.c.q("ForceCloseDeferrableSurface", "deferrableSurface closed");
        }
    }
}
