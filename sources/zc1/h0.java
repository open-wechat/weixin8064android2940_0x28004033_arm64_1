package zc1;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public abstract class h0 {
    public static Object a(Class cls, String str, Object obj, Class[] clsArr, Object[] objArr) throws SecurityException {
        if (obj == null) {
            throw new IllegalArgumentException("instance cannot be null");
        }
        Class<?> superclass = obj.getClass();
        Method declaredMethod = null;
        while (superclass != null) {
            try {
                try {
                    declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                } finally {
                    superclass.getSuperclass();
                }
            } catch (Exception unused) {
                if (cls == superclass) {
                    try {
                        declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        if (declaredMethod == null) {
            return null;
        }
        try {
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(obj, objArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.ReflectUtil", e16, "", new Object[0]);
            return null;
        }
    }
}
