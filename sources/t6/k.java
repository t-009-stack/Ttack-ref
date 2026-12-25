package t6;

import com.github.luben.zstd.BuildConfig;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements Iterator {
    public m P;
    public m Q = null;
    public int R;
    public final /* synthetic */ n S;
    public final /* synthetic */ int T;

    public k(n nVar, int i10) {
        this.T = i10;
        this.S = nVar;
        this.P = nVar.U.S;
        this.R = nVar.T;
    }

    public final Object a() {
        return b();
    }

    public final m b() {
        m mVar = this.P;
        n nVar = this.S;
        if (mVar != nVar.U) {
            if (nVar.T == this.R) {
                this.P = mVar.S;
                this.Q = mVar;
                return mVar;
            }
            throw new ConcurrentModificationException();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.P != this.S.U) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        switch (this.T) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return b().U;
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        m mVar = this.Q;
        if (mVar != null) {
            n nVar = this.S;
            nVar.c(mVar, true);
            this.Q = null;
            this.R = nVar.T;
            return;
        }
        throw new IllegalStateException();
    }
}
