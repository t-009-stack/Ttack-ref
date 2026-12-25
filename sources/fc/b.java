package fc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3740a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f3741b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile a[] f3742c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, fc.a] */
    static {
        ?? obj = new Object();
        new ThreadLocal();
        f3740a = obj;
        f3741b = new ArrayList();
        f3742c = new a[0];
    }

    public static final void a(a... aVarArr) {
        a aVar = f3740a;
        aVar.getClass();
        int length = aVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            a aVar2 = aVarArr[i10];
            i10++;
            if (aVar2 != null) {
                if (aVar2 == aVar) {
                    throw new IllegalArgumentException("Cannot plant Timber into itself.");
                }
            } else {
                throw new IllegalArgumentException("trees contained null");
            }
        }
        ArrayList arrayList = f3741b;
        synchronized (arrayList) {
            Collections.addAll(arrayList, Arrays.copyOf(aVarArr, aVarArr.length));
            Object[] array = arrayList.toArray(new a[0]);
            if (array != null) {
                f3742c = (a[]) array;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
    }
}
