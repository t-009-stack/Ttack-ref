package f0;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final o2 f3143a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3144b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f3145c;

    /* renamed from: d, reason: collision with root package name */
    public final z.w f3146d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final t0 f3147f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3148g;

    /* renamed from: h, reason: collision with root package name */
    public final Range f3149h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3150i;

    public e(o2 o2Var, int i10, Size size, z.w wVar, List list, t0 t0Var, int i11, Range range, boolean z3) {
        this.f3143a = o2Var;
        this.f3144b = i10;
        if (size != null) {
            this.f3145c = size;
            if (wVar != null) {
                this.f3146d = wVar;
                if (list != null) {
                    this.e = list;
                    this.f3147f = t0Var;
                    this.f3148g = i11;
                    if (range != null) {
                        this.f3149h = range;
                        this.f3150i = z3;
                        return;
                    }
                    throw new NullPointerException("Null targetFrameRate");
                }
                throw new NullPointerException("Null captureTypes");
            }
            throw new NullPointerException("Null dynamicRange");
        }
        throw new NullPointerException("Null size");
    }

    public final boolean equals(Object obj) {
        t0 t0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            t0 t0Var2 = eVar.f3147f;
            if (this.f3143a.equals(eVar.f3143a) && this.f3144b == eVar.f3144b && this.f3145c.equals(eVar.f3145c) && this.f3146d.equals(eVar.f3146d) && this.e.equals(eVar.e) && ((t0Var = this.f3147f) != null ? t0Var.equals(t0Var2) : t0Var2 == null) && this.f3148g == eVar.f3148g && this.f3149h.equals(eVar.f3149h) && this.f3150i == eVar.f3150i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10;
        int hashCode2 = (((((((((this.f3143a.hashCode() ^ 1000003) * 1000003) ^ this.f3144b) * 1000003) ^ this.f3145c.hashCode()) * 1000003) ^ this.f3146d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        t0 t0Var = this.f3147f;
        if (t0Var == null) {
            hashCode = 0;
        } else {
            hashCode = t0Var.hashCode();
        }
        int hashCode3 = (((((hashCode2 ^ hashCode) * 1000003) ^ this.f3148g) * 1000003) ^ this.f3149h.hashCode()) * 1000003;
        if (this.f3150i) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i10 ^ hashCode3;
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f3143a + ", imageFormat=" + this.f3144b + ", size=" + this.f3145c + ", dynamicRange=" + this.f3146d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f3147f + ", sessionType=" + this.f3148g + ", targetFrameRate=" + this.f3149h + ", strictFrameRateRequired=" + this.f3150i + "}";
    }
}
