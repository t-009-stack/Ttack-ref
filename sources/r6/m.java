package r6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Objects;
import org.maplibre.geojson.BoundingBox;
import org.maplibre.geojson.gson.BoundingBoxTypeAdapter;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final t6.h f7973a = t6.h.R;

    /* renamed from: b, reason: collision with root package name */
    public final int f7974b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final a f7975c = h.P;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f7976d = new HashMap();
    public final ArrayList e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f7977f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f7978g = false;

    /* renamed from: h, reason: collision with root package name */
    public final int f7979h = 2;

    /* renamed from: i, reason: collision with root package name */
    public final int f7980i = 2;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f7981j = true;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f7982k = true;

    /* renamed from: l, reason: collision with root package name */
    public final p f7983l = t.P;

    /* renamed from: m, reason: collision with root package name */
    public final q f7984m = t.Q;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f7985n = new LinkedList();

    public final l a() {
        int i10;
        u6.s sVar;
        u6.s sVar2;
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        ArrayList arrayList2 = this.f7977f;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z3 = x6.c.f9496a;
        int i11 = this.f7979h;
        if (i11 != 2 && (i10 = this.f7980i) != 2) {
            u6.b bVar = new u6.b(u6.f.f8731b, i11, i10);
            u6.s sVar3 = u6.v.f8768a;
            int i12 = 0;
            u6.s sVar4 = new u6.s(Date.class, bVar, i12);
            if (z3) {
                x6.b bVar2 = x6.c.f9498c;
                bVar2.getClass();
                sVar = new u6.s(bVar2.f8732a, new u6.b(bVar2, i11, i10), i12);
                x6.b bVar3 = x6.c.f9497b;
                bVar3.getClass();
                sVar2 = new u6.s(bVar3.f8732a, new u6.b(bVar3, i11, i10), i12);
            } else {
                sVar = null;
                sVar2 = null;
            }
            arrayList3.add(sVar4);
            if (z3) {
                arrayList3.add(sVar);
                arrayList3.add(sVar2);
            }
        }
        HashMap hashMap = new HashMap(this.f7976d);
        boolean z10 = this.f7978g;
        new ArrayList(arrayList);
        new ArrayList(arrayList2);
        return new l(this.f7973a, this.f7975c, hashMap, z10, this.f7981j, this.f7982k, this.f7974b, arrayList3, this.f7983l, this.f7984m, new ArrayList(this.f7985n));
    }

    public final void b(BoundingBoxTypeAdapter boundingBoxTypeAdapter) {
        y6.a aVar = new y6.a(BoundingBox.class);
        u6.s sVar = u6.v.f8768a;
        this.e.add(new u6.s(aVar, boundingBoxTypeAdapter, 2));
    }

    public final void c(v vVar) {
        Objects.requireNonNull(vVar);
        this.e.add(vVar);
    }
}
