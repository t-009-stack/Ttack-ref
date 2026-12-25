package p0;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f7510a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7511b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7512c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f7513d;
    public final Size e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7514f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7515g;

    public b(UUID uuid, int i10, int i11, Rect rect, Size size, int i12, boolean z3) {
        if (uuid != null) {
            this.f7510a = uuid;
            this.f7511b = i10;
            this.f7512c = i11;
            if (rect != null) {
                this.f7513d = rect;
                if (size != null) {
                    this.e = size;
                    this.f7514f = i12;
                    this.f7515g = z3;
                    return;
                }
                throw new NullPointerException("Null getSize");
            }
            throw new NullPointerException("Null getCropRect");
        }
        throw new NullPointerException("Null getUuid");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f7510a.equals(bVar.f7510a) && this.f7511b == bVar.f7511b && this.f7512c == bVar.f7512c && this.f7513d.equals(bVar.f7513d) && this.e.equals(bVar.e) && this.f7514f == bVar.f7514f && this.f7515g == bVar.f7515g) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((((((((this.f7510a.hashCode() ^ 1000003) * 1000003) ^ this.f7511b) * 1000003) ^ this.f7512c) * 1000003) ^ this.f7513d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f7514f) * 1000003;
        if (this.f7515g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return ((i10 ^ hashCode) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "OutConfig{getUuid=" + this.f7510a + ", getTargets=" + this.f7511b + ", getFormat=" + this.f7512c + ", getCropRect=" + this.f7513d + ", getSize=" + this.e + ", getRotationDegrees=" + this.f7514f + ", isMirroring=" + this.f7515g + ", shouldRespectInputCropRect=false}";
    }
}
