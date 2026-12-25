package e1;

import f3.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f3016a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3017b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3018c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3019d;
    public final long e;

    public c(long j7, long j9, long j10, long j11, long j12) {
        this.f3016a = j7;
        this.f3017b = j9;
        this.f3018c = j10;
        this.f3019d = j11;
        this.e = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (s.c(this.f3016a, cVar.f3016a) && s.c(this.f3017b, cVar.f3017b) && s.c(this.f3018c, cVar.f3018c) && s.c(this.f3019d, cVar.f3019d) && s.c(this.e, cVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = s.f3587h;
        return Long.hashCode(this.e) + a1.a.g(this.f3019d, a1.a.g(this.f3018c, a1.a.g(this.f3017b, Long.hashCode(this.f3016a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ContextMenuColors(backgroundColor=");
        a1.a.r(this.f3016a, sb2, ", textColor=");
        a1.a.r(this.f3017b, sb2, ", iconColor=");
        a1.a.r(this.f3018c, sb2, ", disabledTextColor=");
        a1.a.r(this.f3019d, sb2, ", disabledIconColor=");
        sb2.append((Object) s.i(this.e));
        sb2.append(')');
        return sb2.toString();
    }
}
