package p6;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements b, e, g {

    /* renamed from: c, reason: collision with root package name */
    public static final c f7579c = new c(0);

    /* renamed from: d, reason: collision with root package name */
    public static final c f7580d = new c(1);
    public static final c e = new c(2);

    /* renamed from: f, reason: collision with root package name */
    public static final c f7581f = new c(3);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7582b;

    public /* synthetic */ c(int i10) {
        this.f7582b = i10;
    }

    @Override // p6.b
    public Rect a(Activity activity) {
        int i10;
        int i11 = this.f7582b;
        a aVar = b.f7578a;
        DisplayCutout displayCutout = null;
        switch (i11) {
            case 0:
                Rect rect = new Rect();
                Configuration configuration = activity.getResources().getConfiguration();
                try {
                    Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(configuration);
                    if (activity.isInMultiWindowMode()) {
                        Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                        j.d("null cannot be cast to non-null type android.graphics.Rect", invoke);
                        rect.set((Rect) invoke);
                    } else {
                        Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                        j.d("null cannot be cast to non-null type android.graphics.Rect", invoke2);
                        rect.set((Rect) invoke2);
                    }
                } catch (Exception e10) {
                    if (!(e10 instanceof NoSuchFieldException) && !(e10 instanceof NoSuchMethodException) && !(e10 instanceof IllegalAccessException) && !(e10 instanceof InvocationTargetException)) {
                        throw e10;
                    }
                    aVar.getClass();
                    Log.w(a.f7577b, e10);
                    activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
                }
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                if (!activity.isInMultiWindowMode()) {
                    Resources resources = activity.getResources();
                    int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
                    if (identifier > 0) {
                        i10 = resources.getDimensionPixelSize(identifier);
                    } else {
                        i10 = 0;
                    }
                    int i12 = rect.bottom + i10;
                    if (i12 == point.y) {
                        rect.bottom = i12;
                    } else {
                        int i13 = rect.right + i10;
                        if (i13 == point.x) {
                            rect.right = i13;
                        } else if (rect.left == i10) {
                            rect.left = 0;
                        }
                    }
                }
                if ((rect.width() < point.x || rect.height() < point.y) && !activity.isInMultiWindowMode()) {
                    try {
                        Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
                        constructor.setAccessible(true);
                        Object newInstance = constructor.newInstance(null);
                        Method declaredMethod = defaultDisplay.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
                        declaredMethod.setAccessible(true);
                        declaredMethod.invoke(defaultDisplay, newInstance);
                        Field declaredField2 = newInstance.getClass().getDeclaredField("displayCutout");
                        declaredField2.setAccessible(true);
                        Object obj2 = declaredField2.get(newInstance);
                        if (obj2 instanceof DisplayCutout) {
                            displayCutout = (DisplayCutout) obj2;
                        }
                    } catch (Exception e11) {
                        if (!(e11 instanceof ClassNotFoundException) && !(e11 instanceof NoSuchMethodException) && !(e11 instanceof NoSuchFieldException) && !(e11 instanceof IllegalAccessException) && !(e11 instanceof InvocationTargetException) && !(e11 instanceof InstantiationException)) {
                            throw e11;
                        }
                        aVar.getClass();
                        Log.w(a.f7577b, e11);
                    }
                    if (displayCutout != null) {
                        if (rect.left == displayCutout.getSafeInsetLeft()) {
                            rect.left = 0;
                        }
                        if (point.x - rect.right == displayCutout.getSafeInsetRight()) {
                            rect.right = displayCutout.getSafeInsetRight() + rect.right;
                        }
                        if (rect.top == displayCutout.getSafeInsetTop()) {
                            rect.top = 0;
                        }
                        if (point.y - rect.bottom == displayCutout.getSafeInsetBottom()) {
                            rect.bottom = displayCutout.getSafeInsetBottom() + rect.bottom;
                        }
                    }
                }
                return rect;
            default:
                Configuration configuration2 = activity.getResources().getConfiguration();
                try {
                    Field declaredField3 = Configuration.class.getDeclaredField("windowConfiguration");
                    declaredField3.setAccessible(true);
                    Object obj3 = declaredField3.get(configuration2);
                    Object invoke3 = obj3.getClass().getDeclaredMethod("getBounds", null).invoke(obj3, null);
                    j.d("null cannot be cast to non-null type android.graphics.Rect", invoke3);
                    return new Rect((Rect) invoke3);
                } catch (Exception e12) {
                    if (!(e12 instanceof NoSuchFieldException) && !(e12 instanceof NoSuchMethodException) && !(e12 instanceof IllegalAccessException) && !(e12 instanceof InvocationTargetException)) {
                        throw e12;
                    }
                    aVar.getClass();
                    Log.w(a.f7577b, e12);
                    return f7579c.a(activity);
                }
        }
    }

    @Override // p6.e
    public float b(ContextWrapper contextWrapper) {
        return contextWrapper.getResources().getDisplayMetrics().density;
    }

    @Override // p6.g
    public o6.a c(ContextWrapper contextWrapper, e eVar) {
        b bVar;
        j.f("densityCompatHelper", eVar);
        Context context = contextWrapper;
        while (true) {
            if (context instanceof ContextWrapper) {
                if ((context instanceof Activity) || (context instanceof InputMethodService)) {
                    break;
                }
                ContextWrapper contextWrapper2 = (ContextWrapper) context;
                if (contextWrapper2.getBaseContext() == null) {
                    break;
                }
                context = contextWrapper2.getBaseContext();
                j.e("getBaseContext(...)", context);
            } else {
                context = contextWrapper;
                break;
            }
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            b.f7578a.getClass();
            if (Build.VERSION.SDK_INT >= 30) {
                bVar = d.f7583b;
            } else {
                bVar = f7580d;
            }
            return new o6.a(new n6.a(bVar.a(activity)), eVar.b(activity));
        }
        if (!(context instanceof InputMethodService) && !(context instanceof Application)) {
            throw new IllegalArgumentException("Must provide a UiContext or Application Context");
        }
        Object systemService = contextWrapper.getSystemService("window");
        j.d("null cannot be cast to non-null type android.view.WindowManager", systemService);
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        j.e("getDefaultDisplay(...)", defaultDisplay);
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new o6.a(new Rect(0, 0, point.x, point.y), eVar.b(contextWrapper));
    }
}
