package u9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import m.g1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {
    public static final h e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f8868f;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8869a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8870b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f8871c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f8872d;

    static {
        g gVar = g.f8864r;
        g gVar2 = g.f8865s;
        g gVar3 = g.f8866t;
        g gVar4 = g.f8858l;
        g gVar5 = g.f8860n;
        g gVar6 = g.f8859m;
        g gVar7 = g.f8861o;
        g gVar8 = g.f8863q;
        g gVar9 = g.f8862p;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9};
        g[] gVarArr2 = {gVar, gVar2, gVar3, gVar4, gVar5, gVar6, gVar7, gVar8, gVar9, g.f8856j, g.f8857k, g.f8854h, g.f8855i, g.f8852f, g.f8853g, g.e};
        g1 g1Var = new g1();
        g1Var.c((g[]) Arrays.copyOf(gVarArr, 9));
        w wVar = w.Q;
        w wVar2 = w.R;
        g1Var.e(wVar, wVar2);
        g1Var.f6357b = true;
        g1Var.a();
        g1 g1Var2 = new g1();
        g1Var2.c((g[]) Arrays.copyOf(gVarArr2, 16));
        g1Var2.e(wVar, wVar2);
        g1Var2.f6357b = true;
        e = g1Var2.a();
        g1 g1Var3 = new g1();
        g1Var3.c((g[]) Arrays.copyOf(gVarArr2, 16));
        g1Var3.e(wVar, wVar2, w.S, w.T);
        g1Var3.f6357b = true;
        g1Var3.a();
        f8868f = new h(false, false, null, null);
    }

    public h(boolean z3, boolean z10, String[] strArr, String[] strArr2) {
        this.f8869a = z3;
        this.f8870b = z10;
        this.f8871c = strArr;
        this.f8872d = strArr2;
    }

    public final List a() {
        String[] strArr = this.f8871c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(g.f8849b.c(str));
            }
            return d8.o.H0(arrayList);
        }
        return null;
    }

    public final boolean b(SSLSocket sSLSocket) {
        if (this.f8869a) {
            String[] strArr = this.f8872d;
            if (strArr == null || v9.b.i(strArr, sSLSocket.getEnabledProtocols(), f8.b.Q)) {
                String[] strArr2 = this.f8871c;
                if (strArr2 != null && !v9.b.i(strArr2, sSLSocket.getEnabledCipherSuites(), g.f8850c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final List c() {
        String[] strArr = this.f8872d;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(f2.b.f(str));
            }
            return d8.o.H0(arrayList);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (obj != this) {
                h hVar = (h) obj;
                boolean z3 = hVar.f8869a;
                boolean z10 = this.f8869a;
                if (z10 == z3) {
                    if (z10) {
                        if (!Arrays.equals(this.f8871c, hVar.f8871c) || !Arrays.equals(this.f8872d, hVar.f8872d) || this.f8870b != hVar.f8870b) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        if (this.f8869a) {
            int i11 = 0;
            String[] strArr = this.f8871c;
            if (strArr != null) {
                i10 = Arrays.hashCode(strArr);
            } else {
                i10 = 0;
            }
            int i12 = (527 + i10) * 31;
            String[] strArr2 = this.f8872d;
            if (strArr2 != null) {
                i11 = Arrays.hashCode(strArr2);
            }
            return ((i12 + i11) * 31) + (!this.f8870b ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        if (!this.f8869a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.f8870b + ')';
    }
}
