package b;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f531a = new LinkedHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f532b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f533c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f534d = new ArrayList();
    public final transient LinkedHashMap e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f535f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final Bundle f536g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MainActivity f537h;

    public k(MainActivity mainActivity) {
        this.f537h = mainActivity;
    }

    public final boolean a(int i10, int i11, Intent intent) {
        y yVar;
        String str = (String) this.f531a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        f.d dVar = (f.d) this.e.get(str);
        if (dVar != null) {
            yVar = dVar.f3116a;
        } else {
            yVar = null;
        }
        if (yVar != null) {
            ArrayList arrayList = this.f534d;
            if (arrayList.contains(str)) {
                dVar.f3116a.e(dVar.f3117b.K(intent, i11));
                arrayList.remove(str);
                return true;
            }
        }
        this.f535f.remove(str);
        this.f536g.putParcelable(str, new f.a(intent, i11));
        return true;
    }

    public final void b(int i10, f2.e eVar, Object obj) {
        Bundle bundle;
        int i11;
        String[] strArr;
        MainActivity mainActivity = this.f537h;
        g.a D = eVar.D(mainActivity, obj);
        if (D != null) {
            new Handler(Looper.getMainLooper()).post(new j(this, i10, D, 0));
            return;
        }
        Intent q8 = eVar.q(mainActivity, obj);
        if (q8.getExtras() != null) {
            Bundle extras = q8.getExtras();
            s8.j.c(extras);
            if (extras.getClassLoader() == null) {
                q8.setExtrasClassLoader(mainActivity.getClassLoader());
            }
        }
        if (q8.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = q8.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            q8.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(q8.getAction())) {
            String[] stringArrayExtra = q8.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            HashSet hashSet = new HashSet();
            for (int i12 = 0; i12 < stringArrayExtra.length; i12++) {
                if (!TextUtils.isEmpty(stringArrayExtra[i12])) {
                    if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i12], "android.permission.POST_NOTIFICATIONS")) {
                        hashSet.add(Integer.valueOf(i12));
                    }
                } else {
                    throw new IllegalArgumentException(a1.a.p(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
                }
            }
            int size = hashSet.size();
            if (size > 0) {
                strArr = new String[stringArrayExtra.length - size];
            } else {
                strArr = stringArrayExtra;
            }
            if (size > 0) {
                if (size == stringArrayExtra.length) {
                    return;
                }
                int i13 = 0;
                for (int i14 = 0; i14 < stringArrayExtra.length; i14++) {
                    if (!hashSet.contains(Integer.valueOf(i14))) {
                        strArr[i13] = stringArrayExtra[i14];
                        i13++;
                    }
                }
            }
            mainActivity.requestPermissions(stringArrayExtra, i10);
            return;
        }
        if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(q8.getAction())) {
            f.h hVar = (f.h) q8.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                s8.j.c(hVar);
                i11 = i10;
                try {
                    mainActivity.startIntentSenderForResult(hVar.P, i11, hVar.Q, hVar.R, hVar.S, 0, bundle2);
                } catch (IntentSender.SendIntentException e) {
                    e = e;
                    new Handler(Looper.getMainLooper()).post(new j(this, i11, e, 1));
                }
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                i11 = i10;
            }
        } else {
            mainActivity.startActivityForResult(q8, i10, bundle2);
        }
    }

    public final void c(String str) {
        LinkedHashMap linkedHashMap = this.f532b;
        if (((Integer) linkedHashMap.get(str)) != null) {
            return;
        }
        f.c cVar = new f.c(0);
        int i10 = 1;
        Iterator it = new z8.a(new o8.h(i10, cVar, new z1.d(i10, cVar))).iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            Integer valueOf = Integer.valueOf(number.intValue());
            LinkedHashMap linkedHashMap2 = this.f531a;
            if (!linkedHashMap2.containsKey(valueOf)) {
                int intValue = number.intValue();
                linkedHashMap2.put(Integer.valueOf(intValue), str);
                linkedHashMap.put(str, Integer.valueOf(intValue));
                return;
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    public final void d(String str) {
        Integer num;
        s8.j.f("key", str);
        if (!this.f534d.contains(str) && (num = (Integer) this.f532b.remove(str)) != null) {
            this.f531a.remove(num);
        }
        this.e.remove(str);
        LinkedHashMap linkedHashMap = this.f535f;
        if (linkedHashMap.containsKey(str)) {
            StringBuilder m10 = e2.a.m("Dropping pending result for request ", str, ": ");
            m10.append(linkedHashMap.get(str));
            Log.w("ActivityResultRegistry", m10.toString());
            linkedHashMap.remove(str);
        }
        Bundle bundle = this.f536g;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((f.a) f2.b.l(str, bundle)));
            bundle.remove(str);
        }
        LinkedHashMap linkedHashMap2 = this.f533c;
        f.e eVar = (f.e) linkedHashMap2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.f3119b;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                eVar.f3118a.f((androidx.lifecycle.r) obj);
            }
            arrayList.clear();
            linkedHashMap2.remove(str);
        }
    }
}
