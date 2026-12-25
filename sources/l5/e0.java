package l5;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import com.oxprobabillity.hardtack.uc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends WindowInsetsAnimation$Callback {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f6195a;

    /* renamed from: b, reason: collision with root package name */
    public List f6196b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f6197c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f6198d;

    public e0(a0 a0Var) {
        super(a0Var.P);
        this.f6198d = new HashMap();
        this.f6195a = a0Var;
    }

    public final h0 a(WindowInsetsAnimation windowInsetsAnimation) {
        h0 h0Var = (h0) this.f6198d.get(windowInsetsAnimation);
        if (h0Var == null) {
            h0Var = new h0(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                h0Var.f6203a = new f0(windowInsetsAnimation);
            }
            this.f6198d.put(windowInsetsAnimation, h0Var);
        }
        return h0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f6195a.b(a(windowInsetsAnimation));
        this.f6198d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f6195a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        float fraction;
        ArrayList arrayList = this.f6197c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f6197c = arrayList2;
            this.f6196b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation k10 = uc.k(list.get(size));
            h0 a10 = a(k10);
            fraction = k10.getFraction();
            a10.f6203a.e(fraction);
            this.f6197c.add(a10);
        }
        return this.f6195a.d(y0.c(null, windowInsets), this.f6196b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        l0.a e = this.f6195a.e(a(windowInsetsAnimation), new l0.a(bounds));
        e.getClass();
        uc.m();
        return uc.i(((e5.b) e.Q).e(), ((e5.b) e.R).e());
    }
}
