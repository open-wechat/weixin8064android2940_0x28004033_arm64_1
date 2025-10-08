package yq;

import android.app.Activity;
import android.app.ActivityOptions;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* loaded from: classes12.dex */
public abstract class d {
    public static void a(Activity activity, b bVar) {
        Object objNewProxyInstance;
        try {
            Class<?> cls = null;
            for (Class<?> cls2 : Activity.class.getDeclaredClasses()) {
                rc.c.d("MicroMsg.ActivityUtil", "clazz: " + cls2.getSimpleName(), new Object[0]);
                if (cls2.getSimpleName().contains("TranslucentConversionListener") && (cls == null || cls2.getSimpleName().equals("TranslucentConversionListener"))) {
                    cls = cls2;
                }
            }
            if (bVar != null) {
                c cVar = new c(null);
                cVar.f438415a = new WeakReference(bVar);
                objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, cVar);
            } else {
                objNewProxyInstance = null;
            }
            Method declaredMethod = Activity.class.getDeclaredMethod("convertToTranslucent", cls, ActivityOptions.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(activity, objNewProxyInstance, null);
        } catch (Throwable th6) {
            rc.c.b("MicroMsg.ActivityUtil", "call convertActivityToTranslucent Fail: %s", th6.getMessage());
        }
    }
}
