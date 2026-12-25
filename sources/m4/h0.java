package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final p f6579a;

    /* renamed from: b, reason: collision with root package name */
    public final z f6580b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6581c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6582d;
    public final Object e;

    public h0(p pVar, z zVar, int i10, int i11, Object obj) {
        this.f6579a = pVar;
        this.f6580b = zVar;
        this.f6581c = i10;
        this.f6582d = i11;
        this.e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (s8.j.b(this.f6579a, h0Var.f6579a) && s8.j.b(this.f6580b, h0Var.f6580b) && this.f6581c == h0Var.f6581c && this.f6582d == h0Var.f6582d && s8.j.b(this.e, h0Var.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        p pVar = this.f6579a;
        if (pVar == null) {
            hashCode = 0;
        } else {
            hashCode = pVar.hashCode();
        }
        int c10 = a1.a.c(this.f6582d, a1.a.c(this.f6581c, ((hashCode * 31) + this.f6580b.P) * 31, 31), 31);
        Object obj = this.e;
        if (obj != null) {
            i10 = obj.hashCode();
        }
        return c10 + i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("TypefaceRequest(fontFamily=");
        sb2.append(this.f6579a);
        sb2.append(", fontWeight=");
        sb2.append(this.f6580b);
        sb2.append(", fontStyle=");
        sb2.append((Object) v.a(this.f6581c));
        sb2.append(", fontSynthesis=");
        int i10 = this.f6582d;
        if (i10 == 0) {
            str = "None";
        } else if (i10 == 1) {
            str = "Weight";
        } else if (i10 == 2) {
            str = "Style";
        } else if (i10 == 65535) {
            str = "All";
        } else {
            str = "Invalid";
        }
        sb2.append((Object) str);
        sb2.append(", resourceLoaderCacheKey=");
        sb2.append(this.e);
        sb2.append(')');
        return sb2.toString();
    }
}
