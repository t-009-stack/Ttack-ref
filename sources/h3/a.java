package h3;

import f3.r;
import s8.j;
import u4.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public u4.c f4489a;

    /* renamed from: b, reason: collision with root package name */
    public m f4490b;

    /* renamed from: c, reason: collision with root package name */
    public r f4491c;

    /* renamed from: d, reason: collision with root package name */
    public long f4492d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (!j.b(this.f4489a, aVar.f4489a) || this.f4490b != aVar.f4490b || !j.b(this.f4491c, aVar.f4491c) || !e3.e.a(this.f4492d, aVar.f4492d)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4492d) + ((this.f4491c.hashCode() + ((this.f4490b.hashCode() + (this.f4489a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f4489a + ", layoutDirection=" + this.f4490b + ", canvas=" + this.f4491c + ", size=" + ((Object) e3.e.d(this.f4492d)) + ')';
    }
}
