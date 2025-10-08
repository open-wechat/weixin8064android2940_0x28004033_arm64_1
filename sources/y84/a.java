package y84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import nt0.w1;
import rg0.j1;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public static final a f432916a;

    /* renamed from: b */
    public static r4 f432917b;

    /* renamed from: c */
    public static boolean f432918c;

    static {
        a aVar = new a();
        f432916a = aVar;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zA = j1.a();
            String strD = aVar.d();
            if (f432917b == null) {
                f432917b = r4.H(strD);
                f432918c = true;
            }
            m2.j("MicroMsg.TingLocalStorage", "initMMKV %s, key: %s, mmkv: %s, cost: %s", Boolean.valueOf(zA), strD, f432917b, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            m2.n("MicroMsg.TingLocalStorage", e16, "checkInitMMKV exception", new Object[0]);
            f432918c = false;
        }
    }

    public final boolean a(String key, boolean z16) {
        o.g(key, "key");
        if (f432918c) {
            r4 r4Var = f432917b;
            return r4Var != null ? r4Var.getBoolean(key, z16) : z16;
        }
        m2.e("MicroMsg.TingLocalStorage", "not init", null);
        return z16;
    }

    public final byte[] b(String key) {
        o.g(key, "key");
        if (!f432918c) {
            m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return null;
        }
        r4 r4Var = f432917b;
        if (r4Var != null) {
            return r4Var.j(key);
        }
        return null;
    }

    public final int c(String key, int i16) {
        o.g(key, "key");
        if (f432918c) {
            r4 r4Var = f432917b;
            return r4Var != null ? r4Var.getInt(key, i16) : i16;
        }
        m2.e("MicroMsg.TingLocalStorage", "not init", null);
        return i16;
    }

    public final String d() {
        if (!j1.a()) {
            return "_ting_local_storage_mmkv";
        }
        return w1.s() + "_ting_local_storage_mmkv";
    }

    public final String e(String key, String str) {
        String string;
        o.g(key, "key");
        if (f432918c) {
            r4 r4Var = f432917b;
            return (r4Var == null || (string = r4Var.getString(key, str)) == null) ? str : string;
        }
        m2.e("MicroMsg.TingLocalStorage", "not init", null);
        return str;
    }

    public final void f(String key) {
        o.g(key, "key");
        r4 r4Var = f432917b;
        if (r4Var != null) {
            r4Var.remove(key);
        }
    }

    public final void g(String key, boolean z16) {
        o.g(key, "key");
        if (!f432918c) {
            m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return;
        }
        r4 r4Var = f432917b;
        if (r4Var != null) {
            r4Var.putBoolean(key, z16);
        }
    }

    public final void h(String key, byte[] bArr) {
        o.g(key, "key");
        if (!f432918c) {
            m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return;
        }
        r4 r4Var = f432917b;
        if (r4Var != null) {
            r4Var.D(key, bArr);
        }
    }

    public final void i(String key, int i16) {
        o.g(key, "key");
        if (!f432918c) {
            m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return;
        }
        r4 r4Var = f432917b;
        if (r4Var != null) {
            r4Var.putInt(key, i16);
        }
    }

    public final void j(String key, String str) {
        o.g(key, "key");
        if (!f432918c) {
            m2.e("MicroMsg.TingLocalStorage", "not init", null);
            return;
        }
        r4 r4Var = f432917b;
        if (r4Var != null) {
            r4Var.putString(key, str);
        }
    }
}
