package s1;

import com.oxprobabillity.hardtack.cm;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements v3.n0 {

    /* renamed from: b, reason: collision with root package name */
    public static final b f8285b = new b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final b f8286c = new b(1);

    /* renamed from: d, reason: collision with root package name */
    public static final cm f8287d = new cm(16);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8288a;

    public /* synthetic */ b(int i10) {
        this.f8288a = i10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        switch (this.f8288a) {
            case 0:
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(((v3.m0) list.get(i10)).e(j7));
                }
                return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, new a8.h(4, arrayList));
            default:
                return p0Var.x0(u4.a.h(j7), u4.a.g(j7), d8.w.P, f8287d);
        }
    }
}
