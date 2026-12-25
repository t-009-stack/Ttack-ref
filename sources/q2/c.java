package q2;

import com.github.luben.zstd.BuildConfig;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import o8.h;
import org.maplibre.android.log.Logger;
import s8.j;
import y0.f0;
import y0.g0;
import y0.j0;
import y0.k0;
import z8.i;
import z8.n;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements Iterator, t8.a {
    public final /* synthetic */ int P;
    public int Q;
    public Object R;
    public final Object S;

    public c(Object obj, Map map) {
        this.P = 0;
        this.R = obj;
        this.S = map;
    }

    public void a() {
        Object g5;
        int i10;
        h hVar = (h) this.S;
        if (this.Q == -2) {
            g5 = ((r8.a) hVar.f7101b).a();
        } else {
            r8.c cVar = (r8.c) hVar.f7102c;
            Object obj = this.R;
            j.c(obj);
            g5 = cVar.g(obj);
        }
        this.R = g5;
        if (g5 == null) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        this.Q = i10;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                if (this.Q < ((Map) this.S).size()) {
                    return true;
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((i) this.R).hasNext();
            case Logger.VERBOSE /* 2 */:
                return ((i) this.R).hasNext();
            case Logger.DEBUG /* 3 */:
                if (this.Q < 0) {
                    a();
                }
                if (this.Q == 1) {
                    return true;
                }
                return false;
            default:
                n nVar = (n) this.S;
                Iterator it = (Iterator) this.R;
                while (this.Q < nVar.f10712b && it.hasNext()) {
                    it.next();
                    this.Q++;
                }
                if (this.Q < nVar.f10713c && it.hasNext()) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                if (hasNext()) {
                    Object obj = this.R;
                    this.Q++;
                    Object obj2 = ((Map) this.S).get(obj);
                    if (obj2 != null) {
                        this.R = ((a) obj2).f7646b;
                        return obj;
                    }
                    throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                }
                throw new NoSuchElementException();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((i) this.R).next();
            case Logger.VERBOSE /* 2 */:
                return ((i) this.R).next();
            case Logger.DEBUG /* 3 */:
                if (this.Q < 0) {
                    a();
                }
                if (this.Q != 0) {
                    Object obj3 = this.R;
                    j.d("null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence", obj3);
                    this.Q = -1;
                    return obj3;
                }
                throw new NoSuchElementException();
            default:
                n nVar = (n) this.S;
                Iterator it = (Iterator) this.R;
                while (this.Q < nVar.f10712b && it.hasNext()) {
                    it.next();
                    this.Q++;
                }
                int i10 = this.Q;
                if (i10 < nVar.f10713c) {
                    this.Q = i10 + 1;
                    return it.next();
                }
                throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BuildConfig.VERSION_CODE /* 1 */:
                int i10 = this.Q;
                if (i10 != -1) {
                    ((g0) this.S).Q.h(i10);
                    this.Q = -1;
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                int i11 = this.Q;
                if (i11 != -1) {
                    ((k0) this.S).Q.m(i11);
                    this.Q = -1;
                    return;
                }
                return;
            case Logger.DEBUG /* 3 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(n nVar) {
        this.P = 4;
        this.S = nVar;
        this.R = nVar.f10711a.iterator();
    }

    public c(h hVar) {
        this.P = 3;
        this.S = hVar;
        this.Q = -2;
    }

    public c(k0 k0Var) {
        this.P = 2;
        this.S = k0Var;
        this.Q = -1;
        this.R = f2.b.x(new j0(k0Var, this, null));
    }

    public c(g0 g0Var) {
        this.P = 1;
        this.S = g0Var;
        this.Q = -1;
        this.R = f2.b.x(new f0(g0Var, this, null));
    }
}
