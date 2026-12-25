package n6;

import android.graphics.Rect;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f6889a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6890b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6891c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6892d;

    static {
        new a(0, 0, 0, 0);
    }

    public a(int i10, int i11, int i12, int i13) {
        this.f6889a = i10;
        this.f6890b = i11;
        this.f6891c = i12;
        this.f6892d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(e2.a.g(i10, i12, "Left must be less than or equal to right, left: ", ", right: ").toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(e2.a.g(i11, i13, "top must be less than or equal to bottom, top: ", ", bottom: ").toString());
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!a.class.equals(cls)) {
            return false;
        }
        j.d("null cannot be cast to non-null type androidx.window.core.Bounds", obj);
        a aVar = (a) obj;
        if (this.f6889a == aVar.f6889a && this.f6890b == aVar.f6890b && this.f6891c == aVar.f6891c && this.f6892d == aVar.f6892d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f6889a * 31) + this.f6890b) * 31) + this.f6891c) * 31) + this.f6892d;
    }

    public final String toString() {
        return a.class.getSimpleName() + " { [" + this.f6889a + ',' + this.f6890b + ',' + this.f6891c + ',' + this.f6892d + "] }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        j.f("rect", rect);
    }
}
