package ym5;

import androidx.exifinterface.media.ExifInterface;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f437863a;

    /* renamed from: b, reason: collision with root package name */
    public static final Map f437864b;

    /* renamed from: c, reason: collision with root package name */
    public static final Map f437865c;

    /* renamed from: d, reason: collision with root package name */
    public static final Map f437866d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ Class f437867e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ Class f437868f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ Class f437869g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Class f437870h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ Class f437871i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ Class f437872j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ Class f437873k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ Class f437874l;

    static {
        String.valueOf('.');
        String.valueOf('$');
        HashMap map = new HashMap();
        f437863a = map;
        Class cls = Boolean.TYPE;
        Class clsB = f437867e;
        if (clsB == null) {
            clsB = b("java.lang.Boolean");
            f437867e = clsB;
        }
        map.put(cls, clsB);
        Class cls2 = Byte.TYPE;
        Class clsB2 = f437868f;
        if (clsB2 == null) {
            clsB2 = b("java.lang.Byte");
            f437868f = clsB2;
        }
        map.put(cls2, clsB2);
        Class cls3 = Character.TYPE;
        Class clsB3 = f437869g;
        if (clsB3 == null) {
            clsB3 = b("java.lang.Character");
            f437869g = clsB3;
        }
        map.put(cls3, clsB3);
        Class cls4 = Short.TYPE;
        Class clsB4 = f437870h;
        if (clsB4 == null) {
            clsB4 = b("java.lang.Short");
            f437870h = clsB4;
        }
        map.put(cls4, clsB4);
        Class cls5 = Integer.TYPE;
        Class clsB5 = f437871i;
        if (clsB5 == null) {
            clsB5 = b("java.lang.Integer");
            f437871i = clsB5;
        }
        map.put(cls5, clsB5);
        Class cls6 = Long.TYPE;
        Class clsB6 = f437872j;
        if (clsB6 == null) {
            clsB6 = b("java.lang.Long");
            f437872j = clsB6;
        }
        map.put(cls6, clsB6);
        Class cls7 = Double.TYPE;
        Class clsB7 = f437873k;
        if (clsB7 == null) {
            clsB7 = b("java.lang.Double");
            f437873k = clsB7;
        }
        map.put(cls7, clsB7);
        Class cls8 = Float.TYPE;
        Class clsB8 = f437874l;
        if (clsB8 == null) {
            clsB8 = b("java.lang.Float");
            f437874l = clsB8;
        }
        map.put(cls8, clsB8);
        Class cls9 = Void.TYPE;
        map.put(cls9, cls9);
        f437864b = new HashMap();
        for (Class cls10 : map.keySet()) {
            Class cls11 = (Class) f437863a.get(cls10);
            if (!cls10.equals(cls11)) {
                f437864b.put(cls11, cls10);
            }
        }
        f437865c = new HashMap();
        f437866d = new HashMap();
        a("int", "I");
        a(DownloadSetting.TYPE_BOOLEAN, "Z");
        a("float", "F");
        a("long", "J");
        a("short", ExifInterface.LATITUDE_SOUTH);
        a("byte", "B");
        a("double", "D");
        a("char", "C");
    }

    public static void a(String str, String str2) {
        f437865c.put(str, str2);
        f437866d.put(str2, str);
    }

    public static /* synthetic */ Class b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e16) {
            throw new NoClassDefFoundError(e16.getMessage());
        }
    }
}
