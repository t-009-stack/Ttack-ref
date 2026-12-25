package e1;

import c8.a0;
import k2.r;
import r8.j;
import y2.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements j {
    @Override // r8.j
    public final Object l(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, r rVar, Integer num) {
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        String str = (String) obj;
        boolean booleanValue = bool.booleanValue();
        c cVar = (c) obj2;
        r8.f fVar = (r8.f) obj3;
        r8.a aVar = (r8.a) obj4;
        int intValue = num.intValue();
        int i17 = intValue & 6;
        o oVar = o.f9663a;
        if (i17 == 0) {
            if (rVar.g(oVar)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i10 = i16 | intValue;
        } else {
            i10 = intValue;
        }
        if ((intValue & 48) == 0) {
            if (rVar.g(str)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i10 |= i15;
        }
        if ((intValue & 384) == 0) {
            if (rVar.h(booleanValue)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i10 |= i14;
        }
        if ((intValue & 3072) == 0) {
            if (rVar.g(cVar)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i10 |= i13;
        }
        if ((intValue & 24576) == 0) {
            if (rVar.i(fVar)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i10 |= i12;
        }
        if ((intValue & 196608) == 0) {
            if (rVar.i(aVar)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i10 |= i11;
        }
        if ((599187 & i10) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            g.c(str, booleanValue, cVar, oVar, fVar, aVar, rVar, (i10 & 458752) | ((i10 >> 3) & 1022) | ((i10 << 9) & 7168) | (57344 & i10));
        } else {
            rVar.W();
        }
        return a0.f1343a;
    }
}
