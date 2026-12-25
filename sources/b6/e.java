package b6;

import d8.v;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final List f832a;

    /* renamed from: b, reason: collision with root package name */
    public final int f833b;

    public e(List list, int i10) {
        this.f832a = list;
        this.f833b = i10;
        if (list.isEmpty() && i10 == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i10 >= 0 && i10 < size) {
                return;
            }
        }
        StringBuilder l10 = e2.a.l(i10, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '");
        l10.append(z.c.u(list));
        l10.append("'.");
        throw new IllegalArgumentException(l10.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f833b == eVar.f833b && s8.j.b(this.f832a, eVar.f832a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f832a.hashCode() + (this.f833b * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f833b + ", mergedHistory=" + this.f832a + ')';
    }

    public e() {
        this(v.P, -1);
    }
}
