package s;

import android.util.Size;
import f0.g2;
import f0.u2;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f8051a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f8052b;

    /* renamed from: c, reason: collision with root package name */
    public final g2 f8053c;

    /* renamed from: d, reason: collision with root package name */
    public final u2 f8054d;
    public final Size e;

    /* renamed from: f, reason: collision with root package name */
    public final f0.l f8055f;

    /* renamed from: g, reason: collision with root package name */
    public final List f8056g;

    public b(String str, Class cls, g2 g2Var, u2 u2Var, Size size, f0.l lVar, ArrayList arrayList) {
        if (str != null) {
            this.f8051a = str;
            this.f8052b = cls;
            if (g2Var != null) {
                this.f8053c = g2Var;
                if (u2Var != null) {
                    this.f8054d = u2Var;
                    this.e = size;
                    this.f8055f = lVar;
                    this.f8056g = arrayList;
                    return;
                }
                throw new NullPointerException("Null useCaseConfig");
            }
            throw new NullPointerException("Null sessionConfig");
        }
        throw new NullPointerException("Null useCaseId");
    }

    public final boolean equals(Object obj) {
        Size size;
        f0.l lVar;
        List list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            List list2 = bVar.f8056g;
            f0.l lVar2 = bVar.f8055f;
            Size size2 = bVar.e;
            if (this.f8051a.equals(bVar.f8051a) && this.f8052b.equals(bVar.f8052b) && this.f8053c.equals(bVar.f8053c) && this.f8054d.equals(bVar.f8054d) && ((size = this.e) != null ? size.equals(size2) : size2 == null) && ((lVar = this.f8055f) != null ? lVar.equals(lVar2) : lVar2 == null) && ((list = this.f8056g) != null ? list.equals(list2) : list2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (((((((this.f8051a.hashCode() ^ 1000003) * 1000003) ^ this.f8052b.hashCode()) * 1000003) ^ this.f8053c.hashCode()) * 1000003) ^ this.f8054d.hashCode()) * 1000003;
        int i10 = 0;
        Size size = this.e;
        if (size == null) {
            hashCode = 0;
        } else {
            hashCode = size.hashCode();
        }
        int i11 = (hashCode3 ^ hashCode) * 1000003;
        f0.l lVar = this.f8055f;
        if (lVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = lVar.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        List list = this.f8056g;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 ^ i10;
    }

    public final String toString() {
        return "UseCaseInfo{useCaseId=" + this.f8051a + ", useCaseType=" + this.f8052b + ", sessionConfig=" + this.f8053c + ", useCaseConfig=" + this.f8054d + ", surfaceResolution=" + this.e + ", streamSpec=" + this.f8055f + ", captureTypes=" + this.f8056g + "}";
    }
}
