package x4;

import android.os.Parcelable;
import android.util.SparseArray;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import x3.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ w R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(w wVar, int i10) {
        super(0);
        this.Q = i10;
        this.R = wVar;
    }

    @Override // r8.a
    public final Object a() {
        o1 snapshotObserver;
        switch (this.Q) {
            case 0:
                this.R.getLayoutNode().C();
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                w wVar = this.R;
                if (wVar.T && wVar.isAttachedToWindow() && wVar.getView().getParent() == wVar) {
                    snapshotObserver = wVar.getSnapshotObserver();
                    snapshotObserver.f9372a.c(wVar, b.R, wVar.getUpdate());
                }
                return a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.R.f9484s0.saveHierarchyState(sparseArray);
                return sparseArray;
            case Logger.DEBUG /* 3 */:
                w wVar2 = this.R;
                wVar2.getReleaseBlock().g(wVar2.f9484s0);
                w.n(wVar2);
                return a0.f1343a;
            case Logger.INFO /* 4 */:
                w wVar3 = this.R;
                wVar3.getResetBlock().g(wVar3.f9484s0);
                return a0.f1343a;
            default:
                w wVar4 = this.R;
                wVar4.getUpdateBlock().g(wVar4.f9484s0);
                return a0.f1343a;
        }
    }
}
