package e0;

import android.util.Size;
import f0.h1;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public h1 f3001a;

    /* renamed from: b, reason: collision with root package name */
    public h1 f3002b;

    /* renamed from: c, reason: collision with root package name */
    public final h1 f3003c = null;

    /* renamed from: d, reason: collision with root package name */
    public final Size f3004d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f3005f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3006g;

    /* renamed from: h, reason: collision with root package name */
    public final i5.f f3007h;

    /* renamed from: i, reason: collision with root package name */
    public final i5.f f3008i;

    public a(Size size, int i10, ArrayList arrayList, boolean z3, i5.f fVar, i5.f fVar2) {
        if (size != null) {
            this.f3004d = size;
            this.e = i10;
            this.f3005f = arrayList;
            this.f3006g = z3;
            this.f3007h = fVar;
            this.f3008i = fVar2;
            return;
        }
        throw new NullPointerException("Null size");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f3004d.equals(aVar.f3004d) && this.e == aVar.e && this.f3005f.equals(aVar.f3005f) && this.f3006g == aVar.f3006g && this.f3007h.equals(aVar.f3007h) && this.f3008i.equals(aVar.f3008i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f3004d.hashCode() ^ 1000003) * 1000003) ^ this.e) * 1000003) ^ this.f3005f.hashCode()) * 1000003;
        if (this.f3006g) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return this.f3008i.hashCode() ^ ((((hashCode ^ i10) * 583896283) ^ this.f3007h.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.f3004d + ", inputFormat=" + this.e + ", outputFormats=" + this.f3005f + ", virtualCamera=" + this.f3006g + ", imageReaderProxyProvider=null, postviewSettings=null, requestEdge=" + this.f3007h + ", errorEdge=" + this.f3008i + "}";
    }
}
