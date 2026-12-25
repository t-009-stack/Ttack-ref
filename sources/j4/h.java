package j4;

import android.text.Layout;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Layout.Alignment f5466a;

    /* renamed from: b, reason: collision with root package name */
    public static final Layout.Alignment f5467b;

    static {
        Layout.Alignment[] values = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : values) {
            if (s8.j.b(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (s8.j.b(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        f5466a = alignment;
        f5467b = alignment2;
    }
}
