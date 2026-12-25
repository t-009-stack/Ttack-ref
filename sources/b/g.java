package b;

import android.content.Context;
import android.os.Bundle;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f529a;

    public /* synthetic */ g(MainActivity mainActivity) {
        this.f529a = mainActivity;
    }

    public final void a(Context context) {
        s8.j.f("it", context);
        MainActivity mainActivity = this.f529a;
        Bundle g5 = ((b2.s) mainActivity.S.R).g("android:support:activity-result");
        if (g5 != null) {
            k kVar = mainActivity.X;
            LinkedHashMap linkedHashMap = kVar.f532b;
            LinkedHashMap linkedHashMap2 = kVar.f531a;
            Bundle bundle = kVar.f536g;
            ArrayList<Integer> integerArrayList = g5.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = g5.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null && integerArrayList != null) {
                ArrayList<String> stringArrayList2 = g5.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                if (stringArrayList2 != null) {
                    kVar.f534d.addAll(stringArrayList2);
                }
                Bundle bundle2 = g5.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                if (bundle2 != null) {
                    bundle.putAll(bundle2);
                }
                int size = stringArrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String str = stringArrayList.get(i10);
                    if (linkedHashMap.containsKey(str)) {
                        Integer num = (Integer) linkedHashMap.remove(str);
                        if (!bundle.containsKey(str)) {
                            s8.w.a(linkedHashMap2).remove(num);
                        }
                    }
                    Integer num2 = integerArrayList.get(i10);
                    s8.j.e("get(...)", num2);
                    int intValue = num2.intValue();
                    String str2 = stringArrayList.get(i10);
                    s8.j.e("get(...)", str2);
                    String str3 = str2;
                    linkedHashMap2.put(Integer.valueOf(intValue), str3);
                    kVar.f532b.put(str3, Integer.valueOf(intValue));
                }
            }
        }
    }
}
