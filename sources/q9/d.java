package q9;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends o {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7713b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f7714c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m9.a aVar, int i10) {
        super(aVar);
        this.f7713b = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                super(aVar);
                o9.e d10 = aVar.d();
                s8.j.f("elementDesc", d10);
                this.f7714c = new c(d10, 1);
                return;
            default:
                s8.j.f("element", aVar);
                o9.e d11 = aVar.d();
                s8.j.f("elementDesc", d11);
                this.f7714c = new c(d11, 0);
                return;
        }
    }

    @Override // m9.a
    public final o9.e d() {
        switch (this.f7713b) {
            case 0:
                return (c) this.f7714c;
            default:
                return (c) this.f7714c;
        }
    }

    @Override // q9.a
    public final Object e() {
        switch (this.f7713b) {
            case 0:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // q9.a
    public final int f(Object obj) {
        switch (this.f7713b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                s8.j.f("<this>", arrayList);
                return arrayList.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                s8.j.f("<this>", linkedHashSet);
                return linkedHashSet.size();
        }
    }

    @Override // q9.a
    public final Iterator g(Object obj) {
        Collection collection = (Collection) obj;
        s8.j.f("<this>", collection);
        return collection.iterator();
    }

    @Override // q9.a
    public final int h(Object obj) {
        Collection collection = (Collection) obj;
        s8.j.f("<this>", collection);
        return collection.size();
    }

    @Override // q9.a
    public final Object k(Object obj) {
        switch (this.f7713b) {
            case 0:
                s8.j.f("<this>", null);
                return new ArrayList((Collection) null);
            default:
                s8.j.f("<this>", null);
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // q9.a
    public final Object l(Object obj) {
        switch (this.f7713b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                s8.j.f("<this>", arrayList);
                return arrayList;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                s8.j.f("<this>", linkedHashSet);
                return linkedHashSet;
        }
    }

    @Override // q9.o
    public final void m(int i10, Object obj, Object obj2) {
        switch (this.f7713b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                s8.j.f("<this>", arrayList);
                arrayList.add(i10, obj2);
                return;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                s8.j.f("<this>", linkedHashSet);
                linkedHashSet.add(obj2);
                return;
        }
    }
}
