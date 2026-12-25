package m6;

import android.os.Parcel;
import android.util.SparseIntArray;
import com.github.luben.zstd.BuildConfig;
import y0.e;
import y0.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends a {

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f6615d;
    public final Parcel e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6616f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6617g;

    /* renamed from: h, reason: collision with root package name */
    public final String f6618h;

    /* renamed from: i, reason: collision with root package name */
    public int f6619i;

    /* renamed from: j, reason: collision with root package name */
    public int f6620j;

    /* renamed from: k, reason: collision with root package name */
    public int f6621k;

    /* JADX WARN: Type inference failed for: r5v0, types: [y0.q0, y0.e] */
    /* JADX WARN: Type inference failed for: r6v0, types: [y0.q0, y0.e] */
    /* JADX WARN: Type inference failed for: r7v0, types: [y0.q0, y0.e] */
    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), BuildConfig.FLAVOR, new q0(0), new q0(0), new q0(0));
    }

    @Override // m6.a
    public final b a() {
        Parcel parcel = this.e;
        int dataPosition = parcel.dataPosition();
        int i10 = this.f6620j;
        if (i10 == this.f6616f) {
            i10 = this.f6617g;
        }
        return new b(parcel, dataPosition, i10, a1.a.p(new StringBuilder(), this.f6618h, "  "), this.f6612a, this.f6613b, this.f6614c);
    }

    @Override // m6.a
    public final boolean e(int i10) {
        while (this.f6620j < this.f6617g) {
            int i11 = this.f6621k;
            if (i11 != i10) {
                if (String.valueOf(i11).compareTo(String.valueOf(i10)) <= 0) {
                    int i12 = this.f6620j;
                    Parcel parcel = this.e;
                    parcel.setDataPosition(i12);
                    int readInt = parcel.readInt();
                    this.f6621k = parcel.readInt();
                    this.f6620j += readInt;
                } else {
                    return false;
                }
            } else {
                return true;
            }
        }
        if (this.f6621k == i10) {
            return true;
        }
        return false;
    }

    @Override // m6.a
    public final void h(int i10) {
        int i11 = this.f6619i;
        SparseIntArray sparseIntArray = this.f6615d;
        Parcel parcel = this.e;
        if (i11 >= 0) {
            int i12 = sparseIntArray.get(i11);
            int dataPosition = parcel.dataPosition();
            parcel.setDataPosition(i12);
            parcel.writeInt(dataPosition - i12);
            parcel.setDataPosition(dataPosition);
        }
        this.f6619i = i10;
        sparseIntArray.put(i10, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i10);
    }

    public b(Parcel parcel, int i10, int i11, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f6615d = new SparseIntArray();
        this.f6619i = -1;
        this.f6621k = -1;
        this.e = parcel;
        this.f6616f = i10;
        this.f6617g = i11;
        this.f6620j = i10;
        this.f6618h = str;
    }
}
