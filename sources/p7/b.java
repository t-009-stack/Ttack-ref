package p7;

import a8.u0;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends d {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7588c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(e7.a aVar, int i10) {
        super(aVar);
        this.f7588c = i10;
    }

    @Override // p7.f
    public final String e() {
        switch (this.f7588c) {
            case 0:
                u0 u0Var = (u0) this.f7592b;
                if (((e7.a) this.f7591a).Q >= 48) {
                    StringBuilder sb2 = new StringBuilder();
                    g(sb2, 8);
                    int l10 = u0.l(48, 2, (e7.a) u0Var.R);
                    sb2.append("(392");
                    sb2.append(l10);
                    sb2.append(')');
                    sb2.append(u0Var.h(50, null).f7594b);
                    return sb2.toString();
                }
                throw a7.j.a();
            case BuildConfig.VERSION_CODE /* 1 */:
                u0 u0Var2 = (u0) this.f7592b;
                if (((e7.a) this.f7591a).Q >= 48) {
                    StringBuilder sb3 = new StringBuilder();
                    g(sb3, 8);
                    int l11 = u0.l(48, 2, (e7.a) u0Var2.R);
                    sb3.append("(393");
                    sb3.append(l11);
                    sb3.append(')');
                    int l12 = u0.l(50, 10, (e7.a) u0Var2.R);
                    if (l12 / 100 == 0) {
                        sb3.append('0');
                    }
                    if (l12 / 10 == 0) {
                        sb3.append('0');
                    }
                    sb3.append(l12);
                    sb3.append(u0Var2.h(60, null).f7594b);
                    return sb3.toString();
                }
                throw a7.j.a();
            default:
                StringBuilder sb4 = new StringBuilder();
                sb4.append("(01)");
                int length = sb4.length();
                u0 u0Var3 = (u0) this.f7592b;
                sb4.append(u0.l(4, 4, (e7.a) u0Var3.R));
                h(sb4, 8, length);
                return u0Var3.g(sb4, 48);
        }
    }
}
