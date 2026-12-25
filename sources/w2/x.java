package w2;

import com.github.luben.zstd.BuildConfig;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x implements Iterator, t8.a {
    public final s P;
    public final Iterator Q;
    public int R;
    public Map.Entry S;
    public Map.Entry T;
    public final /* synthetic */ int U;

    public x(s sVar, Iterator it, int i10) {
        this.U = i10;
        this.P = sVar;
        this.Q = it;
        this.R = sVar.e().f9168d;
        a();
    }

    public final void a() {
        Map.Entry entry;
        this.S = this.T;
        Iterator it = this.Q;
        if (it.hasNext()) {
            entry = (Map.Entry) it.next();
        } else {
            entry = null;
        }
        this.T = entry;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.T != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.U) {
            case 0:
                a();
                if (this.S != null) {
                    return new w(this);
                }
                throw new IllegalStateException();
            case BuildConfig.VERSION_CODE /* 1 */:
                Map.Entry entry = this.T;
                if (entry != null) {
                    a();
                    return entry.getKey();
                }
                throw new IllegalStateException();
            default:
                Map.Entry entry2 = this.T;
                if (entry2 != null) {
                    a();
                    return entry2.getValue();
                }
                throw new IllegalStateException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        s sVar = this.P;
        if (sVar.e().f9168d == this.R) {
            Map.Entry entry = this.S;
            if (entry != null) {
                sVar.remove(entry.getKey());
                this.S = null;
                this.R = sVar.e().f9168d;
                return;
            }
            throw new IllegalStateException();
        }
        throw new ConcurrentModificationException();
    }
}
