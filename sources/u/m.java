package u;

import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.SessionConfiguration;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import s.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final SessionConfiguration f8629a;

    public m(int i10, ArrayList arrayList, h0.k kVar, k0 k0Var) {
        k kVar2;
        i iVar;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            arrayList2.add((OutputConfiguration) ((i) obj).f8625a.a());
        }
        SessionConfiguration sessionConfiguration = new SessionConfiguration(i10, arrayList2, kVar, k0Var);
        this.f8629a = sessionConfiguration;
        List<OutputConfiguration> outputConfigurations = sessionConfiguration.getOutputConfigurations();
        ArrayList arrayList3 = new ArrayList(outputConfigurations.size());
        for (OutputConfiguration outputConfiguration : outputConfigurations) {
            if (outputConfiguration == null) {
                iVar = null;
            } else {
                if (Build.VERSION.SDK_INT >= 33) {
                    kVar2 = new k(outputConfiguration);
                } else {
                    kVar2 = new k(new j(outputConfiguration));
                }
                iVar = new i(kVar2);
            }
            arrayList3.add(iVar);
        }
        Collections.unmodifiableList(arrayList3);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        return Objects.equals(this.f8629a, ((m) obj).f8629a);
    }

    public final int hashCode() {
        return this.f8629a.hashCode();
    }
}
