package b;

import android.os.Bundle;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements e6.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f527a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f528b;

    public /* synthetic */ f(int i10, Object obj) {
        this.f527a = i10;
        this.f528b = obj;
    }

    @Override // e6.d
    public final Bundle a() {
        ArrayList<? extends Parcelable> arrayList;
        c8.j[] jVarArr;
        int i10 = this.f527a;
        Object obj = this.f528b;
        switch (i10) {
            case 0:
                Bundle bundle = new Bundle();
                k kVar = ((MainActivity) obj).X;
                kVar.getClass();
                LinkedHashMap linkedHashMap = kVar.f532b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(kVar.f534d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(kVar.f536g));
                return bundle;
            case BuildConfig.VERSION_CODE /* 1 */:
                Map d10 = ((v2.i) obj).d();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : d10.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    if (list instanceof ArrayList) {
                        arrayList = (ArrayList) list;
                    } else {
                        arrayList = new ArrayList<>(list);
                    }
                    bundle2.putParcelableArrayList(str, arrayList);
                }
                return bundle2;
            default:
                cc.a aVar = (cc.a) obj;
                for (Map.Entry entry2 : d8.c0.N((LinkedHashMap) aVar.f1403d).entrySet()) {
                    aVar.B((String) entry2.getKey(), ((g9.d0) ((g9.p) entry2.getValue())).getValue());
                }
                for (Map.Entry entry3 : d8.c0.N((LinkedHashMap) aVar.f1401b).entrySet()) {
                    aVar.B((String) entry3.getKey(), ((e6.d) entry3.getValue()).a());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) aVar.f1400a;
                if (linkedHashMap2.isEmpty()) {
                    jVarArr = new c8.j[0];
                } else {
                    ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        arrayList2.add(new c8.j((String) entry4.getKey(), entry4.getValue()));
                    }
                    jVarArr = (c8.j[]) arrayList2.toArray(new c8.j[0]);
                }
                return f2.c.c((c8.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
    }
}
