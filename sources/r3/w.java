package r3;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final long f7950a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7951b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7952c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7953d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7954f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7955g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7956h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f7957i;

    /* renamed from: j, reason: collision with root package name */
    public final long f7958j;

    /* renamed from: k, reason: collision with root package name */
    public final long f7959k;

    public w(long j7, long j9, long j10, long j11, boolean z3, float f10, int i10, boolean z10, ArrayList arrayList, long j12, long j13) {
        this.f7950a = j7;
        this.f7951b = j9;
        this.f7952c = j10;
        this.f7953d = j11;
        this.e = z3;
        this.f7954f = f10;
        this.f7955g = i10;
        this.f7956h = z10;
        this.f7957i = arrayList;
        this.f7958j = j12;
        this.f7959k = j13;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof w) {
                w wVar = (w) obj;
                if (t.e(this.f7950a, wVar.f7950a) && this.f7951b == wVar.f7951b && e3.b.c(this.f7952c, wVar.f7952c) && e3.b.c(this.f7953d, wVar.f7953d) && this.e == wVar.e && Float.compare(this.f7954f, wVar.f7954f) == 0 && this.f7955g == wVar.f7955g && this.f7956h == wVar.f7956h && this.f7957i.equals(wVar.f7957i) && e3.b.c(this.f7958j, wVar.f7958j) && e3.b.c(this.f7959k, wVar.f7959k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7959k) + a1.a.g(this.f7958j, (this.f7957i.hashCode() + a1.a.f(a1.a.c(this.f7955g, a1.a.b(this.f7954f, a1.a.f(a1.a.g(this.f7953d, a1.a.g(this.f7952c, a1.a.g(this.f7951b, Long.hashCode(this.f7950a) * 31, 31), 31), 31), 31, this.e), 31), 31), 31, this.f7956h)) * 31, 31);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) t.j(this.f7950a)) + ", uptime=" + this.f7951b + ", positionOnScreen=" + ((Object) e3.b.h(this.f7952c)) + ", position=" + ((Object) e3.b.h(this.f7953d)) + ", down=" + this.e + ", pressure=" + this.f7954f + ", type=" + ((Object) d0.a(this.f7955g)) + ", activeHover=" + this.f7956h + ", historical=" + this.f7957i + ", scrollDelta=" + ((Object) e3.b.h(this.f7958j)) + ", originalEventPosition=" + ((Object) e3.b.h(this.f7959k)) + ')';
    }
}
