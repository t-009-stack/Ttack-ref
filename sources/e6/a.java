package e6;

import android.os.Bundle;
import b2.s;
import c8.j;
import d8.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f3075a = new LinkedHashSet();

    public a(s sVar) {
        sVar.D("androidx.savedstate.Restarter", this);
    }

    @Override // e6.d
    public final Bundle a() {
        ArrayList<String> arrayList;
        Bundle c10 = f2.c.c((j[]) Arrays.copyOf(new j[0], 0));
        List H0 = o.H0(this.f3075a);
        if (H0 instanceof ArrayList) {
            arrayList = (ArrayList) H0;
        } else {
            arrayList = new ArrayList<>(H0);
        }
        c10.putStringArrayList("classes_to_restore", arrayList);
        return c10;
    }
}
