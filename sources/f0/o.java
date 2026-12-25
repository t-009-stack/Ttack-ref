package f0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends n {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3254a = new ArrayList();

    public o(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (!(nVar instanceof p)) {
                this.f3254a.add(nVar);
            }
        }
    }

    @Override // f0.n
    public final void a(int i10) {
        ArrayList arrayList = this.f3254a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((n) obj).a(i10);
        }
    }

    @Override // f0.n
    public final void b(int i10, t tVar) {
        ArrayList arrayList = this.f3254a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((n) obj).b(i10, tVar);
        }
    }

    @Override // f0.n
    public final void c(int i10, e0.g gVar) {
        ArrayList arrayList = this.f3254a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((n) obj).c(i10, gVar);
        }
    }

    @Override // f0.n
    public final void d(int i10) {
        ArrayList arrayList = this.f3254a;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((n) obj).d(i10);
        }
    }
}
