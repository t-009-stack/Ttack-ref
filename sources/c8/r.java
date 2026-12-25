package c8;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class r implements Iterator, t8.a {
    public final /* synthetic */ int P;
    public int Q;
    public final Object R;

    public /* synthetic */ r(int i10, Object obj) {
        this.P = i10;
        this.R = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                if (this.Q < ((byte[]) this.R).length) {
                    return true;
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (this.Q < ((int[]) this.R).length) {
                    return true;
                }
                return false;
            case Logger.VERBOSE /* 2 */:
                if (this.Q < ((long[]) this.R).length) {
                    return true;
                }
                return false;
            case Logger.DEBUG /* 3 */:
                if (this.Q < ((short[]) this.R).length) {
                    return true;
                }
                return false;
            case Logger.INFO /* 4 */:
                if (this.Q < ((d8.e) this.R).a()) {
                    return true;
                }
                return false;
            case 5:
                if (this.Q > 0) {
                    return true;
                }
                return false;
            default:
                if (this.Q < ((Object[]) this.R).length) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                int i10 = this.Q;
                byte[] bArr = (byte[]) this.R;
                if (i10 < bArr.length) {
                    this.Q = i10 + 1;
                    return new q(bArr[i10]);
                }
                throw new NoSuchElementException(String.valueOf(this.Q));
            case BuildConfig.VERSION_CODE /* 1 */:
                int i11 = this.Q;
                int[] iArr = (int[]) this.R;
                if (i11 < iArr.length) {
                    this.Q = i11 + 1;
                    return new t(iArr[i11]);
                }
                throw new NoSuchElementException(String.valueOf(this.Q));
            case Logger.VERBOSE /* 2 */:
                int i12 = this.Q;
                long[] jArr = (long[]) this.R;
                if (i12 < jArr.length) {
                    this.Q = i12 + 1;
                    return new v(jArr[i12]);
                }
                throw new NoSuchElementException(String.valueOf(this.Q));
            case Logger.DEBUG /* 3 */:
                int i13 = this.Q;
                short[] sArr = (short[]) this.R;
                if (i13 < sArr.length) {
                    this.Q = i13 + 1;
                    return new y(sArr[i13]);
                }
                throw new NoSuchElementException(String.valueOf(this.Q));
            case Logger.INFO /* 4 */:
                if (hasNext()) {
                    d8.e eVar = (d8.e) this.R;
                    int i14 = this.Q;
                    this.Q = i14 + 1;
                    return eVar.get(i14);
                }
                throw new NoSuchElementException();
            case 5:
                q9.u uVar = (q9.u) this.R;
                int i15 = uVar.f7788c;
                int i16 = this.Q;
                this.Q = i16 - 1;
                return uVar.e[i15 - i16];
            default:
                try {
                    Object[] objArr = (Object[]) this.R;
                    int i17 = this.Q;
                    this.Q = i17 + 1;
                    return objArr[i17];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.Q--;
                    throw new NoSuchElementException(e.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case BuildConfig.VERSION_CODE /* 1 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case Logger.VERBOSE /* 2 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case Logger.DEBUG /* 3 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case Logger.INFO /* 4 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(Object[] objArr) {
        this.P = 6;
        s8.j.f("array", objArr);
        this.R = objArr;
    }

    public r(q9.u uVar) {
        this.P = 5;
        this.R = uVar;
        this.Q = uVar.f7788c;
    }
}
