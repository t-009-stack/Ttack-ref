package f4;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import y0.h0;
import y0.o0;
import y3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements a0, Iterable, t8.a {
    public final h0 P;
    public y0.t Q;
    public boolean R;
    public boolean S;

    public n() {
        long[] jArr = o0.f9596a;
        this.P = new h0();
    }

    @Override // f4.a0
    public final void a(z zVar, Object obj) {
        boolean z3 = obj instanceof a;
        h0 h0Var = this.P;
        if (z3 && h0Var.c(zVar)) {
            Object g5 = h0Var.g(zVar);
            s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>", g5);
            a aVar = (a) g5;
            a aVar2 = (a) obj;
            String str = aVar2.f3604a;
            if (str == null) {
                str = aVar.f3604a;
            }
            c8.e eVar = aVar2.f3605b;
            if (eVar == null) {
                eVar = aVar.f3605b;
            }
            h0Var.m(zVar, new a(str, eVar));
        } else {
            h0Var.m(zVar, obj);
        }
        zVar.getClass();
    }

    public final n b() {
        n nVar = new n();
        nVar.R = this.R;
        nVar.S = this.S;
        h0 h0Var = nVar.P;
        h0Var.getClass();
        h0 h0Var2 = this.P;
        s8.j.f("from", h0Var2);
        Object[] objArr = h0Var2.f9571b;
        Object[] objArr2 = h0Var2.f9572c;
        long[] jArr = h0Var2.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            h0Var.m(objArr[i13], objArr2[i13]);
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return nVar;
    }

    public final Object c(z zVar) {
        Object g5 = this.P.g(zVar);
        if (g5 != null) {
            return g5;
        }
        throw new IllegalStateException("Key not present: " + zVar + " - consider getOrElse or getOrNull");
    }

    public final void d(n nVar) {
        h0 h0Var = nVar.P;
        Object[] objArr = h0Var.f9571b;
        Object[] objArr2 = h0Var.f9572c;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            z zVar = (z) obj;
                            h0 h0Var2 = this.P;
                            Object g5 = h0Var2.g(zVar);
                            s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>", zVar);
                            Object e = zVar.f3707b.e(g5, obj2);
                            if (e != null) {
                                h0Var2.m(zVar, e);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        return;
                    }
                }
                if (i10 != length) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n) {
                n nVar = (n) obj;
                if (!s8.j.b(this.P, nVar.P) || this.R != nVar.R || this.S != nVar.S) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.S) + a1.a.f(this.P.hashCode() * 31, 31, this.R);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        y0.t tVar = this.Q;
        if (tVar == null) {
            h0 h0Var = this.P;
            h0Var.getClass();
            y0.t tVar2 = new y0.t(h0Var);
            this.Q = tVar2;
            tVar = tVar2;
        }
        return ((y0.g) tVar.entrySet()).iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.R) {
            sb2.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = BuildConfig.FLAVOR;
        }
        if (this.S) {
            sb2.append(str);
            sb2.append("isClearingSemantics=true");
            str = ", ";
        }
        h0 h0Var = this.P;
        Object[] objArr = h0Var.f9571b;
        Object[] objArr2 = h0Var.f9572c;
        long[] jArr = h0Var.f9570a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j7 = jArr[i10];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j7) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            sb2.append(str);
                            sb2.append(((z) obj).f3706a);
                            sb2.append(" : ");
                            sb2.append(obj2);
                            str = ", ";
                        }
                        j7 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
            }
        }
        return f0.p(this) + "{ " + ((Object) sb2) + " }";
    }
}
