package h2;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final x8.d f4480a;

    /* renamed from: b, reason: collision with root package name */
    public final j5 f4481b;

    /* renamed from: c, reason: collision with root package name */
    public final i2.d0 f4482c;

    /* renamed from: d, reason: collision with root package name */
    public final h1 f4483d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f4484f;

    /* renamed from: g, reason: collision with root package name */
    public final String f4485g;

    public z0(x8.d dVar, j5 j5Var, i2.d0 d0Var, h1 h1Var, String str, String str2, String str3) {
        this.f4480a = dVar;
        this.f4481b = j5Var;
        this.f4482c = d0Var;
        this.f4483d = h1Var;
        this.e = str;
        this.f4484f = str2;
        this.f4485g = str3;
    }

    public final String a(i2.v vVar, Locale locale) {
        if (vVar == null) {
            String upperCase = this.f4482c.f4570a.toUpperCase(Locale.ROOT);
            s8.j.e("toUpperCase(...)", upperCase);
            Object[] copyOf = Arrays.copyOf(new Object[]{upperCase}, 1);
            return String.format(this.e, Arrays.copyOf(copyOf, copyOf.length));
        }
        long j7 = vVar.S;
        int i10 = vVar.P;
        x8.d dVar = this.f4480a;
        if (!dVar.a(i10)) {
            Object[] copyOf2 = Arrays.copyOf(new Object[]{d0.a(dVar.P, locale, 7), d0.a(dVar.Q, locale, 7)}, 2);
            return String.format(this.f4484f, Arrays.copyOf(copyOf2, copyOf2.length));
        }
        j5 j5Var = this.f4481b;
        j5Var.getClass();
        if (!j5Var.a(j7)) {
            Object[] copyOf3 = Arrays.copyOf(new Object[]{this.f4483d.a(Long.valueOf(j7), locale, false)}, 1);
            return String.format(this.f4485g, Arrays.copyOf(copyOf3, copyOf3.length));
        }
        return BuildConfig.FLAVOR;
    }
}
