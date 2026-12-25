package i4;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f4692a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4693b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4694c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4695d;

    public e(Object obj, int i10, int i11, String str) {
        this.f4692a = obj;
        this.f4693b = i10;
        this.f4694c = i11;
        this.f4695d = str;
        if (i10 <= i11) {
            return;
        }
        o4.a.a("Reversed range is not supported");
    }

    public static e a(e eVar, b bVar, int i10, int i11) {
        Object obj = bVar;
        if ((i11 & 1) != 0) {
            obj = eVar.f4692a;
        }
        int i12 = eVar.f4693b;
        if ((i11 & 4) != 0) {
            i10 = eVar.f4694c;
        }
        String str = eVar.f4695d;
        eVar.getClass();
        return new e(obj, i12, i10, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (s8.j.b(this.f4692a, eVar.f4692a) && this.f4693b == eVar.f4693b && this.f4694c == eVar.f4694c && s8.j.b(this.f4695d, eVar.f4695d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.f4692a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return this.f4695d.hashCode() + a1.a.c(this.f4694c, a1.a.c(this.f4693b, hashCode * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(item=");
        sb2.append(this.f4692a);
        sb2.append(", start=");
        sb2.append(this.f4693b);
        sb2.append(", end=");
        sb2.append(this.f4694c);
        sb2.append(", tag=");
        return e2.a.k(sb2, this.f4695d, ')');
    }

    public e(Object obj, int i10, int i11) {
        this(obj, i10, i11, BuildConfig.FLAVOR);
    }
}
