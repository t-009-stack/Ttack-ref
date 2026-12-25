package f;

import b.k;
import h0.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends j {
    public final /* synthetic */ String A;
    public final /* synthetic */ f2.e B;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ int f3120y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ k f3121z;

    public /* synthetic */ f(k kVar, String str, f2.e eVar, int i10) {
        this.f3120y = i10;
        this.f3121z = kVar;
        this.A = str;
        this.B = eVar;
    }

    public final void D(Object obj) {
        switch (this.f3120y) {
            case 0:
                k kVar = this.f3121z;
                LinkedHashMap linkedHashMap = kVar.f532b;
                ArrayList arrayList = kVar.f534d;
                String str = this.A;
                Object obj2 = linkedHashMap.get(str);
                g.b bVar = (g.b) this.B;
                if (obj2 != null) {
                    int intValue = ((Number) obj2).intValue();
                    arrayList.add(str);
                    try {
                        kVar.b(intValue, bVar, obj);
                        return;
                    } catch (Exception e) {
                        arrayList.remove(str);
                        throw e;
                    }
                }
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            default:
                k kVar2 = this.f3121z;
                LinkedHashMap linkedHashMap2 = kVar2.f532b;
                ArrayList arrayList2 = kVar2.f534d;
                String str2 = this.A;
                Object obj3 = linkedHashMap2.get(str2);
                g.b bVar2 = (g.b) this.B;
                if (obj3 != null) {
                    int intValue2 = ((Number) obj3).intValue();
                    arrayList2.add(str2);
                    try {
                        kVar2.b(intValue2, bVar2, obj);
                        return;
                    } catch (Exception e10) {
                        arrayList2.remove(str2);
                        throw e10;
                    }
                }
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + bVar2 + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }
    }
}
