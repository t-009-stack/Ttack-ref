package a3;

import a1.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f118a;

    /* renamed from: b, reason: collision with root package name */
    public final long f119b;

    /* renamed from: c, reason: collision with root package name */
    public final j f120c;

    /* renamed from: d, reason: collision with root package name */
    public final p1 f121d;

    public i(int i10, long j7, j jVar, p1 p1Var) {
        this.f118a = i10;
        this.f119b = j7;
        this.f120c = jVar;
        this.f121d = p1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f118a == iVar.f118a && this.f119b == iVar.f119b && this.f120c == iVar.f120c && s8.j.b(this.f121d, iVar.f121d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f120c.hashCode() + a1.a.g(this.f119b, Integer.hashCode(this.f118a) * 31, 31)) * 31;
        p1 p1Var = this.f121d;
        if (p1Var == null) {
            hashCode = 0;
        } else {
            hashCode = p1Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f118a + ", timestamp=" + this.f119b + ", type=" + this.f120c + ", structureCompat=" + this.f121d + ')';
    }
}
