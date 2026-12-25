package n1;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6743a;

    public h0(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f6743a = new ArrayList();
                return;
            default:
                y0.w wVar = y0.l.f9588a;
                this.f6743a = new y0.w();
                return;
        }
    }

    public boolean a(int i10, k2.n0 n0Var, Object obj) {
        ArrayList arrayList = n0Var.f5609a;
        if (arrayList == null) {
            b(i10, n0Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj2 = arrayList.get(i11);
            if (obj2 instanceof k2.a) {
                if (obj2.equals(obj)) {
                    b(0, n0Var, obj2);
                    return true;
                }
            } else if (obj2 instanceof k2.n0) {
                if (a(i10, (k2.n0) obj2, obj)) {
                    b(0, n0Var, obj2);
                    return true;
                }
            } else {
                throw new IllegalStateException(("Unexpected child source info " + obj2).toString());
            }
        }
        return false;
    }

    public void b(int i10, k2.n0 n0Var, Object obj) {
        ((ArrayList) this.f6743a).add(new x2.b(i10, null, null));
    }

    public List c(f0 f0Var, int i10, long j7) {
        y0.w wVar = (y0.w) this.f6743a;
        List list = (List) wVar.b(i10);
        if (list != null) {
            return list;
        }
        List a10 = f0Var.a(i10);
        int size = a10.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((v3.m0) a10.get(i11)).e(j7));
        }
        wVar.i(i10, arrayList);
        return arrayList;
    }

    public void d(int i10, Object obj, k2.n0 n0Var, Object obj2) {
        if (!s8.j.b(obj, k2.m.f5607a)) {
            return;
        }
        b(i10, n0Var, null);
    }
}
