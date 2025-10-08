package zi5;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ph5.c1;
import ph5.p0;

/* loaded from: classes11.dex */
public abstract class i {

    /* renamed from: a */
    public static final List f445124a;

    /* renamed from: b */
    public static final Map f445125b;

    /* renamed from: c */
    public static final Map f445126c;

    static {
        int i16 = 0;
        List<ki5.d> listI = ph5.c0.i(kotlin.jvm.internal.i0.a(Boolean.TYPE), kotlin.jvm.internal.i0.a(Byte.TYPE), kotlin.jvm.internal.i0.a(Character.TYPE), kotlin.jvm.internal.i0.a(Double.TYPE), kotlin.jvm.internal.i0.a(Float.TYPE), kotlin.jvm.internal.i0.a(Integer.TYPE), kotlin.jvm.internal.i0.a(Long.TYPE), kotlin.jvm.internal.i0.a(Short.TYPE));
        f445124a = listI;
        ArrayList arrayList = new ArrayList(ph5.d0.q(listI, 10));
        for (ki5.d dVar : listI) {
            arrayList.add(new oh5.l(ci5.a.c(dVar), ci5.a.d(dVar)));
        }
        f445125b = c1.o(arrayList);
        List<ki5.d> list = f445124a;
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (ki5.d dVar2 : list) {
            arrayList2.add(new oh5.l(ci5.a.d(dVar2), ci5.a.c(dVar2)));
        }
        f445126c = c1.o(arrayList2);
        List listI2 = ph5.c0.i(di5.a.class, di5.l.class, di5.p.class, di5.q.class, di5.r.class, di5.s.class, di5.t.class, di5.u.class, di5.v.class, di5.w.class, di5.b.class, di5.c.class, di5.d.class, di5.e.class, di5.f.class, di5.g.class, di5.h.class, di5.i.class, di5.j.class, di5.k.class, di5.m.class, di5.n.class, di5.o.class);
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(listI2, 10));
        for (Object obj : listI2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            arrayList3.add(new oh5.l((Class) obj, Integer.valueOf(i16)));
            i16 = i17;
        }
        c1.o(arrayList3);
    }

    public static final sj5.b a(Class cls) {
        sj5.b bVarA;
        kotlin.jvm.internal.o.g(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            if (!(cls.getSimpleName().length() == 0)) {
                Class<?> declaringClass = cls.getDeclaringClass();
                return (declaringClass == null || (bVarA = a(declaringClass)) == null) ? sj5.b.l(new sj5.c(cls.getName())) : bVarA.d(sj5.g.k(cls.getSimpleName()));
            }
        }
        sj5.c cVar = new sj5.c(cls.getName());
        return new sj5.b(cVar.e(), sj5.c.j(cVar.f()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static final String b(Class cls) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                return wk5.i0.s(cls.getName(), '.', '/', false, 4, null);
            }
            return "L" + wk5.i0.s(cls.getName(), '.', '/', false, 4, null) + ';';
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return ExifInterface.GPS_MEASUREMENT_INTERRUPTED;
                }
                break;
            case 64711720:
                if (name.equals(DownloadSetting.TYPE_BOOLEAN)) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return ExifInterface.LATITUDE_SOUTH;
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    public static final List c(Type type) {
        kotlin.jvm.internal.o.g(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return p0.f327427d;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return vk5.d0.v(vk5.d0.l(vk5.v.e(type, g.f445120d), h.f445122d));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        kotlin.jvm.internal.o.f(actualTypeArguments, "getActualTypeArguments(...)");
        return ph5.z.u0(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        kotlin.jvm.internal.o.f(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }

    public static final boolean e(Class cls) {
        kotlin.jvm.internal.o.g(cls, "<this>");
        return Enum.class.isAssignableFrom(cls);
    }
}
