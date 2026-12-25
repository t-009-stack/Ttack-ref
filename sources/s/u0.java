package s;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import f0.n2;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 {
    public static final Size e = new Size(1920, 1080);

    /* renamed from: f, reason: collision with root package name */
    public static final Size f8255f = new Size(320, 240);

    /* renamed from: g, reason: collision with root package name */
    public static final Size f8256g = new Size(640, 480);

    /* renamed from: h, reason: collision with root package name */
    public static final Object f8257h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static volatile u0 f8258i;

    /* renamed from: a, reason: collision with root package name */
    public final DisplayManager f8259a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Size f8260b = null;

    /* renamed from: c, reason: collision with root package name */
    public final w.b f8261c = new w.b(0);

    /* renamed from: d, reason: collision with root package name */
    public final r0 f8262d = new r0(18);

    public u0(Context context) {
        this.f8259a = (DisplayManager) context.getSystemService("display");
    }

    public static u0 b(Context context) {
        if (f8258i == null) {
            synchronized (f8257h) {
                try {
                    if (f8258i == null) {
                        f8258i = new u0(context);
                    }
                } finally {
                }
            }
        }
        return f8258i;
    }

    public static Display d(Display[] displayArr, boolean z3) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z3 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x * point.y;
                if (i11 > i10) {
                    display = display2;
                    i10 = i11;
                }
            }
        }
        return display;
    }

    public final Size a() {
        Size b10;
        Size size;
        Point point = new Point();
        c(false).getRealSize(point);
        Size size2 = new Size(point.x, point.y);
        Size size3 = m0.a.f6457a;
        if (size2.getHeight() * size2.getWidth() < m0.a.a(f8255f)) {
            if (((SmallDisplaySizeQuirk) this.f8262d.Q) != null) {
                size = (Size) SmallDisplaySizeQuirk.f416a.get(Build.MODEL.toUpperCase(Locale.US));
            } else {
                size = null;
            }
            size2 = size;
            if (size2 == null) {
                size2 = f8256g;
            }
        }
        if (size2.getHeight() > size2.getWidth()) {
            size2 = new Size(size2.getHeight(), size2.getWidth());
        }
        int height = size2.getHeight() * size2.getWidth();
        Size size4 = e;
        if (height > size4.getHeight() * size4.getWidth()) {
            size2 = size4;
        }
        if (this.f8261c.f9117a != null && (b10 = ExtraCroppingQuirk.b(n2.P)) != null) {
            if (b10.getHeight() * b10.getWidth() > size2.getHeight() * size2.getWidth()) {
                return b10;
            }
        }
        return size2;
    }

    public final Display c(boolean z3) {
        Display[] displays = this.f8259a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display d10 = d(displays, z3);
        if (d10 == null && z3) {
            d10 = d(displays, false);
        }
        if (d10 != null) {
            return d10;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    public final Size e() {
        if (this.f8260b != null) {
            return this.f8260b;
        }
        this.f8260b = a();
        return this.f8260b;
    }
}
