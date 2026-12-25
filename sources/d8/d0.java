package d8;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 implements ListIterator, t8.a {
    public final /* synthetic */ int P = 1;
    public final Object Q;
    public final /* synthetic */ Object R;

    public d0(a9.h hVar, int i10) {
        this.R = hVar;
        this.Q = ((List) hVar.Q).listIterator(o.Z(hVar, i10));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.P) {
            case 0:
                ListIterator listIterator = (ListIterator) this.Q;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                return ((ListIterator) this.Q).hasPrevious();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ListIterator) this.Q).hasPrevious();
            default:
                if (((s8.s) this.Q).P < ((w2.b0) this.R).S - 1) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.P) {
            case 0:
                return ((ListIterator) this.Q).hasNext();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ListIterator) this.Q).hasNext();
            default:
                if (((s8.s) this.Q).P >= 0) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                return ((ListIterator) this.Q).previous();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ListIterator) this.Q).previous();
            default:
                s8.s sVar = (s8.s) this.Q;
                int i10 = sVar.P + 1;
                w2.b0 b0Var = (w2.b0) this.R;
                w2.q.a(i10, b0Var.S);
                sVar.P = i10;
                return b0Var.get(i10);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int previousIndex;
        int v10;
        switch (this.P) {
            case 0:
                e0 e0Var = (e0) this.R;
                previousIndex = ((ListIterator) this.Q).previousIndex();
                v10 = z.c.v(e0Var);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                a9.h hVar = (a9.h) this.R;
                previousIndex = ((ListIterator) this.Q).previousIndex();
                v10 = z.c.v(hVar);
                break;
            default:
                return ((s8.s) this.Q).P + 1;
        }
        return v10 - previousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.P) {
            case 0:
                return ((ListIterator) this.Q).next();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ListIterator) this.Q).next();
            default:
                s8.s sVar = (s8.s) this.Q;
                int i10 = sVar.P;
                w2.b0 b0Var = (w2.b0) this.R;
                w2.q.a(i10, b0Var.S);
                sVar.P = i10 - 1;
                return b0Var.get(i10);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int nextIndex;
        int v10;
        switch (this.P) {
            case 0:
                e0 e0Var = (e0) this.R;
                nextIndex = ((ListIterator) this.Q).nextIndex();
                v10 = z.c.v(e0Var);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                a9.h hVar = (a9.h) this.R;
                nextIndex = ((ListIterator) this.Q).nextIndex();
                v10 = z.c.v(hVar);
                break;
            default:
                return ((s8.s) this.Q).P;
        }
        return v10 - nextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                ((ListIterator) this.Q).remove();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.P) {
            case 0:
                ((ListIterator) this.Q).set(obj);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public d0(e0 e0Var, int i10) {
        this.R = e0Var;
        this.Q = e0Var.P.listIterator(o.Z(e0Var, i10));
    }

    public d0(s8.s sVar, w2.b0 b0Var) {
        this.Q = sVar;
        this.R = b0Var;
    }
}
