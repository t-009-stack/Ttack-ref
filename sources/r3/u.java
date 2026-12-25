package r3;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final long f7933a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7934b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7935c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7936d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7937f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7938g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7939h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7940i;

    /* renamed from: j, reason: collision with root package name */
    public final long f7941j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f7942k;

    /* renamed from: l, reason: collision with root package name */
    public final long f7943l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7944m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7945n;

    /* renamed from: o, reason: collision with root package name */
    public u f7946o;

    public u(long j7, long j9, long j10, boolean z3, float f10, long j11, long j12, boolean z10, boolean z11, int i10, long j13) {
        this.f7933a = j7;
        this.f7934b = j9;
        this.f7935c = j10;
        this.f7936d = z3;
        this.e = f10;
        this.f7937f = j11;
        this.f7938g = j12;
        this.f7939h = z10;
        this.f7940i = i10;
        this.f7941j = j13;
        this.f7943l = 0L;
        this.f7944m = z11;
        this.f7945n = z11;
    }

    public final void a() {
        u uVar = this.f7946o;
        if (uVar == null) {
            this.f7944m = true;
            this.f7945n = true;
        } else if (uVar != null) {
            uVar.a();
        }
    }

    public final boolean b() {
        u uVar = this.f7946o;
        if (uVar != null) {
            return uVar.b();
        }
        if (!this.f7944m && !this.f7945n) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) t.j(this.f7933a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f7934b);
        sb2.append(", position=");
        sb2.append((Object) e3.b.h(this.f7935c));
        sb2.append(", pressed=");
        sb2.append(this.f7936d);
        sb2.append(", pressure=");
        sb2.append(this.e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f7937f);
        sb2.append(", previousPosition=");
        sb2.append((Object) e3.b.h(this.f7938g));
        sb2.append(", previousPressed=");
        sb2.append(this.f7939h);
        sb2.append(", isConsumed=");
        sb2.append(b());
        sb2.append(", type=");
        sb2.append((Object) d0.a(this.f7940i));
        sb2.append(", historical=");
        Object obj = this.f7942k;
        if (obj == null) {
            obj = d8.v.P;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) e3.b.h(this.f7941j));
        sb2.append(')');
        return sb2.toString();
    }

    public u(long j7, long j9, long j10, boolean z3, float f10, long j11, long j12, boolean z10, int i10, ArrayList arrayList, long j13, long j14) {
        this(j7, j9, j10, z3, f10, j11, j12, z10, false, i10, j13);
        this.f7942k = arrayList;
        this.f7943l = j14;
    }
}
