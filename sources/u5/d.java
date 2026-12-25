package u5;

import a8.u0;
import android.os.Build;
import b1.e2;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends f2.f {
    public final /* synthetic */ e V;

    public d(e eVar) {
        this.V = eVar;
    }

    @Override // f2.f
    public final void F(Throwable th) {
        this.V.f8688a.f(th);
    }

    @Override // f2.f
    public final void G(e2 e2Var) {
        Set<int[]> B;
        e eVar = this.V;
        eVar.f8690c = e2Var;
        e2 e2Var2 = eVar.f8690c;
        h hVar = eVar.f8688a;
        t6.e eVar2 = hVar.f8698g;
        c cVar = hVar.f8700i;
        if (Build.VERSION.SDK_INT >= 34) {
            B = l.a();
        } else {
            B = f2.g.B();
        }
        eVar.f8689b = new u0(e2Var2, eVar2, cVar, B);
        h hVar2 = eVar.f8688a;
        hVar2.getClass();
        ArrayList arrayList = new ArrayList();
        hVar2.f8693a.writeLock().lock();
        try {
            hVar2.f8695c = 1;
            arrayList.addAll(hVar2.f8694b);
            hVar2.f8694b.clear();
            hVar2.f8693a.writeLock().unlock();
            hVar2.f8696d.post(new i5.a(arrayList, hVar2.f8695c, null));
        } catch (Throwable th) {
            hVar2.f8693a.writeLock().unlock();
            throw th;
        }
    }
}
