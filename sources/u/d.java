package u;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    public final DynamicRangeProfiles f8620a;

    public d(Object obj) {
        this.f8620a = (DynamicRangeProfiles) obj;
    }

    public static Set c(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Long l10 = (Long) it.next();
            long longValue = l10.longValue();
            w wVar = (w) a.f8618a.get(l10);
            if (wVar == null) {
                f2.c.T("DynamicRangesCompatApi33Impl", "Dynamic range profile cannot be converted to a DynamicRange object: " + longValue);
            }
            if (wVar != null) {
                hashSet.add(wVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // u.c
    public final DynamicRangeProfiles a() {
        return this.f8620a;
    }

    @Override // u.c
    public final Set b(w wVar) {
        boolean z3;
        Long a10 = a.a(wVar, this.f8620a);
        if (a10 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.d("DynamicRange is not supported: " + wVar, z3);
        return c(this.f8620a.getProfileCaptureRequestConstraints(a10.longValue()));
    }

    @Override // u.c
    public final Set d() {
        return c(this.f8620a.getSupportedProfiles());
    }
}
