package s6;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public @interface b {
    String[] alternate() default {};

    String value();
}
