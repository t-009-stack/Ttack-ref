package i4;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4688a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4689b;

    /* renamed from: c, reason: collision with root package name */
    public int f4690c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4691d;

    public c(Object obj, int i10, int i11, String str) {
        this.f4688a = obj;
        this.f4689b = i10;
        this.f4690c = i11;
        this.f4691d = str;
    }

    public final e a(int i10) {
        boolean z3;
        int i11 = this.f4690c;
        if (i11 != Integer.MIN_VALUE) {
            i10 = i11;
        }
        if (i10 != Integer.MIN_VALUE) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            o4.a.b("Item.end should be set first");
        }
        return new e(this.f4688a, this.f4689b, i10, this.f4691d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (s8.j.b(this.f4688a, cVar.f4688a) && this.f4689b == cVar.f4689b && this.f4690c == cVar.f4690c && s8.j.b(this.f4691d, cVar.f4691d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.f4688a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.f4691d.hashCode() + a1.a.c(this.f4690c, a1.a.c(this.f4689b, hashCode * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MutableRange(item=");
        sb2.append(this.f4688a);
        sb2.append(", start=");
        sb2.append(this.f4689b);
        sb2.append(", end=");
        sb2.append(this.f4690c);
        sb2.append(", tag=");
        return e2.a.k(sb2, this.f4691d, ')');
    }

    public /* synthetic */ c(g0 g0Var, int i10, int i11, int i12) {
        this(g0Var, i10, (i12 & 4) != 0 ? Integer.MIN_VALUE : i11, BuildConfig.FLAVOR);
    }
}
