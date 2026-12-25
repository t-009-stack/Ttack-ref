package f4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Comparator[] f3608a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f3609b;

    static {
        h hVar;
        Comparator[] comparatorArr = new Comparator[2];
        for (int i10 = 0; i10 < 2; i10++) {
            if (i10 == 0) {
                hVar = h.R;
            } else {
                hVar = h.Q;
            }
            comparatorArr[i10] = new b8.a(11, new b8.a(hVar));
        }
        f3608a = comparatorArr;
        f3609b = l.f3636l0;
    }

    public static final void a(r rVar, ArrayList arrayList, a1.h hVar, a1.h hVar2, y0.w wVar) {
        n nVar = rVar.f3667d;
        Object g5 = nVar.P.g(v.f3688m);
        if (g5 == null) {
            g5 = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) g5).booleanValue();
        if ((booleanValue || ((Boolean) hVar2.g(rVar)).booleanValue()) && ((Boolean) hVar.g(rVar)).booleanValue()) {
            arrayList.add(rVar);
        }
        if (booleanValue) {
            wVar.i(rVar.f3669g, b(rVar, hVar, hVar2, r.j(7, rVar)));
            return;
        }
        List j7 = r.j(7, rVar);
        int size = j7.size();
        for (int i10 = 0; i10 < size; i10++) {
            a((r) j7.get(i10), arrayList, hVar, hVar2, wVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8 A[LOOP:1: B:11:0x0044->B:29:0x00e8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ee A[EDGE_INSN: B:30:0x00ee->B:31:0x00ee BREAK  A[LOOP:1: B:11:0x0044->B:29:0x00e8], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList b(f4.r r17, a1.h r18, a1.h r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.b0.b(f4.r, a1.h, a1.h, java.util.List):java.util.ArrayList");
    }
}
