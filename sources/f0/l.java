package f0;

import android.util.Range;
import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: h, reason: collision with root package name */
    public static final Range f3224h = new Range(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final Size f3225a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f3226b;

    /* renamed from: c, reason: collision with root package name */
    public final z.w f3227c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3228d;
    public final Range e;

    /* renamed from: f, reason: collision with root package name */
    public final t0 f3229f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3230g;

    public l(Size size, Size size2, z.w wVar, int i10, Range range, t0 t0Var, boolean z3) {
        this.f3225a = size;
        this.f3226b = size2;
        this.f3227c = wVar;
        this.f3228d = i10;
        this.e = range;
        this.f3229f = t0Var;
        this.f3230g = z3;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.k, java.lang.Object] */
    public static k a(Size size) {
        ?? obj = new Object();
        if (size != null) {
            obj.f3213a = size;
            obj.f3214b = size;
            obj.f3216d = 0;
            Range range = f3224h;
            if (range != null) {
                obj.e = range;
                obj.f3215c = z.w.f10565d;
                obj.f3218g = Boolean.FALSE;
                return obj;
            }
            throw new NullPointerException("Null expectedFrameRateRange");
        }
        throw new NullPointerException("Null resolution");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f0.k, java.lang.Object] */
    public final k b() {
        ?? obj = new Object();
        obj.f3213a = this.f3225a;
        obj.f3214b = this.f3226b;
        obj.f3215c = this.f3227c;
        obj.f3216d = Integer.valueOf(this.f3228d);
        obj.e = this.e;
        obj.f3217f = this.f3229f;
        obj.f3218g = Boolean.valueOf(this.f3230g);
        return obj;
    }

    public final boolean equals(Object obj) {
        t0 t0Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            t0 t0Var2 = lVar.f3229f;
            if (this.f3225a.equals(lVar.f3225a) && this.f3226b.equals(lVar.f3226b) && this.f3227c.equals(lVar.f3227c) && this.f3228d == lVar.f3228d && this.e.equals(lVar.e) && ((t0Var = this.f3229f) != null ? t0Var.equals(t0Var2) : t0Var2 == null) && this.f3230g == lVar.f3230g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10;
        int hashCode2 = (((((((((this.f3225a.hashCode() ^ 1000003) * 1000003) ^ this.f3226b.hashCode()) * 1000003) ^ this.f3227c.hashCode()) * 1000003) ^ this.f3228d) * 1000003) ^ this.e.hashCode()) * 1000003;
        t0 t0Var = this.f3229f;
        if (t0Var == null) {
            hashCode = 0;
        } else {
            hashCode = t0Var.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        if (this.f3230g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "StreamSpec{resolution=" + this.f3225a + ", originalConfiguredResolution=" + this.f3226b + ", dynamicRange=" + this.f3227c + ", sessionType=" + this.f3228d + ", expectedFrameRateRange=" + this.e + ", implementationOptions=" + this.f3229f + ", zslDisabled=" + this.f3230g + "}";
    }
}
