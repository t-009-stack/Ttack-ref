package o2;

import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Collection Q;

    public /* synthetic */ b(int i10, Collection collection) {
        this.P = i10;
        this.Q = collection;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean contains;
        int i10 = this.P;
        Collection<?> collection = this.Q;
        switch (i10) {
            case 0:
                contains = collection.contains(obj);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                contains = collection.contains(obj);
                break;
            default:
                contains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
