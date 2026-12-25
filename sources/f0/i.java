package f0;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final w0 f3201a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3202b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3203c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3204d;
    public final z.w e;

    public i(w0 w0Var, List list, int i10, int i11, z.w wVar) {
        this.f3201a = w0Var;
        this.f3202b = list;
        this.f3203c = i10;
        this.f3204d = i11;
        this.e = wVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, cc.a] */
    public static cc.a a(w0 w0Var) {
        ?? obj = new Object();
        if (w0Var != null) {
            obj.f1400a = w0Var;
            List list = Collections.EMPTY_LIST;
            if (list != null) {
                obj.f1401b = list;
                obj.f1402c = -1;
                obj.f1403d = -1;
                obj.e = z.w.f10565d;
                return obj;
            }
            throw new NullPointerException("Null sharedSurfaces");
        }
        throw new NullPointerException("Null surface");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof i) {
                i iVar = (i) obj;
                if (this.f3201a.equals(iVar.f3201a) && this.f3202b.equals(iVar.f3202b) && this.f3203c == iVar.f3203c && this.f3204d == iVar.f3204d && this.e.equals(iVar.e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.e.hashCode() ^ ((((((((this.f3201a.hashCode() ^ 1000003) * 1000003) ^ this.f3202b.hashCode()) * (-721379959)) ^ this.f3203c) * 1000003) ^ this.f3204d) * 1000003);
    }

    public final String toString() {
        return "OutputConfig{surface=" + this.f3201a + ", sharedSurfaces=" + this.f3202b + ", physicalCameraId=null, mirrorMode=" + this.f3203c + ", surfaceGroupId=" + this.f3204d + ", dynamicRange=" + this.e + "}";
    }
}
