package f0;

import android.hardware.camera2.params.InputConfiguration;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 {

    /* renamed from: j, reason: collision with root package name */
    public static final List f3188j = Arrays.asList(1, 5, 3);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3189a;

    /* renamed from: b, reason: collision with root package name */
    public final i f3190b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3191c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3192d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final d2 f3193f;

    /* renamed from: g, reason: collision with root package name */
    public final r0 f3194g;

    /* renamed from: h, reason: collision with root package name */
    public final int f3195h;

    /* renamed from: i, reason: collision with root package name */
    public final InputConfiguration f3196i;

    public g2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, r0 r0Var, d2 d2Var, InputConfiguration inputConfiguration, int i10, i iVar) {
        this.f3189a = arrayList;
        this.f3191c = Collections.unmodifiableList(arrayList2);
        this.f3192d = Collections.unmodifiableList(arrayList3);
        this.e = Collections.unmodifiableList(arrayList4);
        this.f3193f = d2Var;
        this.f3194g = r0Var;
        this.f3196i = inputConfiguration;
        this.f3195h = i10;
        this.f3190b = iVar;
    }

    public static g2 a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(0);
        HashSet hashSet = new HashSet();
        o1 m10 = o1.m();
        ArrayList arrayList5 = new ArrayList();
        q1 a10 = q1.a();
        ArrayList arrayList6 = new ArrayList(hashSet);
        t1 g5 = t1.g(m10);
        ArrayList arrayList7 = new ArrayList(arrayList5);
        q2 q2Var = q2.f3266b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a10.f3267a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        return new g2(arrayList, arrayList2, arrayList3, arrayList4, new r0(arrayList6, g5, -1, arrayList7, false, new q2(arrayMap), null), null, null, 0, null);
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f3189a;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            i iVar = (i) obj;
            arrayList.add(iVar.f3201a);
            Iterator it = iVar.f3202b.iterator();
            while (it.hasNext()) {
                arrayList.add((w0) it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}
