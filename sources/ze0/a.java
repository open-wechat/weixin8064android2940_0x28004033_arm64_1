package ze0;

import android.os.Looper;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f444404a;

    /* renamed from: b, reason: collision with root package name */
    public Field f444405b;

    public a(Class cls, String str) {
        if (cls == null || str == null || str.length() == 0) {
            throw new IllegalArgumentException("Both of invoker and fieldName can not be null or nil.");
        }
    }

    public synchronized Object a(boolean z16) {
        synchronized (this) {
            if (!this.f444404a) {
                for (Class<Looper> superclass = Looper.class; superclass != null; superclass = superclass.getSuperclass()) {
                    try {
                        Field declaredField = superclass.getDeclaredField("sThreadLocal");
                        declaredField.setAccessible(true);
                        this.f444405b = declaredField;
                        break;
                    } catch (Exception unused) {
                    }
                }
                this.f444404a = true;
            }
        }
        Field field = this.f444405b;
        if (field != null) {
            try {
                return field.get(null);
            } catch (ClassCastException unused2) {
                throw new IllegalArgumentException("unable to cast object");
            }
        }
        if (!z16) {
            throw new NoSuchFieldException();
        }
        af0.c.c("SDK.ReflectStaticFieldSmith", "Field %s is no exists.", "sThreadLocal");
        return null;
    }
}
