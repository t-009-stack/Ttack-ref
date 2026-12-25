package d8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t extends s {
    public static void W(Iterable iterable, AbstractCollection abstractCollection) {
        s8.j.f("<this>", abstractCollection);
        s8.j.f("elements", iterable);
        if (iterable instanceof Collection) {
            abstractCollection.addAll((Collection) iterable);
            return;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static final Collection X(Iterable iterable) {
        s8.j.f("<this>", iterable);
        if (iterable instanceof Collection) {
            return (Collection) iterable;
        }
        return o.H0(iterable);
    }
}
