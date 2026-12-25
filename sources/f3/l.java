package f3;

import android.graphics.Path;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l {
    public static final i a() {
        return new i(new Path());
    }

    public static final Path.Direction b(h0 h0Var) {
        int ordinal = h0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return Path.Direction.CW;
            }
            throw new RuntimeException();
        }
        return Path.Direction.CCW;
    }

    public static final void c(String str) {
        throw new IllegalStateException(str);
    }
}
