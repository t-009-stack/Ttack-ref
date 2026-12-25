package n4;

import com.github.luben.zstd.BuildConfig;
import i4.f0;
import i4.o0;
import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final l0.a f6870d = new l0.a(25, new i4.a0(21), new g2(9));

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f6871a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6872b;

    /* renamed from: c, reason: collision with root package name */
    public final o0 f6873c;

    public v(i4.g gVar, long j7, o0 o0Var) {
        this.f6871a = gVar;
        this.f6872b = f0.c(j7, gVar.Q.length());
        this.f6873c = o0Var != null ? new o0(f0.c(o0Var.f4778a, gVar.Q.length())) : null;
    }

    public static v a(v vVar, i4.g gVar, long j7, int i10) {
        o0 o0Var;
        if ((i10 & 1) != 0) {
            gVar = vVar.f6871a;
        }
        if ((i10 & 2) != 0) {
            j7 = vVar.f6872b;
        }
        if ((i10 & 4) != 0) {
            o0Var = vVar.f6873c;
        } else {
            o0Var = null;
        }
        vVar.getClass();
        return new v(gVar, j7, o0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (o0.b(this.f6872b, vVar.f6872b) && s8.j.b(this.f6873c, vVar.f6873c) && s8.j.b(this.f6871a, vVar.f6871a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f6871a.hashCode() * 31;
        int i11 = o0.f4777c;
        int g5 = a1.a.g(this.f6872b, hashCode, 31);
        o0 o0Var = this.f6873c;
        if (o0Var != null) {
            i10 = Long.hashCode(o0Var.f4778a);
        } else {
            i10 = 0;
        }
        return g5 + i10;
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f6871a) + "', selection=" + ((Object) o0.h(this.f6872b)) + ", composition=" + this.f6873c + ')';
    }

    public v(long j7, int i10, String str) {
        this(new i4.g((i10 & 1) != 0 ? BuildConfig.FLAVOR : str), (i10 & 2) != 0 ? o0.f4776b : j7, (o0) null);
    }
}
