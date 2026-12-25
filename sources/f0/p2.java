package f0;

import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p2 {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f3263a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3264b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3265c;

    public p2(HashMap hashMap, HashMap hashMap2, int i10) {
        this.f3263a = hashMap;
        this.f3264b = hashMap2;
        this.f3265c = i10;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p2) {
                p2 p2Var = (p2) obj;
                if (!this.f3263a.equals(p2Var.f3263a) || !this.f3264b.equals(p2Var.f3264b) || this.f3265c != p2Var.f3265c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3265c) + ((this.f3264b.hashCode() + (this.f3263a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SurfaceStreamSpecQueryResult(useCaseStreamSpecs=");
        sb2.append(this.f3263a);
        sb2.append(", attachedSurfaceStreamSpecs=");
        sb2.append(this.f3264b);
        sb2.append(", maxSupportedFrameRate=");
        return a1.a.o(sb2, this.f3265c, ')');
    }
}
