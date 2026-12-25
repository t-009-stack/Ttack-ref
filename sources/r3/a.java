package r3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements r {

    /* renamed from: b, reason: collision with root package name */
    public final int f7870b;

    public a(int i10) {
        this.f7870b = i10;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this != obj) {
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (a.class.equals(cls)) {
                s8.j.d("null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType", obj);
                if (this.f7870b != ((a) obj).f7870b) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f7870b;
    }

    public final String toString() {
        return a1.a.o(new StringBuilder("AndroidPointerIcon(type="), this.f7870b, ')');
    }
}
