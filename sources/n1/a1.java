package n1;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f6710a;

    /* renamed from: b, reason: collision with root package name */
    public final List[] f6711b;

    /* renamed from: c, reason: collision with root package name */
    public int f6712c;

    /* renamed from: d, reason: collision with root package name */
    public int f6713d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b1 f6714f;

    public a1(b1 b1Var, List list) {
        this.f6714f = b1Var;
        this.f6710a = list;
        this.f6711b = new List[list.size()];
        if (list.isEmpty()) {
            i1.b.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
