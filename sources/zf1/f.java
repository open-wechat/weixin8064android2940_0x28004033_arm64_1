package zf1;

import android.content.SharedPreferences;
import com.tencent.mm.sdk.platformtools.a3;
import gl.d4;

/* loaded from: classes14.dex */
public abstract class f extends a {

    /* renamed from: g */
    public static int f444530g;

    /* renamed from: i */
    public static SharedPreferences f444532i;

    /* renamed from: b */
    public String f444534b = d4.COL_ID;

    /* renamed from: c */
    public String f444535c = "hello";

    /* renamed from: d */
    public String f444536d = "ok";

    /* renamed from: e */
    public g f444537e;

    /* renamed from: f */
    public byte[] f444538f;

    /* renamed from: h */
    public static byte[] f444531h = "key".getBytes();

    /* renamed from: j */
    public static boolean f444533j = false;

    public static SharedPreferences d() {
        if (f444532i == null) {
            f444532i = a3.f181960a.getSharedPreferences("BACKUP_CONFIG", 4);
        }
        return f444532i;
    }

    public abstract void c(Object... objArr);

    public synchronized g e() {
        if (this.f444537e == null) {
            this.f444537e = new g();
        }
        return this.f444537e;
    }

    public abstract void f();

    public abstract void g();
}
