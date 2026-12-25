package a8;

import android.content.res.Resources;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ g(int i10) {
        this.P = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        switch (this.P) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() * 2);
            case BuildConfig.VERSION_CODE /* 1 */:
                Resources resources = (Resources) obj;
                s8.j.f("resources", resources);
                if ((resources.getConfiguration().uiMode & 48) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case Logger.VERBOSE /* 2 */:
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                ((r8.a) obj).a();
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                return new b1.o(((Float) obj).floatValue());
            case 5:
                return new b1.o(((Integer) obj).intValue());
            case 6:
                return Integer.valueOf((int) ((b1.o) obj).f648a);
            case 7:
                return new b1.o(((u4.f) obj).P);
            case 8:
                return new u4.f(((b1.o) obj).f648a);
            case j1.d.f4947d /* 9 */:
                u4.g gVar = (u4.g) obj;
                return new b1.p(Float.intBitsToFloat((int) (gVar.f8671a >> 32)), Float.intBitsToFloat((int) (gVar.f8671a & 4294967295L)));
            case j1.d.f4948f /* 10 */:
                b1.p pVar = (b1.p) obj;
                float f10 = pVar.f652a;
                float f11 = pVar.f653b;
                return new u4.g((Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
            case 11:
                e3.e eVar = (e3.e) obj;
                return new b1.p(Float.intBitsToFloat((int) (eVar.f3053a >> 32)), Float.intBitsToFloat((int) (eVar.f3053a & 4294967295L)));
            case 12:
                b1.p pVar2 = (b1.p) obj;
                float f12 = pVar2.f652a;
                float f13 = pVar2.f653b;
                return new e3.e((Float.floatToRawIntBits(f13) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32));
            case 13:
                e3.b bVar = (e3.b) obj;
                return new b1.p(Float.intBitsToFloat((int) (bVar.f3041a >> 32)), Float.intBitsToFloat((int) (bVar.f3041a & 4294967295L)));
            case 14:
                b1.p pVar3 = (b1.p) obj;
                float f14 = pVar3.f652a;
                float f15 = pVar3.f653b;
                return new e3.b((Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
            case j1.d.f4950h /* 15 */:
                long j7 = ((u4.j) obj).f8673a;
                return new b1.p((int) (j7 >> 32), (int) (j7 & 4294967295L));
            case 16:
                b1.p pVar4 = (b1.p) obj;
                return new u4.j((Math.round(pVar4.f653b) & 4294967295L) | (Math.round(pVar4.f652a) << 32));
            case 17:
                long j9 = ((u4.l) obj).f8678a;
                return new b1.p((int) (j9 >> 32), (int) (j9 & 4294967295L));
            case 18:
                b1.p pVar5 = (b1.p) obj;
                int round = Math.round(pVar5.f652a);
                int i10 = 0;
                if (round < 0) {
                    round = 0;
                }
                int round2 = Math.round(pVar5.f653b);
                if (round2 >= 0) {
                    i10 = round2;
                }
                return new u4.l((round << 32) | (i10 & 4294967295L));
            case 19:
                e3.c cVar = (e3.c) obj;
                return new b1.r(cVar.f3042a, cVar.f3043b, cVar.f3044c, cVar.f3045d);
            case 20:
                b1.r rVar = (b1.r) obj;
                return new e3.c(rVar.f660a, rVar.f661b, rVar.f662c, rVar.f663d);
            case 21:
                return Float.valueOf(((b1.o) obj).f648a);
            case 22:
                return c8.a0.f1343a;
            case 23:
                return c8.a0.f1343a;
            case 24:
                String str = (String) obj;
                s8.j.f("it", str);
                return b8.g0.f(str);
            case 25:
                String str2 = (String) obj;
                s8.j.f("it", str2);
                boolean z14 = false;
                if (a9.u.R(str2, "image/", false) || a9.u.R(str2, "video/", false) || a9.u.R(str2, "audio/", false)) {
                    z14 = true;
                }
                return Boolean.valueOf(z14);
            case 26:
                if (((Character) obj).charValue() == '-') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            case 27:
                if (((Character) obj).charValue() == '-') {
                    z11 = true;
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 28:
                char charValue = ((Character) obj).charValue();
                if (charValue != 'T' && charValue != 't') {
                    z12 = false;
                } else {
                    z12 = true;
                }
                return Boolean.valueOf(z12);
            default:
                if (((Character) obj).charValue() == ':') {
                    z13 = true;
                } else {
                    z13 = false;
                }
                return Boolean.valueOf(z13);
        }
    }
}
