package y7;

import java.time.Instant;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final UUID f10010a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10011b;

    /* renamed from: c, reason: collision with root package name */
    public final r f10012c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10013d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10014f;

    /* renamed from: g, reason: collision with root package name */
    public final Instant f10015g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f10016h;

    public g(UUID uuid, String str, r rVar, int i10, long j7, int i11, Instant instant, boolean z3) {
        s8.j.f("name", str);
        s8.j.f("bounds", rVar);
        this.f10010a = uuid;
        this.f10011b = str;
        this.f10012c = rVar;
        this.f10013d = i10;
        this.e = j7;
        this.f10014f = i11;
        this.f10015g = instant;
        this.f10016h = z3;
    }

    public static g a(g gVar, UUID uuid, r rVar, int i10, long j7, int i11, boolean z3, int i12) {
        int i13;
        long j9;
        int i14;
        boolean z10;
        if ((i12 & 1) != 0) {
            uuid = gVar.f10010a;
        }
        UUID uuid2 = uuid;
        String str = gVar.f10011b;
        if ((i12 & 4) != 0) {
            rVar = gVar.f10012c;
        }
        r rVar2 = rVar;
        if ((i12 & 8) != 0) {
            i13 = gVar.f10013d;
        } else {
            i13 = i10;
        }
        if ((i12 & 16) != 0) {
            j9 = gVar.e;
        } else {
            j9 = j7;
        }
        if ((i12 & 32) != 0) {
            i14 = gVar.f10014f;
        } else {
            i14 = i11;
        }
        Instant instant = gVar.f10015g;
        if ((i12 & 128) != 0) {
            z10 = gVar.f10016h;
        } else {
            z10 = z3;
        }
        gVar.getClass();
        s8.j.f("id", uuid2);
        s8.j.f("name", str);
        s8.j.f("bounds", rVar2);
        s8.j.f("createdAt", instant);
        return new g(uuid2, str, rVar2, i13, j9, i14, instant, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (s8.j.b(this.f10010a, gVar.f10010a) && s8.j.b(this.f10011b, gVar.f10011b) && s8.j.b(this.f10012c, gVar.f10012c) && this.f10013d == gVar.f10013d && this.e == gVar.e && this.f10014f == gVar.f10014f && s8.j.b(this.f10015g, gVar.f10015g) && this.f10016h == gVar.f10016h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f10016h) + ((this.f10015g.hashCode() + a1.a.c(this.f10014f, a1.a.g(this.e, a1.a.c(this.f10013d, (this.f10012c.hashCode() + a1.a.e(this.f10010a.hashCode() * 31, 31, this.f10011b)) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        return "AtlasRegion(id=" + this.f10010a + ", name=" + this.f10011b + ", bounds=" + this.f10012c + ", maxZoom=" + this.f10013d + ", byteCount=" + this.e + ", tileCount=" + this.f10014f + ", createdAt=" + this.f10015g + ", isComplete=" + this.f10016h + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(java.lang.String r12, y7.o1 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "name"
            s8.j.f(r0, r12)
            java.lang.String r0 = "plan"
            s8.j.f(r0, r13)
            y7.r r4 = r13.f10122a
            int r5 = r13.f10123b
            long r6 = r13.f10127g
            y7.v0 r13 = r13.e
            int r8 = r13.f10233f
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r13 = "randomUUID(...)"
            s8.j.e(r13, r2)
            java.time.Instant r13 = java.time.Instant.now()
            java.time.temporal.ChronoUnit r0 = java.time.temporal.ChronoUnit.MILLIS
            java.time.Instant r9 = r13.truncatedTo(r0)
            java.lang.String r13 = "truncatedTo(...)"
            s8.j.e(r13, r9)
            r10 = 0
            r1 = r11
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r6, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.g.<init>(java.lang.String, y7.o1):void");
    }
}
