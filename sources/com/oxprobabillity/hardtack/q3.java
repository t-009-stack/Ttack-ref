package com.oxprobabillity.hardtack;

import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q3 implements Comparator {
    public final /* synthetic */ int P;

    public /* synthetic */ q3(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compareTo;
        char charAt;
        char charAt2;
        switch (this.P) {
            case 0:
                String str = (String) obj;
                String str2 = (String) obj2;
                int i10 = 0;
                int i11 = 0;
                while (i10 < str.length() && i11 < str2.length()) {
                    char charAt3 = str.charAt(i10);
                    char charAt4 = str2.charAt(i11);
                    if ('0' <= charAt3 && charAt3 < ':' && '0' <= charAt4 && charAt4 < ':') {
                        int i12 = i10;
                        while (i12 < str.length() && '0' <= (charAt2 = str.charAt(i12)) && charAt2 < ':') {
                            i12++;
                        }
                        int i13 = i11;
                        while (i13 < str2.length() && '0' <= (charAt = str2.charAt(i13)) && charAt < ':') {
                            i13++;
                        }
                        String substring = str.substring(i10, i12);
                        s8.j.e("substring(...)", substring);
                        String C0 = a9.n.C0(substring, '0');
                        String substring2 = str2.substring(i11, i13);
                        s8.j.e("substring(...)", substring2);
                        String C02 = a9.n.C0(substring2, '0');
                        if (C0.length() != C02.length()) {
                            compareTo = C0.length() - C02.length();
                        } else {
                            compareTo = C0.compareTo(C02);
                        }
                        if (compareTo == 0) {
                            i10 = i12;
                            i11 = i13;
                        } else {
                            return compareTo;
                        }
                    } else {
                        int g5 = s8.j.g(Character.toLowerCase(charAt3), Character.toLowerCase(charAt4));
                        if (g5 != 0) {
                            return g5;
                        }
                        i10++;
                        i11++;
                    }
                }
                return (str.length() - i10) - (str2.length() - i11);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((f0.g) obj).f3182a.compareTo(((f0.g) obj2).f3182a);
            case Logger.VERBOSE /* 2 */:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i14 = 0; i14 < bArr.length; i14++) {
                    byte b10 = bArr[i14];
                    byte b11 = bArr2[i14];
                    if (b10 != b11) {
                        return b10 - b11;
                    }
                }
                return 0;
            case Logger.DEBUG /* 3 */:
                c8.j jVar = (c8.j) obj;
                c8.j jVar2 = (c8.j) obj2;
                return (((Number) jVar.Q).intValue() - ((Number) jVar.P).intValue()) - (((Number) jVar2.Q).intValue() - ((Number) jVar2.P).intValue());
            case Logger.INFO /* 4 */:
                return s8.j.g(((k2.p0) obj).f5626b, ((k2.p0) obj2).f5626b);
            case 5:
                return s8.j.g(((n1.f1) obj2).f6739a, ((n1.f1) obj).f6739a);
            case 6:
                return s8.j.g(((n1.g0) obj).getIndex(), ((n1.g0) obj2).getIndex());
            case 7:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((size.getWidth() * size.getHeight()) - (size2.getWidth() * size2.getHeight()));
            default:
                x3.f0 f0Var = (x3.f0) obj;
                x3.f0 f0Var2 = (x3.f0) obj2;
                float f10 = f0Var.f9312w0.f9347p.f9432t0;
                float f11 = f0Var2.f9312w0.f9347p.f9432t0;
                if (f10 == f11) {
                    return s8.j.g(f0Var.v(), f0Var2.v());
                }
                return Float.compare(f10, f11);
        }
    }
}
