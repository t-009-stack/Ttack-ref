package y0;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Object[] f9591a = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    public static final d0 f9592b = new d0(0);

    public static final void a(List list, int i10) {
        int size = list.size();
        if (i10 >= 0 && i10 < size) {
            return;
        }
        z0.a.d("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
        throw null;
    }

    public static final void b(List list, int i10, int i11) {
        int size = list.size();
        if (i10 <= i11) {
            if (i10 >= 0) {
                if (i11 <= size) {
                    return;
                }
                z0.a.d("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
                throw null;
            }
            z0.a.d("fromIndex (" + i10 + ") is less than 0.");
            throw null;
        }
        z0.a.c("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
        throw null;
    }
}
