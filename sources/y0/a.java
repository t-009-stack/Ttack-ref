package y0;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Iterator, t8.a {
    public int P;
    public int Q;
    public boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    public a(int i10) {
        this.P = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Q < this.P) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object e;
        if (hasNext()) {
            int i10 = this.Q;
            switch (this.S) {
                case 0:
                    e = ((e) this.T).e(i10);
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    e = ((e) this.T).h(i10);
                    break;
                default:
                    e = ((f) this.T).Q[i10];
                    break;
            }
            this.Q++;
            this.R = true;
            return e;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.R) {
            int i10 = this.Q - 1;
            this.Q = i10;
            switch (this.S) {
                case 0:
                    ((e) this.T).f(i10);
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    ((e) this.T).f(i10);
                    break;
                default:
                    ((f) this.T).a(i10);
                    break;
            }
            this.P--;
            this.R = false;
            return;
        }
        throw new IllegalStateException("Call next() before removing an element.");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f fVar) {
        this(fVar.R);
        this.S = 2;
        this.T = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(e eVar, int i10) {
        this(eVar.R);
        this.S = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.T = eVar;
                this(eVar.R);
                return;
            default:
                this.T = eVar;
                return;
        }
    }
}
