package l5;

import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f6191a;

    public d(DisplayCutout displayCutout) {
        this.f6191a = displayCutout;
    }

    public final e5.b a() {
        if (Build.VERSION.SDK_INT >= 30) {
            return e5.b.d(b4.a.e(this.f6191a));
        }
        return e5.b.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            return Objects.equals(this.f6191a, ((d) obj).f6191a);
        }
        return false;
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f6191a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f6191a + "}";
    }
}
