package o6;

import android.graphics.Rect;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final n6.a f7071a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7072b;

    public a(n6.a aVar, float f10) {
        this.f7071a = aVar;
        this.f7072b = f10;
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
        j.d("null cannot be cast to non-null type androidx.window.layout.WindowMetrics", obj);
        a aVar = (a) obj;
        if (j.b(this.f7071a, aVar.f7071a) && this.f7072b == aVar.f7072b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7072b) + (this.f7071a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WindowMetrics(_bounds=");
        sb2.append(this.f7071a);
        sb2.append(", density=");
        return a1.a.n(sb2, this.f7072b, ')');
    }

    public a(Rect rect, float f10) {
        this.f7071a = new n6.a(rect);
        this.f7072b = f10;
    }
}
