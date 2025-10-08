package yt4;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a */
    public static final i f439635a = new i();

    public static final Field a(i iVar, Object obj, Class cls, String str, String str2) {
        Field declaredField;
        iVar.getClass();
        try {
            declaredField = cls.getDeclaredField(str2);
        } catch (Throwable th6) {
            th = th6;
            declaredField = null;
        }
        try {
            m2.j("ContentProviderHooker", "[findField] = " + declaredField, null);
        } catch (Throwable th7) {
            th = th7;
            m2.j("ContentProviderHooker", "NoSuchFieldException: " + th.getMessage(), null);
            return declaredField;
        }
        return declaredField;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        Class<?> cls;
        Field declaredField;
        Object obj;
        Class<?> cls2;
        Field declaredField2;
        m2.j("ContentProviderHooker", "hookBiggerEqualApi26LessApi29()", null);
        try {
            ix1.a aVar = ix1.b.f274885a;
            try {
                cls = Class.forName("android.app.ActivityManager");
            } catch (ClassNotFoundException unused) {
                cls = null;
            }
            if (cls != null) {
                try {
                    declaredField = cls.getDeclaredField("IActivityManagerSingleton");
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused2) {
                }
            } else {
                declaredField = null;
            }
            if (declaredField == null) {
                obj = null;
            } else {
                try {
                    obj = declaredField.get(null);
                } catch (IllegalAccessException | IllegalArgumentException unused3) {
                }
            }
            try {
                cls2 = Class.forName("android.util.Singleton");
            } catch (ClassNotFoundException unused4) {
                cls2 = null;
            }
            if (cls2 != null) {
                try {
                    declaredField2 = cls2.getDeclaredField("mInstance");
                    declaredField2.setAccessible(true);
                } catch (NoSuchFieldException unused5) {
                }
            } else {
                declaredField2 = null;
            }
            if (declaredField2 == null) {
                return;
            }
            Object obj2 = obj == null ? null : declaredField2.get(obj);
            if (obj2 == null) {
                return;
            }
            g gVar = new g(obj2);
            ArrayList arrayListA = aVar.a(obj2.getClass());
            if (arrayListA == null) {
                return;
            }
            int size = arrayListA.size();
            Class[] clsArr = new Class[size];
            for (int i16 = 0; i16 < size; i16++) {
                clsArr[i16] = arrayListA.get(i16);
            }
            ClassLoader classLoader = obj2.getClass().getClassLoader();
            declaredField2.set(obj, classLoader != null ? Proxy.newProxyInstance(classLoader, clsArr, gVar) : null);
        } catch (Exception e16) {
            m2.n("ContentProviderHooker", e16, "hookBiggerEqualApi26LessApi29", new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0087 A[Catch: Exception -> 0x014c, TRY_LEAVE, TryCatch #1 {Exception -> 0x014c, blocks: (B:154:0x001b, B:191:0x0087, B:195:0x0092, B:197:0x0098, B:200:0x00a4, B:202:0x00ad, B:203:0x00b6, B:205:0x00c5, B:208:0x00cd, B:209:0x00d0, B:211:0x00d9, B:215:0x00e1, B:221:0x00ed, B:227:0x00fc, B:232:0x0108, B:237:0x0111, B:240:0x011c, B:242:0x0125, B:243:0x012e, B:245:0x013d, B:247:0x0143, B:186:0x007b), top: B:265:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x003e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yt4.i.c():void");
    }
}
