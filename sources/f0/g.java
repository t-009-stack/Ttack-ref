package f0;

import android.hardware.camera2.CaptureRequest;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f3182a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f3183b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3184c;

    public g(String str, Class cls, CaptureRequest.Key key) {
        if (str != null) {
            this.f3182a = str;
            if (cls != null) {
                this.f3183b = cls;
                this.f3184c = key;
                return;
            }
            throw new NullPointerException("Null valueClass");
        }
        throw new NullPointerException("Null id");
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            Object obj3 = gVar.f3184c;
            if (this.f3182a.equals(gVar.f3182a) && this.f3183b.equals(gVar.f3183b) && ((obj2 = this.f3184c) != null ? obj2.equals(obj3) : obj3 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((this.f3182a.hashCode() ^ 1000003) * 1000003) ^ this.f3183b.hashCode()) * 1000003;
        Object obj = this.f3184c;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode ^ hashCode2;
    }

    public final String toString() {
        return "Option{id=" + this.f3182a + ", valueClass=" + this.f3183b + ", token=" + this.f3184c + "}";
    }
}
