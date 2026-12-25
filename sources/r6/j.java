package r6;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f7965b;

    public /* synthetic */ j(u uVar, int i10) {
        this.f7964a = i10;
        this.f7965b = uVar;
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        switch (this.f7964a) {
            case 0:
                return new AtomicLong(((Number) this.f7965b.read(bVar)).longValue());
            case BuildConfig.VERSION_CODE /* 1 */:
                ArrayList arrayList = new ArrayList();
                bVar.c();
                while (bVar.v()) {
                    arrayList.add(Long.valueOf(((Number) this.f7965b.read(bVar)).longValue()));
                }
                bVar.l();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicLongArray.set(i10, ((Long) arrayList.get(i10)).longValue());
                }
                return atomicLongArray;
            default:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return this.f7965b.read(bVar);
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        switch (this.f7964a) {
            case 0:
                this.f7965b.write(cVar, Long.valueOf(((AtomicLong) obj).get()));
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                cVar.e();
                int length = atomicLongArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    this.f7965b.write(cVar, Long.valueOf(atomicLongArray.get(i10)));
                }
                cVar.l();
                return;
            default:
                if (obj == null) {
                    cVar.p();
                    return;
                } else {
                    this.f7965b.write(cVar, obj);
                    return;
                }
        }
    }
}
