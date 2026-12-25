package ja;

import java.security.Permission;
import java.util.HashSet;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends Permission {
    public final HashSet P;

    public c(String str) {
        super(str);
        HashSet hashSet = new HashSet();
        this.P = hashSet;
        hashSet.add(str);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof c) && this.P.equals(((c) obj).P)) {
            return true;
        }
        return false;
    }

    @Override // java.security.Permission
    public final String getActions() {
        return this.P.toString();
    }

    public final int hashCode() {
        return this.P.hashCode();
    }

    @Override // java.security.Permission
    public final boolean implies(Permission permission) {
        if (permission instanceof c) {
            c cVar = (c) permission;
            if (getName().equals(cVar.getName()) || this.P.containsAll(cVar.P)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
