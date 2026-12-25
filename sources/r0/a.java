package r0;

import android.graphics.Rect;
import android.util.Size;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f7832a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f7833b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f7834c;

    public a(Rect rect, Size size, Size size2) {
        j.f("childSizeToScale", size);
        j.f("originalSelectedChildSize", size2);
        this.f7832a = rect;
        this.f7833b = size;
        this.f7834c = size2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (j.b(this.f7832a, aVar.f7832a) && j.b(this.f7833b, aVar.f7833b) && j.b(this.f7834c, aVar.f7834c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7834c.hashCode() + ((this.f7833b.hashCode() + (this.f7832a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PreferredChildSize(cropRectBeforeScaling=" + this.f7832a + ", childSizeToScale=" + this.f7833b + ", originalSelectedChildSize=" + this.f7834c + ')';
    }
}
