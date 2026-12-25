package e6;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.m0;
import androidx.lifecycle.n;
import androidx.lifecycle.o0;
import androidx.lifecycle.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.t;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import b.h;
import b.l;
import b2.s;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.MainActivity;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.maplibre.android.log.Logger;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements r {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ b(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // androidx.lifecycle.r
    public final void g(t tVar, n nVar) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                if (nVar == n.ON_CREATE) {
                    tVar.g().f(this);
                    Bundle g5 = eVar.b().g("androidx.savedstate.Restarter");
                    if (g5 != null) {
                        ArrayList<String> stringArrayList = g5.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            int size = stringArrayList.size();
                            int i10 = 0;
                            while (i10 < size) {
                                String str = stringArrayList.get(i10);
                                i10++;
                                String str2 = str;
                                try {
                                    Class<? extends U> asSubclass = Class.forName(str2, false, b.class.getClassLoader()).asSubclass(c.class);
                                    j.c(asSubclass);
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            j.c(newInstance);
                                            if (eVar instanceof w0) {
                                                LinkedHashMap linkedHashMap = ((l) ((w0) eVar)).e().f501a;
                                                s b10 = eVar.b();
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    j.f("key", str3);
                                                    s0 s0Var = (s0) linkedHashMap.get(str3);
                                                    if (s0Var != null) {
                                                        m0.a(s0Var, b10, eVar.g());
                                                    }
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    b10.F();
                                                }
                                            } else {
                                                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + eVar).toString());
                                            }
                                        } catch (Exception e) {
                                            throw new RuntimeException(a1.a.m("Failed to instantiate ", str2), e);
                                        }
                                    } catch (NoSuchMethodException e10) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
                                    }
                                } catch (ClassNotFoundException e11) {
                                    throw new RuntimeException(e2.a.t("Class ", str2, " wasn't found"), e11);
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                    }
                    return;
                }
                throw new AssertionError("Next event must be ON_CREATE");
            case BuildConfig.VERSION_CODE /* 1 */:
                new HashMap();
                i[] iVarArr = (i[]) this.Q;
                if (iVarArr.length <= 0) {
                    if (iVarArr.length <= 0) {
                        return;
                    }
                    i iVar = iVarArr[0];
                    throw null;
                }
                i iVar2 = iVarArr[0];
                throw null;
            case Logger.VERBOSE /* 2 */:
                if (nVar == n.ON_CREATE) {
                    tVar.g().f(this);
                    ((o0) this.Q).b();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + nVar).toString());
                }
            default:
                MainActivity mainActivity = (MainActivity) this.Q;
                if (mainActivity.T == null) {
                    h hVar = (h) mainActivity.getLastNonConfigurationInstance();
                    if (hVar != null) {
                        mainActivity.T = hVar.f530a;
                    }
                    if (mainActivity.T == null) {
                        mainActivity.T = new v0(0);
                    }
                }
                mainActivity.P.f(this);
                return;
        }
    }
}
