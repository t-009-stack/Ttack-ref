package i4;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final g f4740a = new g(BuildConfig.FLAVOR);

    public static final List a(g gVar, int i10, int i11, h2.z zVar) {
        List list;
        boolean z3;
        if (i10 == i11 || (list = gVar.P) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= gVar.Q.length()) {
            if (zVar == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                if (((Boolean) zVar.g(((e) obj).f4692a)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            e eVar = (e) list.get(i13);
            boolean z10 = true;
            if (zVar != null) {
                z3 = ((Boolean) zVar.g(eVar.f4692a)).booleanValue();
            } else {
                z3 = true;
            }
            if (!z3 || !b(i10, i11, eVar.f4693b, eVar.f4694c)) {
                z10 = false;
            }
            if (z10) {
                arrayList2.add(new e((b) eVar.f4692a, f2.e.l(eVar.f4693b, i10, i11) - i10, f2.e.l(eVar.f4694c, i10, i11) - i10, eVar.f4695d));
            }
        }
        return arrayList2;
    }

    public static final boolean b(int i10, int i11, int i12, int i13) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (i10 == i11) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i12 == i13) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z14 = z3 | z10;
        if (i10 == i12) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z15 = z14 & z11;
        if (i10 < i13) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (i12 < i11) {
            z13 = true;
        }
        return (z12 & z13) | z15;
    }
}
