package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o2 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o2(int i10, h8.c cVar, String str) {
        super(2, cVar);
        this.T = i10;
        this.U = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((o2) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                o2 o2Var = (o2) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                o2Var.o(a0Var);
                return a0Var;
            default:
                return ((o2) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new o2(0, cVar, this.U);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new o2(1, cVar, this.U);
            default:
                return new o2(2, cVar, this.U);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        c2 c2Var;
        a8.c b10;
        int i10;
        int i11;
        int i12 = this.T;
        String str = this.U;
        switch (i12) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                h2 h2Var = h2.f1698a;
                s8.j.f("id", str);
                String str2 = (String) h2.f1706j.getValue();
                if (str2 != null) {
                    byte[] bArr = a8.c.f159g;
                    a8.c e = ca.k.e(str2);
                    if (e != null && (c2Var = (c2) h2.h().get(str)) != null && (b10 = c2Var.b()) != null) {
                        byte[] bArr2 = e.f160a;
                        byte[] bArr3 = b10.f160a;
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-512");
                        List z02 = d8.o.z0(z.c.K(new a8.b(bArr2), new a8.b(bArr3)));
                        int i13 = 0;
                        String n02 = d8.o.n0(z02, BuildConfig.FLAVOR, null, null, new a8.m(i13, messageDigest), 30);
                        s8.j.f("<this>", n02);
                        ca.k.b(5, 5);
                        int length = n02.length();
                        int i14 = length / 5;
                        if (length % 5 == 0) {
                            i10 = 0;
                        } else {
                            i10 = 1;
                        }
                        ArrayList arrayList = new ArrayList(i14 + i10);
                        while (i13 >= 0 && i13 < length) {
                            int i15 = i13 + 5;
                            if (i15 >= 0 && i15 <= length) {
                                i11 = i15;
                            } else {
                                i11 = length;
                            }
                            CharSequence subSequence = n02.subSequence(i13, i11);
                            s8.j.f("it", subSequence);
                            arrayList.add(subSequence.toString());
                            i13 = i15;
                        }
                        return arrayList;
                    }
                }
                return d8.v.P;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                nb nbVar = nb.f1948a;
                k2.j1 j1Var = nb.e;
                j1Var.setValue(d8.h0.D((Set) j1Var.getValue(), str));
                return c8.a0.f1343a;
            default:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                c8.o oVar = gg.f1669a;
                return gg.a(str, new vc(18));
        }
    }
}
