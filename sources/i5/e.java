package i5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4828a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4829b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f4830c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4831d;
    public final /* synthetic */ Object e;

    public /* synthetic */ e(String str, Context context, Object obj, int i10, int i11) {
        this.f4828a = i11;
        this.f4829b = str;
        this.f4830c = context;
        this.e = obj;
        this.f4831d = i10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4828a) {
            case 0:
                Object[] objArr = {(d) this.e};
                ArrayList arrayList = new ArrayList(1);
                Object obj = objArr[0];
                Objects.requireNonNull(obj);
                arrayList.add(obj);
                return h.b(this.f4829b, this.f4830c, Collections.unmodifiableList(arrayList), this.f4831d);
            default:
                try {
                    return h.b(this.f4829b, this.f4830c, (ArrayList) this.e, this.f4831d);
                } catch (Throwable unused) {
                    return new g(-3);
                }
        }
    }
}
