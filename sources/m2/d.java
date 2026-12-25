package m2;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements ListIterator, t8.a {
    public final /* synthetic */ int P;
    public final Object Q;
    public int R;

    public d(List list, int i10, int i11) {
        this.P = i11;
        switch (i11) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q = list;
                this.R = i10 - 1;
                return;
            default:
                this.Q = list;
                this.R = i10;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.add(this.R, obj);
                this.R++;
                return;
            default:
                int i10 = this.R + 1;
                this.R = i10;
                this.Q.add(i10, obj);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                if (this.R < this.Q.size()) {
                    return true;
                }
                return false;
            default:
                if (this.R < this.Q.size() - 1) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.P) {
            case 0:
                if (this.R > 0) {
                    return true;
                }
                return false;
            default:
                if (this.R >= 0) {
                    return true;
                }
                return false;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                int i10 = this.R;
                this.R = i10 + 1;
                return this.Q.get(i10);
            default:
                int i11 = this.R + 1;
                this.R = i11;
                return this.Q.get(i11);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.P) {
            case 0:
                return this.R;
            default:
                return this.R + 1;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.P) {
            case 0:
                int i10 = this.R - 1;
                this.R = i10;
                return this.Q.get(i10);
            default:
                int i11 = this.R;
                this.R = i11 - 1;
                return this.Q.get(i11);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.P) {
            case 0:
                return this.R - 1;
            default:
                return this.R;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                int i10 = this.R - 1;
                this.R = i10;
                this.Q.remove(i10);
                return;
            default:
                this.Q.remove(this.R);
                this.R--;
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, java.lang.Object] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.set(this.R, obj);
                return;
            default:
                this.Q.set(this.R, obj);
                return;
        }
    }
}
