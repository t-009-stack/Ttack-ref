package b2;

import android.view.autofill.AutofillValue;
import com.github.luben.zstd.BuildConfig;
import i4.f0;
import i4.o0;
import java.util.List;
import k2.j1;
import org.maplibre.android.log.Logger;
import s1.h1;
import s1.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ l Q;

    public /* synthetic */ j(l lVar, int i10) {
        this.P = i10;
        this.Q = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        CharSequence charSequence = null;
        boolean z3 = true;
        l lVar = this.Q;
        switch (i10) {
            case 0:
                j1 j1Var = lVar.f741h0.f8412t;
                Boolean bool = Boolean.TRUE;
                j1Var.setValue(bool);
                lVar.f741h0.f8411s.setValue(bool);
                q0 q0Var = lVar.f741h0;
                AutofillValue autofillValue = ((z2.f) obj).f10584a;
                if (autofillValue.isText()) {
                    charSequence = autofillValue.getTextValue();
                }
                s8.j.d("null cannot be cast to non-null type kotlin.String", charSequence);
                l.R0(q0Var, (String) charSequence, lVar.f742i0);
                return bool;
            case BuildConfig.VERSION_CODE /* 1 */:
                List list = (List) obj;
                if (lVar.f741h0.d() != null) {
                    h1 d10 = lVar.f741h0.d();
                    s8.j.c(d10);
                    list.add(d10.f8323a);
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case Logger.VERBOSE /* 2 */:
                l.R0(lVar.f741h0, ((i4.g) obj).Q, lVar.f742i0);
                return Boolean.TRUE;
            default:
                i4.g gVar = (i4.g) obj;
                if (!lVar.f742i0) {
                    z3 = false;
                } else {
                    n4.a0 a0Var = lVar.f741h0.e;
                    if (a0Var != null) {
                        List K = z.c.K(new Object(), new n4.a(gVar, 1));
                        q0 q0Var2 = lVar.f741h0;
                        l0.a aVar = q0Var2.f8397d;
                        s1.v vVar = q0Var2.f8414v;
                        n4.v p5 = aVar.p(K);
                        a0Var.a(null, p5);
                        vVar.g(p5);
                    } else {
                        n4.v vVar2 = lVar.f740g0;
                        String str = vVar2.f6871a.Q;
                        long j7 = vVar2.f6872b;
                        int i11 = o0.f4777c;
                        int i12 = (int) (j7 >> 32);
                        int i13 = (int) (j7 & 4294967295L);
                        s8.j.f("<this>", str);
                        s8.j.f("replacement", gVar);
                        if (i13 >= i12) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append((CharSequence) str, 0, i12);
                            sb2.append((CharSequence) gVar);
                            sb2.append((CharSequence) str, i13, str.length());
                            String obj2 = sb2.toString();
                            int length = gVar.Q.length() + ((int) (lVar.f740g0.f6872b >> 32));
                            lVar.f741h0.f8414v.g(new n4.v(f0.b(length, length), 4, obj2));
                        } else {
                            throw new IndexOutOfBoundsException("End index (" + i13 + ") is less than start index (" + i12 + ").");
                        }
                    }
                }
                return Boolean.valueOf(z3);
        }
    }

    public /* synthetic */ j(l lVar, f4.a0 a0Var) {
        this.P = 3;
        this.Q = lVar;
    }
}
