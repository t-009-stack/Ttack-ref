package q4;

import android.text.TextPaint;
import f3.n0;
import f3.r;
import i4.k;
import i4.p;
import i4.p0;
import i4.w;
import i4.y;
import java.util.ArrayList;
import t4.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final j f7681a = new j(false);

    public static final boolean a(p0 p0Var) {
        k kVar;
        w wVar;
        y yVar = p0Var.f4789c;
        if (yVar != null && (wVar = yVar.f4816b) != null) {
            kVar = new k(wVar.f4813b);
        } else {
            kVar = null;
        }
        boolean z3 = false;
        if (kVar != null && kVar.f4749a == 1) {
            z3 = true;
        }
        return !z3;
    }

    public static final void b(p pVar, r rVar, f3.p pVar2, float f10, n0 n0Var, l lVar, h3.f fVar) {
        ArrayList arrayList = pVar.f4785h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            i4.r rVar2 = (i4.r) arrayList.get(i10);
            rVar2.f4791a.g(rVar, pVar2, f10, n0Var, lVar, fVar);
            rVar.i(0.0f, rVar2.f4791a.b());
        }
    }

    public static final void c(TextPaint textPaint, float f10) {
        if (!Float.isNaN(f10)) {
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            textPaint.setAlpha(Math.round(f10 * 255));
        }
    }
}
