package t1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import i4.o0;
import k2.r;
import r8.h;
import v1.g;
import x1.i;
import z1.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements h {
    public final /* synthetic */ int P;

    public /* synthetic */ a(int i10) {
        this.P = i10;
    }

    @Override // r8.h
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i10;
        boolean z3;
        int i11;
        boolean i12;
        int i13;
        boolean i14;
        int i15;
        int i16;
        boolean z10;
        int i17;
        boolean i18;
        int i19;
        boolean i20;
        int i21;
        switch (this.P) {
            case 0:
                boolean booleanValue = ((Boolean) obj3).booleanValue();
                long j7 = ((o0) obj5).f4778a;
                String obj6 = ((CharSequence) obj4).subSequence(o0.f(j7), o0.e(j7)).toString();
                Intent putExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", booleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = putExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", obj6);
                ((Context) obj).startActivity(className);
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                g gVar = (g) obj;
                e eVar = (e) obj2;
                r8.a aVar = (r8.a) obj3;
                r rVar = (r) obj4;
                int intValue = ((Integer) obj5).intValue();
                if ((intValue & 6) == 0) {
                    if ((intValue & 8) == 0) {
                        i14 = rVar.g(gVar);
                    } else {
                        i14 = rVar.i(gVar);
                    }
                    if (i14) {
                        i15 = 4;
                    } else {
                        i15 = 2;
                    }
                    i10 = i15 | intValue;
                } else {
                    i10 = intValue;
                }
                if ((intValue & 48) == 0) {
                    if ((intValue & 64) == 0) {
                        i12 = rVar.g(eVar);
                    } else {
                        i12 = rVar.i(eVar);
                    }
                    if (i12) {
                        i13 = 32;
                    } else {
                        i13 = 16;
                    }
                    i10 |= i13;
                }
                if ((intValue & 384) == 0) {
                    if (rVar.i(aVar)) {
                        i11 = 256;
                    } else {
                        i11 = 128;
                    }
                    i10 |= i11;
                }
                if ((i10 & 1171) != 1170) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(i10 & 1, z3)) {
                    i.c(gVar, eVar, aVar, rVar, i10 & 1022);
                } else {
                    rVar.W();
                }
                return a0.f1343a;
            default:
                g gVar2 = (g) obj;
                e eVar2 = (e) obj2;
                r8.a aVar2 = (r8.a) obj3;
                r rVar2 = (r) obj4;
                int intValue2 = ((Integer) obj5).intValue();
                if ((intValue2 & 6) == 0) {
                    if ((intValue2 & 8) == 0) {
                        i20 = rVar2.g(gVar2);
                    } else {
                        i20 = rVar2.i(gVar2);
                    }
                    if (i20) {
                        i21 = 4;
                    } else {
                        i21 = 2;
                    }
                    i16 = i21 | intValue2;
                } else {
                    i16 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    if ((intValue2 & 64) == 0) {
                        i18 = rVar2.g(eVar2);
                    } else {
                        i18 = rVar2.i(eVar2);
                    }
                    if (i18) {
                        i19 = 32;
                    } else {
                        i19 = 16;
                    }
                    i16 |= i19;
                }
                if ((intValue2 & 384) == 0) {
                    if (rVar2.i(aVar2)) {
                        i17 = 256;
                    } else {
                        i17 = 128;
                    }
                    i16 |= i17;
                }
                if ((i16 & 1171) != 1170) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(i16 & 1, z10)) {
                    i.c(gVar2, eVar2, aVar2, rVar2, i16 & 1022);
                } else {
                    rVar2.W();
                }
                return a0.f1343a;
        }
    }
}
