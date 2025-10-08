package y93;

import android.text.TextUtils;
import com.tencent.mm.plugin.music.model.cache.ipc.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a */
    public static final u2 f433251a = new u2(20);

    /* renamed from: b */
    public static final u2 f433252b = new u2(20);

    /* renamed from: c */
    public static final u2 f433253c = new u2(20);

    /* renamed from: d */
    public static final u2 f433254d = new u2(20);

    /* renamed from: e */
    public static final u2 f433255e = new u2(20);

    /* renamed from: f */
    public static final u2 f433256f = new u2(20);

    /* renamed from: g */
    public static final u2 f433257g = new u2(20);

    /* renamed from: h */
    public static String f433258h = null;

    /* renamed from: i */
    public static int f433259i = 0;

    public static String a() {
        String str = f433258h;
        if (str != null) {
            return str;
        }
        String strA = e.a();
        if (TextUtils.isEmpty(strA)) {
            m2.j("MicroMsg.Music.PieceCacheHelper", "retAccPath:%s is invalid", strA);
            return vj0.b.D();
        }
        m2.j("MicroMsg.Music.PieceCacheHelper", "getAccPath retAccPath:%s", strA);
        f433258h = strA;
        return strA;
    }

    public static String b(String str) {
        u2 u2Var = f433251a;
        return u2Var.k(str) ? (String) u2Var.get(str) : "";
    }

    public static String c(String str) {
        String strB = b(str);
        if (TextUtils.isEmpty(strB)) {
            m2.e("MicroMsg.Music.PieceCacheHelper", "getMusicMIMEType musicId is empty!", null);
            return null;
        }
        if (e.d()) {
            ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
            return n.d(strB);
        }
        m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
        return null;
    }

    public static boolean d(String str) {
        u2 u2Var = f433257g;
        if (u2Var.k(str)) {
            return ((Boolean) u2Var.get(str)).booleanValue();
        }
        return false;
    }

    public static void e(String str, int i16) {
        if (str != null) {
            f433254d.put(str, Integer.valueOf(i16));
        }
    }

    public static void f(String str) {
        String strL;
        if (TextUtils.isEmpty(b(str))) {
            if (e.d()) {
                ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
                strL = n.l(str);
            } else {
                m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
                strL = "";
            }
            if (TextUtils.isEmpty(strL)) {
                return;
            }
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(strL);
            g gVar = new g(arrayList);
            long jC = 0;
            if (g.f433249f == 0) {
                if (e.d()) {
                    ((ea3.e) ((c) ka3.b.c(c.class))).getClass();
                    jC = n.c();
                } else {
                    m2.e("MicroMsg.Music.MusicDataStorageImpl", "IMusicDataStorage service not exist", null);
                }
                g.f433249f = jC;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - g.f433249f <= b.f433241d.longValue()) {
                m2.e("MicroMsg.Music.PieceCacheCleanController", "startClean the last clean time is in MUSIC_NO_SCAN_TIME time", null);
            } else {
                g.f433249f = jCurrentTimeMillis;
                m2.j("MicroMsg.Music.PieceCacheCleanController", "start clean music file", null);
                ot4.d.b(new f(gVar, jCurrentTimeMillis), "PieceCacheCleanController");
            }
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strL)) {
                return;
            }
            f433251a.put(str, strL);
        }
    }
}
