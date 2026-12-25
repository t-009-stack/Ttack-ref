package f0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3308a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f3309b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f3310c;

    public w1(boolean z3, HashSet hashSet, HashSet hashSet2) {
        Set hashSet3;
        Set hashSet4;
        this.f3308a = z3;
        if (hashSet == null) {
            hashSet3 = Collections.EMPTY_SET;
        } else {
            hashSet3 = new HashSet(hashSet);
        }
        this.f3309b = hashSet3;
        if (hashSet2 == null) {
            hashSet4 = Collections.EMPTY_SET;
        } else {
            hashSet4 = new HashSet(hashSet2);
        }
        this.f3310c = hashSet4;
    }

    public final boolean a(Class cls, boolean z3) {
        if (!this.f3309b.contains(cls)) {
            if (!this.f3310c.contains(cls) && this.f3308a && z3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w1)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        w1 w1Var = (w1) obj;
        if (this.f3308a != w1Var.f3308a || !Objects.equals(this.f3309b, w1Var.f3309b) || !Objects.equals(this.f3310c, w1Var.f3310c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f3308a), this.f3309b, this.f3310c);
    }

    public final String toString() {
        return "QuirkSettings{enabledWhenDeviceHasQuirk=" + this.f3308a + ", forceEnabledQuirks=" + this.f3309b + ", forceDisabledQuirks=" + this.f3310c + '}';
    }
}
