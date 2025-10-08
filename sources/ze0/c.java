package ze0;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;

/* loaded from: classes11.dex */
public abstract class c {
    public static boolean a(Class cls) throws SecurityException {
        if (cls == null) {
            af0.c.c("IPC.ReflectUtil", "check failed: class is null", new Object[0]);
            return false;
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            return true;
        }
        if (cls.isLocalClass()) {
            af0.c.c("IPC.ReflectUtil", "check failed: isLocalClass = true", new Object[0]);
            return false;
        }
        if (cls.isMemberClass()) {
            af0.c.c("IPC.ReflectUtil", "check failed: isMemberClass = true", new Object[0]);
            return false;
        }
        for (Constructor<?> constructor : cls.getDeclaredConstructors()) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes == null || parameterTypes.length == 0) {
                return true;
            }
        }
        af0.c.c("IPC.ReflectUtil", "check failed: no non-params constructor.  class:%s, stack:%s", cls.getName(), new b());
        return false;
    }

    public static Object b(Class cls) throws NoSuchMethodException, SecurityException {
        if (cls == null) {
            af0.c.a("IPC.ReflectUtil", "newInstance failed, class is null or nil.", new Object[0]);
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[0]);
        } catch (IllegalAccessException e16) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e16);
            return null;
        } catch (InstantiationException e17) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e17);
            return null;
        } catch (NoSuchMethodException e18) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e18);
            return null;
        } catch (InvocationTargetException e19) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e19);
            return null;
        }
    }

    public static Object c(Class cls, Class cls2) throws NoSuchMethodException, SecurityException {
        if (cls == null) {
            af0.c.a("IPC.ReflectUtil", "newInstance failed, class is null or nil.", new Object[0]);
            return null;
        }
        if (cls2 == null) {
            af0.c.a("IPC.ReflectUtil", "newInstance failed, parent class is null.", new Object[0]);
            return null;
        }
        try {
            if (!cls2.isAssignableFrom(cls)) {
                af0.c.a("IPC.ReflectUtil", "%s isAssignableFrom %s return false", cls2, cls);
                return null;
            }
            Constructor declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[0]);
        } catch (IllegalAccessException e16) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e16);
            return null;
        } catch (InstantiationException e17) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e17);
            return null;
        } catch (NoSuchMethodException e18) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e18);
            return null;
        } catch (InvocationTargetException e19) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e19);
            return null;
        }
    }

    public static Object d(String str, Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.ReflectUtil", "newInstance failed, class is null or nil.", new Object[0]);
            return null;
        }
        if (cls == null) {
            af0.c.a("IPC.ReflectUtil", "newInstance failed, parent class is null.", new Object[0]);
            return null;
        }
        try {
            Class<?> cls2 = Class.forName(str);
            if (!cls.isAssignableFrom(cls2)) {
                af0.c.a("IPC.ReflectUtil", "%s isAssignableFrom %s return false", cls, cls2);
                return null;
            }
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(new Class[0]);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(new Object[0]);
        } catch (ClassNotFoundException e16) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e16);
            return null;
        } catch (IllegalAccessException e17) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e17);
            return null;
        } catch (InstantiationException e18) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e18);
            return null;
        } catch (NoSuchMethodException e19) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e19);
            return null;
        } catch (InvocationTargetException e26) {
            af0.c.a("IPC.ReflectUtil", "reflect error : %s", e26);
            return null;
        }
    }
}
