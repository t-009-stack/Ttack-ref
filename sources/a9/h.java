package a9;

import com.github.luben.zstd.BuildConfig;
import d8.d0;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends d8.e {
    public final /* synthetic */ int P = 0;
    public final Object Q;

    public h(j jVar) {
        this.Q = jVar;
    }

    @Override // d8.a
    public final int a() {
        switch (this.P) {
            case 0:
                return ((j) this.Q).f272a.groupCount() + 1;
            default:
                return ((List) this.Q).size();
        }
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof String)) {
                    return false;
                }
                return super.contains((String) obj);
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.P) {
            case 0:
                String group = ((j) this.Q).f272a.group(i10);
                if (group == null) {
                    return BuildConfig.FLAVOR;
                }
                return group;
            default:
                return ((List) this.Q).get(d8.o.Y(this, i10));
        }
    }

    @Override // d8.e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof String)) {
                    return -1;
                }
                return super.indexOf((String) obj);
            default:
                return super.indexOf(obj);
        }
    }

    @Override // d8.e, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return new d0(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // d8.e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof String)) {
                    return -1;
                }
                return super.lastIndexOf((String) obj);
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // d8.e, java.util.List
    public ListIterator listIterator() {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return new d0(this, 0);
            default:
                return super.listIterator();
        }
    }

    @Override // d8.e, java.util.List
    public ListIterator listIterator(int i10) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return new d0(this, i10);
            default:
                return super.listIterator(i10);
        }
    }

    public h(List list) {
        s8.j.f("delegate", list);
        this.Q = list;
    }
}
