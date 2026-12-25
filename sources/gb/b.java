package gb;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3949a;

    /* renamed from: b, reason: collision with root package name */
    public final WindowManager f3950b;

    /* renamed from: c, reason: collision with root package name */
    public final a f3951c;

    /* renamed from: d, reason: collision with root package name */
    public MotionEvent f3952d;
    public MotionEvent e;

    /* renamed from: f, reason: collision with root package name */
    public long f3953f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3954g = true;

    /* renamed from: h, reason: collision with root package name */
    public Object f3955h;

    public b(Context context, a aVar) {
        this.f3949a = context;
        if (context instanceof Activity) {
            this.f3950b = (WindowManager) context.getSystemService("window");
        } else {
            this.f3950b = null;
        }
        this.f3951c = aVar;
    }

    public abstract boolean a(MotionEvent motionEvent);

    public boolean b(int i10) {
        if (this.f3955h != null && this.f3954g) {
            a aVar = this.f3951c;
            ArrayList arrayList = (ArrayList) aVar.f3942a;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                Set<Integer> set = (Set) obj;
                if (set.contains(Integer.valueOf(i10))) {
                    for (Integer num : set) {
                        num.getClass();
                        ArrayList arrayList2 = (ArrayList) aVar.f3943b;
                        int size2 = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj2 = arrayList2.get(i12);
                            i12++;
                            b bVar = (b) obj2;
                            if (bVar instanceof i) {
                                i iVar = (i) bVar;
                                if (iVar.f3981p.contains(num) && iVar.f3982q) {
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
