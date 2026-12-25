package p3;

import android.view.KeyEvent;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final KeyEvent f7569a;

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (!j.b(this.f7569a, ((b) obj).f7569a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7569a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.f7569a + ')';
    }
}
