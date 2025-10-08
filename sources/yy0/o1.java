package yy0;

import android.content.SharedPreferences;
import com.tencent.mm.platformtools.Test$CDN;
import com.tencent.mm.sdk.platformtools.a3;
import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class o1 {
    public static String A = "";
    public static int B = 0;
    public static boolean C = false;
    public static String D = "";
    public static final SharedPreferences E = a3.f181960a.getSharedPreferences(a3.c(), 0);
    public static final boolean F;
    public static boolean G = false;
    public static boolean H = false;
    public static boolean I = false;

    /* renamed from: J */
    public static int f440448J = 0;
    public static boolean K = false;
    public static float L = 0.0f;
    public static float M = 0.0f;
    public static boolean N = false;
    public static boolean O = false;
    public static String P = null;
    public static String Q = null;
    public static boolean R = false;
    public static boolean S = false;
    public static boolean T = false;
    public static int U = 0;
    public static boolean V = false;
    public static boolean W = false;
    public static boolean X = false;
    public static final HashMap Y;
    public static boolean Z = false;

    /* renamed from: a */
    public static boolean f440449a = false;

    /* renamed from: a0 */
    public static boolean f440450a0 = false;

    /* renamed from: b */
    public static boolean f440451b = false;

    /* renamed from: b0 */
    public static boolean f440452b0 = false;

    /* renamed from: c */
    public static boolean f440453c = false;

    /* renamed from: d */
    public static boolean f440454d = false;

    /* renamed from: e */
    public static int f440455e = 0;

    /* renamed from: f */
    public static boolean f440456f = false;

    /* renamed from: g */
    public static String f440457g = "";

    /* renamed from: h */
    public static boolean f440458h = false;

    /* renamed from: i */
    public static boolean f440459i = false;

    /* renamed from: j */
    public static boolean f440460j = false;

    /* renamed from: k */
    public static boolean f440461k = false;

    /* renamed from: l */
    public static int f440462l = 0;

    /* renamed from: m */
    public static String f440463m = null;

    /* renamed from: n */
    public static String f440464n = null;

    /* renamed from: o */
    public static boolean f440465o = false;

    /* renamed from: p */
    public static boolean f440466p = false;

    /* renamed from: q */
    public static int f440467q = 0;

    /* renamed from: r */
    public static int f440468r = 0;

    /* renamed from: s */
    public static String f440469s = "";

    /* renamed from: t */
    public static String f440470t = "";

    /* renamed from: u */
    public static String f440471u;

    /* renamed from: v */
    public static String f440472v;

    /* renamed from: w */
    public static boolean f440473w;

    /* renamed from: x */
    public static boolean f440474x;

    /* renamed from: y */
    public static double f440475y;

    /* renamed from: z */
    public static double f440476z;

    static {
        if (a3.q()) {
            System.currentTimeMillis();
            for (Field field : Test$CDN.class.getDeclaredFields()) {
                try {
                    field.set(Test$CDN.class, E.getString(field.getName(), ""));
                } catch (Exception unused) {
                }
            }
            System.currentTimeMillis();
        }
        F = true;
        G = false;
        H = false;
        I = false;
        f440448J = -1;
        K = false;
        L = 0.4f;
        M = 0.7f;
        N = false;
        O = false;
        P = "";
        Q = "";
        R = false;
        S = false;
        T = false;
        U = 0;
        V = false;
        W = false;
        X = false;
        Y = new HashMap();
        Z = false;
        f440450a0 = false;
        f440452b0 = false;
    }
}
