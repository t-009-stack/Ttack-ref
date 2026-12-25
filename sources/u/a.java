package u;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f8618a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f8619b;

    static {
        w wVar;
        HashMap hashMap = new HashMap();
        f8618a = hashMap;
        HashMap hashMap2 = new HashMap();
        f8619b = hashMap2;
        w wVar2 = w.f10565d;
        hashMap.put(1L, wVar2);
        hashMap2.put(wVar2, Collections.singletonList(1L));
        hashMap.put(2L, w.e);
        hashMap2.put((w) hashMap.get(2L), Collections.singletonList(2L));
        w wVar3 = w.f10566f;
        hashMap.put(4L, wVar3);
        hashMap2.put(wVar3, Collections.singletonList(4L));
        w wVar4 = w.f10567g;
        hashMap.put(8L, wVar4);
        hashMap2.put(wVar4, Collections.singletonList(8L));
        List asList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator it = asList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            wVar = w.f10568h;
            if (!hasNext) {
                break;
            }
            f8618a.put((Long) it.next(), wVar);
        }
        f8619b.put(wVar, asList);
        List asList2 = Arrays.asList(1024L, 2048L, 256L, 512L);
        Iterator it2 = asList2.iterator();
        while (true) {
            boolean hasNext2 = it2.hasNext();
            w wVar5 = w.f10569i;
            if (hasNext2) {
                f8618a.put((Long) it2.next(), wVar5);
            } else {
                f8619b.put(wVar5, asList2);
                return;
            }
        }
    }

    public static Long a(w wVar, DynamicRangeProfiles dynamicRangeProfiles) {
        Set supportedProfiles;
        List<Long> list = (List) f8619b.get(wVar);
        if (list != null) {
            supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
            for (Long l10 : list) {
                if (supportedProfiles.contains(l10)) {
                    return l10;
                }
            }
            return null;
        }
        return null;
    }
}
