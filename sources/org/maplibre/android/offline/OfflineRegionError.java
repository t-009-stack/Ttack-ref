package org.maplibre.android.offline;

import h.a;
import s.y;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class OfflineRegionError {

    /* renamed from: a, reason: collision with root package name */
    public final String f7499a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7500b;

    @a
    private OfflineRegionError(String str, String str2) {
        this.f7499a = str;
        this.f7500b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !OfflineRegionError.class.equals(obj.getClass())) {
            return false;
        }
        OfflineRegionError offlineRegionError = (OfflineRegionError) obj;
        if (!j.b(this.f7499a, offlineRegionError.f7499a)) {
            return false;
        }
        return j.b(this.f7500b, offlineRegionError.f7500b);
    }

    public final int hashCode() {
        return this.f7500b.hashCode() + (this.f7499a.hashCode() * 31);
    }

    public final String toString() {
        return y.d("OfflineRegionError{reason='", this.f7499a, "', message='", this.f7500b, "'}");
    }
}
